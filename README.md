# AT Lab — Burp Suite AT 本地伪引擎实验室

> **一句话：把 Burp Suite 的 AT（AI 工具层）整套云端伪造到本地，无正版账号的 Burp 也能用全部 101 个 AT 工具——桥是标准 MCP/SSE 服务端，任何 MCP 客户端都能当大脑直接驱动。**
>
> Local fake cloud for Burp Suite's Agentic Toolkit: no PortSwigger account needed — any MCP client drives all 101 AT tools (scan / crawl / audit / fuzz / custom scripts / …) over standard MCP/SSE.

## 这是什么

Burp AT 的官方架构是：本地 Burp 进程内跑一个 MCP server（暴露 101 个工具），真正的"大脑"是云端引擎 `ai.portswigger.net`——MCP client，走 OAuth 登录、Ed25519 网关签名、SSE 通道。

本项目在本地把整套云端伪造出来，让 Burp 把我们的本地进程当成官方云端：

- **443 TLS 多域证书** + 假 OAuth/OIDC IdP —— AT 面板登录一键秒过
- **Ed25519 网关认证握手** —— 协议逆向 + classpath shadow 替换验签公钥（零 jar 字节改动）
- **SSE 引擎通道** —— connection.accepted / AG-UI 会话事件 / MCP 信封，Burp 引擎按真实协议交互
- **9090 MCP 桥** —— 标准 MCP/SSE 服务端，任何 MCP 客户端都能连，tools/call 透传到 Burp 进程内真实执行

效果：在任意 MCP 客户端会话里直接 `crawl` / `audit_requests` / `send_request` / `fuzz_request` / `run_custom_script` / Collaborator …… 101 个工具全部可用。

## 快速开始

前置：已装 Burp Suite Professional 2026.11.1；Python 3.8+ 在 PATH——Linux/macOS 系统自带，Windows 需自行安装。

1. **放进 Burp 目录**：把整个文件夹放进 Burp 安装目录，与主 jar 同级。文件夹名随意；放错位置 `setup` 会报 FAIL 停在原地。
2. **装环境（只跑一次）**——自动装 python 依赖、写 hosts、装 CA 证书：
   - Windows：双击 `setup_env.bat`（UAC 确认一次）
   - Linux/macOS：`sh setup_env.sh`（sudo 输一次密码）
3. **启动**：
   - Windows：双击 `start_atlab.bat`
   - Linux/macOS：`sh start_atlab.sh`——Linux 会再要一次 sudo 密码，443 是特权端口
4. **Burp 里**：登录 AT（假 OAuth 一键秒过）→ 打开 AT 面板，横幅变「全链正常」即可。面板别关——它是 nonce 心跳源，关了工具调用断流。
5. **接 MCP 客户端**：桥是标准 MCP/SSE 服务端。Claude Code 在本目录启动 `claude` 即得 101 个工具；其他客户端在各自 MCP 设置里登记 `http://127.0.0.1:9090/sse`，工具面完全相同。

坏了别逐个猜：`status.bat` / `sh status.sh`（或 `curl http://127.0.0.1:9090/status`）一条命令看清哪一环死了（见「排障」）。开着系统代理（clash/v2ray 等）的先看「首次配置」第 3 步加 bypass。

## 架构

```
任意 MCP 客户端 (sse 9090)
   │  tools/list / tools/call
   ▼
fake_cloud.py BridgeHandler (127.0.0.1:9090)      ← .mcp.json 配 burp-at
   │  engine_push(tools/call + _meta.hakawai.mcp_nonce)
   ▼
fake_cloud.py :443 (TLS 多SAN + Ed25519 握手签名)  ← ai.portswigger.net (jvm_hosts→本机 CGNAT)
   │  SSE 信封 {type:mcp.message, mcp_session_id, message:<嵌套JSON>}
   ▼
Burp JVM (classpath shadow: patch/ 前置)
   Zhs 替换类 → 返回我们的 Ed25519 公钥 (certs/gateway_ed25519.pem)
   Zvi/Zip 认证握手 → 通过 → McpAsyncServer 101 工具真实执行
   │  响应 POST /api/v1/mcp (envelope → bridge 回传 MCP 客户端)
   ▼
nonce 自动刷新环:
   AT 面板 WebView (burpai.internal 驱动页 /burpai/ + probe.js)
   → 每10s POST /api/v1/sessions/<sid>/messages
   → burpai.internal 内嵌代理 mint nonce
   → 转发到伪云 (Portswigger-Burp-Ai-Mcp-Nonce 头) → 存 ENGINE['nonces']
```

## 环境要求

- 三平台同一套代码：`atlab.py` 内只有 WIN/LINUX/DARWIN 三处小分派，其余全通用；纯 Python + Java 字节码，无任何架构相关代码，Apple Silicon / Intel 不分叉。
  - **Windows x64**：全链实弹验证
  - **Linux x64**：Debian 系实弹验证（Kali 2026.3 真机全链过）。RHEL 系缺 `update-ca-certificates` 时，setup 直接打印对应手动命令。其他发行版未测。
  - **macOS**：未真机验证，同码同分派点。
- 日常命令一一对应：Windows 双击 `xxx.bat`，Linux/macOS 跑 `sh xxx.sh`。
- Burp Suite Professional **V2026.11.1**，自带 `jre/`。主 jar 名按平台包自动解析：Windows 装 `burpsuite_pro.jar`，Linux/macOS 官方包为 `burpsuite.jar`。本目录是 11.1 移植版，7.2 的协议知识全档与类名重对法见 PRINCIPLES.md §10/§11。
- Python 3.8+。依赖 cryptography、websocket-client，`setup` 首步自动检查，缺了自动 pip 补装。
- Linux 下 443 是特权端口，云以 sudo 起 root；`atlab.py start` 时密码提示落当前终端，只输一次。macOS、Windows 无此限制。
- 需要一个本机 CGNAT 地址，如 Tailscale 的 100.64/10 地址，或设 `ATLAB_AI_ADDR`——11.1 引擎闸门拒回环，伪云必须监听非回环的本机地址，机制见下节。Linux 没有 CGNAT 地址时无需人工配：`atlab.py start` 起云的同一 sudo 里，自动在 `lo` 上补 `100.64.0.1/32`（只在本机路由，不出网卡），`cgnat_addrs()` 的接口扫描自动发现并让云与 jvm_hosts 用上它。

## 11.1 引擎接线机制

11.1 引擎出站新增网络闸门（拒回环/anylocal/linklocal 目标），接线从 7.2 的"系统 hosts 指回环"升级为**双轨**：

- **浏览器轨（系统 hosts）**：面板 WebView / OAuth 流量按系统 hosts 解析到 `127.0.0.1`/`::1` → 伪云回环 443。系统 hosts 只由 `setup_env` 写入，日常不动。
- **引擎轨（jvm_hosts + CGNAT）**：`atlab.py burp` 每次启动生成 `jvm_hosts` 并注入 `-Djdk.net.hosts.file=`，把三个 portswigger 域名指向本机 CGNAT 地址——非回环过闸门，且不可局域网路由。伪云以同一判别自动探测并同监听该地址（`ATLAB_EXTRA_BINDS="ip1,ip2"` 可追加）。
- **懒 TLS 握手**：443 监听 `do_handshake_on_connect=False`——默认值时握手跑在 accept() 里，一条哑客户端（本机代理连接池）即焊死整个监听器。
- **开机自愈**：11.1 冷启动任务引擎 born-paused——伪云在首个可用 nonce 到手时自动下发 `resume_task_execution_engine`。云侧本来就是 MCP client，此调用幂等无害。crawl/audit/fuzz/bulk 不再需要手动解冻。自愈按引擎线武装：每条引擎线接管时重新武装一次，该线首个 nonce 到手即下发。只按云进程武装一次是 Kali 实弹过的 0% 复发根因——Linux 上 root 云跨 Burp 退出存活，武装额度被 reconnect 消耗干净后，Burp 每次重开都 born-paused 无人救。代价：人为全局暂停引擎后若引擎线重连（如云重启），自愈会把暂停翻回运行。
- **Linux 无 CGNAT 自动补**：`atlab.py start` 起云的同一 sudo 里，探测不到 CGNAT 地址时先在 `lo` 上补 `100.64.0.1/32` 再 nohup 起云——一次密码两步特权。补地址带 grep 守卫，幂等，已存在则跳过。`cgnat_addrs()` 在 Linux 多一个来源：`ip -o -4 addr` 接口扫描。主机名解析和路由探测都看不见只挂在接口上的地址，虚拟机无 Tailscale 时那是唯一的 CGNAT 地址。Windows 不走这些分支。
- **无状态 MCP（2026-07-28）**：initialize 链已死，直发 `tools/list` 即引导；云侧每个 json-rpc 请求的 `params._meta` 必带两个协议键（缺 → `-32602`）。
- **注意**：`jdk.net.hosts.file` 是全 JVM 替换式解析器，**无 DNS 回落**、无通配符。引擎出站访问任何真实域名，都要逐主机补 jvm_hosts 条目；jvm_hosts 由 atlab.py 在每次 Burp 启动时重生成，手工追加会被洗掉。

## 首次配置

克隆后跑一次；快速开始第 1、2 步的展开。

1. **放置**：把本文件夹放进 Burp 安装目录内，与主 jar 同级。文件夹名任意：所有脚本按自身位置定位（`%~dp0`），换机器、换路径、换名都不用改。放错位置 `setup` 会立刻报 FAIL 停在原地。
2. **装环境**：Windows 双击 `setup_env.bat`（自动 UAC 提权），Linux/macOS 跑 `sh setup_env.sh`（自提权 sudo，密码提示落当前终端）。幂等，可重跑。一条命令做完：
   - python 依赖自动检查，缺则 pip 自动补装。Linux 上分上下文装：普通用户装用户级、root 装系统级——云以 root 跑 443，root 看不到 `~/.local`，只装用户级的话云照样 import 失败。Debian 系有 PEP 668 标记时自动加 `--break-system-packages`。
   - hosts 每域两条（`127.0.0.1` + `::1`）：`ai.portswigger.net` / `login.portswigger.com` / `login.portswigger.net`。这条只管浏览器轨；引擎轨另走 jvm_hosts，见「11.1 引擎接线机制」。
   - CA（`certs/ca.pem`）入根库：Windows 用户根库 + 机器根库，Linux/macOS 系统库。Debian 系用 `update-ca-certificates`，macOS 用 `security add-trusted-cert`，RHEL 系见 setup 输出的手动命令。
   - 两平台同入 **Burp 自带 JRE 的 cacerts**——JVM 层兜底，管所有 Burp 出站 TLS。
3. **系统代理注意**：clash / v2ray 等开着系统代理时，WebView 流量会走代理绕过 hosts。加 proxy bypass：`*.portswigger.net`、`*.portswigger.com`、`*.internal`，或临时关代理。

## 启动

日常一键：Windows 双击 `start_atlab.bat`，Linux/macOS 跑 `sh start_atlab.sh`。自动拉起三件套：

1. 伪云+桥：`fake_cloud.py`，443 TLS + 9090，已在跑则跳过
2. 自动绑定守护：`auto_bind.py`，引擎线死了每 10s 自动重新触发 engagement binding，重登/断线后自动复活
3. Burp：patch 前置 classpath

三件套全部后台启动，桌面只剩 Burp 一个窗口——Windows 用隐藏窗口，Linux/macOS 用 nohup。组件死活不看控制台，看 `status.bat` / `sh status.sh`；崩溃输出全在 `logs/`。`restart_bridge.bat` / `sh restart_bridge.sh` 同样后台重启，自验证到 `engine_alive=true` 才报成功。

**关 Burp = 全停**：Burp 正常退出时，`atlab.py burp` 的退出钩子自动杀掉云和守护。Windows 关掉即净。Linux 上 root 云用 `sudo -n` 免试探杀，杀不动就留下——无害，下次 `start` 幂等接上，手动清就 `sudo fuser -k 9090/tcp`。所以重开一律再点 `start_atlab.bat` / `sh start_atlab.sh`；直接点 Burp 图标不会带起云。

然后在 Burp 里：登录 AT（假 OAuth 一键秒过）→ 打开 AT 面板。面板页自动接引擎线——页面直调宿主 binding，几秒内接通；守护每 10s 轮询兜底。

## MCP 客户端接入

桥是标准 MCP/SSE 服务端，任何支持 MCP 的客户端都能接：Claude Code、Cursor、Cline、VS Code MCP 等，工具面完全相同。

- **Claude Code**：本目录自带 `.mcp.json`（`burp-at` → `http://127.0.0.1:9090/sse`），在本目录下启动 `claude`，101 个工具直接可用
- **其他客户端**：在各自的 MCP 设置里登记同一条 SSE 端点 `http://127.0.0.1:9090/sse` 即可
- 要在其他工作目录用：把 `.mcp.json` 原样复制过去，该目录下所有新开的会话自动连上——配置是 SSE URL，与平台无关
- 注意两点：会话启动那一刻桥必须在跑，桥刚重启过就重连，Claude Code 里是 `/mcp`；工具调用需要 AT 面板开着（nonce 心跳源）

## 面板页状态含义

AT 面板就是驱动页仪表盘，每 45s 自刷新。页面文件在 `web/`：driver.html、driver.css、probe.js、theme.js。伪云直接读磁盘——**改文件即部署**，45 秒内生效，云不用重启。新增文件的路由除外，要跑 `restart_bridge.bat` / `sh restart_bridge.sh`。

- 顶部横幅一句话给结论：`全链正常` / 面板刚开 30 秒内显示中性 `连接中`（链条自动接通，勿关面板）/ 坏了直接给下一步动作（`restart_bridge.bat`/`.sh` / 重连 MCP）
- 四格链路（引擎/nonce/守护/桥）+ 工具调用统计（累计/进行中/最近 5 次成败与耗时）
- 横幅说明此页不能关的原因（nonce 心跳源，关闭 = 工具调用断流）

## 排障

别逐个查进程。**`status.bat`**（Linux/macOS `sh status.sh`；或 `GET http://127.0.0.1:9090/status`）全链一次看清：

| 字段 | 含义 | 异常时 |
|---|---|---|
| 9090 不通 | 云桥本身 | → `restart_bridge.bat` |
| `engine_alive` / `stage` | Burp 引擎线(SSE) | false = 引擎线死（Burp 在跑→打开 AT 面板让守护重绑；Burp 没跑→`start_atlab.bat`） |
| `probe_age` | 驱动页心跳年龄 | >30s = AT 面板/驱动页不在 → 打开 AT 面板 |
| `daemon_age` | 守护心跳年龄 | >30s = 守护死 → `restart_bridge.bat` |
| `nonce_age` | nonce 铸造年龄 | >60s = 工具认证会失败 → 重开 AT 面板 |
| `bridge_clients` | MCP 客户端在线数 | 0 = 没有客户端在连 → 客户端里重连，Claude Code 是 `/mcp` |

**重启守则（对 AI 同样生效）**：

1. 重启云桥/守护**一律 `restart_bridge.bat`**（Linux/macOS `sh restart_bridge.sh`）：按端口真实击杀 → 核对端口已释放 → 重启 → 自验证到 `engine_alive=true` 才报成功。手工杀进程/起进程后不验证 = "以为重启了"，是最大故障源
2. tools/call 失败的错误信息已自带现场快照与修复动作，按提示走，不要重新排查
3. Burp 不在任何自动重启范围内，强杀会丢登录 token。Burp 问题 → 正常关窗退出 → `start_atlab.bat` / `sh start_atlab.sh`

**引擎拒绝文案提示**：引擎本体的语义拒绝（浏览器会话族、run_skill_script 脚本下发族）只回一句短文案，原因在引擎内部、改不了一个字节。桥在 tools/call 结果尾部对已知签名追加一行 `[atlab hint]` 原因与下一步动作——只追加，不改写原文；签名表对准 2026.11.1 文案，换版本需重对（表在 fake_cloud.py 的 `TOOL_HINTS`）。

## 手动分步

一键的每一步都可以单独手动跑：

1. `launch_burp_atlab.bat`（Linux/macOS `sh launch_burp_atlab.sh`）— 单独启动 Burp，classpath 上 patch/ 最前，Zhs 公钥替换生效。需要个人附加 JVM 参数（如你自己的加载器）→ Windows 写同目录 `launch_extra.bat`、Linux/macOS 写 `launch_extra.sh`；都不入库，存在即被启动器调用，内容设 `JAVA_EXTRA`。
2. 伪云+桥：Windows `python fake_cloud.py`；Linux/macOS `sudo python3 fake_cloud.py`（443 特权端口）。Linux 机器没有 CGNAT 地址时先补 `sudo ip addr add 100.64.0.1/32 dev lo`——手动路径没有 `start` 的自动补地址，不补则引擎闸门拒连
3. 自动绑定守护：Windows `python auto_bind.py`；Linux/macOS `python3 auto_bind.py`；可省略，手动 `analysis/tools/cdp.py` binding 也行

## 关键协议知识

深层机理——信任链、传输细节、引擎内部类图、冻结机理、逆向方法论——见 **PRINCIPLES.md**。混淆类名随版本全图重排，本文一律用 11.1 名，与 7.2 名的对照见 PRINCIPLES.md §11。握手、信封、nonce、工具调用已随 101 工具电池在 11.1 全链复验；`run_skill_script` 下发与 `spawn_subtask_agent` 两条为 7.2 端到端实测，11.1 未单测。

- **认证握手**（SSE 响应头，Zvi/Zip 校验）：
  `X-Burp-Auth-Ns/Sid/Ts/Sig`；Sig = Ed25519 签名
  `material = "burp-ai-handshake-v1" + ZX(请求头 X-Burp-Auth-Nonce 解码16B) + Ns + Sid(UTF8) + Ts(BE int64)`
  官方公钥硬编码在 Zhs（Ed25519 不可伪造）→ classpath shadow 替换 Zhs = 我们自己的公钥对
- **MCP 信封**：message 字段必须是嵌套 JSON 对象（不是字符串）
- **工具调用认证**：tools/call 的 params._meta 必须带 `hakawai.mcp_nonce`
  nonce 由 burpai.internal 代理对 `/api/v1/sessions/<sid>/...` 请求 mint，
  以 `Portswigger-Burp-Ai-Mcp-Nonce` 头注入转发 —— 面板驱动页轮询该路径采集
- **run_skill_script 脚本下发（已端到端实测 2026-11-29）**：脚本字节经 tools/call 的 `_meta` **扁平点号键**下发（非嵌套）：
  `_meta["code_execution.files"] = {"<resource>": {"encoding": "BASE64", "content": "<base64>"}}`——map 键必须与 `arguments.resource` 完全一致，否则报 `resource '<X>' was not delivered`；`_meta["code_execution.parameters"] = []`——脚本声明参数表，和 `arguments.parameters` 运行时传参是两回事。
  键名来源：引擎侧 `@MetaNamespace("code_execution")` 注解 + 前缀过滤器——namespace + "."，剥前缀后反序列化成 CodeExecutionMeta；嵌套 `{"code_execution": {...}}` 反而不命中；`skill` 参数是纯标签不校验；`hakawai.*` 键不匹配前缀、自动忽略。缺 files 时报 `run_skill_script requires its script bytes inline in the call's _meta.`（引擎侧 hasInlineScript 前置门）
- **spawn_subtask_agent**：引擎传 childSessionIds（自选）→ 结果 meta 返回 {child_id: nonce}
- 头词表：Burpai-Session-Token / Portswigger-Client-Session-Id / BurpAI-Protocol-Version / Last-Event-ID(SSE续传)
- 方法：session/ready, signal/cancel|pause|resume
- **重连收养**：云重启后 Burp 把消息收进 JVM 里已初始化的旧会话——收到引擎侧任意应答即视为会话活着，stage 直接跳 ready。11.1 无 ping 方法（发了只刷 -32601）；90s 看门狗由伪云每秒一条 `: keepalive` SSE 注释块喂活
- **面板 CSP（burpai.internal 上下文）**：AT 面板 WebView 经 burpai.internal 内嵌代理加载页面，Burp 对面板响应注入 CSP：
  `default-src 'self'; script-src 'self'; style-src 'self'; style-src-elem 'self'; ...; require-trusted-types-for 'script'`
  ——内联 `<style>`、内联 `<script>`、`innerHTML` 赋值**全部被拦**，渲染抛的异常还会伪装成 fetch 失败。驱动页因此：CSS 外链 `/burpai/driver.css`、主题预载脚本外置 `theme.js`、probe.js 渲染全用 `textContent`/`createElement`。给面板写页面前先过这份 CSP，别用任何内联样式/脚本/HTML 拼接

## 目录结构

```
（仓库根，文件夹名任意）/
├── PRINCIPLES.md          ← 原理档案(协议逆向+引擎内部+故障机理, 讲"为什么成立")
├── atlab.py               ← 控制核心(唯一逻辑实现: start/stop/status/restart/setup/burp
│                             六子命令; 平台差异全部内部消化——隐藏脱管/sudo+nohup/os.pathsep;
│                             伪云从中导入 cgnat_addrs/trim_log = 单一实现, 监听地址与 jvm_hosts 永不漂移)
├── start_atlab.bat        ← 一键启动(云+守护+Burp)——atlab.py start 的薄壳, 下同
├── stop_lab.bat           ← 停全链(云+守护; Burp退出时由 atlab.py burp 退出钩子自动调用, 不留后台孤儿)
├── setup_env.bat          ← 首次配置(hosts+CA, 自动提权, 幂等)
├── restart_bridge.bat     ← 真实重启云桥+守护(按端口击杀+自验证, 治"假重启")
├── status.bat             ← 一条命令看全链哪一环死了(排障唯一入口)
├── launch_burp_atlab.bat  ← 单独启动 Burp(patch classpath; launch_extra 的 sourcing 是唯一留在壳层的事)
├── launch_extra.bat/.sh   ← (可选,本地不入库)个人附加 JVM 参数(JAVA_EXTRA), 存在即被启动器调用
├── *.sh                   ← Linux/macOS 同名薄壳(setup_env/start_atlab/stop_lab/restart_bridge/status/launch_burp_atlab)
├── .mcp.json              ← 项目级 MCP 配置(Claude Code 格式, burp-at 指向 9090 SSE; 其他客户端在各自配置里登记同一端点)
├── .gitignore             ← 运行态不入库(logs/ lab_project.burp)
├── .gitattributes         ← 行尾纪律(.bat=CRLF; .sh/.py=LF, Windows 上编辑 Linux 上跑不炸)
├── requirements.txt       ← Python 依赖(cryptography + websocket-client)
├── fake_cloud.py          ← 伪云+桥(443 TLS / 9090 MCP)
├── auto_bind.py           ← 自愈守护(引擎死→重绑, 驱动页死→拉活, 9091 单实例锁)
├── web/                   ← 面板驱动页(driver.html + driver.css + probe.js + theme.js, 磁盘直读, 改文件即部署)
├── lab_project.burp       ← 实验项目(运行数据, 不入库)
├── jvm_hosts              ← (运行态生成)引擎域解析覆盖, 每次 Burp 启动重写, 不入库
├── certs/                 ← CA + TLS 服务器证书(多SAN) + 引擎 Ed25519 私钥(本地实验预生成)
├── lib/slf4j-simple.jar   ← Burp 启动日志依赖(主 jar 无自带 slf4j 绑定, 此即唯一绑定)
├── patch/burp/agentic/    ← Zhs 公钥替换 shadow 类(.java+.class)
├── analysis/              ← tools/(逆向工具箱: rt单入口+rt_mcp(MCP入口)+jarfind cfr; 调试: Dump* ZZ a(II)池解码 cdp bridge_test parallel_test)
│                             evidence/(javap证据 + 101工具schema捕获 atlab_tools.json)
│                             docs/(官方文档, 纯文本)
└── logs/                  ← 全部运行日志(不入库)
```

## 自愈能力

Burp 重启：正常关窗退出时组件已随退出钩子自动全停，token 存活——Linux 无 tty 的例外见「启动」。再点 `start_atlab.bat` / `sh start_atlab.sh` 全链重来，免登录；面板自动恢复，引擎线/握手/tools/nonce 全链自动恢复。云重启：Burp 重连收养旧会话，引擎侧首个应答即自证，stage 自愈 ready。

**冷启动注意**：全新 Burp 进程冷启动后，AT 面板（引擎 MCP 服务）并不会随进程自动出现——需手动打开一次 AT 面板（或恢复上次会话时面板自动还原）。面板未打开时 9090 桥连不上引擎，属已知边界，非自动恢复覆盖范围。

## 已知边界

- **版本硬锁 2026.11.1**：patch shadow 对准的是该版本 `burp.agentic.Zhs` 的类形状。其他版本（含 7.2）混淆名全图重排。**切勿把本目录放进其他版本的 Burp 安装目录跑 `start_atlab`**——shadow 会顶替错误的类，对应子系统当场 NoSuchMethodError。要支持新版本 = 完整逆向移植：按 Ed25519 公钥/握手常量锚点重定位公钥类 → 重写重编译 shadow → 重验握手链、SSE 线协议、工具 schema。本目录就是这么从 7.2 移植来的，全程记录见 PRINCIPLES.md §11。
- **Linux/macOS 侧验证等级**：控制核心 `atlab.py` 三平台同码，只在小分派点分叉。**Linux x64 真机首跑已全链实弹完成**——2026-12-01，Kali 2026.3 x86_64，VMware。py_compile 与 sh 语法检查干净；setup root 全程绿：hosts 6 条，系统 CA 库与 JRE cacerts 双入库。`start` 起链：无 Tailscale 虚拟机上 lo 自动补 CGNAT，云四路监听含 100.64.0.1:443，jvm_hosts 三域指向；Burp 带 patch classpath 落 GUI；AT 面板开+登录后 `engine_alive=true stage=ready`，开机自愈下发且引擎 11ms 回 `changed:true`，nonce/probe/daemon 心跳全活；`analysis/tools/bridge_test.py` 经 VM 桥 101 工具 + `encode_decode` 真调用通过。真机确认的 Linux 行为：jre 布局同 Windows 期望；`DevToolsActivePort` 落 `/tmp/burp*.tmp/`，auto_bind glob 直接可用；起云 sudo 密码提示落调用方终端，无 tty 的 ssh 里用 `ssh -tt`，密码须在 sudo 关回显之后送入——提前送会被 termios 冲掉，延迟 ~5s 喂即可；关 Burp 的退出钩子 `sudo -n fuser` 在无 tty 时杀不动 root 云——告警路径，云留下无害，下次 `start` 报 already running，`sudo fuser -k 9090/tcp` 可手动清。**macOS 仍为读证级**：同码分派点，未真机。ensure_deps 的真装分支在测试机上因依赖已存在而未实弹，检查分支已实弹。
- token 持久化：正常关窗退出（WM_CLOSE）会存盘，重启免登录；强杀/崩溃则需重新登录（假 OAuth 一键秒过）
- 面板 UI 本身仍是驱动页：协议层全通，UI 渲染层未复刻，对 MCP 驱动无影响。
- 每次引擎重连换新 mcp_session_id。11.1 无 initialize，直发 `tools/list` 即引导；nonce 10s 内跟上。
- `certs/` 内私钥为本地实验预生成并随仓库发布：仅用于本机伪造场景，勿在生产/外网暴露场景复用
- **异步后台引擎**：指 crawl / audit_requests / crawl_and_audit / fuzz / 批量 send。**已解决，终局 2026-11-30**。下列类名与四层机理为 7.2 版，11.1 类名全图重排、冷启动 born-paused 已由开机自愈接管，见本条末行。清除卡住的全局暂停标志后，出生的新任务全链全速——同型对照：crawl 48 请求 0 失败 4 秒 finished，Intruder fuzz 2 发全中 200 OK。故障窗内出生的旧冻结行不可复活，卡在发射前状态，反射补发射 `Zvba.Zm()` 亦无效；正常关窗重启即清。曾四层叠加故障，逐层修复：
  ① 伪云缺 `/burp/balance` 探活端点（HEAD 501）→ 伪云补上；
  ② 全局"所有任务暂停"持久化标志（`Zd90.ZGd`）卡 ON（伪造登录时代遗留，断线重连后会复位）→ 反射 `ZV(false)`；
  ③ 引擎请求队列 `Zw3j` 暂停孤儿态（`ZX=false` 零工人，入队件永不执行）→ 反射 `Zx()` 按队列长度补开工人；
  ④ 断线重连后出生任务全冻 = ② 再次卡 true（重连不自动复位）——**复发处置（终版）**：run_custom_script 全堆 BFS 找 `burp.Zl0k`（`Zd90` 实现类）实例，逐个反射调 `ZV(false)` → 新生任务立即复活；已冻旧任务不抢救（状态机卡发射前，无 API 可回拉），重启清。
  反汇编证据：`analysis/evidence/javap/` 共 24 份——队列族 Zw3j/Ztz6/Zm0e/Zudm/Zb4p，发射链族 Zvqi/Zvba/Zwbn/Zuuk/Zvjf/Zvpq/Zvp5/Znp 等
  11.1 对应：冷启动 born-paused 已由开机自愈接管（见「11.1 引擎接线机制」）
- **browser 家族（11.1 实测，2026-12-01 全解）**：两层机制全解，8 工具实弹全通。层 1 是会话租约授权——浏览器工具前置要求远程租约，伪云 `/claim` 分支按协议回租约 JSON，browser_start 正常开会话。层 2 是 jvm_hosts DNS 盲区——AT 浏览器是纯拦截型，页面加载全靠 Burp JVM 服务端代抓，而 JVM 域名解析只走 jvm_hosts 且无 DNS 回落；jvm_hosts 外的域名导航永不提交，标签页停在非豁免初始页，会话绑定操作按当前页 URL 校验抛 refusal。让浏览器真看某站，先往 jvm_hosts 补该域，下次启动重生成会洗掉；IP 字面量 URL 天然可用。browser_close 只关标签，chromium 进程树退出非确定性：残留树只杀 user-data-dir 含 `\burp\browser\data\` 的，`burp*.tmp` 树是仪表盘本体，永不杀。机理全档见 PRINCIPLES.md §11.3。
- **Collaborator 交互不可达（11.1 实测）**：create/poll/inspect 三件协议级通过，但 jvm_hosts 无 DNS 回落，引擎解析不到 oastify 轮询域名。hosts 无通配符，逐 payload 子域补条目也不够——轮询主机名未知。交互永不达。
- **AT 生成 Intruder 攻击的配置面板校验假报错**：agent 经 fuzz_request 创建的攻击任务，在 Dashboard 打开任务详情时，攻击配置面板可能列出 `Number of retries must be between 0 and 20.` 与 `Pause before retry must be between 0 and 600000.`——这是显示层校验，不拦执行：AT 侧创建的攻击在配置模型里未回填这两项，执行时引擎用自身默认值。实弹证明：同一任务在引擎 resume 后 75 请求 0 失败跑完 finished。任务 0% 完成时的真凶排查顺序：先看 `list_scan_tasks` 的 `engine=` 字段（paused = 全局引擎暂停，见开机自愈），配置面板报错不是运行阻断。
- **update_script**：多行脚本以字面 `\n`（反斜杠+n）到达引擎，需单行 workaround 或经 run_custom_script 的 `source` 正常传多行
- **edit_scan_config**：patch 时会丢 `description` 字段（重建时未回填）
- **脚本沙箱**：`api.scanner()`、`api.burpSuite().version()` 等被引擎侧拦截（burp.Zu0c 抛错），为 PortSwigger 有意限制

## 免责声明

本项目为 Burp Suite 私有协议的逆向研究实验（协议分析、教育用途），请在自有、授权的测试环境中使用；请勿用于未授权测试或对外服务。
