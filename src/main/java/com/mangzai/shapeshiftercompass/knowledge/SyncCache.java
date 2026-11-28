package com.mangzai.shapeshiftercompass.knowledge;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import com.google.gson.*;

/** Publish the registration pointer last. An interrupted transfer leaves the last verified set readable. */
public final class SyncCache {
    private final Path registrations, packs;
    private final int format;
    public SyncCache(Path game,String server,int format) {
        String key=Database.digest(server.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        registrations=game.resolve("config/ssc_compass/server sync").resolve(key);
        packs=game.resolve("ssc_compass/cache").resolve(key);
        this.format=format;
    }
    public static Path instance(Path game,String profile) {
        if(profile==null || profile.isBlank() || profile.contains("/") || profile.contains("\\") || profile.contains(":")
                || profile.equals(".") || profile.equals("..")) return game;
        try {
            Path candidate=game.resolve("versions").resolve(profile);
            if(Files.isRegularFile(candidate.resolve(profile+".json")) && candidate.toRealPath().startsWith(game.toRealPath()))
                return candidate;
        } catch(IOException ignored) { }
        return game;
    }
    private Path pack(String hash) {
        if(!hash.matches("[a-f0-9]{64}")) throw new IllegalArgumentException("invalid SHA-256");
        return packs.resolve(hash+".zip");
    }
    public Publication.Item load(Publication.Ref ref) {
        try {
            Database db=PackFiles.read(pack(ref.hash())).get(ref.id());
            if(db!=null && db.role().equals("sync") && db.hash().equals(ref.hash())) return new Publication.Item(db,ref.priority(),ref.hash());
        }catch(Exception e){if(Files.exists(pack(ref.hash()))) Publication.LOG.warn("{}: {}",pack(ref.hash()),e.getMessage());}
        return null;
    }
    public Publication current() {
        Path file=registrations.resolve("index.json");
        if(!Files.exists(file)) return null;
        try {
            if(Files.size(file)>262144) throw new IOException("oversized index");
            var obj=JsonParser.parseString(Files.readString(file)).getAsJsonObject();
            Map<String,Publication.Item> items=new TreeMap<>();
            for(var row:obj.getAsJsonArray("databases")){
                JsonObject r=row.getAsJsonObject();
                String id=Database.string(r,"database"); var ref=new Publication.Ref(id,Publication.priority(r),Database.string(r,"sha256"));
                if(!Database.validId(id) || !pack(ref.hash()).getFileName().toString().equals(Database.string(r,"pack"))) return null;
                var loaded=load(ref); if(loaded==null || items.put(id,loaded)!=null) return null;
            }
            var p=Publication.create(items);return p.hash().equals(Database.string(obj,"hash"))?p:null;
        }catch(Exception e){Publication.LOG.warn("{}: {}",file,e.getMessage());return null;}
    }
    public void commit(Publication p) throws IOException {
        Files.createDirectories(packs);
        try(var channel=java.nio.channels.FileChannel.open(packs.resolve(".lock"),StandardOpenOption.CREATE,StandardOpenOption.WRITE);
            var lock=channel.lock()){
            commitLocked(p);
        }
    }
    private void commitLocked(Publication p) throws IOException {
        JsonObject index=new JsonObject();index.addProperty("format","ssc_compass:sync_index");
        index.addProperty("hash",p.hash()); JsonArray rows=new JsonArray();Set<Path> keep=new HashSet<>();
        for(var ref:Publication.refs(p.items())) {
            Path to=pack(ref.hash()); keep.add(to);
            if(load(ref)==null) {
                Path tmp=Files.createTempFile(packs,"db-",".tmp");
                try{PackFiles.write(tmp,p.items().get(ref.id()).db(),format);PackFiles.atomic(tmp,to);}
                finally {Files.deleteIfExists(tmp);}
            }
            JsonObject r=Publication.registration(to.getFileName().toString(),ref.id(),ref.priority());
            r.addProperty("sha256",ref.hash());rows.add(r);
        }
        index.add("databases",rows);PackFiles.json(registrations.resolve("index.json"),index);
        try(var files=Files.list(packs)){
            for(Path file:files.filter(f->f.getFileName().toString().matches("[0-9a-f]{64}\\.zip")).toList())
                if(!keep.contains(file)) Files.deleteIfExists(file);
        }catch(IOException e){Publication.LOG.warn("cache cleanup {}: {}",packs,e.getMessage());}
    }
}
