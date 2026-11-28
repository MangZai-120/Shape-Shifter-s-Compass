package com.mangzai.shapeshiftercompass.knowledge;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.Consumer;

public final class SyncWire {
    public static final int HELLO=1, LIST=2, GET=3, SAME=4, CHANGED=5, MANIFEST=6, DATA=7, UNAVAILABLE=8;
    public static final int MAX_PACKET=Database.LIMIT+1024;
    public interface Writer {void write(DataOutputStream out) throws IOException;}
    public static byte[] message(int type,long nonce,Writer action) throws IOException {
        var bytes=new ByteArrayOutputStream();
        try(var out=new DataOutputStream(bytes)){out.writeByte(1);out.writeByte(type);out.writeLong(nonce);action.write(out);}
        return bytes.toByteArray();
    }
    public static DataInputStream open(byte[] bytes,int limit) throws IOException {
        if(bytes.length>limit) throw new IOException("packet too large");
        var in=new DataInputStream(new ByteArrayInputStream(bytes));
        if(in.readUnsignedByte()!=1) throw new IOException("unsupported protocol");
        return in;
    }
    public static void blob(DataOutputStream out,byte[] bytes) throws IOException {out.writeInt(bytes.length);out.write(bytes);}
    public static byte[] blob(DataInputStream in) throws IOException {
        int n=in.readInt(); if(n<0 || n>Database.LIMIT || n>in.available()) throw new IOException("invalid data length");
        return in.readNBytes(n);
    }
    public static byte[] respond(Publication p,byte[] request) throws IOException {
        var in=open(request,1024); int op=in.readUnsignedByte();long nonce=in.readLong();String expected=in.readUTF();
        if(p==null) return message(UNAVAILABLE,nonce,o->{});
        if(op==HELLO || !p.hash().equals(expected))
            return message(p.hash().equals(expected)?SAME:CHANGED,nonce,o->o.writeUTF(p.hash()));
        if(op==LIST) return message(MANIFEST,nonce,o->{
            o.writeUTF(p.hash());o.writeInt(p.items().size());
            for(var ref:Publication.refs(p.items())){o.writeUTF(ref.id());o.writeInt(ref.priority());o.writeUTF(ref.hash());}
        });
        if(op==GET){
            String id=in.readUTF();var item=p.items().get(id);
            if(item==null) throw new IOException("unknown database");
            return message(DATA,nonce,o->{o.writeUTF(p.hash());o.writeUTF(id);blob(o,item.db().json());blob(o,item.db().markdown());});
        }
        throw new IOException("unknown request");
    }
}
