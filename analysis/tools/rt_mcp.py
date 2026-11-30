#!/usr/bin/env python3
"""re-toolbox MCP server（stdio，零依赖纯标准库）。

Claude Code 每会话按需拉起、会话结束即死——无常驻、无端口、零守护。
工具实现 = subprocess 包同目录 rt.py（单一事实源）；
initialize 的 instructions 把"逆向一律先走工具箱"的规则注入每个会话。
"""
import json
import os
import subprocess
import sys

RT = os.path.join(os.path.dirname(os.path.abspath(__file__)), 'rt.py')

INSTRUCTIONS = (
    'jar/class/APK 逆向一律先走本工具箱，禁止从零手写解析器（除非说明理由）。'
    '标准工作流：xref/find 定引用者 -> src 快读结构 -> bytecode 定案方法体 -> 对活目标反射验证。'
    '快读用 src（CFR），定案回 bytecode（javap）——反编译器在 finally/synthetic 边角上会错，字节码是唯一权威。'
    'APK/Dex 用 apk（jadx 主场）；jar 场景不用 jadx。'
)

TOOLS = [
    {
        'name': 'xref',
        'description': '谁引用了这个类（jar 常量池 xref）。类名用全限定形式，如 burp.Zvba。',
        'inputSchema': {'type': 'object',
                        'properties': {'class': {'type': 'string'},
                                       'jar': {'type': 'string', 'description': '目标 jar，默认 Burp jar'}},
                        'required': ['class']},
    },
    {
        'name': 'find',
        'description': '原始常量池子串搜索（jarfind 直通）：明文字符串/类名出现在哪些类里。',
        'inputSchema': {'type': 'object',
                        'properties': {'needle': {'type': 'string'},
                                       'jar': {'type': 'string', 'description': '目标 jar，默认 Burp jar'}},
                        'required': ['needle']},
    },
    {
        'name': 'src',
        'description': 'CFR 反编译单类 -> Java 源码（快读；定案用 bytecode——反编译器边角会错）。',
        'inputSchema': {'type': 'object',
                        'properties': {'class': {'type': 'string'},
                                       'jar': {'type': 'string', 'description': '目标 jar，默认 Burp jar'}},
                        'required': ['class']},
    },
    {
        'name': 'bytecode',
        'description': 'javap -c -p 字节码（定案，唯一权威证据）。',
        'inputSchema': {'type': 'object',
                        'properties': {'class': {'type': 'string'},
                                       'jar': {'type': 'string', 'description': '目标 jar，默认 Burp jar'}},
                        'required': ['class']},
    },
    {
        'name': 'apk',
        'description': 'jadx 反编译 APK/Dex 到目录（jadx 主场；jar 场景用 src/bytecode）。',
        'inputSchema': {'type': 'object',
                        'properties': {'file': {'type': 'string'},
                                       'out': {'type': 'string', 'description': '输出目录，默认输入文件同目录 <file>-src'}},
                        'required': ['file']},
    },
]


def send(obj):
    sys.stdout.write(json.dumps(obj) + '\n')
    sys.stdout.flush()


CAP = 100_000   # 输出上限(字符): src/find 全量命中能吐几十万字符,直接淹没调用方上下文


def _cap(s):
    """超限截断: 头 60k + 尾 30k, 中间标注省略量。"""
    if len(s) <= CAP:
        return s
    return (s[:60000]
            + '\n\n[... %d chars omitted: output too large ...]\n\n' % (len(s) - 90000)
            + s[-30000:])


def call_rt(name, args):
    """MCP 工具 -> rt 子命令；返回 (returncode, 输出全文)。
    永不抛异常——一个炸调用不能把 server 拖死（崩了=本会话全工具陪葬）。"""
    jar = args.get('jar')
    try:
        if name == 'xref':
            cmd = [sys.executable, RT, 'xref', args['class']] + ([jar] if jar else [])
        elif name == 'find':
            cmd = [sys.executable, RT, 'find', args['needle']] + ([jar] if jar else [])
        elif name == 'src':
            cmd = [sys.executable, RT, 'src', args['class']] + ([jar] if jar else [])
        elif name == 'bytecode':
            cmd = [sys.executable, RT, 'bc', args['class']] + ([jar] if jar else [])
        elif name == 'apk':
            cmd = [sys.executable, RT, 'apk', args['file']] + ([args['out']] if args.get('out') else [])
        else:
            return None
        r = subprocess.run(cmd, capture_output=True, text=True, encoding='utf-8',
                           errors='replace', timeout=180)
    except KeyError as e:
        return 1, 'missing argument: %s' % e
    except subprocess.TimeoutExpired:
        return 1, 'timeout after 180s: rt %s' % ' '.join(cmd[2:])
    except Exception as e:   # spawn失败/文件挪位/任何意外——server陪葬 = 本会话全工具丢失
        return 1, 'rt failed: %s: %s' % (type(e).__name__, e)
    out = r.stdout + (('\n[stderr]\n' + r.stderr) if r.stderr.strip() else '')
    return r.returncode, _cap(out)


def main():
    # Claude Code 对 stdio MCP 用 UTF-8 收发；Windows 默认 cp936 会把中文入参/出参搞坏
    sys.stdin.reconfigure(encoding='utf-8')
    sys.stdout.reconfigure(encoding='utf-8')
    for line in sys.stdin:
        line = line.strip()
        if not line:
            continue
        try:
            msg = json.loads(line)
        except ValueError:
            continue
        if not isinstance(msg, dict):  # batch 数组等非单帧——协议外, 忽略
            continue
        if 'id' not in msg:            # notification（initialized/cancelled…）—— 静默
            continue
        rid, method = msg['id'], msg.get('method')
        params = msg.get('params') or {}
        if method == 'initialize':
            send({'jsonrpc': '2.0', 'id': rid, 'result': {
                'protocolVersion': params.get('protocolVersion') or '2024-11-05',
                'capabilities': {'tools': {}},
                'serverInfo': {'name': 're-toolbox', 'version': '1.0'},
                'instructions': INSTRUCTIONS}})
        elif method == 'tools/list':
            send({'jsonrpc': '2.0', 'id': rid, 'result': {'tools': TOOLS}})
        elif method == 'tools/call':
            res = call_rt(params.get('name'), params.get('arguments') or {})
            if res is None:
                send({'jsonrpc': '2.0', 'id': rid, 'error': {
                    'code': -32602, 'message': 'unknown tool: %s' % params.get('name')}})
            else:
                rc, out = res
                send({'jsonrpc': '2.0', 'id': rid, 'result': {
                    'content': [{'type': 'text', 'text': out}],
                    'isError': bool(rc)}})
        elif method == 'ping':
            send({'jsonrpc': '2.0', 'id': rid, 'result': {}})
        else:
            send({'jsonrpc': '2.0', 'id': rid, 'error': {
                'code': -32601, 'message': 'unknown method: %s' % method}})


if __name__ == '__main__':
    main()
