package com.mangzai.shapeshiftercompass.knowledge;

import com.google.gson.*;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.charset.*;
import java.security.*;
import java.util.*;
import java.util.regex.*;

/** Files inside one standard resource-pack database directory. Hash the bytes, not the ZIP metadata. */
public record Database(String id, String name, String description, String role, String type,
                       Map<String,String> versions, List<String> related, List<Article> articles,
                       byte[] json, byte[] markdown) {
    public record Article(String id, String title, String text, List<String> targets) {}
    public static final int LIMIT = 768 * 1024;
    public static final int MAX_LIBRARIES = 256;
    public static final int TOTAL_LIMIT = 24 * 1024 * 1024;
    private static final Pattern ID = Pattern.compile("[a-z0-9_-][a-z0-9_.-]{0,63}:[a-z0-9_-][a-z0-9_.-]{0,95}");
    private static final Set<String> TYPES = Set.of("info","rules","items","map","mods","players","other");
    private static final Set<String> ROLES = Set.of("client","host","sync");
    public static boolean validId(String value) { return ID.matcher(value).matches(); }
    public static String folder(String id) {
        if (!validId(id)) throw new IllegalArgumentException("invalid database ID: " + id);
        return "assets/" + id.replace(":", "/compass/databases/") + "/";
    }
    public static String utf8(byte[] bytes) throws IOException {
        try { return StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(bytes)).toString(); }
        catch (CharacterCodingException e) { throw new IOException("invalid UTF-8", e); }
    }
    public static String string(JsonObject obj, String key) {
        JsonElement v = obj.get(key);
        if (v == null || !v.isJsonPrimitive() || !v.getAsJsonPrimitive().isString() || v.getAsString().isBlank())
            throw new IllegalArgumentException(key + ": expected a nonempty string");
        return v.getAsString();
    }
    private static List<String> ids(JsonObject obj, String key) {
        if (!obj.has(key)) return List.of();
        Set<String> result = new LinkedHashSet<>();
        for (JsonElement item : obj.getAsJsonArray(key)) {
            String id = item.getAsString();
            if (!validId(id) || !result.add(id)) throw new IllegalArgumentException(key + ": " + id);
        }
        return List.copyOf(result);
    }
    public static Database parse(String path, byte[] json, byte[] md) throws IOException {
        try {
            if (json.length + md.length > LIMIT) throw new IllegalArgumentException("database exceeds " + LIMIT + " bytes");
            JsonObject m = JsonParser.parseString(utf8(json)).getAsJsonObject();
            if (!"ssc_compass:database".equals(string(m,"format")) || !new JsonPrimitive(1).equals(m.get("schema_version")))
                throw new IllegalArgumentException("format / schema_version");
            String id = string(m,"id"), role = string(m,"role"), type = string(m,"type");
            if (!folder(id).equals(path)) throw new IllegalArgumentException("id does not match directory: " + id);
            if (!ROLES.contains(role) || !TYPES.contains(type)) throw new IllegalArgumentException("role/type: " + role + "/" + type);
            if (!m.has("related") || !m.getAsJsonPrimitive("related").isBoolean()) throw new IllegalArgumentException("related: expected boolean");
            List<String> related = ids(m,"related_databases");
            if (m.get("related").getAsBoolean() != !related.isEmpty()) throw new IllegalArgumentException("related / related_databases disagree");
            Map<String,String> versions = new TreeMap<>();
            if (m.has("versions")) for (var field : m.getAsJsonObject("versions").entrySet())
                versions.put(field.getKey(),string(m.getAsJsonObject("versions"),field.getKey()));
            List<String[]> sections = sections(utf8(md));
            JsonArray entries = m.getAsJsonArray("entries");
            if (entries == null || entries.isEmpty() || entries.size() != sections.size())
                throw new IllegalArgumentException("entries count must match content.md level-two headings");
            List<Article> articles = new ArrayList<>();
            Set<String> unique = new HashSet<>();
            for (int i=0;i<entries.size();i++) {
                JsonObject entry = entries.get(i).getAsJsonObject();
                String key = string(entry,"id");
                if (!validId(key) || !unique.add(key)) throw new IllegalArgumentException("entries[" + i + "].id: " + key);
                String[] section = sections.get(i);
                articles.add(new Article(key,section[0],section[1],ids(entry,"targets")));
            }
            return new Database(id,string(m,"name"),string(m,"description"),role,type,Map.copyOf(versions),
                    related,List.copyOf(articles),json,md);
        } catch (Exception e) {
            throw new IOException(path + "database.json / content.md: " + e.getMessage(), e);
        }
    }
    private static List<String[]> sections(String md) {
        List<String[]> result = new ArrayList<>();
        String title = null, fence = "";
        StringBuilder body = new StringBuilder();
        for (String line : md.replace("\r\n","\n").split("\n",-1)) {
            String strip = line.stripLeading();
            if (fence.isEmpty() && line.startsWith("## ") && !line.substring(3).isBlank()) {
                if (title != null) result.add(new String[]{title,body.toString().strip()});
                title = line.substring(3).strip(); body.setLength(0); continue;
            }
            if (title == null && !line.isBlank()) throw new IllegalArgumentException("content.md: expected ## title before body");
            if (fence.isEmpty() && (strip.startsWith("~~~") || strip.startsWith("\u0060\u0060\u0060"))) {
                char c=strip.charAt(0); int n=0; while(n<strip.length() && strip.charAt(n)==c) n++;
                fence=strip.substring(0,n);
            } else if (!fence.isEmpty() && strip.stripTrailing().matches(Pattern.quote(fence.charAt(0)+"")+"{"+fence.length()+",}")) fence="";
            body.append(line).append('\n');
        }
        if (title != null) result.add(new String[]{title,body.toString().strip()});
        return result;
    }
    public static String digest(byte[]... parts) {
        try {
            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            for (byte[] part : parts) { sha.update(ByteBuffer.allocate(4).putInt(part.length).array()); sha.update(part); }
            return HexFormat.of().formatHex(sha.digest());
        } catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
    public String hash() { return digest(json,markdown); }
    public boolean applies(Map<String,String> installed) {
        return versions.entrySet().stream().allMatch(e -> {
            String actual = installed.get(e.getKey());
            return actual != null && Arrays.stream(e.getValue().split(",")).map(String::strip).anyMatch(v ->
                    v.endsWith("*") ? actual.startsWith(v.substring(0,v.length()-1)) : actual.equals(v));
        });
    }
}
