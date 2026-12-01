# 2026.7.2 → 2026.11.1 功能差分报告（MCP 引擎侧）

日期：2026-11-30。范围：`burpsuite_pro.jar` 内 burp.agentic / burp.ai.sdk / burp.agentic.tool(args) 的**引擎侧功能面**（与 shadow_port.md 的信任链移植互补；线级报文字段属 wire_protocol_delta.md 范畴）。所有结论均由 jar 实弹取证：运行时枚举（check/ToolDump.java → check/tool_dump.txt）、CFR/javap 反编译（cfr_new/ cfr_old/ cfr_flags/）、ZZ 池解码。纯重构（变量名、控制流等价重写）不计。

## 0. 结论摘要

| 维度 | 7.2 | 11.1 | 差分 |
|---|---|---|---|
| MCP 工具注册表 | 54 个（明文串数组） | **102 个**（`McpBurpTool` 枚举，builder 模式） | +48 新增、0 删除、0 改名 |
| 其中 Pro 可用 | 54 | **101**（唯一例外 `browser_login` 被 PRODUCT_POLICY 压制，SCAN-6225） | **+47 个新工具对 at_lab 直接可用** |
| 每次 tools/call 鉴权 | 无 | **`_meta.hakawai.mcp_nonce` 强制校验**（Pro 下开启） | 假云不实现 nonce → 全部工具调用被拒 |
| 工具元数据 | 无 | ProductAvailability / BurpProduct{PRO,DAST} / ToolGroup 8 组 / ExecutionContract / Withholding(JIRA) | 新框架 |
| 传输族 | MultiSessionTransportProvider 家族 | **AccountScopedMcpStatelessTransport + 连接交接（handover）子系统** | 重写 |
| 单实例语义 | — | **一会话仅一 Burp 实例**，后来者踢掉前者（UI 警告） | 新 |

## 1. 工具注册表差分（核心交付）

注册表本体 = `burp.agentic.tool.McpBurpTool` 枚举（7.2 为同名明文 String[]）。运行时枚举证据：`check/tool_dump.txt`（id / PRO / DAST / groups / withholding 全列）。

**扫描边界声明（差集已闭，无未对区段）**：旧侧 = atlab_tools.json 全部 54 名单值（7.2 实线捕获基线）；新侧 = `McpBurpTool.values()` 运行时全量 102 枚举（脚本穷举，非抽样）。两侧均为全量集合，diff 无未扫 jar 区段。toolargs 侧同法：旧 102 / 新 173 类名集合差，+71、0 删除，同样闭区间。

- **0 个删除、0 个改名**：7.2 基线 54 工具（atlab_tools.json）全部保留，id 不变。
- **+48 新枚举**；其中 47 个 Pro 可用（`browser_login` 为唯一 DAST-only，见下）。

### +47 个 Pro 可用新工具（按功能族）

| 族 | 工具 | ToolGroup |
|---|---|---|
| **浏览器控制**（新能力面最大） | browser_start / browser_navigate / browser_allow_origin / browser_inspect / browser_interact / browser_script / browser_capture / browser_close / render_html_in_browser | VULNERABILITY_TESTING、FINDING_VALIDATION(render_html) |
| **BCheck 生命周期** | create_bcheck / edit_bcheck / delete_bcheck / list_bchecks | VULNERABILITY_TESTING |
| **Issue 生命周期扩展** | add_issue_evidence / verify_issue / mark_issue_inconclusive / collect_issue_data_for_reporting | FINDING_VALIDATION |
| **监视器（watch）** | watch / stop_watch / list_watches / list_watch_items | APPLICATION_EXPLORATION |
| **WebSockets** | list_websocket_messages / send_websocket_message | VULNERABILITY_TESTING |
| **定向测试** | test_authorization_matrix / test_race_condition / check_reflection / scan_reflections / assess_test_coverage / find_response_outliers | 各测试组 |
| **提取/结构化** | extract_html_tables / extract_page_structure / extract_routes / list_parameters / transform | APPLICATION_EXPLORATION 等 |
| **站点地图** | get_sitemap_tree | APPLICATION_EXPLORATION |
| **任务引擎自省/控制** | inspect_task_execution_engine / pause_task_execution_engine / resume_task_execution_engine / cancel_scan_task | 引擎相关组 |
| **工作流** | run_http_workflow / complete_pentest / summarize_attack_surface | VULNERABILITY_TESTING / FINDING_VALIDATION / ATTACK_SURFACE_PRIORITIZATION |
| **学院（Academy）** | list_academy_labs / list_academy_learning_paths / inspect_academy_learning_path / launch_academy_lab | LEARNING |
| **能力清单** | list_capability_groups | INTERNAL（非发现组） |

- `spawn_subtask_agent`：保留（INTERNAL / Pro-only），但语义扩展——见 §2.1 nonce 铸造。
- `browser_login`：注册表内存在、DAST 可用，**Pro 侧被 `Withholding[reason=PRODUCT_POLICY, ticket=SCAN-6225]` 压制**（ProductAvailability.withholdingFrom(PRO)）。at_lab（普通 Pro）不可用。

### 新元数据机制（`burp.agentic.tool.*`，全新）

- `ProductAvailability.declare(name, availableIn, withheld)`：每个工具对每个 BurpProduct 恰好声明一次（可用或压制，二选一，违反即 IllegalStateException）。
- `BurpProduct` = {PRO, DAST}；`ToolGroup` 8 值（SCOPE_AND_SETUP / APPLICATION_EXPLORATION / ATTACK_SURFACE_PRIORITIZATION / VULNERABILITY_TESTING / FINDING_VALIDATION / ADVANCED_CUSTOM_SCRIPTS / LEARNING / INTERNAL=非发现）。
- `Withholding(WithholdingReason, JIRA ticket)`：压制原因+工单号，当前只见 PRODUCT_POLICY/SCAN-6225。
- `ExecutionContract(Lifecycle, Requirement)` + `TaskStatus`：长任务/同步窗口的执行契约（`longRunning`/`hasSyncWindow` 消费于 Zhk#Zg 分派）。
- `BrowserSessionTool` / `SessionBoundTool` / `SessionResourceAuthority(+Lease)`：浏览器/会话资源租约模型。
- `ToolResult$Image/$Success/$TextContent`：**工具结果可含图像**（browser_capture/render_html 类的载体）。

### toolargs 差分

- 类数 102 → 173（**+71、0 删除**），全部服务于上表新工具（Browser*Args 家族、各测试/提取 Args、辅助枚举如 BrowserAction/RaceSuccessCondition/RouteKind 等）。
- **`CodeExecutionArgs` / `CodeExecutionMeta` / `MetaNamespace` 成员签名逐字比对无变化**（javap md5 相等）→ code_execution 协议未动。
- 新增 `SpawnMintArgs` / `SpawnNonceMinterResult`（toolresults）：spawn_subtask_agent 的 nonce 铸造载荷（§2.1）。

## 2. 新机制逐节（原"feature flags"实为 Pro 模块 `Zdi` 的 @Named 绑定/组件，非配置开关）

### 2.1 agenticAiTurnNonceEnforced —— **对 at_lab 最关键**

- 取值：`Zdi#ZV() = Zmpx.Zz()`，而 `Zmpx#Zz()` 无条件 `return true` → **11.1 Pro 强制开启**。
- 校验点：`Zhk#lambda$invoke$0`（每次 tools/call）→ `Zhk#Zr(sessionId, callToolRequest)` → `Zs83#Zb(sessionId, nonce)`。
  - `_meta` 键（Zof 池解码）：**`hakawai.mcp_nonce`**（nonce）、`hakawai.turn_id`（turn）、`hakawai.tool_call_id`（调用 id）。
  - 无 nonce / 校验失败 → 拒绝执行，报文（ZZ 解码）："This request could not be authenticated and was not executed. The session may have been interrupted — please retry."；日志 "MCP tool call refused: nonce not authenticated tool={} sessionIdPresent={} noncePresent={}"。
- nonce 存储：`burp.Zs83`（per-session `ConcurrentHashMap<String,List<Zj0s>>`，SHA-256 摘要比对、定期过期清理 `Zw()`、随机 33 字节 base64url 铸造 `ZH()`、取现/铸造 `Z_()`）。
- 铸造来源两条：
  1. **子会话**：`Zna implements AiTool<SpawnMintArgs, SpawnNonceMinterResult>`（`@AiToolMetadata(SPAWN_SUBTASK_AGENT)`）——spawn_subtask_agent 收 `childSessionIds[]`，逐个 `Zs83.ZH(childSessionId)` 铸 nonce，**经结果 `_meta.hakawai.mcp_nonce_response`（map: childSessionId→nonce）返还云侧**，子代理用它作自己的 `hakawai.mcp_nonce`。
  2. **主会话**：`Zdi#ZS` 把 `zs83::ZH` 作为铸造 supplier 注入引擎核心 `Zs6r`（`new Zs6r(zzw, zjqm::Zds, taskCompletionDrainer, zs83::ZH)`）。主会话 nonce 在引擎侧铸造后如何上送云侧（哪个 SSE 事件字段）→ **OPEN QUESTION**（归 wire_protocol_delta.md）。
- 相关姊妹开关 `agenticAiTaskCallbackContextRequired`：**Pro 下 `Zdi#ZF() = false`**（DAST 才 true）。开启时 tools/call 需带 `_meta["com.portswigger.hakawai/task-callback"].sessionId`（Zuk#ZS 提取）；Pro 不要求，但 `_meta` 缺失且工具为 longRunning/syncWindow 时的拒绝路径存在（Zhk#Zc）。
- **at_lab 影响：假云发出的每个 tools/call 必须携带有效 `hakawai.mcp_nonce`，否则 102 个工具全军覆没；spawn 子代理流程须回读 `hakawai.mcp_nonce_response`。**

### 2.2 mcpConnectionReplacementNotifier —— 单实例会话

`Zdi#Zr` → `Zni` = `() -> SwingUtilities.invokeLater(警告)`。ZZ 解码全文："**Burp AT** — Another Burp instance has connected to this Burp AT session. Burp AT runs in one instance per session, so it is no longer active in this instance."。配套：`AccountScopedMcpSseHub` 收到 `TerminationReason.REPLACED` → 发 `connection.closed{reason:"replaced"}` 终止事件。**at_lab 意义：两会话并发接管同一引擎槽会显式踢前一个**（与 V12"测试误打=接管引擎槽"教训同源，11.1 起行为产品化）。

### 2.3 mcpBearerOverride / gatewayBearerSupplier —— 凭据通道

- `Zdi#ZL()`：override 仅当 `Ztbk.Zz == true` 才查 **sysprop `burpai.mcp.bearer`** 与 **env `BURPAI_MCP_BEARER`**；`Ztbk` 是构建期常量类，**正式版 `Zz = false` → 该通道是死代码**（内部构建专用）。留档：不改字节码则不可用作 at_lab 后门。
- `gatewayBearerSupplier`（`Zdi#Zq/#lambda$gatewayBearerSupplier$0`）：默认取 `Zve6.Ze(Z_3t.Zc()).orElse("")`（云凭据存储的 bearer）→ `BurpAIAuth.bearer(supplier, burpAiToken)`，mcpHeaderSupplier() 生成出站头。

### 2.4 reverseSseConfig / taskCompletionDrainer

- `Zdi#Zs`：按 `Zjqm.Zds()`（engagement URL）有无可切换两种 `Zhz`（反 SSE 配置）：有 URL → `Zhz.ZR(url, headerSupplier)`；无 → `Zhz.ZF(headerSupplier)`。头供应商均落 `BurpAIAuth.mcpHeaderSupplier()`。
- `Zdi#ZS`：`taskCompletionDrainer` = 同一 auth 头供应商，喂给 `Zs6r`（任务完成时回投云侧的通道带凭据）。`Zvv`（引擎外壳）以同步窗口 20 构造。

### 2.5 toolboxConnectionReconciler / 其他

- `toolboxConnectionReconciler`：@Named ScheduledExecutorService + `Zp0 implements Zyr`（连接调和器，start/stop/生命周期）。**该绑定仅出现在 DAST 模块 `Zdr`**；Pro 模块 `Zdi#Ze` 的 Zyr 清单只有 `Zn2`（引擎侧 MCP server 装配，见 §3）与 `Zha`（bench 状态转储器）。
- `Zha`：`ZI() = (Ztbk.Zz || Ztbk.Zg) && env…` —— **正式构建两常量皆 false，不激活**；激活时向 `BURPAI_BENCH_STATE_DIR` 写 `.state-*.json`（POSIX 权限原子写）。内部基准设施，与本移植无关。

## 3. SDK / 线协议 spec 差分（burp.ai.sdk + burpai）

结构差分（cfr_old vs cfr_new 文件集）：

- **删除**：`AccountScopedMcpMultiSessionTransportProvider` / `AccountScopedMcpTransport(Provider)` / `PersistentTransportDecorator`（7.2 多会话传输族整体退役）。
- **新增**：`ActivationRequest` / `ActivationResult` / `ConnectionHandoverManager` / `ConnectionHandoverState`（Preparing/Verifying/Connecting/Accepted/Active/Draining/Reclaiming/Closed/**LegacyConnected**）/ `HandoverLifecycleEvent` / `HandoverTelemetrySink` / `AccountScopedMcpStatelessTransport`。
- 共同 23 类中实质变化者（其余含 Methods/RequestParams/BurpAISchema/SseEvent 均无字段级变化，BurpAISchema 差异为 CFR 变量名噪声）：
  - **`BurpAIHttpHeaders`**：保留头新增 `X-MCP-Capabilities`、`X-MCP-Connection-Mode`。
  - **`McpEnvelope`**：能力串 `connection-handover-v1`；close 理由新增 `draining`、`application_unresponsive`；**`ConnectionAccepted` 增字段 `negotiated_capabilities` / `connection_mode` / `active_connection_id`**（保留 2 参兼容构造器）。
  - **`SseConnection`**：新增 `completion()` 与 `TerminationReason`{EOF, READ_ERROR, DRAINING, REPLACED, LOCAL_CLOSE, APPLICATION_UNRESPONSIVE}。
  - **`McpNetworkProvider`**：新增 `openCandidateSseStream` / `sendHandoverReadiness` / `sendHandoverActivation`（默认 Unsupported——实现类 `Zzw` 才有真身，含 5000/60000/30000ms 退避）。
  - **`AccountScopedMcpSseHub`**（599 行差分）：`implements ConnectionHandoverManager`；候选连接/排水（draining）连接池、handover 状态机、遥测 Sink、`RETRYABLE_TRANSPORT_STATUS` 增 `0`、REPLACED→connection.closed、轮换 `rotate()` 退避重试。
- 兼容性判读：**云侧不宣告 `connection-handover-v1` 能力 → hub 走 LegacyConnected 旧路**（ConnectionAccepted 2 参构造即为此留）。假云维持 7.2 行为可不动线协议握手部分；新头/新事件为可选升级面。
- 引擎侧装配（`Zn2`）：`JacksonMcpJsonMapper` + `McpStatelessAsyncServer` + `AccountScopedMcpStatelessTransport` + SSE hub；`Zn2#Zx()` 返回 `Mono<ActivationResult>`（activation 触发点）。**Burp 内嵌了官方 io.modelcontextprotocol Java SDK（jackson3）**。

## 4. 对 at_lab 使用者的意义（合并结论）

1. **接管后可用工具面 54 → 101**：浏览器九件套、BCheck 全生命周期、watch、WebSocket、授权矩阵/竞态/反射扫描、结构化提取、任务引擎自省、HTTP workflow、complete_pentest 等。9090 桥侧需同步扩工具表。
2. **假云必须实现 nonce 通道**（§2.1），这是 11.1 移植的最大新增负担；不实现则所有工具调用被"not authenticated"拒绝。
3. **handover 全家可暂不实现**：不宣告 `connection-handover-v1` 即走 LegacyConnected；将来要做高可用轮换再启用 openCandidateSseStream/handover 端点。
4. 单实例会话语义产品化（§2.2）：测试误连同槽现在有明确 UI 警告+connection.closed(replaced)，排障更直观。
5. `browser_login` 在 Pro 被 PRODUCT_POLICY 压制（SCAN-6225），勿在 at_lab 工具表里期待它。
6. `burpai.mcp.bearer` / `BURPAI_MCP_BEARER` override 在正式构建为死代码，不可作为注入面。

## 5. OPEN QUESTION（移交 wire_protocol_delta.md）

- 主会话 nonce 的上送载体：`Zs6r` 内 `zs83::ZH` 铸造后经哪个 SSE 事件/字段到达云侧（SseEvent 词汇表全量比对未在本报告重做；池化串仅 Zof 三键，无明文 wire 字段）。
- `hakawai.turn_id` / `hakawai.tool_call_id` 是否参与校验（Zhk#Zr 仅验 nonce；turn_id/tool_call_id 疑似仅遥测/关联）。
- Zn2#Zx activation 流（sendHandoverActivation 的 body 形态）在 LegacyConnected 路径下是否完全旁路。
- ToolResult$Image 的 JSON 载荷形态（browser_capture 结果如何序列化到 MCP CallToolResult）。

## 6. 取证索引

- `check/ToolDump.java` + `check/tool_dump.txt`：102 工具运行时全量（id/PRO/DAST/groups/withholding）。
- `check/old54.txt` + `check/added_pro.txt`：基线与增量差分。
- `cfr_flags/`：Zdi/Zhk/Zna/Zof/Zuk/Zp0/Zn2/Zha/Zyr/Zs83(+burp/) 反编译。
- `cfr_new/` `cfr_old/`：spec 类双版对照（Agent 交接件，本报告直接引用）。
- ZZ 池解码实录：hakawai.mcp_nonce / hakawai.mcp_nonce_response / burpai.mcp.bearer / BURPAI_MCP_BEARER / BURPAI_BENCH_STATE_DIR / 替换警告全文 / 拒绝报文全文。
