# AT Lab 原理（协议与引擎逆向档案）

> 本文件 = 逆向结论的完整档案：Burp AT 云端协议、面板内嵌代理、引擎内部结构、故障机理。
> README 讲"怎么用 / 怎么修"，本文件讲"为什么成立"。
> 内部类名均为 **V2026.7.2 混淆名**，换版本需重对（重生成法见 §10）；反汇编全档 `analysis/evidence/javap/`（24 份）；官方 AT 文档 `analysis/docs/`。

## 1 架构与信任链

官方架构：Burp 进程内一个 MCP server（54 工具），真正的"大脑"是云端 `ai.portswigger.net`（OAuth 登录 + Ed25519 网关签名 + SSE 通道）——本地引擎只执行，决策在云。

本实验用三个替换把它整体本地化：

1. **hosts**：`ai.portswigger.net` / `login.portswigger.com` / `login.portswigger.net` → `::1`，443 由伪云多 SAN TLS 证书接管；
2. **自建 CA**：装入系统用户库 + 机器库 + Burp 自带 JRE 的 cacerts（JVM 层兜底，管引擎全部出站 TLS）；
3. **classpath shadow**：`patch/` 前置一个同名 `burp.agentic.Zr2`（implements Zsd），返回我们的 Ed25519 公钥 → 网关验签必过（classpath 顺序优先，零 jar 字节改动）。

Claude Code 从 9090 桥接入：桥把 `tools/call` 包装成引擎信封下发、回传结果——效果上 Claude Code 就是那颗云端大脑。

## 2 登录：假 OAuth/OIDC

- `authorize`（PKCE）：免交互直接 302 回 `redirect_uri` 携 `code`+`state`——面板上一键"登录"。
- `token`：`authorization_code` 发全套（access+refresh+id_token）；id_token 由**每次启动现生成的 RSA（RS256）**签名，JWKS 同源现编——WebView 全链信任。其余 grant（refresh / audience 换 AI token）只发 access_token——引擎侧要的只是这个。

## 3 引擎线：认证握手与 SSE 信封

- `GET /api/v1/mcp` = 引擎下行 SSE。响应回显 `X-Burp-Auth-Nonce` 并签发四头：
  `material = "burp-ai-handshake-v1" ‖ ZX(请求 nonce b64 解码) ‖ Ns(16B) ‖ Sid(UTF-8) ‖ Ts(毫秒 BE int64)`
  `X-Burp-Auth-Sig = base64(Ed25519_sign(material))`。
  验证链 Zch/Zrf/Zi7/Zzx：缺字段 / 时间戳 ±30s / 签名比对，任一失败断线。公钥硬编码于 `burp.agentic.Zr2` → §1 的 shadow 替换。
- 传输细节：SSE 事件 id 必须是 `<sid>:<seq>`（AG-UI 线格式）；HTTP/1.1 keep-alive 下必须手工 chunked 帧（既无 Content-Length 又无 chunked = netty 客户端不交付）。
- 开线次序：`connection.accepted`（信封带 mcp_connection_id）→ AG-UI 会话事件（RUN_STARTED / TEXT_MESSAGE_* / RUN_FINISHED，面板事件流线）→ `initialize`。
- 下行信封 `{type:"mcp.message", mcp_connection_id, mcp_session_id, message:<嵌套 JSON 对象>}`——message 必须是**对象**不是字符串（按 HashMap 反序列化，字符串直接 MismatchedInputException）。上行 `POST /api/v1/mcp`，按 `mcp_session_id` 路由收养。
- **重连收养**：InitializeResult 只在 Burp 启动后首连回发；此后重连，Burp 把消息收进已初始化的旧会话 → 收到任意非首包结果即视为会话活着，**ping 保活不按 stage 门控**（门控 = 断流）。
- 伪云重启后引擎侧 json-rpc id 从时间起点续编——不与重启前还没答完的旧请求撞号（否则旧 ping 结果会顶掉新工具调用结果）。

## 4 工具认证：nonce 环与脚本字节下发

- `tools/call` 的 `params._meta.hakawai.mcp_nonce` 必须有效。nonce 不是引擎发的：`burpai.internal` 内嵌代理对 `/api/v1/sessions/<sid>/*` 的请求现 mint（`Zd6q.mintOrCurrent`），以 `Portswigger-Burp-Ai-Mcp-Nonce` 头注入转发。
- 驱动页 = nonce 心跳源：每 10s `POST sessions/<sid>/messages` → 内嵌代理 mint → 伪云采集入库 → 桥下发 tools/call 时带上。**面板关闭 = nonce 断流 = 工具认证全停**（"勿关闭本页"的机理）。
- `run_skill_script` 脚本字节走 `_meta` **扁平点号键**：`code_execution.files` / `code_execution.parameters`。引擎侧 `@MetaNamespace("code_execution")` 注解 + 前缀过滤器（剥前缀后反序列化成 CodeExecutionMeta）——嵌套写法不命中，`hakawai.*` 自动忽略，缺 files 被 Zz3 的 hasInlineScript 前置门拒绝。
- `spawn_subtask_agent`：childSessionIds 由云自选，结果 meta 返回 `{child_id: nonce}` 供子会话续命。

## 5 面板：burpai.internal 内嵌代理与 CSP

- 面板 WebView 的全部请求经内嵌代理，响应被注入 CSP：`default-src 'self' + require-trusted-types-for 'script'` → 内联 `<style>`/`<script>`/`innerHTML` 全被拦，**渲染抛异常还会伪装成 fetch 失败** → 给面板写页面只能外链同源 css/js + 纯 DOM API（textContent/createElement）。
- 宿主注入 `window.__burpHostEngagementBinding(uuid)` = engagement 绑定入口；错误页也有此函数 → 判活必须按 `document.title === 'AT Lab Driver'` 驱动页标记。
- CDP 永远可达：`DevToolsActivePort` 落在 `%TEMP%\burp*.tmp\` → 守护 auto_bind.py 经 CDP 做 binding / 死页导航（驱动页开页时也页面直调宿主 binding 自绑，不等守护轮询）。

## 6 引擎额度探活：HEAD /burp/balance

引擎启动异步任务前探额度（Zbk 发 HEAD，状态只认 200/204），数据全在响应头 `Portswigger-Hakawai-Ai`：
`balance=…; balanceTimestamp=<毫秒+Z>; creditCost=…; planType=subscription; fairUsageState=AVAILABLE`
`planType=subscription` → 引擎不再按余额自停（Zuca.ZF 无条件判有额度，SUBSCRIPTION 分支要求 fairUsageState 非空、balanceTimestamp 匹配毫秒+Z 格式）。缺此端点（或 501）→ Zf4.Zt 空 → 引擎判 NO_CONNECTION → **异步引擎全体 requests=0**（同步单发不走此判定，不受影响）。

## 7 异步任务引擎内部

### 7.1 任务对象图（Zwbn.ZA 装配工厂，每任务一套）

| 部件 | 类（混淆名） | 职责 |
|---|---|---|
| 任务上下文 | `Zvba` | 聚合一切；池挂在 `Zvif`（ZZ 挂 / Zg 摘） |
| 状态对象 | `Zna` 接口 / `Zeol` 基态 / `Zeoo` / `Zlnp`… | id/名/host/错误/**isPaused=ZO**（setter `ZTL`）/耗时 |
| 资源管理 | `Zeug` | 余额探活（§6）+ 资源三段迁移 ZN/ZS/Zb |
| 请求客户端 | `Zm0e` | `ZS()` 提交前有 ZL() 暂停门 |
| 队列门面/工人池 | `Ztz6` / `Zw3j` | `request-queue-N`；按队列现长孵工人 |
| 迁移守卫 | `Zuuk` | `Zb` 压住/放行状态迁移；装饰 Zmm4 工作引擎（`Zxc_`×2） |
| 每任务事件总线 | `Zvp5`（基类 `Zvpq`） | topic 白名单 + 订阅者优先级 + 按各订阅者自己的 Executor 派发 |
| 任务管理器 | `Znp` | `Zq` 册（id→记录）；`Z_`/`ZY` 注册注销、`Zo`/`ZO` = pauseAll/resumeAll |
| 全局暂停 | `Zd90` 接口 / `Zl0k` 实现 | 属性存储持久化；`ZGd()` 读 / `ZV(bool)` 写 |
| 10 秒泵 | `Zvjf` | tick = `Zsyf.Zt()`（全局工作泵）+ `Zeug.Zx()`（资源刷新）；`Zjaw.ZF` 事件关停 |
| 工作引擎注册 | `Zu2v` / `Zbuh` | `Zu(buh)` 全局注册 / `ZM` 注销 |
| 进度器 | `Zeq6` | % = 全部完成 ? 100 : 已完成×100/总数 |
| 任务视图 | `Zvqi` 基类 / `Zvq0` = Intruder | UI + resume（`Zm()` 仅对 isPaused 生效） |

**装配 ≠ 发射**：工厂只装配、注册、挂池，不发射。

### 7.2 发射链

- **发射 = `Zvba.Zm()`**：`Zvp5.Zj()`[= `Znp.Z_(state)` 注册] + `Zuuk.Zr()`[放行迁移] + publish(`Zjaw.ZZ`) + publish(`Zjaw.Zd`)。
- **反发射 = `Zvba.Zq()`**：`Zvp5.ZT()`[= `Znp.ZY(state)` 注销] + `Zuuk.Zh()`[压住迁移]。守卫旗标 `Zuuk.Zb`：true = 压住（Zq 跑过而 Zm 没跟 = 发射被吞），false = 放行或默认。
- 视图层（Zvqi）的 `Zm()` = resume，三道门（暂停 pending 闩 → `Zvba.ZC()` = state.isPaused → 异步预检或直接发射）——**只对 isPaused 的任务生效**，对"从未启动"的任务静默返回是合法行为；`ZN()` 在未暂停时走反发射路（别捅）。
- 全局暂停链：pauseAllTasks（`Znp.Zo`）= `ZV(true)` + 逐任务 `ZTL(true)` + 发事件；resumeAllTasks（`Znp.ZO`）**要求 `ZGd()==true` 才干活**，否则 no-op。

### 7.3 请求管线

任务工作 → `Zm0e.ZS`（提交前暂停门）→ `Ztz6.ZF`（队列门面：腿派发 + 直投兜底）→ `Zw3j` 工人池（`Zx()` 只按当前队列长度孵工人；工人 20s 短命 poll，超时/毒丸即死；队列构造器默认接收态）。
同步 send_request 不走此管线——队列冻结时单发仍活，这是冻结判别的依据。

### 7.4 事件总线派发

`Zvpq.ZG` 扇出：topic 白名单校验（未知 topic 拒绝）→ 订阅者按优先级排序 → **经各订阅者自己的 Executor 异步派发**（异常死在 executor 线程 = 静默吞点）。`Zjaw` = 全局 topic 注册表（active-work-available / passive-work-available / task-modified / task-reached-max-time / task-deleted 等；`ZU`/`Zi` 两 topic 触发任务管理器注销/注册副作用，Zvp5.ZG 特判）。

## 8 异步引擎冻结机理与终版处置

史上四层叠加故障（全解，按发现序）：

1. 伪云缺 `/burp/balance` → 引擎判断线自停 → 补端点（§6）；
2. `Zd90.ZGd` 全局暂停卡 ON（伪造登录时代遗留）→ 反射 `ZV(false)`；
3. `Zw3j` 工人池暂停孤儿态（ZX=false 零工人，入队件永不执行）→ 反射 `Zx()` 补孵；
4. 断线重连后 `ZGd` 再次卡 true → **此后出生的异步任务全部冻结**（装配完成、发射前的门全关）。

**终版复发处置**：断线重连后新生 crawl/audit/fuzz/bulk 全冻时 → run_custom_script 全堆 BFS 找 `burp.Zl0k` 实例，逐个反射调 `ZV(false)` → 新生任务立即满速。

**旧冻结行不抢救**：故障窗内出生的任务卡在发射前状态，反射补发射 `Zvba.Zm()` 亦无效（状态机已过不回）；重启即清，不影响新任务。

活读判读：冻结时先读 `Zw3j` 五字段（空队列+零工人 = 上游断，与队列自病区分）；再读 `Zvba.ZI.Zb`（发射被吞判别）；任务有两册（Dashboard 显示层 / `Znp.Zq` 引擎层），显示分裂 ≠ 引擎态。

## 9 脚本沙箱边界与活读铁律

- run_custom_script：Montoya API 全量可用；`api.scanner()` / `api.burpSuite().version()` 等被引擎侧 `burp.Zu0c` 显式拦截（官方有意限制）；imports 仅限 `burp.api.montoya.*` + `java.*`（无第三方库）；工具入参禁带 description 字段。
- update_script 下发多行脚本会把换行字面化（`\n` 变反斜杠+n）→ 多行走 run_custom_script 的 source。
- 反射活读铁律：全堆 BFS 必须**剪枝**——primitive 字段 `field.get()` 每次装箱出新对象 → IdentityHashMap 认作新身份 → 无限繁殖扫满超时 + MCP 调用转后台**结果被吞**。剪法 = 跳过 primitive 字段 + 跳过 Number/Boolean/Character 实例；重要读数必须精简到秒回，否则结果不可靠。
- `GET /api/v1/mcp` 任意路径 = SSE 无限流，curl 误打会接管引擎槽——测试永远别打。
- crawl 的 scope 按 URL 前缀精确匹配（http/https 不同）；fuzz_request 打无参 GET 要先 set_query_param 建位置。

## 10 逆向工具链（分析路径重生成）

- **rt.py（analysis/tools/，单入口）**：`rt xref/find/src/bc/apk <目标> [jar]`——工具箱统一入口（jar 省略 = Burp jar）；`rt_mcp.py` = 同一工具箱的 stdio MCP 形态（initialize 注入"逆向一律先走工具箱"规则，每会话按需拉起即死）。工具箱细则见 `analysis/tools/README.md`
- javap：内置 jre 是 jlink 最小运行时**无 javap** → 用系统 JDK：`javap -c -p -cp <Burp安装目录>/burpsuite_pro.jar burp.<类>`
- jarfind.py（analysis/tools/）：类常量池 UTF8 子串搜索 = 引用关系 xref（引用类必带被引用类名 UTF8）
- CFR（analysis/tools/cfr.jar，Java 反编译器）：`jar xf <burp安装目录>/burpsuite_pro.jar burp/<类>.class` 抽单类 → `java -jar cfr.jar burp/<类>.class` 直接吐 Java 源码（混淆名保留，控制流一眼清）。快读用 CFR，定案回 javap（反编译器在 finally/synthetic 边角上会错，字节码才是权威）
- 分析流程：xref 定引用者 → CFR 快读结构 → javap 定案方法体 → run_custom_script 反射活读验证（§9 剪枝铁律）
