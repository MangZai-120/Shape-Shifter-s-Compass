package com.mangzai.shapeshiftercompass.knowledge;

import com.google.gson.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.*;
import java.util.*;
import java.util.zip.*;

/** Exercise the real server scanner, protocol, retry state machine, client cache and search without a network simulator mod. */
public final class DatabaseRegression {
    private static int checks;
    private static void check(boolean ok,String message){if(!ok)throw new AssertionError(message);checks++;}
    private static Database db(String id,String type,String title,String body,String article,String role,Map<String,String> versions) throws IOException{
        JsonObject m=new JsonObject();m.addProperty("format","ssc_compass:database");m.addProperty("schema_version",1);
        m.addProperty("id",id);m.addProperty("name",title);m.addProperty("description",title);m.addProperty("type",type);m.addProperty("role",role);
        m.addProperty("related",false);m.add("versions",new Gson().toJsonTree(versions));JsonArray entries=new JsonArray();JsonObject e=new JsonObject();e.addProperty("id",article);
        if(type.equals("info"))e.add("targets",new Gson().toJsonTree(List.of("demo:rules")));entries.add(e);m.add("entries",entries);
        return Database.parse(Database.folder(id),m.toString().getBytes(StandardCharsets.UTF_8),("## "+title+"\n"+body).getBytes(StandardCharsets.UTF_8));
    }
    private static void pair(Path pack,Database db)throws IOException{
        Path root=pack.resolve(Database.folder(db.id()));Files.createDirectories(root);
        Files.write(root.resolve("database.json"),db.json());Files.write(root.resolve("content.md"),db.markdown());
    }
    private static void register(Path regs,String id,String pack)throws IOException{
        PackFiles.json(regs.resolve(id.replace(':','_')).resolve("registration.json"),Publication.registration(pack,id,0));
    }
    private static class Link {
        final Deque<byte[]> queue=new ArrayDeque<>();
        final List<String> downloaded=new ArrayList<>();
        Publication active; final SyncSession client;
        Link(SyncCache cache){client=new SyncSession(cache,queue::add,p->active=p);}
        void sync(Publication server)throws IOException{
            client.tick();int count=0;
            while(!queue.isEmpty()){
                check(++count<30,"bounded exchange");
                byte[] req=queue.remove(),reply=SyncWire.respond(server,req);
                var in=SyncWire.open(reply,SyncWire.MAX_PACKET);int op=in.readUnsignedByte();in.readLong();
                if(op==SyncWire.DATA){in.readUTF();downloaded.add(in.readUTF());}
                check(!new String(reply,StandardCharsets.UTF_8).contains("PRIVATE-MAP"),"unlisted data never sent");
                client.receive(reply);
            }
        }
    }
    public static void run() throws Exception{
        Path game=Files.createTempDirectory(Path.of("build"),"database-test-");
        Path pack=game.resolve("resourcepacks/guide"),regs=game.resolve("config/ssc_compass/server");
        Files.createDirectories(pack);Files.writeString(pack.resolve("pack.mcmeta"),"{\"pack\":{\"pack_format\":15,\"description\":\"test\"}}");
        var info=db("demo:index","info","主城规定","服规位置 demo:rules","demo:route","sync",Map.of());
        var rules=db("demo:rules","rules","主城规定","进入主城先登记","demo:rule","sync",Map.of());
        var hidden=db("demo:map","map","PRIVATE-MAP","PRIVATE-MAP","demo:mapentry","host",Map.of());
        for(var db:List.of(info,rules,hidden))pair(pack,db);
        Files.writeString(pack.resolve("pack.png"),"PRIVATE-MAP");
        register(regs,info.id(),"guide");register(regs,rules.id(),"guide");
        var server=Publication.scan(game,regs);check(server.items().size()==2,"explicit list");
        var missingInfo=new TreeMap<>(server.items());missingInfo.remove(info.id());
        try{Publication.create(missingInfo);throw new AssertionError("missing info accepted");}
        catch(IOException expected){check(expected.getMessage().contains("found 0"),"missing info stops publication");}
        var extraInfo=db("demo:another","info","第二份目录","索引","demo:route2","sync",Map.of());
        var duplicateInfo=new TreeMap<>(server.items());duplicateInfo.put(extraInfo.id(),new Publication.Item(extraInfo,0));
        try{Publication.create(duplicateInfo);throw new AssertionError("duplicate info accepted");}
        catch(IOException expected){check(expected.getMessage().contains("found 2"),"duplicate info stops publication");}
        var rejected=new Link(new SyncCache(game,"broken",15));rejected.client.tick();
        while(!rejected.queue.isEmpty()){
            byte[] response=SyncWire.respond(server,rejected.queue.remove());
            if(response[1]==SyncWire.DATA) response[response.length-1]^=1;
            rejected.client.receive(response);
        }
        check(rejected.active==null,"corrupt transfer never activates");
        for(int i=0;i<100;i++)rejected.client.tick();
        while(!rejected.queue.isEmpty())rejected.client.receive(SyncWire.respond(server,rejected.queue.remove()));
        check(rejected.active!=null && rejected.active.hash().equals(server.hash()),"retry recovers a corrupt transfer");
        var cache=new SyncCache(game,"A",15);var first=new Link(cache);first.sync(server);
        check(first.active.hash().equals(server.hash()) && first.downloaded.size()==2,"first join");
        try(var files=Files.walk(game.resolve("ssc_compass/cache"))){
            for(Path zip:files.filter(f->f.toString().endsWith(".zip")).toList())try(var z=new ZipFile(zip.toFile())){
                check(z.size()==3,"cached ZIP only contains metadata and registered database");
            }
        }
        var second=new Link(cache);second.sync(server);check(second.downloaded.isEmpty() && second.active!=null,"equal hash avoids data transfers");
        var other=new Link(new SyncCache(game,"B",15));other.sync(server);check(other.downloaded.size()==2,"server isolation");
        var changed=db("demo:rules","rules","主城规定","下周规则","demo:rule","sync",Map.of());pair(pack,changed);
        var updated=Publication.scan(game,regs);var interrupted=new Link(cache);interrupted.client.tick();
        interrupted.client.receive(SyncWire.respond(updated,interrupted.queue.remove()));
        check(interrupted.active==null && cache.current().hash().equals(server.hash()),"old cache dormant during incomplete transfer");
        var third=new Link(cache);third.sync(updated);check(third.downloaded.equals(List.of("demo:rules")),"fetch only changed library");
        Files.delete(regs.resolve("demo_rules/registration.json"));var fourth=new Link(cache);fourth.sync(Publication.scan(game,regs));
        check(fourth.downloaded.isEmpty()&&fourth.active.items().size()==1 && cache.current().items().size()==1,"removed library withdrawn");
        var noServer=new Link(cache);for(int t=0;t<650;t++){noServer.client.tick();if(t<100)check(noServer.queue.size()==1,"100 tick interval");}
        check(noServer.queue.size()==6 && noServer.active==null,"first plus five retries");
        Files.delete(pack.resolve(Database.folder(hidden.id())).resolve("content.md"));
        try{Publication.scan(game,regs);throw new AssertionError("invalid pack accepted");}catch(IOException expected){check(expected.getMessage().contains("info"),"invalid whole pack prevents publication");}
        var client=db("demo:private","rules","主城规定","个人规则","demo:rule","client",Map.of());
        var versioned=db("demo:new","rules","主城规定","新版规则","demo:rule","sync",Map.of("minecraft","1.21.1"));
        var list=new ArrayList<>(List.of(new LibraryIndex.Source(client,1,1,"个人"),new LibraryIndex.Source(changed,2,0,"服规"),
                new LibraryIndex.Source(info,2,0,"目录"),new LibraryIndex.Source(versioned,2,3,"新版")));
        var index=new LibraryIndex(list,Map.of("minecraft","1.20.1"));
        check(index.search("主城规定",3,null).contains("demo:rules"),"info routes first");
        check(index.search("主城规定",3,"demo:rules").contains("下周规则"),"target library query");
        check(!index.search("主城规定",8,"*").contains("个人规则"),"server override");
        check(!index.search("主城规定",8,"*").contains("新版规则"),"filter version before override");
        list.add(new LibraryIndex.Source(rules,2,0,"重复"));
        check(new LibraryIndex(list,Map.of()).search("主城规定",8,"*").contains("个人规则"),"equal priority falls back");
        System.out.println("Compass database PASS: "+checks+" checks");
    }
}
