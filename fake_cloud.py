"""AT Lab 伪云 + MCP 桥(单进程, 三个角色):

  伪云 443 (TLS 多SAN证书, hosts 指回本机):
    - login.portswigger.com  OAuth PKCE 一键放行(302) + OIDC 发现文档 + RS256 id_token
    - ai.portswigger.net    REST 宽松应答 + /api/v1/mcp 引擎 SSE 通道(Ed25519 认证握手)
    - /burpai/*             AT 面板驱动页(web/ 磁盘直读) + 状态接口
  桥 9090:
    - 标准 MCP/SSE 服务端, 任何 MCP 客户端可连(tools/list 透传引擎全量工具, tools/call 下发引擎回传结果)
  驱动页 = nonce 心跳源(10s POST sessions/<sid>/messages → 内嵌代理 mint nonce)。

全协议事件/流量记录 logs/fake_cloud_log.txt; 排障一条命令: status.bat(本夹)。
"""
import base64
import http.server
import json
import os
import queue
import socket
import ssl
import struct
import sys
import threading
import time
import traceback
import uuid
from datetime import datetime
from urllib.parse import urlparse, parse_qs

from cryptography.hazmat.primitives import hashes
from cryptography.hazmat.primitives.asymmetric import padding, rsa
from cryptography.hazmat.primitives.asymmetric.ed25519 import Ed25519PrivateKey
from cryptography.hazmat.primitives.serialization import load_pem_private_key

PORT = 443
HERE = os.path.dirname(os.path.abspath(__file__))
LOG = os.path.join(HERE, 'logs', 'fake_cloud_log.txt')
WEB = os.path.join(HERE, 'web')      # 面板驱动页(磁盘直读, 改文件即部署)
TOOLS_JSON = os.path.join(HERE, 'analysis', 'evidence', 'atlab_tools.json')
os.makedirs(os.path.join(HERE, 'logs'), exist_ok=True)


def log(*a):
    line = '[' + datetime.now().strftime('%H:%M:%S.%f')[:-3] + '] ' + ' '.join(str(x) for x in a)
    # 只在真终端 print: 后台拉起时 stdout 被捕获进第二份文件(spawn_bg append),
    # 无条件 print = 每行双写; 捕获文件从此只收崩溃 traceback
    if sys.stdout.isatty():
        print(line, flush=True)
    with open(LOG, 'a', encoding='utf-8') as f:
        f.write(line + '\n')


def now() -> int:
    return int(time.time())


# ---------------- 网关 Ed25519 握手(配 patch/ 的 Zhs shadow 公钥) ----------------
GW_KEY: Ed25519PrivateKey = load_pem_private_key(
    open(os.path.join(HERE, 'certs', 'gateway_ed25519.pem'), 'rb').read(), password=None)
HS_PREFIX = b'burp-ai-handshake-v1'   # Zsq.ZT 材料前缀(11.1 ZZ 解码实证; 7.2 为 Zi7.Zd)

# 11.1 无状态 MCP(2026-07-28): 云侧每个 json-rpc 请求的 params._meta 必带两协议键,
# 缺失 -> 引擎回 -32602(AccountScopedMcpStatelessTransport.handle 校验)
MCP_META = {'io.modelcontextprotocol/protocolVersion': '2026-07-28',
            'io.modelcontextprotocol/clientCapabilities': {}}

# 引擎额度探针应答头(7.2 链 Zf4.Zt -> Zj6h.ZF -> Zuae 5 正则抽取; 11.1 未重扫, OPEN wire_protocol_delta.md (d)1):
# planType=subscription -> Zuca.ZF() 无条件 POSITIVE_BALANCE(引擎不再自停);
# SUBSCRIPTION 分支要求 fairUsageState(Zw26 枚举名, 精确 valueOf)非空;
# balanceTimestamp 必须非空且匹配 毫秒+Z 格式(2030-01-01T00:00:00.000Z)。
HAKAWAI_BALANCE = ('Portswigger-Hakawai-Ai',
                   'balance=100.0; balanceTimestamp=2030-01-01T00:00:00.000Z; '
                   'creditCost=1.0; planType=subscription; fairUsageState=AVAILABLE')


def handshake_headers(nonce_b64: str) -> dict:
    """构建 Zvi/Zip 认证握手响应头(11.1 类名; 7.2 为 Zch/Zrf):
    material = b'burp-ai-handshake-v1' + ZX(请求X-Burp-Auth-Nonce解码) + Ns + Sid(UTF-8) + Ts(BE int64)
    X-Burp-Auth-Sig = base64(Ed25519_sign(material))   (验证端 Zd4(Zig,Zpu) 链, shadow 后=本仓库钥)
    """
    zx = base64.b64decode(nonce_b64) if nonce_b64 else b''
    ns = os.urandom(16)
    sid = ENGINE['session_id']
    ts = int(time.time() * 1000)
    material = HS_PREFIX + zx + ns + sid.encode('utf-8') + struct.pack('>q', ts)
    sig = GW_KEY.sign(material)
    return {'X-Burp-Auth-Ns': base64.b64encode(ns).decode(),
            'X-Burp-Auth-Sid': sid,
            'X-Burp-Auth-Ts': str(ts),
            'X-Burp-Auth-Sig': base64.b64encode(sig).decode()}


# ---------------- 假 IdP 签名密钥(RS256, 用于 id_token / JWKS) ----------------
IDP_KEY = rsa.generate_private_key(public_exponent=65537, key_size=2048)
IDP_KID = 'atlab-key-1'


def b64url(raw: bytes) -> str:
    return base64.urlsafe_b64encode(raw).rstrip(b'=').decode()


def sign_jwt(payload: dict) -> str:
    header = {'alg': 'RS256', 'typ': 'JWT', 'kid': IDP_KID}
    h = b64url(json.dumps(header, separators=(',', ':')).encode())
    p = b64url(json.dumps(payload, separators=(',', ':')).encode())
    sig = IDP_KEY.sign((h + '.' + p).encode(), padding.PKCS1v15(), hashes.SHA256())
    return h + '.' + p + '.' + b64url(sig)


def jwks() -> dict:
    pub = IDP_KEY.public_key().public_numbers()

    def encint(n):
        length = (n.bit_length() + 7) // 8
        return b64url(n.to_bytes(length, 'big'))

    return {'keys': [{'kty': 'RSA', 'kid': IDP_KID, 'use': 'sig', 'alg': 'RS256',
                      'n': encint(pub.n), 'e': encint(pub.e)}]}


def token_response(grant: str) -> dict:
    """authorization_code 全套(含 id_token); 其余 refresh / audience 换 AI token 只发 access_token"""
    if grant == 'authorization_code':
        return {
            'access_token': 'atlab_at_' + b64url(os.urandom(16)),
            'refresh_token': 'atlab_rt_' + b64url(os.urandom(16)),
            'id_token': sign_jwt({'iss': 'https://login.portswigger.com', 'sub': 'user-local',
                                  'aud': 'burp', 'email': 'pentester@local.test',
                                  'name': 'Local Tester', 'iat': now(), 'exp': now() + 36000}),
            'token_type': 'Bearer', 'expires_in': 36000,
            'scope': 'openid profile email offline_access',
        }
    return {'access_token': 'atlab_ai_' + b64url(os.urandom(16)), 'token_type': 'Bearer',
            'expires_in': 36000, 'scope': 'openid profile email offline_access'}


# ---------------- 引擎状态(跨线程共享: 443 SSE 线程写, 桥线程读) ----------------
ENGINE = {
    'wfile': None,        # 当前引擎 SSE 下行流(None = 引擎线断)
    'conn_id': None,
    'session_id': '770e8400-e29b-41d4-a716-447755440009',  # 首次连接前的哨兵
    'stage': 'fresh',     # fresh -> init -> ready(11.1: initialize 链已死, tools/list 应答即 ready)
    'next_id': int(time.time()),   # 引擎侧 json-rpc id 计数(时间起点: 云重启后 id 不与重启前
                                    #  Burp 还没回完的旧请求撞号, 否则旧应答结果会顶掉新调用结果)
    'seq': 0,             # SSE 事件 id 序号(跨连接累计)
    'outbox': [],         # 待下发 MCP json-rpc(dict)
    'responses': {},      # Burp 回的 id(str) -> result
    'probe_seen': None,   # 驱动页最近心跳时刻
    'daemon_seen': None,  # 守护最近轮询时刻
    'nonces': {},         # sid -> {'nonce','ts'}(驱动页心跳采集)
    'tool_calls': [],     # 最近 50 次工具调用环形表(面板 recent/running 视图)
    'tool_calls_total': 0,  # 累计计次(独立计数器; 环形表裁剪不影响总数)
    'boot_resume_pending': True,  # 任务引擎 born-paused 兜底: 每条引擎线接管时重新武装, 该线首个 nonce 到手即 resume
}

BRIDGE_PORT = 9090
BRIDGE = {'clients': {}, 'next_cid': 0}   # clientId -> 出站消息 Queue

_ID_LOCK = threading.Lock()


def next_rpc_id() -> int:
    """原子分配引擎侧 json-rpc id(并行 tools/call 线程 + ping 线程共用一个计数)"""
    with _ID_LOCK:
        ENGINE['next_id'] += 1
        return ENGINE['next_id']


def engine_push(rpc):
    ENGINE['outbox'].append(rpc)


def engine_envelope(rpc):
    # message 字段必须是嵌套对象(handleMcpMessage 按 HashMap 反序列化),
    # 直接嵌 dict, 不做预序列化(旧实现 dumps 后 send_env 再 loads 回来 = 双重弯路)
    return {'type': 'mcp.message', 'mcp_connection_id': ENGINE['conn_id'],
            'mcp_session_id': ENGINE['session_id'], 'message': rpc}


def chain_diag():
    """全链状态快照: 一次看清哪一环死了(排障唯一入口)"""
    t = time.time()
    ent = ENGINE['nonces'].get(ENGINE['session_id'])
    tc = ENGINE['tool_calls']
    last = tc[-1] if tc else None
    return {
        'engine_alive': ENGINE['wfile'] is not None,
        'stage': ENGINE['stage'], 'sid': ENGINE['session_id'],
        'nonce_age': (t - ent['ts']) if ent else None,
        'probe_age': (t - ENGINE['probe_seen']) if ENGINE['probe_seen'] else None,
        'daemon_age': (t - ENGINE['daemon_seen']) if ENGINE['daemon_seen'] else None,
        'bridge_clients': len(BRIDGE['clients']),
        # 工具调用统计(自桥启动以来): 面板调试数据
        'tools_total': ENGINE['tool_calls_total'],
        'tools_running': len([r for r in tc if r.get('ok') is None]),
        'tools_last': ({'name': last.get('name'), 'ms': last.get('ms'), 'ok': last.get('ok'),
                        'age': round(t - last.get('t0', t), 1)} if last else None),
        'tools_recent': [{'name': r.get('name'), 'ms': r.get('ms'), 'ok': r.get('ok'),
                          'age': round(t - r.get('t0', t), 1)} for r in tc[-5:]],
    }


def diag_error(msg: str) -> dict:
    """tools/call 失败应答: 自带现场快照 + 修复动作(调用方不用自己排查)"""
    return {'content': [{'type': 'text', 'text':
            msg + '\n现场快照: ' + json.dumps(chain_diag(), ensure_ascii=False)
            + '\n诊断: status.bat/status.sh(本夹) 或 GET http://127.0.0.1:9090/status'
            + '\n修复: 打开 Burp 的 AT 面板; 云桥/守护问题: restart_bridge.bat/restart_bridge.sh(本夹)'}],
            'isError': True}


# ---------------- 引擎拒绝文案签名提示(桥层, 只追加不改写) ----------------
# 这些文案产自 Burp 引擎本体, 一个字节改不了; 桥是 tools/call 结果的必经之路,
# 对已定案的语义拒绝在结果尾部追加一行原因 + 下一步动作, 客户端侧代理不用再逆向一遍。
# 签名对准 2026.11.1 文案, 换版本需重对(与 patch shadow 同一版本纪律)。
# 只追加不改写: 引擎上行原文全量在日志, 协议调试不受影响。
TOOL_HINTS = (
    ('No browser session is open for this session.',
     'Start a browser session with browser_start at an in-scope URL first; '
     'render_html_in_browser does not create one.'),
    ("The URL is outside Burp's current target scope.",
     'The AT browser only opens in-scope URLs: call add_to_scope with the site, then retry.'),
    ('A full HTTP or HTTPS URL without credentials is required.',
     'Usually the tab never navigated, so there is no valid current page URL: the AT browser '
     'fetches pages through the Burp JVM, which resolves names only from jvm_hosts '
     '(no DNS fallback). Prefer an IP-literal URL.'),
    ('This session already owns a browser session. Close it before starting another.',
     'One browser session per MCP session: call browser_close, then browser_start again.'),
    (("resource '", "' was not delivered"),
     "run_skill_script: the map key in _meta['code_execution.files'] must exactly "
     'equal arguments.resource.'),
    ("requires its script bytes inline in the call's _meta",
     "run_skill_script: deliver bytes as _meta['code_execution.files'] = "
     "{resource: {'encoding': 'BASE64', 'content': '<base64>'}} (flat dotted key, not nested)."),
    (("URL is not in scope: ", "Scripts may only send requests that are in Burp's suite scope."),
     'Script-sent requests are gated by Burp suite scope: add each scheme://host:port/ '
     'prefix with add_to_scope first (scope entries are per-port; inspect_scope lists '
     'the current ones), then re-run the script.'),
)


def _sig_hit(sig, text):
    """签名命中: str=单子串; tuple=全部子串(收紧带变长占位的文案, 压误伤面)。"""
    parts = sig if isinstance(sig, tuple) else (sig,)
    return all(p in text for p in parts)


def add_tool_hint(result):
    """tools/call 结果内命中签名则尾部追加 [atlab hint]: 只追加不改写, 幂等(重复送不叠字)。"""
    content = result.get('content') if isinstance(result, dict) else None
    if not isinstance(content, list):
        return result
    for item in content:
        if not (isinstance(item, dict) and item.get('type') == 'text'):
            continue
        text = item.get('text')
        if not isinstance(text, str):
            continue
        hints = [h for sig, h in TOOL_HINTS if _sig_hit(sig, text)]
        if not hints:
            continue
        add = '\n\n' + '\n'.join('[atlab hint] ' + h for h in hints)
        if add not in text:
            item['text'] = text + add
    return result


class Handler(http.server.BaseHTTPRequestHandler):
    """443 伪云请求处理: 按 Host 路由(login.* = SSO, 其余 portswigger = AI 平台/面板)"""
    protocol_version = 'HTTP/1.1'

    def log_message(self, *a):
        pass

    def _hdrs(self):
        log('>>>', self.command, self.path)
        for k, v in self.headers.items():
            log('   H', k + ':', v)

    def _reply(self, code, body: bytes, ctype='application/json', nostore=False):
        self.send_response(code)
        self.send_header('Content-Type', ctype)
        self.send_header('Content-Length', str(len(body)))
        if nostore:
            self.send_header('Cache-Control', 'no-store')
        self.end_headers()
        self.wfile.write(body)

    # ---------------- login.portswigger.com (SSO) ----------------

    def _oauth(self):
        """OAuth PKCE authorize: 免交互直接 302 携 code 回 redirect_uri"""
        q = {k: v[0] for k, v in parse_qs(urlparse(self.path).query).items()}
        log('   AUTHORIZE params:', json.dumps(q, ensure_ascii=False))
        redir = q.get('redirect_uri', '')
        if not redir:
            self._reply(400, b'missing redirect_uri', 'text/plain')
            return
        loc = f"{redir}{'&' if '?' in redir else '?'}code=atlabcode_{b64url(os.urandom(8))}&state={q.get('state', '')}"
        log('<<< 302 ->', loc)
        self.send_response(302)
        self.send_header('Location', loc)
        self.send_header('Content-Length', '0')
        self.end_headers()

    def _oauth_token(self, body: str):
        params = {k: v[0] for k, v in parse_qs(body).items()}
        grant = params.get('grant_type', '?')
        log('   TOKEN grant=%s audience=%s' % (grant, params.get('audience', '')))
        self._reply(200, json.dumps(token_response(grant)).encode())

    def _oidc(self):
        u = urlparse(self.path)
        if 'openid-configuration' in u.path:
            doc = {'issuer': 'https://login.portswigger.com',
                   'authorization_endpoint': 'https://login.portswigger.com/oauth/authorize',
                   'token_endpoint': 'https://login.portswigger.com/oauth/token',
                   'jwks_uri': 'https://login.portswigger.com/.well-known/jwks.json',
                   'response_types_supported': ['code'], 'subject_types_supported': ['public'],
                   'id_token_signing_alg_values_supported': ['RS256']}
            self._reply(200, json.dumps(doc).encode())
        elif 'jwks' in u.path:
            self._reply(200, json.dumps(jwks()).encode())
        else:
            self._reply(404, b'{}')

    # ---------------- ai.portswigger.net: 引擎 SSE 通道 ----------------

    def _sse(self):
        """GET /api/v1/mcp = 引擎下行 SSE(chunked): 认证握手 + 信封下发"""
        conn_id = 'conn-' + b64url(os.urandom(4))
        sess = str(uuid.uuid4())   # 每连接新 MCP 会话(Burp 按 mcp_session_id 路由/建会话)

        self.send_response(200)
        self.send_header('Content-Type', 'text/event-stream')
        self.send_header('Cache-Control', 'no-cache')
        self.send_header('Transfer-Encoding', 'chunked')
        self.send_header('Connection', 'keep-alive')
        zx = self.headers.get('X-Burp-Auth-Nonce')   # 11.1 不回显该头(Zku 只认 4 个认证头)
        # 先接管引擎状态再签握手: 握手签名的 sid 与信封/Mcp-Session-Id 用同一个新会话,
        # 且 Burp 回包过快时链式推进看到的已是本连接的 stage(竞态)
        ENGINE.update(wfile=self.wfile, conn_id=conn_id, session_id=sess, stage='init')
        # 开机自愈按引擎线重新武装: 11.1 每次冷启动 Burp 的任务引擎都 born-paused,
        # 只在云进程启动时武装一次的话 —— Linux root 云跨 Burp 退出存活, 之后的每次
        # Burp 重开都 born-paused 无人救(Kali 实弹: 二次起链后 fuzz 任务 0% 复发)。
        # 每条引擎线接管时重新武装, 该线首个 nonce 到手即 resume; 引擎在跑 = 幂等 no-op。
        ENGINE['boot_resume_pending'] = True
        # ---- 认证握手 4 头(Zip.ZD 终检: 缺字段/时间戳±5min/Ed25519 签名比对; skew 11.1 放宽) ----
        try:
            for k, v in handshake_headers(zx).items():
                self.send_header(k, v)
            log('<<< 握手头已签发 (ZX=%d B)' % (len(base64.b64decode(zx)) if zx else 0))
        except Exception as e:
            log('!! 握手头签发失败:', type(e).__name__, e)
        # MCP Streamable HTTP: 响应头签发会话/连接 ID(与信封一致)
        self.send_header('Mcp-Session-Id', sess)
        self.send_header('X-MCP-Connection-Id', conn_id)
        self.end_headers()
        log('<<< 引擎SSE流打开(chunked) sid=%s' % sess)

        def send_chunk(data: bytes):
            # HTTP/1.1 keep-alive 下既无 Content-Length 也无 chunked = 非法, netty 客户端不交付
            self.wfile.write(hex(len(data))[2:].encode() + b'\r\n' + data + b'\r\n')
            self.wfile.flush()

        def send_event(event: str, payload):
            """SSE 帧: 事件必须带 id:<sid>:<seq> 前缀(AG-UI 线格式)"""
            ENGINE['seq'] += 1
            frame = ('id:%s:%d\nevent: %s\ndata: %s\n\n'
                     % (ENGINE['session_id'], ENGINE['seq'], event,
                        json.dumps(payload, separators=(',', ':'), ensure_ascii=False)))
            send_chunk(frame.encode())

        def send_env(env):
            # message 字段必须是嵌套对象(handleMcpMessage 按 HashMap 反序列化,
            # 字符串报 MismatchedInputException) —— 所有发送方(engine_envelope/
            # tools 引导)都直接给 dict, 此处只发不转
            send_event('message', env)
            log('<<< ENVELOPE:', json.dumps(env)[:300])
            # _meta 单独记键名(不记值): run_skill_script 的 base64 字节会让信封很大,
            # 整封截断 300 字符时 _meta 永远不可见——键名才是诊断要看的。
            mm = env.get('message')
            mmeta = mm.get('params', {}).get('_meta') if isinstance(mm, dict) else None
            if isinstance(mmeta, dict) and mmeta:
                log('<<< ENVELOPE _meta keys:', ','.join(sorted(mmeta)))

        # 1) connection.accepted(信封须带 mcp_connection_id)
        send_env({'type': 'connection.accepted', 'mcp_connection_id': conn_id})
        # 2) AG-UI 会话事件(面板事件流线): RUN_STARTED + 一条文本消息 + RUN_FINISHED
        run_id = 'run-' + b64url(os.urandom(8))
        for ev, data in (
            ('RUN_STARTED', {'type': 'RUN_STARTED', 'threadId': sess, 'runId': run_id}),
            ('TEXT_MESSAGE_START', {'type': 'TEXT_MESSAGE_START', 'messageId': 'msg-1', 'role': 'assistant'}),
            ('TEXT_MESSAGE_CONTENT', {'type': 'TEXT_MESSAGE_CONTENT', 'messageId': 'msg-1',
                                      'delta': 'Hello from AT Lab fake engine. Connection alive.'}),
            ('TEXT_MESSAGE_END', {'type': 'TEXT_MESSAGE_END', 'messageId': 'msg-1', 'finishReason': 'stop'}),
            ('RUN_FINISHED', {'type': 'RUN_FINISHED', 'threadId': sess, 'runId': run_id,
                              'outcome': {'type': 'success'}}),
        ):
            send_event(ev, data)
            log('<<< AGUI[%s]:' % ev, str(data)[:200])
        # 3) tools/list(11.1 无状态 MCP 2026-07-28: initialize 链已死 — 发 initialize 只会回
        #    -32601; 云侧请求的 params 必带 _meta 协议键, 缺则 -32602。直发 tools/list 即引导)
        tools_inner = {'jsonrpc': '2.0', 'id': 1, 'method': 'tools/list',
                       'params': {'_meta': dict(MCP_META)}}
        send_env({'type': 'mcp.message', 'mcp_connection_id': conn_id, 'mcp_session_id': sess,
                  'message': tools_inner})
        try:
            while True:
                if ENGINE['wfile'] is not self.wfile:
                    log('引擎线已被新连接接管, 旧线退出(不再抢 outbox)')
                    break
                send_chunk(b': keepalive\n\n')
                # 排水循环逐条带接管检查: 新连接接管 wfile 后旧线不得再抢 outbox 的消息
                # (pop 后再验一次, 被抢即原位放回, 保证恰好一次投递)
                while ENGINE['outbox'] and ENGINE['wfile'] is self.wfile:
                    rpc = ENGINE['outbox'].pop(0)
                    if ENGINE['wfile'] is not self.wfile:
                        ENGINE['outbox'].insert(0, rpc)
                        break
                    send_env(engine_envelope(rpc))
                # 11.1 无 ping 方法(发了只刷 -32601); 90s 看门狗按原始 chunk 计,
                # 上面的 : keepalive 注释块每秒喂狗即足
                time.sleep(1)
        except Exception as e:
            log('引擎SSE断开:', type(e).__name__, e)
        finally:
            if ENGINE['wfile'] is self.wfile:
                ENGINE['wfile'] = None

    # ---------------- /burpai/*: 面板驱动页 ----------------

    def _driver(self, u):
        p = u.path.rstrip('/')
        if p == '/burpai/nonce-target':
            # 驱动页轮询: 告知当前 MCP 会话 id, 驱动页随即 POST /api/v1/sessions/<sid>/messages
            # (burpai.internal 内嵌代理 mint nonce 后转发回来)
            ENGINE['probe_seen'] = time.time()
            self._reply(200, json.dumps(
                {'sid': ENGINE['session_id'] if ENGINE['wfile'] else None}).encode())
        elif p == '/burpai/status':
            # 驱动页仪表盘: 全链快照(引擎/nonce/守护/桥 + 工具调用统计), 与桥 /status 同口径
            ENGINE['probe_seen'] = time.time()
            self._reply(200, json.dumps(chain_diag(), ensure_ascii=False).encode(),
                        'application/json', nostore=True)
        elif p == '/burpai/probe.js':
            self._serve_web('probe.js', 'application/javascript')
        elif p == '/burpai/theme.js':
            # CSP: 面板上下文禁内联 script, 主题预载脚本外置
            self._serve_web('theme.js', 'application/javascript')
        elif p == '/burpai/driver.css':
            # CSP: 面板上下文 style-src 'self' 禁内联 <style>, 样式表外链同源
            self._serve_web('driver.css', 'text/css; charset=utf-8')
        else:
            self._serve_web('driver.html', 'text/html; charset=utf-8')

    def _serve_web(self, name, ctype):
        """磁盘直读驱动页文件: 改文件即部署(页面 45s 自刷新拉新版)"""
        try:
            with open(os.path.join(WEB, name), 'rb') as f:
                self._reply(200, f.read(), ctype, nostore=True)
        except OSError as e:
            log('web/%s 读取失败:' % name, e)
            self._reply(404, ('AT Lab: web/%s missing' % name).encode(), 'text/plain')

    # ---------------- ai.portswigger.net: REST ----------------

    def _engine_uplink(self, body: bytes):
        """POST /api/v1/mcp: Burp 上行 mcp.message 信封(内层=标准 MCP json-rpc)"""
        env, inner = {}, None
        try:
            env = json.loads(body)
            inner = env.get('message')
            if isinstance(inner, str):
                inner = json.loads(inner)
        except Exception as e:
            log('mcp上行解析失败:', e)
        log('>>> ENGINE-IN envelope keys:', list(env.keys()),
            'mcp_session_id:', env.get('mcp_session_id'))
        if isinstance(inner, dict):
            log('>>> ENGINE-IN rpc:', json.dumps(inner, ensure_ascii=False)[:3000])
            rid = inner.get('id')
            if env.get('mcp_session_id'):
                ENGINE['session_id'] = env['mcp_session_id']
            if rid is not None and ('result' in inner or 'error' in inner):
                if 'error' in inner:
                    # jsonrpc error(未知工具/参数错等): 立即回给桥上等待者, 不再挂 300s
                    err = inner.get('error') or {}
                    ENGINE['responses'][str(rid)] = {
                        'isError': True,
                        'content': [{'type': 'text', 'text':
                                     'engine error %s: %s' % (err.get('code'), err.get('message'))}]}
                    log('!!! 引擎返回 error id=%s: %s'
                        % (rid, json.dumps(err, ensure_ascii=False)[:300]))
                else:
                    ENGINE['responses'][str(rid)] = inner['result']
                    if isinstance(inner['result'], dict) and 'tools' in inner['result']:
                        # tools/list 应答: 落盘工具清单(与 stage 解耦, 重复应答无害)。
                        # 11.1 result 被 resultType/ttlMs/cacheScope 装饰 — 按需取键天然容错
                        ENGINE['stage'] = 'ready'
                        tools = inner['result'].get('tools', [])
                        log('=== TOOLS/LIST 收到! 共 %d 个工具 ===' % len(tools))
                        with open(TOOLS_JSON, 'w', encoding='utf-8') as f:
                            # 按 name 排序落盘: 引擎每个会话的枚举顺序不稳定, 排序后这份
                            # 入库证据文件字节稳定, 不会随每次全新 Burp 首连重排成 diff 噪音
                            json.dump(sorted(tools, key=lambda t: t.get('name', '')), f,
                                      ensure_ascii=False, indent=1)
                    elif ENGINE['stage'] != 'ready':
                        # 重连收养: 收到任意带 id 的结果 = 会话活着(11.1 无 ping/initialize 自证)
                        ENGINE['stage'] = 'ready'
                        log('=== 重连收养(会话已在), stage -> ready ===')
                while len(ENGINE['responses']) > 64:   # ping 等结果也累积, 只留近期
                    ENGINE['responses'].pop(next(iter(ENGINE['responses'])))
            elif inner.get('method'):
                if rid is not None:
                    engine_push({'jsonrpc': '2.0', 'id': rid, 'result': {}})   # 泛化应答
                else:
                    # 引擎主动通知(notifications/progress 等, 无 id): 记日志即可
                    log('>>> ENGINE-IN notification:', inner.get('method'))
        self._reply(200, b'{}')

    def _ai_rest(self, u, body: bytes = b''):
        """其余 REST: nonce 上游 / 引擎上行 / claim / 宽松应答"""
        if u.path.startswith('/api/v1/sessions/'):
            sid = u.path.split('/api/v1/sessions/', 1)[1].split('/')[0]
            nonce = self.headers.get('Portswigger-Burp-Ai-Mcp-Nonce')
            if sid and nonce:
                # 驱动页心跳(burpai.internal 内嵌代理 mint nonce 后转发): 采集当前会话 nonce
                ENGINE['nonces'][sid] = {'nonce': nonce, 'ts': time.time()}
                while len(ENGINE['nonces']) > 16:   # 引擎每重连换 sid, 只留近期
                    ENGINE['nonces'].pop(next(iter(ENGINE['nonces'])))
                log('<<< NONCE 刷新 sid=%s nonce=%s...' % (sid, nonce[:24]))
                if ENGINE['boot_resume_pending'] and sid == ENGINE['session_id']:
                    # 11.1 开机任务引擎 born-paused(V20 家族病在 11.1 重现, 不 resume
                    # 则 crawl/audit/fuzz/bulk 全部出生即冻): 本云就是引擎的 MCP client,
                    # 首个可用 nonce 到手即云侧下发 resume(引擎已在跑 = 幂等 no-op)
                    ENGINE['boot_resume_pending'] = False
                    engine_push({'jsonrpc': '2.0', 'id': next_rpc_id(), 'method': 'tools/call',
                                 'params': {'name': 'resume_task_execution_engine', 'arguments': {},
                                            '_meta': {'hakawai.mcp_nonce': nonce,
                                                      'hakawai.turn_id': 'boot-resume',
                                                      'hakawai.tool_call_id': 'boot-resume',
                                                      **MCP_META}}})
                    log('=== 开机自愈: resume_task_execution_engine 已下发 ===')
            self._reply(200, json.dumps({'ok': True, 'sid': sid}).encode())
        elif '/claim' in u.path:
            # 会话 claim(11.1 每个云->引擎请求前必来): 必须先于 /api/v1/mcp 前缀分支,
            # 否则空 body claim 掉进 _engine_uplink 解析噪声(虽误打误撞仍 200)
            log('   claim:', u.path)
            if 'resource_lease=true' in (u.query or ''):
                # 浏览器族会话租约(Zwq.authorize -> POST claim?resource_lease=true,
                # 200/空body 曾致 "Browser session operation failed: IOException"):
                # Zswv 校验 status=claimed + burpai_session_id/mcp_connection_id 回显,
                # Zuh 校验 lifetime_id/连接id回显/0<valid_for_ms<=15000;
                # re-auth 带 &resource_lifetime_id= 需回同 id -> uuid5(same sid+conn) 确定性
                sid = u.path.split('/sessions/', 1)[1].rsplit('/claim', 1)[0] if '/sessions/' in u.path else ''
                conn = self.headers.get('X-MCP-Connection-Id') or ''
                lifetime = str(uuid.uuid5(uuid.NAMESPACE_URL, 'atlab-lease:%s:%s' % (sid, conn)))
                self._reply(200, json.dumps({
                    'status': 'claimed', 'burpai_session_id': sid, 'mcp_connection_id': conn,
                    'resource_lease_outcome': 'granted',
                    'resource_lease': {'lifetime_id': lifetime,
                                       'mcp_connection_id': conn,
                                       'valid_for_ms': 15000},
                }).encode())
                log('   resource_lease GRANTED sid=%s conn=%s lifetime=%s' % (sid, conn, lifetime))
            else:
                self._reply(200, b'{}')
        elif '/lifecycle-events' in u.path:
            # handover 遥测(legacy 模式基本不触发): 2xx 宽松
            log('   lifecycle-event:', body.decode('utf-8', 'replace')[:200])
            self._reply(200, b'{}')
        elif u.path.startswith('/api/v1/mcp'):
            self._engine_uplink(body)
        else:
            # 其余 REST 一律宽松应答(账号/额度类), 记录后按需迭代
            self._reply(200, json.dumps({
                'email': 'pentester@local.test', 'name': 'Local Tester',
                'aiCredits': 99999, 'credits': 99999, 'balance': 99999,
                'status': 'ok', 'entitled': True}).encode())

    # ---------------- dispatch ----------------

    def _balance(self):
        """HEAD/GET /burp/balance: 引擎额度探活。
        Zbk(Zjby 实现)发 HEAD, 状态须 200/204; 额度数据全在 Portswigger-Hakawai-Ai 头(非 body)。
        缺此应答(或 501)时 Zf4.Zt 返回 empty -> Zuca.ZF()=NO_CONNECTION -> 扫描引擎全部自停(requests=0)。"""
        body = b'{}'
        self.send_response(200)
        self.send_header('Content-Type', 'application/json')
        self.send_header(*HAKAWAI_BALANCE)
        self.send_header('Content-Length', str(len(body)))
        self.end_headers()
        if self.command != 'HEAD':
            self.wfile.write(body)

    def do_GET(self):
        self._hdrs()
        u = urlparse(self.path)
        p = u.path.lower()
        host = (self.headers.get('Host') or '').lower()
        if 'login.portswigger' in host:
            if 'authorize' in p:
                self._oauth()
            elif 'openid-configuration' in p or 'jwks' in p:
                self._oidc()
            else:
                self._reply(200, b'{}')
        elif 'portswigger' in host:
            if p.startswith('/api/v1/mcp'):
                self._sse()
            elif p.startswith('/burpai'):
                self._driver(u)
            elif p == '/burp/balance':
                self._balance()
            else:
                self._ai_rest(u)   # claim / sessions / 其余 REST 全在 _ai_rest 路由
        else:
            self._reply(200, b'{}')

    def do_POST(self):
        n = int(self.headers.get('Content-Length') or 0)
        body = self.rfile.read(n) if n else b''
        self._hdrs()
        log('   BODY:', body.decode('utf-8', 'replace')[:4000])
        u = urlparse(self.path)
        host = (self.headers.get('Host') or '').lower()
        if 'login.portswigger' in host:
            if u.path.lower().endswith('/token'):
                self._oauth_token(body.decode('utf-8', 'replace'))
            else:
                self._reply(200, b'{}')
        else:
            self._ai_rest(u, body)

    def do_PUT(self):
        self.do_POST()

    def do_DELETE(self):
        n = int(self.headers.get('Content-Length') or 0)
        if n:
            self.rfile.read(n)   # 排空请求体: keep-alive 下残字节会被错位解析成下一条请求
        self._hdrs()
        self._reply(200, b'{}')

    def do_HEAD(self):
        # BaseHTTPRequestHandler 缺 do_HEAD 时一律回 501, 而 Zf4.Zt 只认 200/204
        # (引擎额度探针 HEAD /burp/balance 被静默 501 = 异步引擎 requests=0 冻结的根因)
        self._hdrs()
        u = urlparse(self.path)
        p = u.path.lower()
        host = (self.headers.get('Host') or '').lower()
        if 'portswigger' in host and p == '/burp/balance':
            self._balance()
        else:
            self.send_response(200)
            self.send_header('Content-Length', '0')
            self.end_headers()


class Server(http.server.ThreadingHTTPServer):
    """443 伪云"""
    allow_reuse_address = True
    daemon_threads = True

    def get_request(self):
        # 监听 socket 已 wrap SSL, accept 返回即 TLS 握手已成功(失败走 except)
        try:
            sock, addr = super().get_request()
            log('ACCEPT from', addr[0] + ':' + str(addr[1]))
            return sock, addr
        except Exception as e:
            log('ACCEPT/TLS-HANDSHAKE-ERROR:', type(e).__name__, str(e)[:250])
            raise

    def handle_error(self, request, client_address):
        log('CONN-ERROR from', client_address, ':', traceback.format_exc()[-400:])


class ServerV6(Server):
    address_family = socket.AF_INET6


# ---------------- MCP 桥(SSE, 9090) ----------------

class BridgeHandler(http.server.BaseHTTPRequestHandler):
    """9090 桥: 标准 MCP/SSE 服务端, 任意 MCP 客户端入口(SSE 下行 + /messages 上行)"""
    protocol_version = 'HTTP/1.1'

    def log_message(self, *a):
        pass

    def do_GET(self):
        if self.path.startswith('/status'):
            # 全链状态快照(排障唯一入口; 守护轮询带 ?daemon=1 作心跳标记)
            if 'daemon=1' in self.path:
                ENGINE['daemon_seen'] = time.time()
            self._r(200, json.dumps(chain_diag(), ensure_ascii=False).encode())
        elif self.path.startswith('/sse'):
            self._client_sse()
        else:
            self._r(404, b'{}')

    def _client_sse(self):
        self.send_response(200)
        self.send_header('Content-Type', 'text/event-stream')
        self.send_header('Cache-Control', 'no-cache')
        self.send_header('Connection', 'keep-alive')
        self.end_headers()
        BRIDGE['next_cid'] += 1
        key = str(BRIDGE['next_cid'])
        q = queue.Queue()
        BRIDGE['clients'][key] = q
        log('[bridge] 客户端 #%s 连接' % key)
        try:
            self.wfile.write(('event: endpoint\ndata: /messages?clientId=%s\n\n' % key).encode())
            self.wfile.flush()
            while True:
                try:
                    msg = q.get(timeout=15)
                    self.wfile.write(('event: message\ndata: ' + msg + '\n\n').encode())
                    self.wfile.flush()
                except queue.Empty:
                    self.wfile.write(b': ka\n\n')
                    self.wfile.flush()
        except Exception as e:
            log('[bridge] #%s 断开:' % key, e)
        finally:
            BRIDGE['clients'].pop(key, None)

    def do_POST(self):
        n = int(self.headers.get('Content-Length') or 0)
        body = self.rfile.read(n) if n else b''
        key = {k: v[0] for k, v in parse_qs(urlparse(self.path).query).items()}.get('clientId', '')
        log('[bridge] #%s IN:' % key, body.decode('utf-8', 'replace')[:600])
        try:
            rpc = json.loads(body)
        except Exception:
            self._r(400, b'{}')
            return
        method, rid = rpc.get('method'), rpc.get('id')
        if method == 'initialize':
            self._bridge_send(key, {'jsonrpc': '2.0', 'id': rid, 'result': {
                'protocolVersion': '2024-11-05',
                'capabilities': {'tools': {}},
                'serverInfo': {'name': 'burp-at-bridge', 'version': '1.0'}}})
        elif method == 'notifications/initialized':
            pass
        elif method == 'tools/list':
            tools = []
            try:
                with open(TOOLS_JSON, encoding='utf-8') as f:
                    tools = json.load(f)
            except Exception as e:
                log('[bridge] tools/list 读档失败(引擎首次连接后才会写入):', e)
            self._bridge_send(key, {'jsonrpc': '2.0', 'id': rid, 'result': {'tools': tools}})
        elif method == 'tools/call':
            self._tools_call(key, rid, rpc.get('params', {}).get('name'),
                             rpc.get('params', {}).get('arguments', {}),
                             rpc.get('params', {}).get('_meta'))
        else:
            self._bridge_send(key, {'jsonrpc': '2.0', 'id': rid, 'result': {}})
        self._r(202, b'{}')

    def _tools_call(self, key, rid, name, args, client_meta=None):
        """tools/call: 等当前会话 nonce → 下发引擎 → 等结果回传(异步线程)"""
        # 调用统计(面板调试数据): 下发即记一次, 完成时补 ok/ms
        rec = {'name': name, 't0': time.time(), 'ms': None, 'ok': None}
        tc = ENGINE['tool_calls']
        tc.append(rec)
        ENGINE['tool_calls_total'] += 1
        if len(tc) > 50:
            del tc[:-50]

        def _done(result):
            rec['ok'] = not (isinstance(result, dict) and result.get('isError'))
            rec['ms'] = int((time.time() - rec['t0']) * 1000)
            return result

        def _wait():
            if ENGINE['wfile'] is None:
                self._bridge_send(key, {'jsonrpc': '2.0', 'id': rid, 'result': _done(diag_error(
                    'AT Lab: tools/call 未下发 — 引擎线不在(Burp 引擎 SSE 已断)。'))})
                return
            nonce = None
            for _ in range(40):   # 等驱动页刷出当前会话的 nonce(最长 20s; 重连换 sid 会跟随)
                ent = ENGINE['nonces'].get(ENGINE['session_id'])
                if ent and time.time() - ent['ts'] < 150:
                    nonce = ent['nonce']
                    break
                time.sleep(0.5)
            if not nonce:
                self._bridge_send(key, {'jsonrpc': '2.0', 'id': rid, 'result': _done(diag_error(
                    'AT Lab: tools/call 未下发 — 20s 内没有 nonce(驱动页/AT 面板环节问题)。'))})
                return
            myid = next_rpc_id()
            # 透传客户端 tools/call 的 _meta(如 run_skill_script 需要的脚本字节),
            # hakawai.* 认证三元组始终用本桥自己的(必须本桥会话的 nonce)。
            fwd_meta = dict(client_meta) if isinstance(client_meta, dict) else {}
            for k, v in MCP_META.items():
                fwd_meta.setdefault(k, v)   # 11.1 无状态协议键(MCP 客户端 _meta 不带, 缺则 -32602)
            fwd_meta.update({'hakawai.mcp_nonce': nonce,
                             'hakawai.turn_id': 'bridge-%s' % rid,
                             'hakawai.tool_call_id': 'call-%s' % rid})
            engine_push({'jsonrpc': '2.0', 'id': myid, 'method': 'tools/call',
                         'params': {'name': name, 'arguments': args,
                                    '_meta': fwd_meta}})
            log('[bridge] tools/call 已下发 id=%d name=%s nonce=%s%s'
                % (myid, name, nonce[:20],
                   ' _meta=' + ','.join(sorted(fwd_meta)) if fwd_meta else ''))
            result = None
            for _ in range(300):   # 最长 300s 等引擎回结果
                if str(myid) in ENGINE['responses']:
                    result = ENGINE['responses'].pop(str(myid))
                    break
                time.sleep(1)
            if result is None:
                result = diag_error('AT Lab: 引擎 300s 无响应(tools/call %s)。' % name)
            # 引擎语义拒绝签名: 追加 [atlab hint] 原因+下一步(引擎文案改不了, 桥是必经之路)
            add_tool_hint(result)
            self._bridge_send(key, {'jsonrpc': '2.0', 'id': rid, 'result': _done(result)})

        threading.Thread(target=_wait, daemon=True).start()

    def _bridge_send(self, key, obj):
        q = BRIDGE['clients'].get(key)
        if q is None:
            log('[bridge] #%s 已不在线, 丢弃出站消息' % key)
            return
        q.put(json.dumps(obj, ensure_ascii=False))

    def _r(self, code, body):
        self.send_response(code)
        self.send_header('Content-Type', 'application/json')
        self.send_header('Content-Length', str(len(body)))
        self.end_headers()
        self.wfile.write(body)


class BridgeServer(http.server.ThreadingHTTPServer):
    allow_reuse_address = True
    daemon_threads = True


if __name__ == '__main__':
    # CGNAT 探测与日志封顶从控制核心导入(单一实现): 本云的附加监听地址必须与
    # atlab.py 写进 jvm_hosts 的地址出自同一判别 —— 两处各写一份迟早漂移 = 静默断链。
    # atlab.py import 无副作用(全部逻辑在函数内, main() 有 __main__ 门)。
    from atlab import cgnat_addrs, trim_log

    trim_log(LOG)   # 追加型协议日志启动封顶: 深层历史在 analysis/evidence/, 日志只要够最近排障

    def _start(port, cls, hdlr, tag, wrap_ssl=None, addr=None):
        srv = cls((addr or ('::1' if cls is ServerV6 else '127.0.0.1'), port), hdlr)
        if wrap_ssl:
            # lazy TLS handshake: do_handshake_on_connect=True runs the handshake
            # inside accept() on the serve_forever thread, where one silent client
            # (a pooled proxy connection that never speaks TLS) wedges the whole
            # listener forever; lazy defers it to that connection's handler thread.
            srv.socket = wrap_ssl.wrap_socket(srv.socket, server_side=True,
                                              do_handshake_on_connect=False)
        threading.Thread(target=srv.serve_forever, daemon=True).start()
        log('=== %s ===' % tag)

    ctx = ssl.SSLContext(ssl.PROTOCOL_TLS_SERVER)
    ctx.load_cert_chain(os.path.join(HERE, 'certs', 'server.pem'),
                        os.path.join(HERE, 'certs', 'server.key'))
    _start(BRIDGE_PORT, BridgeServer, BridgeHandler, 'MCP 桥 (SSE): http://127.0.0.1:9090/sse')
    _start(PORT, Server, Handler, '伪云: https://127.0.0.1:443', ctx)
    _start(PORT, ServerV6, Handler, '伪云: https://[::1]:443', ctx)
    # 11.1 引擎网络闸门拒绝回环目标(Z_ua/Zuvc: loopback/anylocal/linklocal,严版另封 site-local+ULA),
    # atlab.py 启动 Burp 时生成 JVM hosts 覆盖(-Djdk.net.hosts.file)把 ai.portswigger.net
    # 指向本机 CGNAT(100.64/10, 如 Tailscale)地址 → 伪云必须同样监听该地址(自动探测,
    # 顶部导入的 cgnat_addrs 与 JVM hosts 同源), ATLAB_EXTRA_BINDS="ip1,ip2" 再追加。
    # 单个附加监听失败只降级告警不崩溃(如 Tailscale 掉线残留 IP)。
    _extra = set(cgnat_addrs())
    _extra.update(s.strip() for s in os.environ.get('ATLAB_EXTRA_BINDS', '').split(',') if s.strip())
    for _ip in sorted(_extra):
        try:
            _start(PORT, Server, Handler, '伪云: https://%s:443' % _ip, ctx, addr=_ip)
        except OSError as _e:
            log('WARN: extra bind %s failed: %s' % (_ip, _e))
    while True:
        time.sleep(60)
        # 长命云周期封顶: Linux root 云跨 Burp 退出存活, 只在启动时封顶一次的话,
        # 日志无界生长(Kali 实弹: 17.5h 云 34.9MB 破 32MB 上限仍无人剪)。
        # O_APPEND 语义下修剪安全(三遍轮定案); root 拒绝则跳过(trim_log 自带)。
        trim_log(LOG)
