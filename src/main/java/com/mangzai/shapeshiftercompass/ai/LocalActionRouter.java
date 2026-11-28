package com.mangzai.shapeshiftercompass.ai;

import com.google.gson.JsonObject;
import java.util.List;
import java.util.regex.Pattern;

/** Only complete, explicit requests are executable here; questions and quoted examples stay with AI. */
public final class LocalActionRouter {
    private LocalActionRouter() {}
    public record Action(String tool, JsonObject args) {}
    private static final Pattern BOOK_EXP = Pattern.compile(
            "^(?:请|麻烦)?(?:帮我)?给(?:我)?(?<where>身上(?:装备|佩戴)?|当前装备|装备|佩戴|手持|主手|副手|手里|手上)?的?(?:月尘魔法书|魔法书|书)(?:添|增)?加(?<amount>[0-9]+)(?:点|\\.0点)?经验[。！!]*$");
    public static Action parse(String text) {
        if (text == null) return null;
        String question=text.strip().replaceFirst("[？?。！!]+$","");
        var shortForm=COORDINATES_ONLY.matcher(question);
        boolean coordinatesOnly=shortForm.matches();
        if (coordinatesOnly) question=(shortForm.group(1)!=null ? shortForm.group(1) : shortForm.group(2)).strip();
        Action map=seedMap(question.replaceFirst("[？?。！!]+$",""));
        if (map!=null && coordinatesOnly) map.args().addProperty("coordinates_only",true);
        if (map!=null) return map;
        var match = BOOK_EXP.matcher(text.strip().replaceAll("\\s+", ""));
        if (!match.matches()) return null;
        String where = match.group("where");
        String target = where == null || where.equals("身上") ? "auto"
                : List.of("手持", "主手", "副手", "手里", "手上").contains(where) ? "held" : "equipped";
        JsonObject args = new JsonObject(); args.addProperty("amount", match.group("amount")); args.addProperty("target", target);
        if ("主手".equals(where)) args.addProperty("hand", "main");
        if ("副手".equals(where)) args.addProperty("hand", "off");
        return new Action("add_spellbook_experience", args);
    }
    private static Action seedMap(String text) {
        String type, target="";
        String[] words=text.split("\\s+");
        if (words[0].equals("种子地图") && words.length>=2 && words.length<=5) {
            type=switch(words[1]) {
                case "结构" -> "structure"; case "群系" -> "biome"; case "当前群系" -> "biome_at";
                case "史莱姆区块" -> "slime"; case "出生点" -> "spawn"; default -> "";};
            boolean search=type.equals("structure") || type.equals("biome");
            if (type.isEmpty() || (search ? words.length<3 : words.length!=2)) return null;
            if (search) target=words[2];
            JsonObject args=new JsonObject();args.addProperty("type",type);args.addProperty("target",target);
            if (words.length>3) args.addProperty("radius",words[3]);
            if (words.length>4) args.addProperty("y",words[4]);
            return new Action("query_seed_map",args);
        }
        var query=NEAREST.matcher(text);
        if (!query.matches()) return null;
        target=query.group(1);
        type=com.mangzai.shapeshiftercompass.tools.SeedMapTool.namedQueryType(target);
        if (type==null) return null;
        JsonObject args=new JsonObject();args.addProperty("type",type);args.addProperty("target",target);
        return new Action("query_seed_map",args);
    }
    private static final Pattern NEAREST=Pattern.compile("^(?:请问)?(?:离我)?最近的(.{1,16}?)(?:在哪儿?|在哪里|在什么位置)$");
    private static final Pattern COORDINATES_ONLY=Pattern.compile(
            "^(?:请?只给坐标[\\s，,：:。！!？?]*(.+)|(.+?)[\\s，,：:。！!？?]*请?只给坐标)$");
    public static Action latest(List<ChatMessage> messages) {
        if (messages.isEmpty()) return null;
        var last = messages.get(messages.size()-1);
        return "user".equals(last.role) ? parse(last.content) : null;
    }
}
