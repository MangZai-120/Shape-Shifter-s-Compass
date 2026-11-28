#!/usr/bin/env node
"use strict";
const fs=require("node:fs/promises"), path=require("node:path"), readline=require("node:readline");
const os=require("node:os"), crypto=require("node:crypto");
const S=require("./studio.js");
const args=process.argv.slice(2),flag=args.indexOf("--root");
const root=path.resolve(flag<0?".":args.splice(flag,2)[1]);
const descriptions={
    list_databases:"列出 ZIP 或资源包目录中的数据库和稳定条目 ID",
    read_entry:"读取指定库的一个条目",
    write_entry:"按稳定 ID 新建或更新条目，保留其它 Minecraft 资源",
    put_database:"按完整元数据和 Markdown 新建或更新数据库",
    new_pack:"创建一个含初始数据库的标准资源包 ZIP",
    validate_pack:"检查单个资源包，返回有问题的文件路径",
    validate_release:"检查多个包中逐库登记的服务器发布清单与唯一 info",
    export_pack:"把当前资源包导出为标准 ZIP",
    registration:"生成服务器或个人库的登记 JSON",
    generate_info:"由服务器发布项目生成可编辑的 info 库草稿"
};
const properties={
    source:{type:"string",description:"相对工作目录的 ZIP 或资源包目录"},
    out:{type:"string",description:"输出 ZIP 相对路径，写条目时省略表示原地保存"},
    id:{type:"string",description:"数据库稳定 ID，如 example:rules"},article:{type:"string",description:"条目稳定 ID"},
    title:{type:"string"},body:{type:"string"},name:{type:"string"},role:{enum:S.roles},type:{enum:S.types},
    format:{type:"integer",description:"Minecraft pack_format，1.20.1 为 15，1.21.1 为 34"},
    meta:{type:"object",description:"database.json 全部元数据"},markdown:{type:"string"},priority:{type:"integer"},
    targets:{type:"array",items:{type:"string"}},selection:{type:"array",items:{type:"object",required:["pack","database"],properties:{pack:{type:"string"},database:{type:"string"},priority:{type:"integer"}}}}
};
const signatures={
    list_databases:[["source"]],read_entry:[["source","id","article"]],write_entry:[["source","id","article","title","body"],["targets","out"]],
    put_database:[["source","meta","markdown"],["out"]],new_pack:[["out","id","name"],["role","type","format"]],
    validate_pack:[["source"]],validate_release:[["selection"]],export_pack:[["source","out"]],
    registration:[["source","id"],["priority"]],generate_info:[["selection","id"]]
};
const tools=Object.entries(signatures).map(([name,[required,optional=[]]])=>({name,description:descriptions[name],
    inputSchema:{type:"object",properties:Object.fromEntries([...required,...optional].map(k=>[k,properties[k]])),required,additionalProperties:false}}));
async function local(relative){
    S.safe(relative);const base=await fs.realpath(root),file=path.resolve(base,...relative.split("/"));
    for(let p=file;;p=path.dirname(p)){
        const stat=await fs.lstat(p).catch(e=>{if(e.code!=="ENOENT")throw e;});
        if(stat){const real=await fs.realpath(p);if(real!==base&&!real.startsWith(base+path.sep)) throw Error("路径越出工作目录");}
        if(p===base)break;
        if(p===path.dirname(p))throw Error("路径越出工作目录");
    }
    return file;
}
async function readPack(source){
    const file=await local(source),stat=await fs.stat(file);
    if(!stat.isDirectory()){if(!source.toLowerCase().endsWith(".zip"))throw Error("请选择标准 ZIP 或资源包目录");if(stat.size>S.ARCHIVE)throw Error("ZIP 过大");return S.unzip(await fs.readFile(file));}
    await recover(file);
    const files=new Map();let total=0;
    async function visit(dir){
        for(const entry of await fs.readdir(dir,{withFileTypes:true})){
            const full=path.join(dir,entry.name),name=path.relative(file,full).split(path.sep).join("/");
            S.safe(name);if(entry.isSymbolicLink()) throw Error(name+" · 不支持符号链接");
            if(entry.isDirectory()){files.set(name+"/",new Uint8Array());await visit(full);}
            else if(entry.isFile()){
                total+=(await fs.stat(full)).size;if(total>S.ARCHIVE||files.size>=8192)throw Error("资源包超过大小限制");
                files.set(name,new Uint8Array(await fs.readFile(full)));
            }
        }
    }
    await visit(file);return files;
}
async function atomic(file,bytes){
    await fs.mkdir(path.dirname(file),{recursive:true});
    const tmp=file+"."+crypto.randomUUID()+".tmp";
    try{await fs.writeFile(tmp,bytes,{flag:"wx"});await fs.rename(tmp,file);}finally{await fs.rm(tmp,{force:true});}
}
const net=require("node:net");
function lockKey(file){return crypto.createHash("sha256").update(process.platform==="win32"?file.toLowerCase():file).digest("hex");}
async function locked(file,run){
    const key="compass-studio-"+lockKey(file);
    const ipc=process.platform==="win32"?"\\\\.\\pipe\\"+key:process.platform==="linux"?"\0"+key:path.join(os.tmpdir(),key+".sock");
    const server=net.createServer(socket=>socket.end());
    await new Promise((resolve,reject)=>{server.once("error",e=>reject(e.code==="EADDRINUSE"?Error("资源包正在被另一个编辑进程使用"):e));server.listen(ipc,resolve);});
    try{return await run();}finally{await new Promise(resolve=>server.close(resolve));}
}
const transactionDir=file=>path.join(path.dirname(file),".compass-edit-"+lockKey(file).slice(0,24));
const statOrNull=file=>fs.lstat(file).catch(e=>{if(e.code!=="ENOENT")throw e;return null;});
async function cleanPair(dir){
    if(!await statOrNull(dir))return;
    for(const file of ["database.json","content.md"])await fs.rm(path.join(dir,file),{force:true});
    await fs.rmdir(dir);
}
async function recover(file,owner=false){
    const area=transactionDir(file);if(!await statOrNull(area))return;
    if((await fs.lstat(area)).isSymbolicLink())throw Error("无效事务目录 "+area);
    const statePath=path.join(area,"state.json");
    if(!await statOrNull(statePath)){await fs.rmdir(area);return;}
    const state=JSON.parse(await fs.readFile(statePath,"utf8"));
    if(state.format!=="compass-studio-transaction/1" || state.source!==file)throw Error("无效事务记录 "+area);
    if(!Number.isSafeInteger(state.pid) || state.pid<1)throw Error("无效事务进程号");
    S.registration("source.zip",state.id);
    if(!owner){
        try{process.kill(state.pid,0);throw Error("资源包正在写入");}catch(e){if(e.code!=="ESRCH")throw e;}
    }
    const destination=path.join(file,S.pathFor(state.id)),previous=path.join(area,"previous"),next=path.join(area,"next");
    if(await statOrNull(previous)){
        if(!await statOrNull(destination))await fs.rename(previous,destination);
        else await cleanPair(previous);
    }
    await cleanPair(next);await fs.unlink(statePath);await fs.rmdir(area);
}
async function store(file,files,db){
    if(!(await statOrNull(file))?.isDirectory()){
        if(!file.toLowerCase().endsWith(".zip"))throw Error("导出文件需要 .zip 扩展名");
        await atomic(file,S.zip(files));return;
    }
    if(!db)throw Error("导出目标必须是 ZIP");
    const base=S.pathFor(db.meta.id),dir=path.join(file,base),area=transactionDir(file);
    await fs.mkdir(path.dirname(dir),{recursive:true});await fs.mkdir(area);
    const next=path.join(area,"next"),previous=path.join(area,"previous");
    try{
        await atomic(path.join(area,"state.json"),JSON.stringify({format:"compass-studio-transaction/1",source:file,id:db.meta.id,pid:process.pid}));
        await fs.mkdir(next);
        for(const name of ["database.json","content.md"])await fs.writeFile(path.join(next,name),files.get(base+name));
        if(await statOrNull(dir))await fs.rename(dir,previous);
        await fs.rename(next,dir);
    }finally{await recover(file,true);}
}
async function execute(name,a){
    const spec=signatures[name];if(!spec)throw Error("未知工具 "+name);
    for(const k of spec[0])if(a[k]===undefined)throw Error("缺少 "+k);
    if(name==="validate_release"||name==="generate_info"){
        const packs=new Map();
        for(const row of a.selection)if(!packs.has(row.pack))packs.set(row.pack,await readPack(row.pack));
        if(name==="validate_release")return S.publication(packs,a.selection);
        const dbs=a.selection.map(r=>{const result=S.inspect(packs.get(r.pack));if(result.errors.length)throw Error(result.errors.join("\n"));
            const db=result.dbs.get(r.database);if(!db||db.meta.role!=="sync")throw Error(r.database+" 无可同步资料");return db;});
        return S.makeInfo(a.id,dbs);
    }
    if(name==="registration")return S.registration(a.source,a.id,a.priority);
    const writing=["export_pack","new_pack","put_database","write_entry"].includes(name);
    async function action(){
        if(name==="new_pack"){
            const f=await local(a.out);if(await fs.stat(f).catch(()=>null))throw Error("目标已存在："+a.out);
            const files=S.blank(a.name,a.format??15),db=S.makeDb(a.id,a.name,a.role,a.type);
            S.put(files,db);const result=S.inspect(files);if(result.errors.length)throw Error(result.errors.join("\n"));await store(f,files,null);return {path:a.out,id:a.id};
        }
        const files=await readPack(a.source),report=S.inspect(files),db=report.dbs.get(a.id);
        if(name==="validate_pack")return {errors:report.errors,warnings:report.warnings,databases:[...report.dbs.keys()]};
        if(report.errors.length)throw Error(report.errors.join("\n"));
        if(name==="list_databases")return [...report.dbs.values()].map(d=>d.meta);
        if(name==="read_entry"||name==="write_entry"){
            if(!db)throw Error("找不到数据库 "+a.id);
            const rows=S.sections(db.markdown);let i=db.meta.entries.findIndex(e=>e.id===a.article);
            if(name==="read_entry"){if(i<0)throw Error("找不到条目 "+a.article);return {...db.meta.entries[i],...rows[i]};}
            if(i<0){i=rows.length;db.meta.entries.push({id:a.article});}
            if(a.targets)db.meta.entries[i].targets=a.targets;
            rows[i]={title:a.title,body:a.body};db.markdown=rows.map(r=>"## "+r.title+"\n\n"+r.body).join("\n\n")+"\n";S.put(files,db);
        }
        const changed=name==="put_database"?{meta:a.meta,markdown:a.markdown}:db;
        if(name==="put_database")S.put(files,changed);
        const result=S.inspect(files);if(result.errors.length)throw Error(result.errors.join("\n"));
        const target=a.out??a.source;await store(await local(target),files,name==="export_pack"?null:changed);return {path:target,databases:[...result.dbs.keys()]};
    }
    return writing?locked(await local(a.out??a.source),action):action();
}
async function serve(){
    const input=readline.createInterface({input:process.stdin,crlfDelay:Infinity});
    for await(const line of input){
        let m;try{m=JSON.parse(line);}catch{process.stdout.write(JSON.stringify({jsonrpc:"2.0",id:null,error:{code:-32700,message:"Invalid JSON"}})+"\n");continue;}
        if(m.id===undefined)continue;
        let reply={jsonrpc:"2.0",id:m.id};
        try{
            if(m.method==="initialize"){const versions=["2025-11-25","2025-06-18","2025-03-26","2024-11-05"];
                reply.result={protocolVersion:versions.includes(m.params?.protocolVersion)?m.params.protocolVersion:versions[0],capabilities:{tools:{}},serverInfo:{name:"compass-studio",version:"1.2.0"}};}
            else if(m.method==="ping")reply.result={};
            else if(m.method==="tools/list")reply.result={tools};
            else if(m.method==="tools/call"){
                try{const value=await execute(m.params.name,m.params.arguments??{});reply.result={content:[{type:"text",text:JSON.stringify(value)}]};}
                catch(e){reply.result={isError:true,content:[{type:"text",text:e.message}]};}
            }else reply.error={code:-32601,message:"Unknown method"};
        }catch(e){reply.error={code:-32602,message:e.message};}
        process.stdout.write(JSON.stringify(reply)+"\n");
    }
}
(async()=>{
    if(args[0]==="mcp")return serve();
    if(!args[0]||args[0]==="help"){console.log(JSON.stringify(tools,null,2));return;}
    let input=args[1];if(!input){const chunks=[];for await(const b of process.stdin)chunks.push(b);input=Buffer.concat(chunks).toString("utf8");}
    const result=await execute(args[0],JSON.parse(input.replace(/^\uFEFF/,"")||"{}"));
    console.log(JSON.stringify(result,null,2));if(result?.errors?.length)process.exitCode=1;
})().catch(e=>{console.error(JSON.stringify({error:e.message}));process.exitCode=1;});
