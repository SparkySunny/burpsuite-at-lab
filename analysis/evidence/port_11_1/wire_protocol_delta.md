# Burp 2026.11.1 AT 引擎线协议增量 — fake_cloud.py 改造依据

日期：2026-11-30。范围：`burpsuite_pro.jar` (2026.11.1) 中 AT 引擎连云所需的**服务端线协议**全量要求，与 7.2 at_lab 现行 fake_cloud.py 的差分。方法：CFR 0.152 反编译 + ZZ 串池解码（7.2 tools 的 ZZ，-cp 用 Windows 路径）+ javap 常量定位。引用类均出自 11.1 jar；反编译产物在 `analysis/evidence/cfr_2026_11_1/burp/agentic/` 与 `analysis/evidence/port_11_1/cfr_new/burp/ai/sdk/`。

---

## (a) 连接生命周期（11.1 全链叙事）

1. **装配**：`Zd9.ZI()` → 普通 Pro 走 `Zdi`。`Zdi.Zs(Zjqm, @Zx("burpAi") Zn3o, Zve6)` 构造连接配置 `Zhz`：
   - base URL 来自 `Zjqm.Zds()`，由 `burp.Zox7` 静态提供 → 解码为 **`https://ai.portswigger.net`**（见附录 A1）。为空则 `Zhz.ZF(...)`（三 URL 全空 = 不连）。
   - `Zhz.ZR(base, supplier)`：`sseUrl = postUrl = base + "api/v1/mcp"`（自动补 `/`），`claimUrlTemplate = sseUrl + "/sessions/{burpai_session_id}/claim"`。
   - headerSupplier = `BurpAIAuth.bearer(...).mcpHeaderSupplier()`：**每请求带 `Portswigger-Burp-Ai-Token: <activation token>`（来自 "burpAi" 命名配置，空值会在构造时抛 IllegalArgumentException）+ `Authorization: Bearer <jwt>`**（OAuth 存储 `Zve6.Ze(Z_3t.Zc())`；可用 sysprop `burpai.mcp.bearer` / 环境变量 `BURPAI_MCP_BEARER` 覆盖 —— `Zdi.ZL()`）。
   - `Zs_.ZP` 用 builder 建 `AccountScopedMcpSseHub`（`analysis/evidence/port_11_1/cfr_new/.../AccountScopedMcpSseHub.java`）。
2. **SSE GET**（`AccountScopedMcpSseHub.connect()` → `Zzw.openSseStream` → `Zvi.ZK`）：
   - 请求头：`Accept: text/event-stream`、`Cache-Control: no-cache`、`X-Burp-Auth-Nonce: base64(16B 随机)`（`Zvi.ZK` 三对 ZT 头 + `Zip.Zj()`）、hub 追加 `X-MCP-Capabilities: connection-handover-v1[,mcp-2026-07-28]`（`transportCapabilities()`，MessageHandler 为 stateless transport 时带第二项）、`X-MCP-Connection-Mode: active`、可选 `Burpai-Engagement-Id`，再加 auth 基础头两条。60s 内必须等到响应头（`Zvi` 60000ms）。
   - **响应握手 4 头**（`Zku.ZL` 逐行喂 `Zip` setter；`Zip.ZD()` 终检）：`X-Burp-Auth-Ns`（base64，正则 `[A-Za-z0-9+/]{22,}={0,2}`）、`X-Burp-Auth-Sid`（任意串）、`X-Burp-Auth-Ts`（epoch 毫秒 long）、`X-Burp-Auth-Sig`（base64，正则 `[A-Za-z0-9+/]{86}==` 即 64B Ed25519）。四者缺一即 `Incomplete handshake`；**|Ts - now| ≤ 5 分钟**（`Zip.Zv = 5min`，比 7.2 更宽）。签名材料 = `b"burp-ai-handshake-v1" || nonce16 || b64d(Ns) || Sid(UTF-8) || int64_be(Ts)`（`Zsq.ZT`，前缀同 7.2，附录 A2），Ed25519 验签走 `Zd4(Zig,Zpu)` → shadow 后即本仓库钥。
3. **连接接纳**：SSE 首个 `event: message` 信封必须是 `{"type":"connection.accepted","mcp_connection_id":...}`；可选 `negotiated_capabilities` 含 `"connection-handover-v1"` 才开启 handover 模式（`hasHandoverCapability`），**不携带 → LegacyConnected = 7.2 等价重连语义（推荐）**。旧 `Mcp-Session-Id`/`X-MCP-Connection-Id` 响应头 hub 不读（信封才是权威），无害可留。
4. **MCP 协议换代（最大变化）**：引擎注册的是 `AccountScopedMcpStatelessTransport`（`Zn2.Zv:145-147` 构建+`register()`），**协议版本 `2026-07-28`、无 initialize/initialized 握手**。云侧下发的每个 json-rpc 请求必须带 `params._meta = {"io.modelcontextprotocol/protocolVersion":"2026-07-28","io.modelcontextprotocol/clientCapabilities":{...}}`，否则 -32602（`handle()`）。方法集：`tools/list|tools/call|resources/list|resources/templates/list|resources/read|prompts/list|prompts/get|completion/complete` + 新 **`server/discover`**（返回 supportedVersions/capabilities/serverInfo）。响应 result 会被引擎装饰：`resultType:"complete"` 恒加，非 tools/call 再加 `ttlMs:0`+`cacheScope:"private"`（`protocolResult`）。
5. **会话 claim**：引擎收到每个请求先 `POST {claimUrl}`（body 为**空串**、头 `X-MCP-Connection-Id`+`Content-Type: application/json`），2xx 即认领（`claimSessionOn`→`claimSessionOnceOn`；0/502/503/504 重试 5 次）。claim 路径与 7.2 **完全一致**（7.2 日志实证 `/api/v1/mcp/sessions/<sid>/claim`）。
6. **上行**：引擎应答/通知经 `POST /api/v1/mcp`（`postForSession`）：body = `{"type":"mcp.message","mcp_connection_id":...,"mcp_session_id":...,"message":<raw json>}`（`McpEnvelope.AccountScoped.RawMcpMessage`，@JsonRawValue → message 呈嵌套对象），头 `Content-Type`/`MCP-Session-Id`/`X-MCP-Connection-Id`+auth。状态语义：2xx 即可；**409 → 引擎自行 re-claim 后重发**；**403 且 body 含 `Connection not owned by account` → 连接回收重连**；0/502/503/504 重试。长任务期间可 POST `notifications/progress`（无 id，桥侧应忽略/仅记日志）。
7. **保活与重连**：90s 无**任意原始 chunk** 即回收（`DEFAULT_IDLE_TIMEOUT`，`markInbound` 在行解析前——**keepalive 注释块即可喂狗**，7.2 同款）。重连退避 500ms→30s jitter 0.5 无限次；legacy 模式下断流→整链重连（新 GET/新 nonce/新握手/新 connection.accepted），hub 对已 claim 会话自动 re-claim（`reclaimSessions`），`onConnectionReset` 清旧调用。**信封 `connection.closed` + `reason:"replaced"` 会让引擎终死（不再重连）并弹“另一实例已连接”警告——伪云永远不要发**；`reason:"draining"` 仅 handover 模式有意义。
8. **handover 模式（可选，不推荐伪云启用）**：`rotate()` → 候选 SSE（`X-MCP-Connection-Mode: candidate`）→ 等 `connection.accepted`（须带 `connection_mode:"candidate"`+`active_connection_id`=当前 id）→ `POST {sseUrl去尾斜}/connections/{candidateId}/readiness` body `{"mcp_session_ids":[...]}` → `POST .../connections/{candidateId}/activate` body `{"activation_id":uuid,"expected_active_connection_id":...,"mcp_session_ids":[...]}` → 200 `{"activation_id":...,"active_connection_id":...,"draining_connection_id":...,"outcome":"ACTIVATED"|"ALREADY_ACTIVATED"}`（`performRotation`/`validateActivationResult`）。遥测：handover 生命周期事件 POST `{sseUrl}/connections/{connId}/lifecycle-events` body `{"event","outcome","reason","elapsed_ms","correlation_id"?}`（`Zbv`），失败仅 warn。
9. **其它 REST**：`Zgv7` 会 `PUT {gatewayUrl}/api/v1/engagements`（body `{"source_key":...,"pen_test_id"?,"lookup_pen_test":true}`，头 Bearer + Portswigger-Burp-Ai-Token）——engage 注册，伪云宽松 200 即可（现行兜底已覆盖）。

## (b) 服务端逐端点要求表

| # | 端点（Host=ai.portswigger.net 除注明） | 请求 | 服务端必须 |
|---|---|---|---|
| 1 | `GET /api/v1/mcp`（SSE） | 见 (a)2 全套头 | 200 + `text/event-stream`；握手 4 头（(a)2）；首事件 `connection.accepted`（含 `mcp_connection_id`；**不带** `negotiated_capabilities`）；此后 `event: message` 信封下发 mcp.message（message 为嵌套对象）；keepalive 注释块喂 90s 看门狗；60s 内出响应头 |
| 2 | `POST /api/v1/mcp`（引擎上行） | 信封 body（(a)6） | 2xx 即可（200 `{}`）；禁 409/403-mismatch；403 带特定 body 触发重连、409 触发 re-claim 重试——伪云一律不回 |
| 3 | `POST /api/v1/mcp/sessions/{sid}/claim` | 空 body，头 `X-MCP-Connection-Id` | 2xx（每个云→引擎请求前都会来一次；7.2 同路径） |
| 4 | `POST /api/v1/mcp/connections/{id}/readiness` + `/activate` | handover 专属 | 未协商 handover 则永不出现；出现时按 (a)8 应答 |
| 5 | `POST /api/v1/mcp/connections/{id}/lifecycle-events` | handover 遥测 | 2xx 宽松（legacy 模式基本不触发；失败仅 warn） |
| 6 | `PUT /api/v1/engagements` | engage 注册 | 2xx 宽松（现行兜底已覆盖） |
| 7 | `login.portswigger.com` OAuth/OIDC | PKCE | 与 7.2 无差（fake_cloud 现行实现不动） |
| 8 | `HEAD /burp/balance` 等额度/账号 REST | 7.2 机制 | **OPEN**（见 (d)1） |

## (c) fake_cloud.py 差分改造清单（P0 = 不改链路不通）

**P0**
1. `_sse()`：**删除 initialize 链**（`init_inner` protocolVersion `2025-11-25`、`notifications/initialized` 推进）。改为连接接纳后直接下发 `tools/list`，其 `params` 必须带：
   `'_meta': {'io.modelcontextprotocol/protocolVersion': '2026-07-28', 'io.modelcontextprotocol/clientCapabilities': {}}`。
   无此 _meta → 引擎回 -32602；发 initialize → -32601（`initialize` 已不在 11.1 方法集）。
2. `_sse()` ping 环：**删 30s MCP `ping`**（11.1 无 ping 方法，只会刷 -32601 噪声）。90s 看门狗由现有 1s `: keepalive` 注释块喂数（`markInbound` 按 chunk 计），无需 MCP 层保活。可选：以 `server/discover` 作为连通自证探针（新方法，返回 supportedVersions）。
3. `_engine_uplink()`：stage 机更新——`rid==1 InitializeResult` 分支永不触发；改为 **tools/list 应答（id==2 或首个带 result.tools 的应答）→ 写 TOOLS_JSON + stage='ready'**；其余任意带 id 的 result → ready（重连收养判定，替代旧“ping 结果自证”）。
4. `BridgeHandler._tools_call()`：**`fwd_meta` 注入协议必备键**（现只补 hakawai 三元组；Claude Code 客户端 _meta 不会带）：
   `fwd_meta.setdefault('io.modelcontextprotocol/protocolVersion', '2026-07-28')`、`fwd_meta.setdefault('io.modelcontextprotocol/clientCapabilities', {})`——否则每个 tools/call → -32602。
5. `_sse()` AG-UI 五事件（RUN_STARTED 等）：11.1 hub 对非 `message` 事件仅 debug 忽略。保留无害；可删减噪声。

**P1**
6. `_ai_rest()`：在 `startswith('/api/v1/mcp')` **之前**加显式 claim 路由：`POST /api/v1/mcp/sessions/<sid>/claim` → 直接 200 `{}`（11.1 每请求前必 claim，现状会掉进 `_engine_uplink` 空 body 解析噪声——虽仍回 200 误打误撞能用）。
7. `_sse()` 握手：维持 4 头 + 材料不变（11.1 同前缀/同构造，仅 skew 放宽到 ±5min；Ns=16B→24 字符带 == 恰好满足 `[A-Za-z0-9+/]{22,}={0,2}`，Sig 88 字符满足 `{86}==`）。`X-Burp-Auth-Nonce` 回显头可删（11.1 不读）。
8. `connection.accepted` 信封：**继续不带 `negotiated_capabilities`**（→ LegacyConnected，重连语义=7.2；启用 handover 需实现 readiness/activate/lifecycle-events 全套，没必要）。
9. 引擎应答解析：容错 result 里新增的 `resultType`/`ttlMs`/`cacheScope` 键（现行按需取键已天然容错）；`notifications/progress`（无 id）入 `_engine_uplink` 现走 `rid is not None` 判否 → 静默 200，建议加一行日志。

**P2**
10. `/api/v1/mcp/connections/<id>/lifecycle-events` 显式 200 路由（现行兜底已覆盖）。
11. `server/discover` 探针（可选的连通性诊断）。
12. 握手头里 `Mcp-Session-Id`/`X-MCP-Connection-Id` 响应头保留或删（11.1 不读，纯冗余）。

## (d) OPEN QUESTIONS（未定案，勿按其实现）

1. **额度探针**：7.2 的 `HEAD /burp/balance` + `Portswigger-Hakawai-Ai` 头机制在 11.1 未重新定位（旧链 Zf4→Zjby→Zuca 未重扫）。伪云保留现答；若实弹出现异步引擎 requests=0 冻结同款症状，再按 7.2 方法重扫 11.1 的 Z 字名。
2. **面板/nonce 通道**：`/api/v1/sessions/<sid>/messages` + `Portswigger-Burp-Ai-Mcp-Nonce`（驱动页心跳，burpai.internal 应用层）11.1 未反编译。桥的 `_tools_call` 等 nonce 逻辑依赖它，实弹验证；若 AT 面板侧换协议，症状是 tools/call 卡“20s 无 nonce”。
3. **`burpAi` activation token 供给链**：11.1 `BurpAIAuth.bearer(...)` 对空 activation token 直接抛异常（7.2 同构，且 7.2 at_lab 实证在跑→登录后设置已有值）。其写入方未追。若 11.1 首启引擎死 + 日志 `activationToken must not be blank`，去找 "burpAi" 命名设置的 writer。旁路：sysprop `burpai.mcp.bearer`/env `BURPAI_MCP_BEARER` 只覆盖 JWT 不覆盖 activation token。
4. **响应头喂入路径**：`Zku` 按行吃响应头（`Zvi.ZT.Zo(zip2)` → `Zku::new`），Burp 内部 HTTP 客户端把 SSE GET 的响应头逐行回调的结构与 7.2 等价（伪云现行“GET 响应带 4 头”即命中）；未逐类反编译内部 header 事件线，置信度=结构等价推理。
5. **engage 时序**：PUT /api/v1/engagements 与连接建立/驱动页的先后依赖未完整展开；现行伪云全兜底 200，预期无感。

---

## 附录 A：解码实录（可复算）

**A1 base URL（burp.Zox7）**：静态串 `"vud\x02cL`1`y\\`\x19=jrg\x1bw\x11*l/~\x17d"`（20 字符），key = `42 ^ switch(i%7)`，switch={0:52,1:43,2:58,3:88,4:58,5:92,6:101}，逐字符 XOR → `https://ai.portswigger.net`。python 一行可复算。

**A2 握手材料前缀（burp.agentic.Zsq）**：静态串 `"t4ieM~i;)z{\x04lhw*~8\x16."`（20 字符），key = `53 ^ switch(i%7)`，switch={0:35,1:116,2:46,3:32,4:85,5:42,6:53} → `burp-ai-handshake-v1`。材料拼装 `Zsq.ZT`：`Zo || nonce16 || Ns_raw || Sid_utf8 || int64_be(Ts)`。

**A3 ZZ 池解码值**（命令形如 `java -cp 'E:\tools\BurpSuite V2026.7.2\at_lab\analysis\tools;E:\tools\BurpSuite V2026.11.1\burpsuite_pro.jar' ZZ burp.agentic.<Class> N M ...`）：
- `Zvi`（SSE GET 头+日志）：`6397,-11177`=Accept；`6387,-28849`=text/event-stream；`6386,14180`=Cache-Control；`6392,-4694`=no-cache；`6398,-20772`=**X-Burp-Auth-Nonce**。
- `Zs1`（响应握手头名+校验正则）：`26245,-15627`=**X-Burp-Auth-Ns** / `[A-Za-z0-9+/]{22,}={0,2}`；`26241,-23670`=**X-Burp-Auth-Sid** / `.+`；`26243,-19354`=**X-Burp-Auth-Ts** / `-?\d+`；`26246,2722`=**X-Burp-Auth-Sig** / `[A-Za-z0-9+/]{86}==`。
- `Zip`（校验文案）：`8266,-18361`=Gateway signature verification failed；`8270,-23606`=Incomplete handshake: missing required authentication fields；`8271,11051`+`8268,-4111`+`8269,27934`=clock skew 消息三段；`Zip.Zv = 5min`。
- `Zhz`（URL 拼装）：`-31514,6382`=api/v1/mcp；`-31515,25242`=`/sessions/{burpai_session_id}/claim`；`-31519,3705`=/reverse-sse/（DAST 用）；`-31517,28744`=/responses。
- `Zdi`（bearer 覆盖）：`16642,17857`=burpai.mcp.bearer（sysprop）；`16643,-24329`=BURPAI_MCP_BEARER（env）；`16640/16641`=连接被替换告警文案。
- `Zzw`（网络提供器池）：`-23675,13309`=X-MCP-Capabilities；`-23677,-26504`=connection-handover-v1；`-23669,5952`=application/json；`-23671,23264`=connection.closed；`-23670,23198`=reason；`-23665,-26284`=replaced；`-23673,26332`=draining；`-23651,-28087`=application_unresponsive。
- `Zgv7`（engage 注册）：`9080,-676`=/api/v1/engagements；`9087,31263`=source_key；`9086,-30971`=pen_test_id；`9075,-29003`=lookup_pen_test；`9083,17806`=Portswigger-Burp-Ai-Token。
- `Zbv`（遥测）：`7818,12028`=/connections/；`7823,-24567`=/lifecycle-events；`7814,-23194`=event；`7816,24827`=outcome；`7815,-24182`=reason；`7820,-6247`=elapsed_ms；`7813,6897`=correlation_id。

**A4 关键类档案**：`AccountScopedMcpSseHub.java`（1175 行，hub 全逻辑）、`AccountScopedMcpStatelessTransport.java`（308 行，2026-07-28 无状态协议）、`McpEnvelope.java`（信封 record）、`BurpAIAuth.java`（auth 头）、`SseEventParser/SseLineBuffer`（SSE 解析）在 `port_11_1/cfr_new/burp/ai/sdk/`；`Zvi/Zip/Zku/Zs1/Zsq/Zzw/Zhz/Zdi/Zn2/Zs_/Zxr/Zbv/Zgv7/Zox7` 在 `analysis/evidence/cfr_2026_11_1/`；javap 常量 dump 在 `port_11_1/javap/`。

**A5 7.2 对照实证**：7.2 at_lab 日志含 `POST /api/v1/mcp/sessions/<uuid>/claim` → claim 路径两版一致；7.2 SDK 已有 `BurpAIAuth.bearer` 同构（activation token 非空要求非新增）；7.2 hub 已有 90s idle watchdog。差异主轴 = initialize 会话协议（7.2 `AccountScopedMcpMultiSessionTransportProvider` 处理 `initialize`）→ 11.1 无状态 2026-07-28（`AccountScopedMcpStatelessTransport`，`server/discover`/`_meta` 强制/resultType 装饰），及新增 handover 子系统（信封协商可不开）。
