# 2026.11.1 移植 — 公钥 shadow 定案与离线验证

日期：2026-11-30。目标：把 at_lab 的 Ed25519 网关公钥 shadow（2026.7.2 的 `Zr2`）移植到 Burp Suite Pro **2026.11.1**。

## 角色对照表（锚点定位，非名字定位）

2026.11.1 混淆名全图重排（agentic 822→1445 类）。按结构锚（`Ed25519PublicKeyParameters` 引用 + Guice 装配 + 字符串混淆形态）定位：

| 角色 | 2026.7.2 | 2026.11.1 | 备注 |
|---|---|---|---|
| 公钥提供接口 | `Zsd` → `Zl()` | `Zig` → `Zj()` | |
| 硬编码官方公钥提供类 | `Zr2 implements Zsd` | **`Zhs implements Zig`** | 同款 `String[] a,b` + `a(int,int)` 解码器；其解码表类 = `Zc6`（旧版=`Zhs`，名字复用注意） |
| per-host Map 提供类（Enterprise DAST 用） | —（无此物） | `Zswj implements Zig` | 新增。`Zdr.ZQ` 构造：`new Zswj(Zxy.ZT(Zswj.ZF), ztku网关URL supplier)`，按 `scheme://authority` 查表 |
| Ed25519 验签原语 | `Zkx.Zb(pubkey,sig,msg)` | `Zpu.Zb(...)` | |
| 验签包装（key 列表+volatile 钉住） | `Zom(Zsd,Zkx)` → `Zf(sig,msg)` | `Zd4(Zig,Zpu)` → `Zq(sig,msg)` | 11.1 增 `Zf()` isPinned 检查（钉住的 key 仍在列表内才先用） |
| SSE 响应握手头状态机 | `Zrf(Ns/Sid/Ts/Sig)` | `Zip(Zr/ZG/ZU/Zt)` | 材料=`Zsq.ZT(nonce16,Ns,Sid,Ts)`；新增 ±5 分钟时间偏移检查（`Zip.Zv`） |
| openSse | `Z_l` | `Zvi` | 每 `ZK()` 手工 `new Zip(...)`；60s 超时 |
| 网络提供器（重连环） | —（等价逻辑在旧 `Z_l` 内） | `Zzw implements McpNetworkProvider` | 退避 5000/60000/30000ms；11.1 新增 `openCandidateSseStream`/`sendHandoverReadiness`/`sendHandoverActivation` |
| Guice 模块引导 | `Zlk`（单模块） | `Zd9` → 条件装配 | **`Zd9.ZI()`: ENTERPRISE_AGENT(DAST)→`Zdr`(Zswj)；普通 Pro→`Zdi`(`new Zhs()`)**。`Zd9` 同时安装 `Zdz`（Zip/Zvi/Zzw 绑定处） |

## 装配判定（为何 shadow `Zhs` 而非 `Zswj`）

```
Zd9.configure():  install Zdl/Zde/Zdq/Zdz/ZI()/Zdk   ← 同一注入器
Zd9.ZI():         return EXECUTION_MODE_ENTERPRISE_AGENT ? new Zdr() : new Zdi();
Zdi.Zb():         @Provides Zig  ->  new Zhs()        ← 普通 Pro 走这条
Zdr.ZQ(Ztku):     @Provides Zig  ->  new Zswj(...)    ← 仅 DAST 代理模式
```

验签链 `Zvi→Zip→Zd4(Zig,Zpu)` 全部活在 `Zd9` 的注入器里（`Zdz` 装订，两种模式共装）→ **普通 Burp Pro 下 `Zd4` 的 key 来自 `Zhs`**。`Zswj` 的 host 表也解出来了（DAST 侧，留档）：`https://enterprise-mcp-bridge.platform-{dev,prod}.portswigger.io`、`https://agent-mcp.portswigger.net`。

## key 格式变化（11.1）

- 7.2：`Zr2.Za(s)` = `Ed25519PublicKeyParameters(base64decode(s), 0)`——32 字节裸钥。
- 11.1：`Zhs.Zt(s)` / `Zswj.Zg(s)` = `Ed25519PublicKeyParameters(decode(s), 12)`——**44 字节 = 12 字节 SPKI DER 前缀（`302a300506032b6570032100`）+ 32 字节裸钥**，且校验长度/前缀/base64 规范形。
- 对 shadow 无影响：绕开字符串层，直接用 32 字节裸钥构参数对象（`Zd4`/`Zpu` 只消费对象）。

## 官方 key 池解码（ZZ 工具实弹）

`Zhs`（普通 Pro 信任的 4 把轮换钥，SPKI base64）：

```
MCowBQYDK2VwAyEA/kYRwdzewbPulcvlgmTppQqrw+IeNXVycWrKPnmlWVk=
MCowBQYDK2VwAyEALJ4SGO5BtmXMqfk0FXm1HvCUO6l5/oJJwIKp0ag/qnQ=
MCowBQYDK2VwAyEAjDWX7JeHhyFKJx/cuZKwg/WOBtuxit+imoh8dQNmVRE=
MCowBQYDK2VwAyEAOzz+n/vLm5ZjXhxjKAcxMYMHpYuqjXacsyrfe7/BomQ=
```

`Zswj`（DAST 用，`agent-mcp.portswigger.net` 与 platform-prod 共钥）：

```
MCowBQYDK2VwAyEASxRe1NdTdYMXRm/Wl4Jr1GhwYAMNzOBDqyNsRbn6Bmo=
MCowBQYDK2VwAyEAlaWmO8/imogYlm37lR3f5We8imgdo57dC1WmdedYKVc=
```

## shadow 与离线验证（全绿）

`patch/burp/agentic/Zhs.java`：`public class Zhs implements Zig`，`Zj()` 返回本仓库钥 `Hz+/W+vgWsDHLMAIE3Cv+RJuw6LMrff0A0CLHw7Lagk=`（certs/gateway_ed25519.pem 对应）。旧 `Zr2.java/.class` 已从 11.1 副本 patch/ 移除（11.1 的 `Zr2` 是无关 Record 类，shadow 它会 NoSuchMethodError）。

离线验证（`check/burp/agentic/ShadowCheck.java`，用 jar 原装 `Zd4`/`Zpu` + shadow `Zhs`，无 Burp 无云）：

```
Zhs.Zj() key count   = 1
pubkey == ATLAB key  = true
Zd4 verify(valid)   = true
Zd4 verify(garbage) = false
Zd4 verify(again)   = true     ← 钉住路径复验
```

## 预上线改动清单（已做）

1. `patch/`：删 7.2 的 `Zr2.java/.class`，编入 `Zhs.java/.class`（javac -cp 11.1 jar）。
2. `atlab.py trust_jre_ca()`：11.1 自带 JRE 的 keytool **拒绝 `-keystore <cacerts 路径>`，要求 `-cacerts` 选项**；改为先 `-cacerts` 后回退 `-keystore`（老 JRE 不认 `-cacerts`）。
3. 11.1 自带 JRE cacerts：已导入 `atlab-ca`（实弹 `trustedCertEntry`）。hosts/系统 CA 沿用 7.2 setup 的系统级配置，不版本绑定。
4. 旧 7.2 格式 `lab_project.burp` 已轮换（11.1 首启生成全新项目文件）。

## 待办（依赖并行报告）

- ~~fake_cloud.py 的 11.1 线协议增量~~ **已完成**：依据 `wire_protocol_delta.md` P0/P1 改毕（无状态 MCP 2026-07-28：删 initialize 链/直发 tools/list 带 `_meta` 协议键、删 30s ping、桥 `_tools_call` `_meta` 注入、claim/lifecycle-events 显式路由先于 `/api/v1/mcp` 分支、stage 机改 tools/list 应答即 ready）。握手层零改动（4 头+材料串同 7.2，skew 放宽 ±5min）。配套 `feature_diff.md`：工具 54→101（browser_login 被 PRODUCT_POLICY/SCAN-6225 压制）、nonce 强制校验（每个 tools/call 必带 `hakawai.mcp_nonce`）、handover 不宣告即走 LegacyConnected 可旁路。
- 端到端实弹：11.1 副本 start_atlab → AT 面板 → 引擎握手 → 9090 桥接管（进行中）。
- README/PRINCIPLES 的版本段落改写（2026.11.1 生效后）。
