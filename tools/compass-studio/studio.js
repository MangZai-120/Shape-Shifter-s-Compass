/* Shared by the file:// editor, CLI and local MCP server. No remote dependencies. */
(function (global) {
"use strict";
const encoder = new TextEncoder(), decoder = new TextDecoder("utf-8", {fatal:true});
const LIMIT = 768*1024, TOTAL = 24*1024*1024, ARCHIVE = 96*1024*1024;
const idPattern = /^[a-z0-9_-][a-z0-9_.-]{0,63}:[a-z0-9_-][a-z0-9_.-]{0,95}$/;
const roles = ["client","host","sync"], types=["info","rules","items","map","mods","players","other"];
const pathFor = id => "assets/"+id.replace(":","/compass/databases/")+"/";
const utf = s => encoder.encode(s), str = bytes => decoder.decode(bytes);
const json = obj => utf(JSON.stringify(obj,null,2)+"\n");
function check(test,message) {if (!test) throw Error(message);}
function safe(path) {
    check(typeof path==="string" && !/[\\:\0]/.test(path) && path.split("/").every(p=>p && p!=="." && p!==".."),"无效路径 "+path);
    return path;
}
function sections(source) {
    const rows=[]; let active=null, fence="";
    for(const line of source.replace(/\r\n/g,"\n").split("\n")) {
        if(!fence && /^## \S|^## +\S/.test(line)){
            active={title:line.slice(3).trim(),lines:[]}; rows.push(active);continue;
        }
        check(active || !line.trim(),"content.md 首段需要二级标题");
        const match=line.trimStart().match(/^(\x60{3,}|~{3,})/);
        if(!fence && match) fence=match[1];
        else if(fence && line.trim().startsWith(fence) && [...line.trim()].every(c=>c===fence[0])) fence="";
        if(active) active.lines.push(line);
    }
    return rows.map(row=>({title:row.title,body:row.lines.join("\n").trim()}));
}
function validateDb(db,base) {
    const m=db.meta;
    const must=(cond,key)=>check(cond,base+key);
    must(m && m.format==="ssc_compass:database" && m.schema_version===1,"database.json · format/schema_version");
    must(idPattern.test(m.id) && pathFor(m.id)===base,"database.json · id 与目录不一致");
    for(const field of ["name","description"]) must(typeof m[field]==="string" && m[field].trim(),"database.json · "+field);
    must(roles.includes(m.role) && types.includes(m.type),"database.json · role/type");
    function ids(list,where){must(Array.isArray(list) && list.every(x=>typeof x==="string" && idPattern.test(x)) && new Set(list).size===list.length,where);}
    const related=m.related_databases??[];ids(related,"database.json · related_databases");
    must(m.related===(related.length>0),"database.json · related");
    if(m.versions!==undefined) must(m.versions && typeof m.versions==="object" && !Array.isArray(m.versions) && Object.values(m.versions).every(v=>typeof v==="string"&&v.trim()),"database.json · versions");
    const rows=sections(db.markdown);
    must(Array.isArray(m.entries)&&m.entries.length>0&&m.entries.length===rows.length,"database.json · entries 数量与 content.md 标题不符");
    ids(m.entries.map(e=>e.id),"database.json · entries[].id");
    for(const e of m.entries) ids(e.targets??[],"database.json · entries[].targets");
    return rows;
}
function inspect(files) {
    const errors=[], warnings=[], dbs=new Map(), dirs=new Map();
    let total=0;
    try {
        const bytes=files.get("pack.mcmeta");
        check(bytes && bytes.length<=65536 && Number.isInteger(JSON.parse(str(bytes)).pack.pack_format) && JSON.parse(str(bytes)).pack.pack_format>=1,"pack.mcmeta · 缺失或 pack_format 无效");
    }catch(e){errors.push("pack.mcmeta · "+e.message);}
    for(const [path,bytes] of files){
        if(/^assets\/[^/]+\/compass\/databases\/[^/]+\/$/.test(path)){if(!dirs.has(path))dirs.set(path,new Map());continue;}
        const m=path.match(/^(assets\/[^/]+\/compass\/databases\/[^/]+\/)(.+)$/);if(!m)continue;
        const group=dirs.get(m[1])??new Map();group.set(m[2],bytes);dirs.set(m[1],group);
        total+=bytes.length;
    }
    if(total>TOTAL || dirs.size>256) errors.push("资料总量超限");
    for(const [base,f] of dirs) {
        try {
            for(const key of f.keys()) check(["database.json","content.md"].includes(key),base+key+" · 库目录有多余文件");
            for(const key of ["database.json","content.md"]) check(f.has(key),base+key+" · 缺少文件");
            check(f.get("database.json").length+f.get("content.md").length<=LIMIT,base+"容量超限");
            const db={meta:JSON.parse(str(f.get("database.json"))),markdown:str(f.get("content.md"))};
            validateDb(db,base);dbs.set(db.meta.id,db);
        }catch(e){errors.push(e.message.startsWith(base)?e.message:base+" · "+e.message);}
    }
    if(!dirs.size) errors.push("没有找到 Compass 数据库");
    for(const db of dbs.values()) for(const id of db.meta.related_databases??[]) if(!dbs.has(id)) warnings.push(db.meta.id+" 引用了外部库 "+id);
    return {dbs,errors,warnings};
}
function publication(packs, selected) {
    const errors=[],warnings=[],libraries=new Map();
    const chosen=new Set(selected.map(r=>r.pack));
    for(const name of chosen) {
        const files=packs.get(name);
        if(!files){errors.push(name+" · 找不到资源包");continue;}
        const result=inspect(files);
        if(result.errors.length){errors.push(...result.errors.map(s=>name+" / "+s));continue;}
        for(const r of selected.filter(x=>x.pack===name)) {
            const db=result.dbs.get(r.database);
            if(!db || db.meta.role!=="sync") {errors.push(name+" / "+r.database+" · 不存在或不允许同步");continue;}
            if(libraries.has(r.database)){errors.push("重复登记 "+r.database);continue;}
            libraries.set(r.database,db);
        }
    }
    const infos=[...libraries.values()].filter(db=>db.meta.type==="info");
    if(infos.length!==1) errors.push("发布清单需要恰好一个 info，目前 "+infos.length+" 个");
    let bytes=0;
    for(const db of libraries.values()){
        bytes+=json(db.meta).length+utf(db.markdown).length;
        for(const id of db.meta.related_databases??[]) if(!libraries.has(id)) warnings.push(db.meta.id+" 缺少关联库 "+id);
    }
    if(libraries.size>256||bytes>TOTAL) errors.push("发布清单超出容量限制");
    return {errors,warnings,databases:[...libraries.keys()]};
}
function makeDb(id="example:library",name="新数据库",role="client",type="other"){
    check(idPattern.test(id),"库 ID 需要形如 example:rules");
    return {meta:{format:"ssc_compass:database",schema_version:1,id,name,description:name,role,type,related:false,entries:[{id:id.split(":")[0]+":entry_"+randomId()}]},markdown:"## 新条目\n\n填写资料正文。\n"};
}
function randomId(){return global.crypto.randomUUID().replace(/-/g,"").slice(0,16);}
function put(files,db,previousId=db.meta.id){
    check(idPattern.test(db.meta.id),"无效 ID");const base=pathFor(db.meta.id);
    if(previousId!==db.meta.id){check(!files.has(base+"database.json"),"目标库 ID 已存在");remove(files,previousId);}
    files.set(base+"database.json",json(db.meta));files.set(base+"content.md",utf(db.markdown));
}
function remove(files,id){files.delete(pathFor(id));for(const k of ["database.json","content.md"]) files.delete(pathFor(id)+k);}
function registration(pack,database,priority=0){
    safe(pack);check(idPattern.test(database),"无效库 ID");check(Number.isInteger(priority)&&priority>=-2147483648&&priority<=2147483647,"优先级需要 32 位整数");
    return {format:"ssc_compass:registration",schema_version:1,pack,database,priority};
}
function makeInfo(id,dbs){
    const db=makeDb(id,"服务器资料目录","sync","info");
    const selected=dbs.filter(d=>d.meta.id!==id);
    if(!selected.length){db.markdown="## 资料目录\n\n当前没有其他已登记的库。\n";return db;}
    db.meta.entries=selected.map(d=>({id:id.split(":")[0]+":route_"+randomId(),targets:[d.meta.id]}));
    db.meta.related=true;db.meta.related_databases=selected.map(d=>d.meta.id);
    db.markdown=selected.map(d=>"## "+d.meta.name+"\n\n"+d.meta.description+"\n数据库位置 "+d.meta.id).join("\n\n")+"\n";
    return db;
}
function blank(name,format=15){return new Map([["pack.mcmeta",json({pack:{pack_format:format,description:name}})]]);}
const crcTable=Array.from({length:256},(_,i)=>{let x=i;for(let j=0;j<8;j++)x=(x>>>1)^((x&1)?0xedb88320:0);return x>>>0;});
function crc(bytes){let n=0xffffffff;for(const b of bytes)n=(n>>>8)^crcTable[(n^b)&255];return (n^0xffffffff)>>>0;}
function join(parts){const out=new Uint8Array(parts.reduce((n,p)=>n+p.length,0));let offset=0;for(const p of parts){out.set(p,offset);offset+=p.length;}return out;}
function header(size){const bytes=new Uint8Array(size);const view=new DataView(bytes.buffer);return {bytes,u16:(p,v)=>view.setUint16(p,v,true),u32:(p,v)=>view.setUint32(p,v,true)};}
function zip(files){
    const local=[],central=[];let offset=0;
    check(files.size<=8192,"ZIP 文件数超限");
    for(const [name,bytes] of files){
        safe(name.endsWith("/")?name.slice(0,-1):name);
        const path=utf(name),sum=crc(bytes),h=header(30),c=header(46);
        h.u32(0,0x04034b50);h.u16(4,20);h.u16(6,2048);h.u32(14,sum);h.u32(18,bytes.length);h.u32(22,bytes.length);h.u16(26,path.length);
        c.u32(0,0x02014b50);c.u16(4,20);c.u16(6,20);c.u16(8,2048);c.u32(16,sum);c.u32(20,bytes.length);c.u32(24,bytes.length);c.u16(28,path.length);c.u32(42,offset);
        local.push(h.bytes,path,bytes);central.push(c.bytes,path);offset+=h.bytes.length+path.length+bytes.length;
        check(offset<=ARCHIVE,"ZIP 大小超限");
    }
    const directory=join(central),end=header(22);
    end.u32(0,0x06054b50);end.u16(8,files.size);end.u16(10,files.size);end.u32(12,directory.length);end.u32(16,offset);
    return join([...local,directory,end.bytes]);
}
async function inflate(bytes,size) {
    const stream=new Blob([bytes]).stream().pipeThrough(new DecompressionStream("deflate-raw")).getReader();
    let length=0;const pieces=[];
    try{while(true){const {done,value}=await stream.read();if(done)break;length+=value.length;check(length<=size,"解压后大小不符");pieces.push(value);}}
    finally{await stream.cancel().catch(()=>{});}
    check(length===size,"ZIP 长度不符");return join(pieces);
}
async function unzip(input) {
    const a=new Uint8Array(input);check(a.length<=ARCHIVE,"ZIP 过大");
    const v=new DataView(a.buffer,a.byteOffset,a.byteLength),u16=i=>v.getUint16(i,true),u32=i=>v.getUint32(i,true);
    let end=a.length-22;
    while(end>=Math.max(0,a.length-65557) && !(u32(end)===0x06054b50 && end+22+u16(end+20)===a.length))end--;
    check(end>=0 && u32(end)===0x06054b50 && !u16(end+4) && !u16(end+6),"无效 ZIP 目录");
    const files=new Map(),count=u16(end+10);check(count<=8192,"ZIP 文件数超限");
    let p=u32(end+16),total=0;check(p+u32(end+12)===end,"ZIP 目录长度不符");
    for(let i=0;i<count;i++){
        check(u32(p)===0x02014b50,"ZIP 目录项无效");
        const method=u16(p+10),sum=u32(p+16),packed=u32(p+20),size=u32(p+24),nl=u16(p+28),q=u32(p+42);
        const name=str(a.subarray(p+46,p+46+nl));check(!(u16(p+8)&1),"无法读取加密 ZIP");
        p+=46+nl+u16(p+30)+u16(p+32);check(p<=end,"ZIP 目录越界");
        if(name.endsWith("/")){safe(name.slice(0,-1));if(files.has(name))throw Error("重复目录 "+name);files.set(name,new Uint8Array());continue;}
        safe(name);check(!files.has(name) && u32(q)===0x04034b50 && (method===0||method===8),name+" · ZIP 条目无效");
        total+=size;check(total<=ARCHIVE,name+" · 解压总量超限");
        const start=q+30+u16(q+26)+u16(q+28);
        check(start+packed<=u32(end+16) && str(a.subarray(q+30,q+30+u16(q+26)))===name,name+" · ZIP 数据位置错误");
        const source=a.subarray(start,start+packed), bytes=method===0?source:await inflate(source,size);
        check(bytes.length===size && crc(bytes)===sum,name+" · CRC 校验失败");files.set(name,bytes);
    }
    return files;
}
global.CompassStudio={utf,str,json,safe,roles,types,pathFor,validateDb,sections,inspect,publication,makeDb,randomId,put,remove,registration,makeInfo,blank,zip,unzip,ARCHIVE};
if(typeof module!=="undefined")module.exports=global.CompassStudio;
})(globalThis);
