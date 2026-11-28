package com.mangzai.shapeshiftercompass.knowledge;

import java.io.*;
import java.util.*;
import java.util.function.Consumer;

public final class SyncSession {
    private final SyncCache cache;
    private final Consumer<byte[]> send;
    private final Consumer<Publication> activate;
    private Publication local;
    private long nonce;
    private int attempts, ticks;
    private boolean done, waitingList;
    private String nextHash="", requested="";
    private final Map<String,Publication.Ref> refs=new TreeMap<>();
    private final Map<String,Publication.Item> received=new TreeMap<>();
    public SyncSession(SyncCache cache,Consumer<byte[]> send,Consumer<Publication> activate){
        this.cache=cache;this.send=send;this.activate=activate;local=cache.current();
    }
    public void tick(){
        if(done || ticks-- > 0) return;
        if(attempts>=6){done=true;return;}
        tries();
    }
    private void tries() {
        attempts++;ticks=99;nonce=java.util.concurrent.ThreadLocalRandom.current().nextLong();
        nextHash="";requested="";waitingList=false;refs.clear();received.clear();
        try{send.accept(SyncWire.message(SyncWire.HELLO,nonce,o->o.writeUTF(local==null?"":local.hash())));}
        catch(IOException e){Publication.LOG.warn("handshake: {}",e.getMessage());}
    }
    public void receive(byte[] packet) {
        if(done) return;
        try {
            var in=SyncWire.open(packet,SyncWire.MAX_PACKET);int op=in.readUnsignedByte();
            if(in.readLong()!=nonce || attempts==0) return;
            if(op==SyncWire.UNAVAILABLE){activate.accept(null);return;}
            String hash=in.readUTF();if(!hash.matches("[0-9a-f]{64}")) throw new IOException("invalid manifest digest");
            if(op==SyncWire.SAME && local!=null && local.hash().equals(hash)){activate.accept(local);done=true;return;}
            if(op==SyncWire.CHANGED){
                activate.accept(null); if(nextHash.equals(hash) && waitingList) return;
                nextHash=hash;refs.clear();received.clear();requested="";waitingList=true;
                send.accept(SyncWire.message(SyncWire.LIST,nonce,o->o.writeUTF(hash)));return;
            }
            if(!hash.equals(nextHash)) return;
            if(op==SyncWire.MANIFEST && waitingList){
                waitingList=false;
                int count=in.readInt(); if(count<1 || count>Database.MAX_LIBRARIES) throw new IOException("invalid manifest count");
                for(int i=0;i<count;i++){
                    String id=in.readUTF();int priority=in.readInt();String digest=in.readUTF();
                    var ref=new Publication.Ref(id,priority,digest);
                    if(!Database.validId(id)||!digest.matches("[0-9a-f]{64}")||refs.put(id,ref)!=null) throw new IOException("invalid database "+id);
                }
                if(!Publication.aggregate(refs.values()).equals(nextHash)) throw new IOException("manifest hash mismatch");
                for(var ref:refs.values()){var item=cache.load(ref);if(item!=null) received.put(ref.id(),item);}
            }else if(op==SyncWire.DATA && !requested.isEmpty()){
                String id=in.readUTF();if(!requested.equals(id)) throw new IOException("unexpected database "+id);
                var ref=refs.get(id);byte[] json=SyncWire.blob(in),md=SyncWire.blob(in);
                if(!Database.digest(json,md).equals(ref.hash())) throw new IOException(id+": SHA-256 mismatch");
                var db=Database.parse(Database.folder(id),json,md);
                if(!db.role().equals("sync")) throw new IOException(id+": invalid role");
                received.put(id,new Publication.Item(db,ref.priority(),ref.hash()));
            }else return;
            if(received.values().stream().mapToLong(i->i.db().json().length+i.db().markdown().length).sum()>Database.TOTAL_LIMIT)
                throw new IOException("publication byte limit");
            ticks=99;
            for(String id:refs.keySet()) if(!received.containsKey(id)){
                requested=id;send.accept(SyncWire.message(SyncWire.GET,nonce,o->{o.writeUTF(nextHash);o.writeUTF(id);}));return;
            }
            var p=Publication.create(received);
            if(!p.hash().equals(nextHash)) throw new IOException("final hash mismatch");
            cache.commit(p);local=p;activate.accept(p);done=true;
        }catch(Exception e){Publication.LOG.warn("database sync: {}",e.getMessage());}
    }
}
