# AT Lab — Burp Suite AT 本地伪引擎实验室

> **一句话：把 Burp Suite 的 AT（AI 工具层）整套云端伪造到本地，无正版账号的 Burp 也能用全部 54 个 AT 工具，由 Claude Code 当大脑通过 MCP 直接驱动。**
>
> Local fake cloud for Burp Suite's Agentic Toolkit: no PortSwigger account needed — Claude Code drives all 54 AT tools (scan / crawl / audit / fuzz / custom scripts / …) over MCP.

## 这是什么

Burp AT 的官方架构是：本地 Burp 进程内跑一个 MCP server（暴露 54 个工具），真正的"大脑"是云端引擎 `ai.portswigger.net`（MCP client，OAuth 登录 + Ed25519 网关签名 + SSE 通道）。

本项目在本地把整套云端伪造出来，让 Burp 把我们的本地进程当成官方云端：

- **443 TLS 多域证书** + 假 OAuth/OIDC IdP —— AT 面板登录一键秒过
- **Ed25519 网关认证握手** —— 协议逆向 + classpath shadow 替换验签公钥（零 jar 字节改动）
- **SSE 引擎通道** —— connection.accepted / AG-UI 会话事件 / MCP 信封，Burp 引擎按真实协议交互
- **9090 MCP 桥** —— Claude Code 通过标准 MCP/SSE 直连，tools/call 透传到 Burp 进程内真实执行

效果：在 Claude Code 会话里直接 `crawl` / `audit_requests` / `send_request` / `fuzz_request` / `run_custom_script` / Collaborator …… 54 个工具全部可用。

## 架构（全链路已打通）

```
Claude Code (MCP client, sse 9090)
   │  tools/list / tools/call
   ▼
fake_cloud.py BridgeHandler (127.0.0.1:9090)      ← .mcp.json 配 burp-at
   │  engine_push(tools/call + _meta.hakawai.mcp_nonce)
   ▼
fake_cloud.py :443 (TLS 多SAN + Ed25519 握手签名)  ← ai.portswigger.net (hosts→本机)
   │  SSE 信封 {type:mcp.message, mcp_session_id, message:<嵌套JSON>}
   ▼
Burp JVM (classpath shadow: patch/ 前置)
   Zr2 替换类 → 返回我们的 Ed25519 公钥 (certs/gateway_ed25519.pem)
   Zrf/Zch 认证握手 → 通过 → McpAsyncServer 54 工具真实执行
   │  响应 POST /api/v1/mcp (envelope → bridge 回传 Claude Code)
   ▼
nonce 自动刷新环:
   AT 面板 WebView (burpai.internal 驱动页 /burpai/ + probe.js)
   → 每10s POST /api/v1/sessions/<sid>/messages
   → burpai.internal 内嵌代理 mint nonce
   → 转发到伪云 (Portswigger-Burp-Ai-Mcp-Nonce 头) → 存 ENGINE['nonces']
```

## 环境要求

- 平台三选一：**Windows x64 / Linux x64（Debian 系，Kali 在内） / macOS**（Apple Silicon 主流，Intel 同套免费搭车——本工程不区分架构）；日常命令对应 `.bat` / `sh *.sh`
- Burp Suite Professional **V2026.7.2**（自带 `jre/`，三平台原生包都有；主 jar 名按平台包自动解析——Windows 装 `burpsuite_pro.jar`，Linux/macOS 官方包 `burpsuite.jar`）。**仅此版本**：2026.11.1 已实测不兼容（混淆名全图重排，shadow 类失配，见"已知边界"）
- Python 3.8+，`pip3 install -r requirements.txt`（cryptography、websocket-client）
- Linux 注意：443 是特权端口——云以 sudo 起 root（`atlab.py start` 时密码提示落当前终端，一次）；macOS（10.14+）/Windows 无此限制

## 首次配置（克隆后跑一次）

1. **放置**：把本文件夹放进 Burp 安装目录内（与 `burpsuite_pro.jar` 同级），**文件夹名任意**（克隆成什么名都行）。所有脚本按自身位置定位（`%~dp0`），换机器、换路径、换文件夹名都不用改任何东西。
2. **管理员运行 `setup_env.bat`**（自动 UAC 提权，幂等可重跑）：
   - hosts 写三条：`ai.portswigger.net` / `login.portswigger.com` / `login.portswigger.net` → `::1`
   - CA（`certs/ca.pem`）装入 Windows 用户根库 + 机器根库 + **Burp 自带 JRE 的 cacerts**（JVM 层兜底，管所有 Burp 出站 TLS）
   - Linux/macOS 对应：`sudo sh setup_env.sh`——hosts 双栈（127.0.0.1+::1）；CA 进系统库（Debian 系 `update-ca-certificates`、macOS `security add-trusted-cert`，RHEL 系见脚本内提示）+ 同一条 keytool 进 Burp 自带 JRE 的 cacerts
3. **系统代理注意**：clash / v2ray 等开着系统代理时，WebView 流量会走代理绕过 hosts —— 加 proxy bypass：`*.portswigger.net`、`*.portswigger.com`、`*.internal`（或临时关代理）。

## 启动（日常）

**双击 `start_atlab.bat`** —— 自动拉起三件套：

1. 伪云+桥（`fake_cloud.py`，443 TLS + 9090，已在跑则跳过）
2. 自动绑定守护（`auto_bind.py`，引擎线死了每 10s 自动重新触发 engagement binding —— 重登/断线后自动复活）
3. Burp（patch 前置 classpath）

三件套全部**隐藏窗口启动**——桌面只剩 Burp 一个窗口；组件死活不看控制台，看 `status.bat`（崩溃输出全在 `logs/`）。`restart_bridge.bat` 同样隐藏重启（它自己的窗口是验收 UI，跑完 60s 自验证后自关）。

**关 Burp = 全停**：Burp 正常退出时，`atlab.py burp` 的退出钩子自动杀掉云+守护（`launch_burp_atlab.bat` 只是透传薄壳）——关掉 Burp 后**没有任何后台孤儿进程**。所以重开一律再点 `start_atlab.bat`（直接点 Burp 图标不会带起云）。

然后在 Burp 里：登录 AT（假 OAuth 一键秒过）→ 打开 AT 面板。面板页自动接引擎线（页面直调宿主 binding，几秒内；守护 10s 轮询兜底）。

## Claude Code 接入

本目录自带 `.mcp.json`（`burp-at` → `http://127.0.0.1:9090/sse`）：

- 在本目录下启动 `claude` → 直接可用（54 工具）
- 要在其他工作目录用 → 把 `.mcp.json` 复制过去：**该目录下所有新开的会话都会自动连上**（Linux/macOS：`command` 改 `python3`、路径用正斜杠）
- 注意两点：会话启动那一刻桥必须在跑（桥刚重启过 → `/mcp` 重连即可）；工具调用需要 AT 面板开着（nonce 心跳源）

## 面板页状态含义

AT 面板 = 驱动页仪表盘（每 45s 自刷新）。页面文件在 `web/`（driver.html + driver.css + probe.js + theme.js），伪云磁盘直读——**改文件即部署**，45 秒内自动生效，云不用重启（新增文件路由除外，需 `restart_bridge.bat`）。

- 顶部横幅一句话给结论：`全链正常` / 面板刚开 30 秒内显示中性 `连接中`（链条自动接通，勿关面板）/ 坏了直接给下一步动作（`restart_bridge.bat` / 重连 MCP）
- 四格链路（引擎/nonce/守护/桥）+ 工具调用统计（累计/进行中/最近 5 次成败与耗时）
- 横幅说明此页不能关的原因（nonce 心跳源，关闭 = 工具调用断流）

## 排障（一条命令定位，禁止逐个查进程）

**`status.bat`**（或 `GET http://127.0.0.1:9090/status`）—— 全链一次看清：

| 字段 | 含义 | 异常时 |
|---|---|---|
| 9090 不通 | 云桥本身 | → `restart_bridge.bat` |
| `engine_alive` / `stage` | Burp 引擎线(SSE) | false = 引擎线死（Burp 在跑→打开 AT 面板让守护重绑；Burp 没跑→`start_atlab.bat`） |
| `probe_age` | 驱动页心跳年龄 | >30s = AT 面板/驱动页不在 → 打开 AT 面板 |
| `daemon_age` | 守护心跳年龄 | >30s = 守护死 → `restart_bridge.bat` |
| `nonce_age` | nonce 铸造年龄 | >60s = 工具认证会失败 → 重开 AT 面板 |
| `bridge_clients` | MCP 客户端在线数 | 0 = Claude Code 没连 → `/mcp` 重连 |

**重启守则（对 AI 同样生效）**：

1. 重启云桥/守护**一律 `restart_bridge.bat`**：按端口真实击杀 → 核对端口已释放 → 重启 → 自验证到 `engine_alive=true` 才报成功。手工 taskkill / 起进程后不验证 = "以为重启了"，是最大故障源
2. tools/call 失败的错误信息已自带现场快照与修复动作，按提示走，不要重新排查
3. Burp 不在任何自动重启范围内（强杀丢登录 token）：Burp 问题 → 正常关窗退出 → `start_atlab.bat`

## 手动分步（替代一键）

1. `launch_burp_atlab.bat` — 单独启动 Burp（classpath: patch/ 最前 → Zr2 公钥替换）。
   需要个人附加 JVM 参数（如你自己的加载器）→ 写进同目录 `launch_extra.bat`（已被 .gitignore 排除），启动器存在即自动调用
2. `python fake_cloud.py` — 伪云+桥
3. `python auto_bind.py` — 自动绑定守护（可省略，手动 `analysis/tools/cdp.py` binding 也行）

## 关键协议知识（逆向成果）

深层机理（信任链、传输细节、引擎内部类图、冻结机理、逆向方法论）见 **PRINCIPLES.md**。

- **认证握手**（SSE 响应头，Zch/Zrf/Zi7/Zzx 校验）：
  `X-Burp-Auth-Ns/Sid/Ts/Sig`；Sig = Ed25519 签名
  `material = "burp-ai-handshake-v1" + ZX(请求头 X-Burp-Auth-Nonce 解码16B) + Ns + Sid(UTF8) + Ts(BE int64)`
  官方公钥硬编码在 Zr2（Ed25519 不可伪造）→ classpath shadow 替换 Zr2 = 我们自己的公钥对
- **MCP 信封**：message 字段必须是嵌套 JSON 对象（不是字符串）
- **工具调用认证**：tools/call 的 params._meta 必须带 `hakawai.mcp_nonce`
  nonce 由 burpai.internal 代理对 `/api/v1/sessions/<sid>/...` 请求 mint（Zd6q.mintOrCurrent），
  以 `Portswigger-Burp-Ai-Mcp-Nonce` 头注入转发 —— 面板驱动页轮询该路径采集
- **run_skill_script 脚本下发（已端到端实测 2026-11-29）**：脚本字节经 tools/call 的 `_meta` **扁平点号键**下发（非嵌套）：
  `_meta["code_execution.files"] = {"<resource>": {"encoding": "BASE64", "content": "<base64>"}}`（map 键必须与 `arguments.resource` 完全一致，否则报 `resource '<X>' was not delivered`）、`_meta["code_execution.parameters"] = []`（脚本声明参数表，与 `arguments.parameters` 运行时传参是两回事）。
  键名来源：引擎侧 `@MetaNamespace("code_execution")` 注解 + 前缀过滤器（namespace + "."，剥前缀后反序列化成 CodeExecutionMeta）——嵌套 `{"code_execution": {...}}` 反而不命中；`skill` 参数是纯标签不校验；`hakawai.*` 键不匹配前缀、自动忽略。缺 files 时报 `run_skill_script requires its script bytes inline in the call's _meta.`（Zz3 的 hasInlineScript 前置门）
- **spawn_subtask_agent**：引擎传 childSessionIds（自选）→ 结果 meta 返回 {child_id: nonce}
- 头词表：Burpai-Session-Token / Portswigger-Client-Session-Id / BurpAI-Protocol-Version / Last-Event-ID(SSE续传)
- 方法：session/ready, signal/cancel|pause|resume
- **重连收养**：云重启后 Burp 把消息收进 JVM 里已初始化的旧会话，不再回发 InitializeResult（只在 Burp 启动后首连时发）——收到任意非首包结果即视为会话活着，stage 直接跳 ready，ping 保活不按 stage 门控
- **面板 CSP（burpai.internal 上下文）**：AT 面板 WebView 经 burpai.internal 内嵌代理加载页面，Burp 对面板响应注入 CSP：
  `default-src 'self'; script-src 'self'; style-src 'self'; style-src-elem 'self'; ...; require-trusted-types-for 'script'`
  ——内联 `<style>`、内联 `<script>`、`innerHTML` 赋值**全部被拦**（渲染抛异常还会伪装成 fetch 失败）。驱动页因此：CSS 外链 `/burpai/driver.css`、主题预载脚本外置 `theme.js`、probe.js 渲染全用 `textContent`/`createElement`。给面板写页面前先过这份 CSP，别用任何内联样式/脚本/HTML 拼接

## 目录结构

```
（仓库根，文件夹名任意）/
├── PRINCIPLES.md          ← 原理档案(协议逆向+引擎内部+故障机理, 讲"为什么成立")
├── atlab.py               ← 控制核心(唯一逻辑实现: start/stop/status/restart/setup/burp
│                             六子命令; 平台差异全部内部消化——隐藏脱管/sudo+nohup/os.pathsep)
├── start_atlab.bat        ← 一键启动(云+守护+Burp)——atlab.py start 的薄壳, 下同
├── stop_lab.bat           ← 停全链(云+守护; Burp退出时由 atlab.py burp 退出钩子自动调用, 不留后台孤儿)
├── setup_env.bat          ← 首次配置(hosts+CA, 自动提权, 幂等)
├── restart_bridge.bat     ← 真实重启云桥+守护(按端口击杀+自验证, 治"假重启")
├── status.bat             ← 一条命令看全链哪一环死了(排障唯一入口)
├── launch_burp_atlab.bat  ← 单独启动 Burp(patch classpath; launch_extra 的 sourcing 是唯一留在壳层的事)
├── launch_extra.bat       ← (可选,本地不入库)个人附加 JVM 参数, 存在即被启动器调用
├── *.sh                   ← Linux/macOS 同名薄壳(setup_env/start_atlab/stop_lab/restart_bridge/status/launch_burp_atlab)
├── .mcp.json              ← Claude Code 项目级 MCP 配置(burp-at SSE, 复制到任意工作目录即全目录会话自动连)
├── .gitignore             ← 运行态不入库(logs/ lab_project.burp)
├── .gitattributes         ← 行尾纪律(.bat=CRLF; .sh/.py=LF, Windows 上编辑 Linux 上跑不炸)
├── requirements.txt       ← Python 依赖(cryptography + websocket-client)
├── fake_cloud.py          ← 伪云+桥(443 TLS / 9090 MCP)
├── auto_bind.py           ← 自愈守护(引擎死→重绑, 驱动页死→拉活, 9091 单实例锁)
├── web/                   ← 面板驱动页(driver.html + driver.css + probe.js + theme.js, 磁盘直读, 改文件即部署)
├── lab_project.burp       ← 实验项目(运行数据, 不入库)
├── certs/                 ← CA + TLS 服务器证书(多SAN) + 引擎 Ed25519 私钥(本地实验预生成)
├── lib/slf4j-simple.jar   ← Burp 启动日志依赖
├── patch/burp/agentic/    ← Zr2 公钥替换 shadow 类(.java+.class)
├── analysis/              ← tools/(逆向工具箱: rt单入口+rt_mcp(MCP入口)+jarfind cfr; 调试: Dump* ZZ a(II)池解码 cdp bridge_test parallel_test)
│                             evidence/(javap证据 + 54工具schema捕获 atlab_tools.json)
│                             docs/(官方文档, 纯文本)
└── logs/                  ← 全部运行日志(不入库)
```

## 自愈能力（自动恢复的边界）

Burp 重启 → 正常关窗退出时组件已随退出钩子自动全停（token 存活）→ 再点 `start_atlab.bat` 全链重来（免登录）→ 面板自动恢复 → 引擎线/握手/tools/nonce 全链自动恢复。云重启 → Burp 重连收养旧会话 → 30s 内 ping 结果自证 → stage 自愈 ready。

**冷启动注意**：全新 Burp 进程冷启动后，AT 面板（引擎 MCP 服务）并不会随进程自动出现——需手动打开一次 AT 面板（或恢复上次会话时面板自动还原）。面板未打开时 9090 桥连不上引擎，属已知边界，非自动恢复覆盖范围。

## 已知边界

- **版本硬锁 2026.7.2**：patch shadow 对准的是该版本 `burp.agentic.Zr2` 的类形状（`implements Zsd`、`Zl() → List<Ed25519PublicKeyParameters>`）。2026.11.1 已实测：同名字重排成无关 Record 类（agentic 包 822→1445 个类）——**切勿把本目录放进其他版本的 Burp 安装目录跑 `start_atlab`**（shadow 会顶替错误的类，对应子系统当场 NoSuchMethodError）。要支持新版本 = 完整逆向移植：按 Ed25519 公钥/握手常量锚点重定位公钥类 → 重写重编译 shadow → 重验握手链、SSE 线协议、工具 schema
- **Linux/macOS 侧验证等级**：控制核心 `atlab.py` 三平台同码（仅 Windows/Linux/macOS 小分派点），Windows 全链实弹已覆盖绝大多数逻辑；`*.sh` 薄壳语法级。**真机首跑待做**——待验清单：Burp 安装目录内 `jre/` 布局（`jre/bin/java` 可执行）、AT 面板 DevToolsActivePort 的临时目录 glob、macOS `security add-trusted-cert` 幂等重跑、Linux root 云 sudo 全链（起云密码提示落终端 + nohup 脱离、无终端退出钩子走 `sudo -n fuser` 告警路径）
- token 持久化：正常关窗退出（WM_CLOSE）会存盘，重启免登录；强杀/崩溃则需重新登录（假 OAuth 一键秒过）
- 面板 UI 本身仍是驱动页（协议层全通，UI 渲染层未复刻——对 MCP 驱动无影响）
- 每次引擎重连换新 mcp_session_id（自动 initialize + nonce 10s 内跟上）
- `certs/` 内私钥为本地实验预生成并随仓库发布：仅用于本机伪造场景，勿在生产/外网暴露场景复用
- **异步后台引擎（crawl/audit/crawl_and_audit/fuzz/批量 send）**：**已解决（终局 2026-11-30）**——清除卡住的全局暂停标志后出生的新任务全链全速（同型对照：crawl 48 请求 0 失败 4 秒 finished、Intruder fuzz 2 发全中 200 OK）；故障窗内出生的旧冻结行不可复活（卡发射前状态，反射补发射 `Zvba.Zm()` 亦无效），正常关窗重启即清。曾四层叠加故障，逐层修复：
  ① 伪云缺 `/burp/balance` 探活端点（HEAD 501）→ 伪云补上；
  ② 全局"所有任务暂停"持久化标志（`Zd90.ZGd`）卡 ON（伪造登录时代遗留，断线重连后会复位）→ 反射 `ZV(false)`；
  ③ 引擎请求队列 `Zw3j` 暂停孤儿态（`ZX=false` 零工人，入队件永不执行）→ 反射 `Zx()` 按队列长度补开工人；
  ④ 断线重连后出生任务全冻 = ② 再次卡 true（重连不自动复位）——**复发处置（终版）**：run_custom_script 全堆 BFS 找 `burp.Zl0k`（`Zd90` 实现类）实例，逐个反射调 `ZV(false)` → 新生任务立即复活；已冻旧任务不抢救（状态机卡发射前，无 API 可回拉），重启清。
  反汇编证据：`analysis/evidence/javap/`（24 份：队列族 Zw3j/Ztz6/Zm0e/Zudm/Zb4p + 发射链族 Zvqi/Zvba/Zwbn/Zuuk/Zvjf/Zvpq/Zvp5/Znp 等）
- **update_script**：多行脚本以字面 `\n`（反斜杠+n）到达引擎，需单行 workaround 或经 run_custom_script 的 `source` 正常传多行
- **edit_scan_config**：patch 时会丢 `description` 字段（重建时未回填）
- **脚本沙箱**：`api.scanner()`、`api.burpSuite().version()` 等被引擎侧拦截（burp.Zu0c 抛错），为 PortSwigger 有意限制

## 免责声明

本项目为 Burp Suite 私有协议的逆向研究实验（协议分析、教育用途），请在自有、授权的测试环境中使用；请勿用于未授权测试或对外服务。
