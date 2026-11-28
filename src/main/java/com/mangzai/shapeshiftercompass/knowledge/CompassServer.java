package com.mangzai.shapeshiftercompass.knowledge;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.nio.file.Path;

public final class CompassServer implements ModInitializer {
    private static volatile Publication publication;
    private static void scan(){
        var loader=FabricLoader.getInstance();Path root=loader.getConfigDir().resolve("ssc_compass/server");
        try {publication=Publication.scan(loader.getGameDir(),root);Publication.LOG.info("Published {} databases: {}",publication.items().size(),publication.hash());}
        catch(Exception e){publication=null;Publication.LOG.warn("{}: {}",root,e.getMessage());}
    }
    @Override public void onInitialize(){
        ServerLifecycleEvents.SERVER_STARTED.register(server->scan());
        ServerLifecycleEvents.SERVER_STOPPED.register(server->publication=null);
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server,manager,success)->{if(success) scan();});
        CommandRegistrationCallback.EVENT.register((dispatcher,registry,environment)->dispatcher.register(
            CommandManager.literal("compassdb").requires(s->s.hasPermissionLevel(2)).then(CommandManager.literal("reload").executes(ctx->{
                scan();ctx.getSource().sendFeedback(()->Text.literal(publication==null?"Compass: 同步暂停，详见日志":"Compass: "+publication.items().size()+" 个库可供同步"),false);
                return publication==null?0:1;
            }))));
        net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry.playC2S().register(CompassPacket.ID,CompassPacket.REQUEST);
        net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry.playS2C().register(CompassPacket.ID,CompassPacket.RESPONSE);
        ServerPlayNetworking.registerGlobalReceiver(CompassPacket.ID,(packet,ctx)->{
            if(!ServerPlayNetworking.canSend(ctx.player(),CompassPacket.ID)) return;
            try {ServerPlayNetworking.send(ctx.player(),new CompassPacket(SyncWire.respond(publication,packet.data())));}
            catch(Exception e){Publication.LOG.debug("Invalid Compass request: {}",e.getMessage());}
        });
    }
}
