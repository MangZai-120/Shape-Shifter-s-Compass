const path=require("node:path"),fs=require("node:fs/promises"),os=require("node:os"),assert=require("node:assert/strict"),crypto=require("node:crypto"),{spawn,spawnSync}=require("node:child_process");
const S=require("./studio.js");
(async()=>{
    const dir=await fs.mkdtemp(path.join(os.tmpdir(),"compass-studio-check-")),cli=path.join(__dirname,"cli.cjs");
    const call=(op,args)=>{const p=spawnSync(process.execPath,[cli,"--root",dir,op],{input:JSON.stringify(args),encoding:"utf8",windowsHide:true});assert.equal(p.status,0,p.stderr+p.stdout);return JSON.parse(p.stdout);};
    const source="Guide.zip",id="demo:rules",article="demo:spawn";
    call("new_pack",{out:source,id,name:"主城规则",role:"sync",type:"rules"});
    const files=await S.unzip(await fs.readFile(path.join(dir,source)));
    files.set("assets/demo/textures/picture.png",Uint8Array.from([137,80,78,71]));await fs.writeFile(path.join(dir,source),S.zip(files));
    call("write_entry",{source,id,article,title:"玩家登记",body:"请在大厅登记。"});assert.equal(call("read_entry",{source,id,article}).body,"请在大厅登记。");
    call("write_entry",{source,id,article,title:"主城签到",body:"请在前台登记。"});assert.equal(call("read_entry",{source,id,article}).title,"主城签到");
    const selection=[{pack:source,database:id}],info=call("generate_info",{id:"demo:info",selection});call("put_database",{source,...info});
    selection.push({pack:source,database:"demo:info"});assert.equal(call("validate_release",{selection}).errors.length,0);
    assert.equal(call("registration",{source,id}).database,id);assert.equal(call("list_databases",{source}).length,2);
    call("export_pack",{source,out:"Output.zip"});const read=await S.unzip(await fs.readFile(path.join(dir,"Output.zip")));
    assert.equal(S.inspect(read).errors.length,0);assert.deepEqual([...read.get("assets/demo/textures/picture.png")],[137,80,78,71]);
    const folder=path.join(dir,"unpacked");for(const [k,b] of read){const f=path.join(folder,k);await fs.mkdir(path.dirname(f),{recursive:true});await fs.writeFile(f,b);}
    call("write_entry",{source:"unpacked",id,article,title:"目录编辑",body:"就地修改"});assert.equal(call("read_entry",{source:"unpacked",id,article}).body,"就地修改");
    const lockName=process.platform==="win32"?folder.toLowerCase():folder;
    const area=path.join(dir,".compass-edit-"+crypto.createHash("sha256").update(lockName).digest("hex").slice(0,24));
    const dead=spawnSync(process.execPath,["-e",""],{windowsHide:true}).pid;
    await fs.mkdir(area);
    await fs.writeFile(path.join(area,"state.json"),JSON.stringify({format:"compass-studio-transaction/1",source:folder,id,pid:dead}));
    await fs.rename(path.join(folder,S.pathFor(id)),path.join(area,"previous"));
    await fs.mkdir(path.join(area,"next"));
    assert.equal(call("read_entry",{source:"unpacked",id,article}).body,"就地修改");
    const vacant=new Map(read);vacant.set("assets/demo/compass/databases/empty/",new Uint8Array());
    assert(S.inspect(vacant).errors.some(e=>e.includes("empty/database.json")));
    read.delete(S.pathFor(id)+"content.md");assert(S.inspect(read).errors[0].includes("content.md"));
    const messages=[{jsonrpc:"2.0",id:1,method:"initialize",params:{protocolVersion:"2025-06-18"}},
        {jsonrpc:"2.0",method:"notifications/initialized"},{jsonrpc:"2.0",id:2,method:"tools/list"},
        {jsonrpc:"2.0",id:3,method:"tools/call",params:{name:"read_entry",arguments:{source,id,article}}},
        {jsonrpc:"2.0",id:4,method:"tools/call",params:{name:"read_entry",arguments:{source:"../outside",id,article}}}];
    const m=spawnSync(process.execPath,[cli,"--root",dir,"mcp"],{input:messages.map(v=>JSON.stringify(v)).join("\n")+"\n",encoding:"utf8",windowsHide:true});assert.equal(m.status,0,m.stderr);
    const replies=m.stdout.trim().split("\n").map(JSON.parse);assert.equal(replies.length,4);assert.equal(replies[0].result.protocolVersion,"2025-06-18");
    assert.equal(replies[1].result.tools.length,10);assert.equal(JSON.parse(replies[2].result.content[0].text).body,"请在前台登记。");assert(replies[3].result.isError);
    console.log("PASS offline ZIP, edit by stable ID, info, release, path isolation, folder editing, CLI and MCP");
    // Remove only the temporary directory created by this test.
    if(path.dirname(dir)===os.tmpdir() && path.basename(dir).startsWith("compass-studio-check-"))await fs.rm(dir,{recursive:true,force:true});
})().catch(e=>{console.error(e);process.exitCode=1;});
