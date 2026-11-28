package com.mangzai.shapeshiftercompass.knowledge;

import com.google.gson.*;
import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;
import java.util.zip.*;

public final class PackFiles {
    private PackFiles() {}
    private static final Pattern MEMBER = Pattern.compile("^(assets/[^/]+/compass/databases/[^/]+/)(.+)$");
    public static final class Reader {
        private final Map<String,Map<String,byte[]>> files = new TreeMap<>();
        private int total;
        public void directory(String path) throws IOException {
            String base=path+"/";
            if(base.matches("assets/[^/]+/compass/databases/[^/]+/")){
                files.computeIfAbsent(base,k->new HashMap<>());
                if(files.size()>Database.MAX_LIBRARIES) throw new IOException(base+": too many databases");
            } else if(MEMBER.matcher(base).matches()) throw new IOException(base+": unexpected subdirectory");
        }
        public void accept(String path, InputStream input) throws IOException {
            Matcher m = MEMBER.matcher(path);
            if (!m.matches()) return;
            if (!Set.of("database.json","content.md").contains(m.group(2))) throw new IOException(path + ": unexpected database file");
            byte[] data = input.readNBytes(Database.LIMIT+1);
            total += data.length;
            if (data.length>Database.LIMIT || total>Database.TOTAL_LIMIT) throw new IOException(path+": size limit exceeded");
            if (files.computeIfAbsent(m.group(1),k->new HashMap<>()).put(m.group(2),data)!=null)
                throw new IOException(path+": duplicate file");
            if (files.size()>Database.MAX_LIBRARIES) throw new IOException("too many databases");
        }
        public Map<String,Database> finish() throws IOException {
            Map<String,Database> result = new TreeMap<>();
            for (var f:files.entrySet()) {
                for(String name:List.of("database.json","content.md"))
                    if (!f.getValue().containsKey(name)) throw new IOException(f.getKey()+name+": missing file");
                Database db=Database.parse(f.getKey(),f.getValue().get("database.json"),f.getValue().get("content.md"));
                result.put(db.id(),db);
            }
            return result;
        }
    }
    public static String safeName(String path) throws IOException {
        if (path.isEmpty() || path.startsWith("/") || path.contains("\\") || path.contains(":") || path.indexOf('\0')>=0)
            throw new IOException("unsafe path: "+path);
        for (String s:path.split("/",-1)) if (s.isEmpty() || s.equals(".") || s.equals("..")) throw new IOException("unsafe path: "+path);
        return path;
    }
    public static Path inside(Path root,String name) throws IOException {
        Path path=root.resolve(safeName(name));
        if (!path.toRealPath().startsWith(root.toRealPath())) throw new IOException("path leaves "+root+": "+path);
        return path;
    }
    private static void meta(InputStream in) throws IOException {
        try {
            byte[] bytes=in.readNBytes(65537);
            if(bytes.length>65536) throw new IOException("pack.mcmeta: size limit");
            var field=JsonParser.parseString(Database.utf8(bytes)).getAsJsonObject().getAsJsonObject("pack").getAsJsonPrimitive("pack_format");
            if(!field.isNumber() || new java.math.BigDecimal(field.getAsString()).intValueExact()<1)
                throw new IOException("pack.mcmeta: invalid pack_format");
        } catch (RuntimeException e) {throw new IOException("invalid pack.mcmeta",e);}
    }
    public static Map<String,Database> read(Path path) throws IOException {
        Reader reader=new Reader();
        if (Files.isDirectory(path)) {
            try(var in=Files.newInputStream(inside(path,"pack.mcmeta"))) {meta(in);}
            Path assets=path.resolve("assets");
            if (!Files.isDirectory(assets)) return Map.of();
            try(var walk=Files.walk(assets)) {
                var it=walk.iterator();
                while(it.hasNext()) {
                    Path file=it.next(); String name=path.relativize(file).toString().replace('\\','/');
                    if(Files.isSymbolicLink(file)) throw new IOException(name+": symbolic link");
                    if(Files.isDirectory(file)) reader.directory(name);
                    if(Files.isRegularFile(file) && MEMBER.matcher(name).matches())
                        try(var in=Files.newInputStream(inside(path,name))) {reader.accept(name,in);}
                }
            }
        } else try(ZipFile zip=new ZipFile(path.toFile(),StandardCharsets.UTF_8)) {
            var header=zip.getEntry("pack.mcmeta");
            if(header==null) throw new IOException("pack.mcmeta: missing file");
            try(var in=zip.getInputStream(header)){ meta(in); }
            for(var entries=zip.entries();entries.hasMoreElements();) {
                var e=entries.nextElement(); String name=e.getName();
                safeName(e.isDirectory()?name.substring(0,name.length()-1):name);
                if(e.isDirectory()) reader.directory(name.substring(0,name.length()-1));
                if(!e.isDirectory() && MEMBER.matcher(name).matches())
                    try(var in=zip.getInputStream(e)){reader.accept(name,in);}
            }
        }
        return reader.finish();
    }
    public static void write(Path file,Database db,int format) throws IOException {
        try(var zip=new ZipOutputStream(Files.newOutputStream(file),StandardCharsets.UTF_8)) {
            String base=Database.folder(db.id());
            add(zip,"pack.mcmeta",("{\"pack\":{\"pack_format\":"+format+",\"description\":\"Compass database\"}}").getBytes(StandardCharsets.UTF_8));
            add(zip,base+"database.json",db.json()); add(zip,base+"content.md",db.markdown());
        }
    }
    private static void add(ZipOutputStream zip,String name,byte[] bytes) throws IOException {
        zip.putNextEntry(new ZipEntry(name)); zip.write(bytes); zip.closeEntry();
    }
    public static void atomic(Path from,Path to) throws IOException {
        try {Files.move(from,to,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING);}
        catch(AtomicMoveNotSupportedException e){Files.move(from,to,StandardCopyOption.REPLACE_EXISTING);}
    }
    public static void json(Path target,JsonObject json) throws IOException {
        Files.createDirectories(target.getParent());
        Path tmp=Files.createTempFile(target.getParent(),".compass-",".tmp");
        try {Files.writeString(tmp,new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(json)); atomic(tmp,target);}
        finally {Files.deleteIfExists(tmp);}
    }
}
