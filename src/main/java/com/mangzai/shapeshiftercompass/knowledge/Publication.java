package com.mangzai.shapeshiftercompass.knowledge;

import com.google.gson.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public record Publication(Map<String,Item> items,String hash) {
    public static final Logger LOG=LoggerFactory.getLogger("ssc_compass/knowledge");
    public record Item(Database db,int priority,String hash) {
        public Item(Database db,int priority){this(db,priority,db.hash());}
    }
    public record Ref(String id,int priority,String hash) {}
    public static String aggregate(Collection<Ref> refs) {
        var bytes=refs.stream().sorted(Comparator.comparing(Ref::id))
                .map(r->(r.id()+"\t"+r.priority()+"\t"+r.hash()).getBytes(StandardCharsets.UTF_8)).toArray(byte[][]::new);
        return Database.digest(bytes);
    }
    public static Publication create(Map<String,Item> items) throws IOException {
        long info=items.values().stream().filter(i->i.db.type().equals("info")).count();
        if(info!=1) throw new IOException("expected exactly one info database, found "+info+" "+items.values().stream().filter(i->i.db.type().equals("info")).map(i->i.db.id()).toList());
        if(items.size()>Database.MAX_LIBRARIES || items.values().stream().mapToLong(i->i.db.json().length+i.db.markdown().length).sum()>Database.TOTAL_LIMIT)
            throw new IOException("publication exceeds database count or byte limit");
        for(Item item:items.values()) for(String id:item.db.related()) if(!items.containsKey(id))
            LOG.warn("{}: related database {} is absent",item.db.id(),id);
        Publication p=new Publication(Map.copyOf(items),aggregate(refs(items)));
        return p;
    }
    public static List<Ref> refs(Map<String,Item> items) {
        return items.entrySet().stream().sorted(Map.Entry.comparingByKey()).map(e->new Ref(e.getKey(),e.getValue().priority,e.getValue().hash)).toList();
    }
    public static JsonObject registration(String pack,String id,int priority) {
        JsonObject j=new JsonObject(); j.addProperty("format","ssc_compass:registration"); j.addProperty("schema_version",1);
        j.addProperty("pack",pack); j.addProperty("database",id);j.addProperty("priority",priority);return j;
    }
    public static int priority(JsonObject j) {
        if (!"ssc_compass:registration".equals(Database.string(j,"format")) || !new JsonPrimitive(1).equals(j.get("schema_version"))) throw new IllegalArgumentException("invalid registration format / schema_version");
        return j.has("priority")?new java.math.BigDecimal(j.get("priority").getAsString()).intValueExact():0;
    }
    public static Publication scan(Path game,Path registrations) throws IOException {
        Files.createDirectories(registrations); Path packs=game.resolve("resourcepacks");
        Map<String,Item> libraries=new TreeMap<>(); Map<Path,Map<String,Database>> opened=new HashMap<>();
        Set<String> duplicate=new HashSet<>(); Map<String,Path> origins=new HashMap<>();
        try(var paths=Files.walk(registrations,2)) {
            for(Path file:paths.filter(p->registrations.relativize(p).getNameCount()==2 && p.toString().endsWith(".json")).sorted().toList()){
                try {
                    if(!file.toRealPath().startsWith(registrations.toRealPath()) || Files.size(file)>65536) throw new IOException("invalid registration path or size");
                    JsonObject r=JsonParser.parseString(Files.readString(file)).getAsJsonObject();
                    int priority=priority(r); String id=Database.string(r,"database");
                    Path pack=PackFiles.inside(packs,Database.string(r,"pack"));
                    if(!opened.containsKey(pack)) {
                        opened.put(pack,Map.of());
                        try {opened.put(pack,PackFiles.read(pack));}
                        catch(IOException e){throw new IOException(pack+": "+e.getMessage(),e);}
                    }
                    Database db=opened.get(pack).get(id);
                    if(db==null || !db.role().equals("sync")) throw new IOException(pack+" / "+id+": missing database or role is not sync");
                    if(origins.putIfAbsent(id,file)!=null) {duplicate.add(id);throw new IOException("duplicate "+id+" also in "+origins.get(id));}
                    libraries.put(id,new Item(db,priority));
                }catch(Exception e){LOG.warn("{}: {}",file,e.getMessage());}
            }
        }
        duplicate.forEach(libraries::remove);
        var directories=libraries.values().stream().filter(i->i.db().type().equals("info")).map(i->origins.get(i.db().id())).toList();
        if(directories.size()>1) throw new IOException("multiple info registrations: "+directories);
        return create(libraries);
    }
}
