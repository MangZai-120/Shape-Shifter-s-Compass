package com.mangzai.shapeshiftercompass.knowledge;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record CompassPacket(byte[] data) implements CustomPayload {
    public static final Id<CompassPacket> ID=new Id<>(Identifier.of("ssc_compass","database_v1"));
    public static final PacketCodec<RegistryByteBuf,CompassPacket> REQUEST=codec(1024), RESPONSE=codec(SyncWire.MAX_PACKET);
    private static PacketCodec<RegistryByteBuf,CompassPacket> codec(int max){
        return PacketCodec.of((packet,buffer)->buffer.writeBytes(packet.data),buffer->{
            int size=buffer.readableBytes();
            if(size>max){buffer.skipBytes(size);return new CompassPacket(new byte[0]);}
            byte[] data=new byte[size];buffer.readBytes(data);return new CompassPacket(data);
        });
    }
    @Override public Id<CompassPacket> getId(){return ID;}
}
