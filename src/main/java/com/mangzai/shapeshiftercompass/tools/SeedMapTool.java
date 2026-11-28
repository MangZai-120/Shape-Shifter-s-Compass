package com.mangzai.shapeshiftercompass.tools;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mangzai.shapeshiftercompass.ai.CheatGuard;
import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Platform;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import net.minecraft.world.gen.chunk.NoiseChunkGenerator;

import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/** Seed-only predictions. Loading a world or registering the tool does not load the native library. */
public final class SeedMapTool implements CompassTool {
    private final AtomicBoolean running = new AtomicBoolean();
    private static final Map<String,String> ALIASES = Map.ofEntries(
            Map.entry("村庄","village"), Map.entry("远古城市","ancient_city"), Map.entry("林地府邸","mansion"),
            Map.entry("海底神殿","monument"), Map.entry("掠夺者前哨站","pillager_outpost"), Map.entry("沙漠神殿","desert_pyramid"),
            Map.entry("丛林神庙","jungle_pyramid"), Map.entry("女巫小屋","swamp_hut"), Map.entry("雪屋","igloo"),
            Map.entry("沉船","shipwreck"), Map.entry("海底废墟","ocean_ruin"), Map.entry("埋藏的宝藏","buried_treasure"),
            Map.entry("废弃矿井","mineshaft"), Map.entry("废弃传送门","ruined_portal"), Map.entry("古迹废墟","trail_ruins"),
            Map.entry("试炼密室","trial_chambers"), Map.entry("下界要塞","fortress"), Map.entry("堡垒遗迹","bastion_remnant"),
            Map.entry("末地城","end_city"), Map.entry("要塞","stronghold"), Map.entry("樱花树林","cherry_grove"),
            Map.entry("蘑菇岛","mushroom_fields"), Map.entry("红树林沼泽","mangrove_swamp"), Map.entry("深暗之域","deep_dark"));

    public String name() { return "query_seed_map"; }
    public static String namedQueryType(String target) {
        if (!ALIASES.containsKey(target)) return null;
        return switch(target) {case "樱花树林","蘑菇岛","红树林沼泽","深暗之域" -> "biome";default -> "structure";};
    }
    public boolean async() { return true; }
    public String description() {
        return "用内置 cubiomes 和本机存档种子预测当前位置附近的原版结构、群系、出生点及史莱姆区块。需要罗盘作弊开关和 OP2。"
                + "structure/biome 的 target 填原版 ID，如 village、stronghold、fortress、cherry_grove。群系按指定 Y 每 64 格采样。";
    }
    public JsonObject parameters() {
        JsonObject schema=ToolArguments.schema("type","target"), props=schema.getAsJsonObject("properties");
        JsonArray types=new JsonArray();
        for (String type : new String[]{"structure","biome","biome_at","slime","spawn"}) types.add(type);
        props.getAsJsonObject("type").add("enum",types);
        JsonObject shortForm=new JsonObject();
        shortForm.addProperty("type","boolean");
        shortForm.addProperty("description","玩家明确要求只给坐标时设为 true。");
        props.add("coordinates_only",shortForm);
        for (String key : new String[]{"radius","y"}) {
            JsonObject number=new JsonObject();number.addProperty("type","integer");
            number.addProperty("minimum",key.equals("y") ? -64 : 1);
            number.addProperty("maximum",key.equals("y") ? 319 : 8192);props.add(key,number);
        }
        JsonArray required=new JsonArray();required.add("type");schema.add("required",required);
        return schema;
    }

    private record Scene(ClientWorld world,int version,long seed,int dimension,boolean large,int x,int y,int z) {}
    private static Scene snapshot(MinecraftClient mc,String type) {
        if (mc.player==null || mc.world==null) throw new IllegalStateException("请先进入世界。");
        if (!CheatGuard.isCheatAllowed()) throw new IllegalStateException("查种子要先打开罗盘设置里的作弊开关，还需要 OP2 权限。");
        var server=mc.getServer();
        if (server==null) throw new IllegalStateException("你现在连的是远程服务器，我在客机上读不到这个世界的种子。");
        int version=switch (CheatGuard.mcVersion()) {case "1.20.1" -> 1201;case "1.21.1" -> 1211;default -> 0;};
        if (version==0) throw new IllegalStateException("当前游戏版本没有对应的种子预测规则。");
        var key=mc.world.getRegistryKey();
        int dim=key.equals(World.OVERWORLD) ? 0 : key.equals(World.NETHER) ? -1 : key.equals(World.END) ? 1 : 2;
        var world=server.getWorld(key);
        if (world==null || dim==2) throw new IllegalStateException("仅支持原版主世界、下界及末地。");
        if (type.equals("structure") && !server.getSaveProperties().getGeneratorOptions().shouldGenerateStructures())
            throw new IllegalStateException("这个存档关闭了结构生成。");
        var generator=world.getChunkManager().getChunkGenerator();
        boolean large=false;
        if (!type.equals("slime")) {
            if (!(generator instanceof NoiseChunkGenerator noise)) throw new IllegalStateException("当前世界使用了不支持的生成器。");
            var settings=noise.getSettings();
            large=settings.matchesKey(ChunkGeneratorSettings.LARGE_BIOMES);
            if (!large && !settings.matchesKey(dim==0 ? ChunkGeneratorSettings.OVERWORLD : dim==-1 ? ChunkGeneratorSettings.NETHER : ChunkGeneratorSettings.END))
                throw new IllegalStateException("当前世界使用了不支持的生成预设。");
        }
        var pos=mc.player.getBlockPos();
        return new Scene(mc.world,version,world.getSeed(),dim,large,pos.getX(),pos.getY(),pos.getZ());
    }

    public interface Bindings extends Library {
        int compass_seed_query(int version,long seed,int dim,int large,String kind,String target,int x,int y,int z,int radius,int[] result);
        String compass_biome_name(int version,int id);
    }
    private static Bindings bindings;
    private static synchronized Bindings library() throws IOException {
        if (bindings==null) {
            String file=System.mapLibraryName("ssc_compass_cubiomes");
            String path="/cubiomes/"+Platform.RESOURCE_PREFIX+"/"+file;
            var loader=SeedMapTool.class.getClassLoader();
            if (loader.getResource(path.substring(1))==null) throw new IOException("尚未内置 "+Platform.RESOURCE_PREFIX+" 平台的计算库。");
            var nativeFile=Native.extractFromResourcePath(path,loader);
            bindings=Native.load(nativeFile.getAbsolutePath(),Bindings.class);
        }
        return bindings;
    }

    private static int integer(JsonObject args,String key,int fallback,int min,int max) {
        if (!args.has(key)) return fallback;
        try {
            int n=args.get(key).getAsBigDecimal().intValueExact();
            if (n>=min && n<=max) return n;
        } catch (RuntimeException ignored) {}
        throw new IllegalArgumentException(key+" 需要是 "+min+" 到 "+max+" 的整数。");
    }
    public String execute(JsonObject args) {
        if (!running.compareAndSet(false,true)) return "上一个位置还在算，等它出结果再查这个吧。";
        try {
            var mc=MinecraftClient.getInstance();
            if (mc.isOnThread()) return "种子预测需要通过后台工具调用。";
            String type=ToolArguments.string(args,"type");
            if (!java.util.Set.of("biome","structure","biome_at","slime","spawn").contains(type)) return "未知的种子地图查询类型。";
            var scene=mc.submit(()->snapshot(mc,type)).get(5,TimeUnit.SECONDS);
            String target=ToolArguments.string(args,"target").toLowerCase(Locale.ROOT);
            if (target.startsWith("minecraft:")) target=target.substring(10);
            String id=ALIASES.getOrDefault(target,target);
            if ((type.equals("biome") || type.equals("structure")) && !id.matches("[a-z0-9_]{1,80}")) return "请指定原版结构或群系 ID。";
            int radius=integer(args,"radius",type.equals("biome") ? 2048 : 4096,1,type.equals("biome") ? 4096 : 8192);
            int y=integer(args,"y",Math.max(-64,Math.min(319,scene.y)), -64,319);
            var api=library();int[] out=new int[2];
            int status=api.compass_seed_query(scene.version,scene.seed,scene.dimension,scene.large ? 1 : 0,
                    type,id,scene.x,y,scene.z,radius,out);
            if (!mc.submit(()->mc.world==scene.world && CheatGuard.isCheatAllowed()).get(5,TimeUnit.SECONDS))
                return "世界或权限已变化，请重新查询。";
            if (status==-2) return "你现在这个维度找不到这个目标。";
            if (status<0) return "我在这个版本里还查不了 "+id+"。";
            if (type.equals("slime")) return "按种子推算，你脚下的区块 ["+out[0]+", "+out[1]+"] "+(status==1?"是":"不是")+"史莱姆区块。";
            if (type.equals("biome_at")) return "按种子推算，X="+scene.x+"，Y="+y+"，Z="+scene.z+" 这里的群系是 minecraft:"+api.compass_biome_name(scene.version,out[0])+"。";
            boolean biome=type.equals("biome");
            String detail=biome ? "（按 Y="+y+" 每 64 格取一个点）" : "";
            if (status==0) return "按种子推算，我在你周围 "+radius+" 格内没找到"+target+detail+"。";
            String name=type.equals("spawn") ? "世界出生点" : target;
            var preference=args.get("coordinates_only");
            boolean shortForm=preference!=null && preference.isJsonPrimitive() && preference.getAsJsonPrimitive().isBoolean()
                    && preference.getAsBoolean();
            return locationReply(name,scene.x,scene.z,out[0],out[1],biome ? y : null,shortForm);
        } catch (java.util.concurrent.ExecutionException e) {
            Throwable cause=e.getCause();
            if (cause instanceof IllegalStateException && cause.getMessage()!=null) return cause.getMessage();
            com.mangzai.shapeshiftercompass.ShapeShifterCompass.LOGGER.warn("Could not read the seed map context",cause);
            return "我没能读到这个世界的种子信息。";
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (Exception | LinkageError e) {
            if (e instanceof InterruptedException) Thread.currentThread().interrupt();
            com.mangzai.shapeshiftercompass.ShapeShifterCompass.LOGGER.warn("Seed map calculation failed",e);
            return e instanceof IOException ? "这台设备的种子计算库没能加载，详细原因在游戏日志里。" : "这次没算出结果，详细原因在游戏日志里。";
        } finally {running.set(false);}
    }

    static String locationReply(String name,int fromX,int fromZ,int x,int z,Integer sampledY,boolean coordinatesOnly) {
        String coords="X="+x+"，"+(sampledY==null ? "" : "Y="+sampledY+"，")+"Z="+z;
        if (coordinatesOnly) return coords;
        long dx=(long)x-fromX,dz=(long)z-fromZ;
        String where="就在你现在的位置";
        if (dx!=0 || dz!=0) {
            String[] directions={"东","东南","南","西南","西","西北","北","东北"};
            String direction=directions[Math.floorMod((int)Math.round(Math.atan2(dz,dx)/(Math.PI/4)),8)];
            where="在你"+direction+"边，离你大约 "+Math.round(Math.hypot(dx,dz))+" 格";
        }
        String detail=sampledY==null ? "" : "（每 64 格取一个点）";
        return "按种子推算，"+name+where+"。坐标是 "+coords+detail+"。";
    }
}
