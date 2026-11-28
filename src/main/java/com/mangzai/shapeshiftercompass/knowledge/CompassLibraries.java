package com.mangzai.shapeshiftercompass.knowledge;

import com.google.gson.*;
import com.mangzai.shapeshiftercompass.config.CompassConfig;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.*;
import net.fabricmc.fabric.api.resource.*;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.*;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.WorldSavePath;
import java.nio.file.*;
import java.util.*;

public final class CompassLibraries {
    private static final Identifier BUILTIN=new Identifier("ssc_compass","compass_library");
    private static List<LibraryIndex.Source> personal=List.of();
    private static Publication current;
    private static SyncSession session;
    private static volatile net.minecraft.client.network.ClientPlayNetworkHandler connection;
    private static boolean enabled;
    private static final Path GAME=FabricLoader.getInstance().getGameDir();
    private static final Path CLIENT=FabricLoader.getInstance().getConfigDir().resolve("ssc_compass/client");
    public static void register(){
        FabricLoader.getInstance().getModContainer("ssc_compass").ifPresent(mod->ResourceManagerHelper.registerBuiltinResourcePack(
                BUILTIN,mod,Text.literal("Compass · SSC / SSCA"),ResourcePackActivationType.DEFAULT_ENABLED));
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new SimpleSynchronousResourceReloadListener(){
            public Identifier getFabricId(){return new Identifier("ssc_compass","knowledge");}
            public void reload(ResourceManager manager){reloadPacks(manager);}
        });
        ClientPlayNetworking.registerGlobalReceiver(CompassServer.CHANNEL,(mc,handler,buf,sender)->{
            if(buf.readableBytes()>SyncWire.MAX_PACKET) return;
            byte[] data=new byte[buf.readableBytes()];buf.readBytes(data);
            mc.execute(()->{if(mc.getNetworkHandler()==handler && session!=null && CompassConfig.get().syncServerDatabases) session.receive(data);});
        });
        ClientPlayConnectionEvents.JOIN.register((handler,sender,mc)->restart());
        ClientPlayConnectionEvents.DISCONNECT.register((handler,mc)->mc.execute(()->{
            if(connection==handler){connection=null;session=null;setServer(null);}
        }));
        ClientTickEvents.END_CLIENT_TICK.register(mc->{
            if(CompassConfig.get().syncServerDatabases!=enabled) restart();
            if(session!=null) session.tick();
        });
    }
    private static Map<String,JsonObject> registrations(){
        Map<String,JsonObject> records=new HashMap<>();
        try {Files.createDirectories(CLIENT);
            try(var paths=Files.walk(CLIENT,2)){
                for(Path file:paths.filter(p->Files.isRegularFile(p)&&p.toString().endsWith(".json")).sorted().toList()){
                    try{
                        if(!file.toRealPath().startsWith(CLIENT.toRealPath()) || Files.size(file)>65536) throw new java.io.IOException("invalid registration path or size");
                        var r=JsonParser.parseString(Files.readString(file)).getAsJsonObject();Publication.priority(r);
                        records.put(Database.string(r,"pack")+"\n"+Database.string(r,"database"),r);
                    }catch(Exception e){Publication.LOG.warn("{}: {}",file,e.getMessage());}
                }
            }
        }catch(Exception e){Publication.LOG.warn("{}: {}",CLIENT,e.getMessage());}
        return records;
    }
    static synchronized void reloadPacks(ResourceManager manager){
        List<LibraryIndex.Source> result=new ArrayList<>();var records=registrations();int order=0;
        for(ResourcePack active:manager.streamResourcePacks().toList()){
            String name=active.getName();boolean builtin=name.equals(BUILTIN.toString());order++;
            if(name.startsWith("file/")) name=name.substring(5);
            try {
                Path pack;
                if(builtin) pack=FabricLoader.getInstance().getModContainer("ssc_compass").orElseThrow().findPath("resourcepacks/compass_library").orElseThrow();
                else {
                    if(name.contains("/") || name.contains("\\") || name.contains(":") || !Files.exists(GAME.resolve("resourcepacks").resolve(name))) continue;
                    pack=PackFiles.inside(GAME.resolve("resourcepacks"),name);
                }
                for(var db:PackFiles.read(pack).values()){
                    if(db.role().equals("sync")) continue;
                    if(!builtin){
                        String key=name+"\n"+db.id();var r=records.get(key);
                        if(r==null){
                            if(!db.role().equals("client")) continue;
                            r=Publication.registration(name,db.id(),0);
                            String filename=db.id().replace(':','_')+"-"+Database.digest(name.getBytes(java.nio.charset.StandardCharsets.UTF_8)).substring(0,12);
                            PackFiles.json(CLIENT.resolve(filename).resolve("registration.json"),r);
                        }
                        if(r.has("enabled") && !r.get("enabled").getAsBoolean()) continue;
                    }
                    result.add(new LibraryIndex.Source(db,builtin?0:1,order,builtin?"内置":name));
                }
            }catch(Exception e){Publication.LOG.warn("{}: {}",name,e.getMessage());}
        }
        personal=List.copyOf(result);rebuild();
    }
    private static synchronized void setServer(Publication p){current=p;rebuild();}
    private static void rebuild(){
        List<LibraryIndex.Source> all=new ArrayList<>(personal);
        var mc=MinecraftClient.getInstance();
        if(mc==null || mc.getServer()==null || mc.getNetworkHandler()==null) all.removeIf(s->s.db().role().equals("host"));
        if(current!=null) current.items().values().forEach(i->all.add(new LibraryIndex.Source(i.db(),2,i.priority(),"当前服务器 "+i.db().id())));
        KnowledgeBase.install(all);
    }
    public static void restart(){
        session=null;setServer(null);enabled=CompassConfig.get().syncServerDatabases;
        var mc=MinecraftClient.getInstance();
        connection=mc.getNetworkHandler();
        if(!enabled || connection==null) return;
        String key;
        if(mc.getServer()!=null) key="world:"+mc.getServer().getSavePath(WorldSavePath.ROOT).toAbsolutePath().normalize();
        else if(mc.getCurrentServerEntry()!=null) key="server:"+mc.getCurrentServerEntry().address.toLowerCase(Locale.ROOT);
        else return;
        session=new SyncSession(new SyncCache(SyncCache.instance(GAME,mc.getGameVersion()),key,15),bytes->{ if(ClientPlayNetworking.canSend(CompassServer.CHANNEL)){var buf=net.fabricmc.fabric.api.networking.v1.PacketByteBufs.create();buf.writeBytes(bytes);ClientPlayNetworking.send(CompassServer.CHANNEL,buf);} },CompassLibraries::setServer);
        session.tick();
    }
}
