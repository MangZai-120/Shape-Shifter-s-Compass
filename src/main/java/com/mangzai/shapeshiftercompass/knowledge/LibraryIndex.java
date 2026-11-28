package com.mangzai.shapeshiftercompass.knowledge;

import java.util.*;

public final class LibraryIndex {
    public record Source(Database db,int layer,int priority,String label) {}
    private record Candidate(Source source,Database.Article article) {}
    private final KnowledgeIndex all=new KnowledgeIndex(), directory=new KnowledgeIndex();
    private final Map<String,KnowledgeIndex> byDatabase=new HashMap<>();
    private boolean hasDirectory;
    private final int loadedArticles;
    public LibraryIndex(List<Source> sources,Map<String,String> versions) {
        loadedArticles=sources.stream().mapToInt(s->s.db().articles().size()).sum();
        Map<String,List<Candidate>> groups=new TreeMap<>();
        Set<String> available=new HashSet<>();
        for(Source source:sources){
            Database db=source.db;
            if(!db.applies(versions)) continue;
            available.add(db.id());
            for(var a:db.articles()) groups.computeIfAbsent(a.id(),k->new ArrayList<>()).add(new Candidate(source,a));
        }
        for(Source s:sources) for(String id:s.db.related()) if(!available.contains(id)) Publication.LOG.warn("{}: related database {} is unavailable",s.db.id(),id);
        Comparator<Candidate> order=Comparator.comparingInt((Candidate c)->c.source.layer)
                .thenComparingInt(c->c.source.priority).reversed();
        for(var pair:groups.entrySet()){
            List<Candidate> group=pair.getValue();group.sort(order);
            Candidate c=group.get(0);
            if(c.source.layer==2 && group.size()>1 && order.compare(c,group.get(1))==0) {
                Publication.LOG.warn("same-priority server entry {}: {}",pair.getKey(),group.stream().filter(x->order.compare(group.get(0),x)==0).map(x->x.source.label).toList());
                c=group.stream().filter(x->x.source.layer<2).findFirst().orElse(null);
                if(c==null) continue;
            }
            Database db=c.source.db;var article=c.article;
            String label=c.source.label+" / "+db.name()+" ["+db.id()+" · "+article.id()+"]";
            String body=article.text()+(article.targets().isEmpty()?"":"\n数据库位置: "+String.join(", ",article.targets()));
            if(c.source.layer!=2 || !db.type().equals("info")) all.addArticle(label,article.title(),body);
            byDatabase.computeIfAbsent(db.id(),id->new KnowledgeIndex()).addArticle(label,article.title(),body);
            if(c.source.layer==2 && db.type().equals("info")){
                hasDirectory=true;directory.addArticle(label,article.title(),body);
            }
        }
    }
    public int size(){return loadedArticles;}
    public boolean hasDirectory(){return hasDirectory;}
    public String search(String query,int count,String database) {
        if(database==null || database.isBlank() || database.equals("info")){
            if(hasDirectory){
                String match=directory.search(query,count,Map.of());
                if(match.startsWith("## ")) return "服务器资料目录。根据命中的数据库位置再次调用 query_knowledge，database 填库 ID；需要跨库查找时填 *。\n"+match;
            }
        }else if(!database.equals("*") && byDatabase.containsKey(database)){
            String hit=byDatabase.get(database).search(query,count,Map.of());
            if(hit.startsWith("## ")) return hit;
        }
        return all.search(query,count,Map.of());
    }
}
