package com.mangzai.shapeshiftercompass.tools;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mangzai.shapeshiftercompass.knowledge.KnowledgeBase;

/** query_knowledge：检索预置的 SSC/SSCA 知识库（形态/进化/机制/物品/指令；不含剧情故事）。 */
public class KnowledgeTool implements CompassTool {
    @Override
    public String name() {
        return "query_knowledge";
    }

    @Override
    public String description() {
        return "查询当前服务器、个人与内置资料。首次省略 database，优先检查 info 目录。按目录返回的数据库 ID 再查，或用 * 跨库检索。资料按已安装版本筛选。";
    }

    @Override
    public JsonObject parameters() {
        JsonObject props = new JsonObject();
        JsonObject query = new JsonObject();
        query.addProperty("type", "string");
        query.addProperty("description", "要检索的关键词或问题，如「月髓环」「使魔进化」「白名单」「美西螈湿润度」");
        props.add("query", query);
        JsonObject db=new JsonObject();
        db.addProperty("type","string");db.addProperty("description","目录给出的数据库 ID，或 * 搜索所有适用库。");
        props.add("database",db);
        JsonArray req = new JsonArray();
        req.add("query");
        JsonObject p = new JsonObject();
        p.addProperty("type", "object");
        p.add("properties", props);
        p.add("required", req);
        return p;
    }

    @Override
    public String execute(JsonObject args) {
        if (args == null || !args.has("query")) {
            return "缺少参数 query。";
        }
        return KnowledgeBase.search(args.get("query").getAsString(), 3, args.has("database") ? args.get("database").getAsString() : null);
    }
}
