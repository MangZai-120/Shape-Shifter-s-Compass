"use strict";
const S=CompassStudio,$=id=>document.getElementById(id);
const packs=new Map(), selection=new Map();
let pack="",library="",entry=0,tab="edit",sourcePath="";
const roleNames={client:"客机资料",host:"主机自用",sync:"允许主机同步"};
const typeNames={info:"目录 info",rules:"服务器规则",items:"物品",map:"地图",mods:"模组",players:"玩家",other:"其它"};
function el(tag,text,cls){const n=document.createElement(tag);if(text!==undefined)n.textContent=text;if(cls)n.className=cls;return n;}
function add(parent,...nodes){parent.append(...nodes.filter(Boolean));return parent;}
function btn(text,fn,cls){const b=el("button",text,cls);b.type="button";b.onclick=guard(fn);return b;}
function guard(fn){return async(...args)=>{try{await fn(...args);}catch(e){notice(e.message,true);}};}
function notice(text,error=false){const n=$("notice");n.hidden=!text;n.textContent=text;n.className=error?"error":"";}
function field(parent,title,value,change,options=null,rows=0){
    const label=el("label",title),n=el(options?"select":rows?"textarea":"input");
    if(options)for(const [key,name] of Object.entries(options))n.add(new Option(name,key));
    if(rows)n.rows=rows;n.value=value??"";n.onchange=guard(()=>change(n.value));add(parent,add(label,n));return n;
}
function modal(title,fields,submit,extraFields){
    const dialog=$("dialog"),form=dialog.querySelector("form"),box=$("dialogFields");box.replaceChildren();$("dialogTitle").textContent=title;
    const values={};for(const [k,label,val,options] of fields){const n=field(box,label,val,()=>{},options);n.required=true;values[k]=n;}
    if(extraFields)extraFields(box);
    form.onsubmit=guard(ev=>{ev.preventDefault();if(ev.submitter?.value==="cancel"){dialog.close();return;}
        submit(Object.fromEntries(Object.entries(values).map(([k,n])=>[k,n.value.trim()])));dialog.close();render();});
    dialog.showModal();
}
function fileName(name){S.safe(name);if(name.includes("/"))throw Error("请使用一个 ZIP 文件名");return name.endsWith(".zip")?name:name+".zip";}
function newProject(name,format){name=fileName(name);if(packs.has(name))throw Error("已有同名包 "+name);
    const files=S.blank(name,Number(format)),db=S.makeDb("example:library","我的资料库");S.put(files,db);packs.set(name,files);pick(name,db.meta.id);}
function pick(name,id){pack=name;library=id??"";entry=0;sourcePath="";notice("");render();}
function download(bytes,name,mime="application/zip"){const url=URL.createObjectURL(new Blob([bytes],{type:mime})),a=el("a");a.href=url;a.download=name;a.click();setTimeout(()=>URL.revokeObjectURL(url),30000);}
function report(result,label){
    notice(label+(result.errors.length?"未通过":"通过"),result.errors.length>0);
    for(const message of [...result.errors,...result.warnings]){
        const row=el("div",message),match=message.match(new RegExp("assets/([^/]+)/compass/databases/([^/]+)/([^ ·:]*)"));
        const named=[...packs.keys()].find(name=>message.startsWith(name+" / ")),target=named??pack;
        const meta=message.includes("pack.mcmeta");
        if(match||meta)row.append(btn("定位文件",()=>{
            pack=target;
            if(match){library=match[1]+":"+match[2];sourcePath=S.pathFor(library)+(match[3]==="content.md"?"content.md":"database.json");}
            else sourcePath="pack.mcmeta";
            tab="source";render();
            const editor=$("panel").querySelector("textarea");if(editor){editor.focus();editor.scrollIntoView({block:"center"});}
        }));
        $("notice").append(row);
    }
}
function dbPaths(files){return [...new Set([...files.keys()].map(p=>p.match(/^assets\/([^/]+)\/compass\/databases\/([^/]+)\//)).filter(Boolean).map(m=>m[1]+":"+m[2]))];}
const key=(p,id)=>p+"\n"+id;
function chosen(){return [...selection.values()];}
function render(){
    const files=packs.get(pack);if(!files)return;
    const tree=$("tree");tree.replaceChildren();for(const [name,f] of packs){
        tree.append(btn(name,()=>pick(name),name===pack&&!library?"pack current":"pack"));
        for(const id of dbPaths(f)){
            let label=id;try{label=JSON.parse(S.str(f.get(S.pathFor(id)+"database.json"))).name||id;}catch{}
            tree.append(btn(label,()=>pick(name,id),name===pack&&id===library?"db current":"db"));
        }
    }
    const ids=dbPaths(files);if(!ids.includes(library))library=ids[0]??"";
    $("crumb").textContent=pack;$("heading").textContent=pack;
    document.querySelectorAll("[data-tab]").forEach(b=>{b.classList.toggle("active",b.dataset.tab===tab);b.setAttribute("aria-selected",String(b.dataset.tab===tab));});
    const panel=$("panel");panel.replaceChildren();const current=S.inspect(files),db=current.dbs.get(library);
    if(tab==="release"){release(panel);return;}if(tab==="source"){source(panel,files);return;}
    if(current.errors.length)report(current,"资源包检查");
    if(tab==="preview"){if(db)preview(panel,db);else panel.append(el("p","请选择有效数据库。"));return;}
    const toolbar=el("div",undefined,"row between");toolbar.append(el("h2","库信息"),btn("添加数据库",()=>{
        modal("添加数据库",[["id","稳定 ID","example:library_"+S.randomId().slice(0,6)],["name","数据库名称","新数据库"],["role","用途","client",roleNames],["type","分类","other",typeNames]],a=>{
            if(dbPaths(files).includes(a.id))throw Error("数据库 ID 已存在");const d=S.makeDb(a.id,a.name,a.role,a.type);S.put(files,d);library=a.id;entry=0;});
    }));
    const box=el("article");box.append(toolbar);panel.append(box);
    if(!db){box.append(btn("查看并修正源文件",()=>{tab="source";render();}));return;}
    function save(refresh=false){S.put(files,db);if(refresh)render();}
    const grid=el("div",undefined,"grid");box.append(grid);
    field(grid,"名称",db.meta.name,v=>{db.meta.name=v;save(true);});
    field(grid,"数据库 ID",db.meta.id,v=>{if(v===db.meta.id)return;const old=db.meta.id;db.meta.id=v;S.put(files,db,old);selection.delete(key(pack,old));library=v;render();});
    field(grid,"用途",db.meta.role,v=>{db.meta.role=v;if(v!=="sync")selection.delete(key(pack,library));save(true);},roleNames);
    field(grid,"分类",db.meta.type,v=>{db.meta.type=v;save(true);},typeNames);
    field(box,"简介",db.meta.description,v=>{db.meta.description=v;save();});
    versionPicker(box,{
        id:"database-minecraft", title:"数据库适用的 Minecraft 版本（可多选）",
        selected:(db.meta.versions?.minecraft??"").split(",").map(v=>v.trim()).filter(Boolean),
        change(versions){
            const conditions={...db.meta.versions};
            if(versions.length)conditions.minecraft=versions.join(",");
            else delete conditions.minecraft;
            db.meta.versions=conditions;save();
        }
    });
    const more=el("details");more.append(el("summary","模组版本与数据库关联"));box.append(more);
    const modVersions=Object.entries(db.meta.versions??{}).filter(([key])=>key!=="minecraft");
    field(more,"适用的模组版本（每行填写 模组ID=版本）",modVersions.map(([k,v])=>k+"="+v).join("\n"),v=>{
        const values=Object.create(null);
        for(const line of v.split("\n").filter(x=>x.trim())){
            const n=line.indexOf("="),key=line.slice(0,n).trim();
            if(n<1||!key||!line.slice(n+1).trim())throw Error("模组版本示例：ssc_addon=8.0.1*");
            if(key.toLowerCase()==="minecraft")throw Error("请在上方搜索并选择 Minecraft 版本标签。");
            values[key]=line.slice(n+1).trim();
        }
        if(db.meta.versions?.minecraft)values.minecraft=db.meta.versions.minecraft;
        db.meta.versions=values;save();
    },null,2);
    const associates=new Set(db.meta.related_databases??[]);const others=new Map();
    for(const f of packs.values())for(const d of S.inspect(f).dbs.values())if(d.meta.id!==db.meta.id)others.set(d.meta.id,d.meta.name);
    function setRelated(){db.meta.related=associates.size>0;if(db.meta.related)db.meta.related_databases=[...associates];else delete db.meta.related_databases;save();}
    const checks=el("div",undefined,"checks");for(const [id,name] of others){
        const label=el("label"),n=el("input");n.type="checkbox";n.checked=associates.has(id);n.onchange=()=>{if(n.checked)associates.add(id);else associates.delete(id);setRelated();render();};add(checks,add(label,n,document.createTextNode(name+" · "+id)));
    }more.append(checks);
    field(more,"关联库 ID（逗号分隔，可填外部库）",[...associates].join(", "),v=>{associates.clear();v.split(/[,，]/).map(x=>x.trim()).filter(Boolean).forEach(x=>associates.add(x));setRelated();render();});
    const articles=el("article"),bar=el("div",undefined,"row between");articles.append(bar);panel.append(articles);
    const rows=S.sections(db.markdown);entry=Math.min(entry,rows.length-1);
    function saveRows(){db.markdown=rows.map(r=>"## "+r.title+"\n\n"+r.body).join("\n\n")+"\n";save();}
    bar.append(el("h2","资料条目"),btn("新增条目",()=>{rows.push({title:"新条目",body:""});db.meta.entries.push({id:db.meta.id.split(":")[0]+":entry_"+S.randomId()});entry=rows.length-1;saveRows();render();}));
    const layout=el("div",undefined,"entry-layout"),list=el("div",undefined,"entry-list"),content=el("div");articles.append(add(layout,list,content));
    rows.forEach((r,i)=>list.append(btn(r.title,()=>{entry=i;render();},i===entry?"selected":"")));
    const row=rows[entry],record=db.meta.entries[entry];
    field(content,"标题",row.title,v=>{row.title=v;saveRows();render();});
    field(content,"条目 ID（覆盖已有资料时沿用原 ID）",record.id,v=>{record.id=v;save();});
    field(content,"Markdown 正文",row.body,v=>{row.body=v;saveRows();},null,10);
    if(db.meta.type==="info")field(content,"指向数据库（逗号分隔）",(record.targets??[]).join(", "),v=>{record.targets=v.split(/[,，]/).map(s=>s.trim()).filter(Boolean);save();});
    if(rows.length>1)content.append(btn("删除此条目",()=>{if(confirm("删除条目「"+row.title+"」？")){rows.splice(entry,1);db.meta.entries.splice(entry,1);saveRows();render();}}));
}
function preview(panel,db){
    const box=el("article",undefined,"reading");panel.append(box);box.append(el("h2",db.meta.name),el("p",db.meta.description,"hint"));
    for(const row of S.sections(db.markdown)){
        box.append(el("h2",row.title));let fence="",code=null;
        for(const line of row.body.split("\n")){
            const marker=line.trimStart().match(/^(\x60{3,}|~{3,})/);
            if(marker&&!fence){fence=marker[1];code=el("pre");box.append(code);continue;}
            if(fence){if(line.trim().startsWith(fence)){fence="";continue;}code.textContent+=line+"\n";continue;}
            if(!line.trim()) continue;
            if(/^#{1,6} /.test(line))box.append(el("h3",line.replace(/^#+ /,"")));
            else if(/^[-*] /.test(line))box.append(el("p","• "+line.slice(2)));
            else {const p=el("p");for(const token of line.split(/(\*\*[^*]+\*\*|\x60[^\x60]+\x60)/g)){
                if(token.startsWith("**")&&token.endsWith("**"))p.append(el("strong",token.slice(2,-2)));
                else if(token.startsWith("\x60")&&token.endsWith("\x60"))p.append(el("code",token.slice(1,-1)));
                else p.append(document.createTextNode(token));}box.append(p);}
        }
    }
}
function source(panel,files){
    const box=el("article");panel.append(box);box.append(el("h2","包内源文件"));
    const allowed=[...files.keys()].filter(p=>p==="pack.mcmeta" || /^assets\/[^/]+\/compass\/databases\/[^/]+\/(database\.json|content\.md)$/.test(p));
    for(const id of dbPaths(files))for(const name of ["database.json","content.md"]){const p=S.pathFor(id)+name;if(!allowed.includes(p))allowed.push(p);}
    if(!allowed.includes(sourcePath))sourcePath=allowed.find(p=>library&&p===S.pathFor(library)+"database.json")??allowed[0];
    field(box,"路径",sourcePath,v=>{sourcePath=v;render();},Object.fromEntries(allowed.map(x=>[x,x])));
    const src=field(box,"UTF-8 内容",files.has(sourcePath)?S.str(files.get(sourcePath)):"",()=>{},null,20);
    box.append(btn("应用源文件修改",()=>{files.set(sourcePath,S.utf(src.value));report(S.inspect(files),"资源包检查");render();}));
}
function release(panel){
    const box=el("article");panel.append(box);box.append(el("h2","服务器发布清单"),el("p","勾选允许服务器同步的库。数值越高，同一条目的覆盖优先级越高。","hint"));
    const checks=el("div",undefined,"checks");box.append(checks);let available=0;
    for(const [name,files] of packs)for(const db of S.inspect(files).dbs.values()){
        if(db.meta.role!=="sync")continue;available++;const k=key(name,db.meta.id),label=el("label"),ch=el("input"),n=el("input");
        ch.type="checkbox";ch.checked=selection.has(k);n.type="number";n.value=selection.get(k)?.priority??0;n.setAttribute("aria-label","优先级 "+db.meta.name);
        function update(){if(ch.checked)selection.set(k,S.registration(name,db.meta.id,Number(n.value)));else selection.delete(k);}
        ch.onchange=guard(update);n.onchange=guard(update);checks.append(add(label,ch,document.createTextNode(db.meta.name+" · "+name+" · "+db.meta.id),n));
    }
    if(!available)checks.append(el("p","当前没有可同步库。先将库用途改为「允许主机同步」。","hint"));
    const bar=el("div",undefined,"row");box.append(bar);
    bar.append(btn("检查发布清单",()=>report(S.publication(packs,chosen()),"发布清单检查")),btn("生成 info 草稿",()=>{
        modal("生成目录库",[["id","新目录库的稳定 ID","example:info"]],a=>{
            if(dbPaths(packs.get(pack)).includes(a.id))throw Error("目标 ID 已存在，请另选 ID 或编辑原目录。");
            const selected=chosen().map(r=>S.inspect(packs.get(r.pack)).dbs.get(r.database)).filter(Boolean);
            const db=S.makeInfo(a.id,selected);S.put(packs.get(pack),db);selection.set(key(pack,a.id),S.registration(pack,a.id));library=a.id;tab="edit";
        });}),btn("导出服务器登记 JSON",()=>{
            const r=S.publication(packs,chosen());report(r,"发布清单检查");if(r.errors.length)return;
            const files=new Map(), names=new Set();
            for(const item of chosen()){
                const db=S.inspect(packs.get(item.pack)).dbs.get(item.database);
                let dir=db.meta.name.replace(/[<>:"/\\|?*\x00-\x1f]/g,"_").trim().replace(/[. ]+$/,"");
                if(!dir || /^(con|prn|aux|nul|com[1-9]|lpt[1-9])(\.|$)/i.test(dir) || names.has(dir.toLowerCase())) dir=item.database.replace(":","_");
                while(names.has(dir.toLowerCase())) dir+="_";
                names.add(dir.toLowerCase());files.set("server/"+dir+"/registration.json",S.json(item));
            }
            download(S.zip(files),"Compass-server-登记.zip");
        }));
}
document.querySelectorAll("[data-tab]").forEach(b=>b.onclick=()=>{tab=b.dataset.tab;notice("");render();});
$("newPack").onclick=()=>{
    let target="1.20.1";
    modal("新建资源包",[["name","资源包文件名","我的资料包-"+(packs.size+1)+".zip"]],
        a=>newProject(a.name,compassPackFormats.get(target)),
        box=>versionPicker(box,{id:"pack-minecraft",title:"资源包目标版本（单选）",selected:[target],
            single:true,change:([version])=>{target=version;}}));
};
$("import").onclick=()=>$("files").click();
async function importFiles(inputs){
    for(const file of inputs){
        if(file.size>S.ARCHIVE)throw Error(file.name+" 超过文件大小限制");if(packs.has(file.name)&&!confirm("替换本页同名包 "+file.name+"？"))continue;
        const data=await S.unzip(await file.arrayBuffer()),result=S.inspect(data);
        for(const [k,r] of selection)if(r.pack===file.name && result.dbs.get(r.database)?.meta.role!=="sync")selection.delete(k);
        packs.set(file.name,data);pick(file.name);report(result,"导入检查");
    }
}
$("files").onchange=guard(async ev=>{await importFiles(ev.target.files);ev.target.value="";});
document.ondragover=e=>e.preventDefault();document.ondrop=guard(async e=>{e.preventDefault();await importFiles(e.dataTransfer.files);});
$("validate").onclick=()=>report(S.inspect(packs.get(pack)),"资源包检查");
$("export").onclick=guard(()=>{const files=packs.get(pack),r=S.inspect(files);report(r,"导出检查");if(!r.errors.length)download(S.zip(files),pack);});
const single=btn("导出本库登记 JSON",()=>{const db=S.inspect(packs.get(pack)).dbs.get(library);if(!db)throw Error("请先选中有效数据库");download(S.json(S.registration(pack,library)), "registration.json","application/json");notice("将 registration.json 放进 "+(db.meta.role==="sync"?"server":"client")+"/"+db.meta.name+"/");});
document.querySelector(".actions").prepend(single);
newProject("我的资料包.zip",15);

const guide=$("guide");
function syncGuide(){
    if(location.hash==="#guide" && !guide.open)guide.showModal();
    else if(location.hash!=="#guide" && guide.open)guide.close();
}
window.addEventListener("hashchange",syncGuide);
guide.addEventListener("close",()=>{
    if(location.hash==="#guide")history.replaceState(null,"",location.href.split("#")[0]);
});
syncGuide();
