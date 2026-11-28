# Compass 资料工坊

[打开在线编辑器](https://mangzai-120.github.io/Shape-Shifter-s-Compass/)

[使用教程](https://mangzai-120.github.io/Shape-Shifter-s-Compass/#guide)从制作一份主城指南开始，带你选择 Minecraft 版本标签、编写条目、校验导出，以及发布服务器资料。

在任意电脑的现代浏览器中打开上面的链接即可使用，无需安装 Minecraft、Node.js 或登录 GitHub。导入的资料包在当前浏览器内处理。要换到另一台电脑继续编辑，请先导出 ZIP，再在新电脑上导入。

双击 `index.html` 可离线使用。网页处理本机文件。导入已有 ZIP 后可以切换库、编辑条目、预览正文或打开源文件定位错误。导出前会检查整个包，原有贴图等其他 Minecraft 资源随原包保留。关闭页面前请导出修改。

## 游戏目录

把手动安装的资源包放入当前实例的 `resourcepacks/`。启动游戏或调整启用的资源包时，罗盘会识别客机库并补齐 `config/ssc_compass/client/<库>/registration.json`。在资源包界面关闭个人资料包即可停用。内置包默认开启。

服主把允许同步的库登记到 `config/ssc_compass/server/<数据库名称>/registration.json`。编辑器的“服务器发布”支持一起导入多个原包、勾选同步库、生成目录草稿和导出登记 ZIP。把登记 ZIP 解压进 `config/ssc_compass/`，把原始资源包放进 `resourcepacks/`。登记 JSON 的 `pack` 是相对于该目录的路径。

```json
{"format":"ssc_compass:registration","schema_version":1,"pack":"生存指南.zip","database":"demo:rules","priority":10}
```

每库在 `assets/<命名空间>/compass/databases/<库路径>/` 放一份 `database.json` 与一份 `content.md`。文件开头的 JSON 标记字段为 `"format":"ssc_compass:database"` 和 `"schema_version":1`。正文按二级标题分条，与 JSON 的 `entries` 数组一一对应。条目 ID 可以引用已有条目，改标题保留 ID。库 ID 和条目 ID 都采用 `命名空间:名称`。版本条件写在 `versions`，例如 `{"minecraft":"1.20.1","ssc_addon":"8.0.1*"}`，支持逗号分隔的备选版本和末尾通配符。

用途可选 `client`、`host`、`sync`。分类可选 `info`、`rules`、`items`、`map`、`mods`、`players`、`other`。主机自用库可登记在主机客机侧的 `client/`，在本机主持世界时检索。服主只可分发标为 `sync` 且主动登记的库。单库 JSON 和 MD 共限 768 KiB，一次发布最多 256 库、总计 24 MiB。同步清单里必须恰好有一个 info。目录条目的 `targets` 列出要去查的库 ID。跨库关系存于 `related`、`related_databases`。

服务器启动世界、执行 `/compassdb reload` 或成功完成 `/reload` 后重新扫描。客机进世界先握手，失败后每 100 tick 重试，最多再试五次。未安装 Compass 或关闭同步的玩家可照常进入。罗盘配置提供同步开关和“重新同步资料”。退服撤下当前服资料；每个实例按服务器隔离缓存。启动器共用游戏目录且提供 versions/<启动配置名> 时，缓存随该版本文件夹保存。同步登记在 `config/ssc_compass/server sync/<服务器标识>/index.json`，每库唯一的缓存 ZIP 放在 `ssc_compass/cache/<服务器标识>/`。

## 供其他 AI 调用

命令行和本地标准输入输出 MCP 使用 Node.js 22 或更新版本，无需安装 npm 依赖。以实际绝对路径替换以下示例中的目录。命令行也接受通过标准输入传入 UTF-8 JSON。检查失败会返回非零退出码和具体文件位置。

在 PowerShell 中可以直接传入对象。

```powershell
$OutputEncoding = [System.Text.UTF8Encoding]::new($false)
node cli.cjs help
@{ source = '生存指南.zip' } | ConvertTo-Json -Compress | node cli.cjs --root D:/CompassWork validate_pack
```

可将下列配置加入支持本地 MCP 的 AI 工具。工作目录应当是作者存放资源包的目录。网页与接口通过标准 ZIP 或解压的资源包目录交接，修改后重新导入网页即可预览。

```json
{"mcpServers":{"compass-studio":{"command":"node","args":["D:/CompassStudio/cli.cjs","--root","D:/CompassWork","mcp"]}}}
```

使用 `tools/list` 查看参数。支持 `new_pack`、`list_databases`、`read_entry`、`write_entry`、`put_database`、`generate_info`、`validate_pack`、`validate_release`、`export_pack` 和 `registration`。改条目时传入数据库 ID、条目 ID、标题和正文。提供 `out` 可另存为 ZIP，省略时更新原 ZIP 或资源包目录。
