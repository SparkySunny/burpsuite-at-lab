"""桥端到端测试: 连 9090 → initialize → tools/list → tools/call
用法: python bridge_test.py [tool_name tool_args_json]
不带参数跑内置电池(encode_decode, ALWAYS_ALLOW 纯本地); 带参数则调用指定工具并
打印完整结果(验证/排障用, 工具参数是 JSON 字符串)。
"""
import json
import sys
import threading
import time
import urllib.request


def sse_lines(resp):
    """极简 SSE 解析器: 返回 (event, data) 元组生成器"""
    ev, buf = None, []
    while True:
        line = resp.readline()
        if not line:
            break
        line = line.decode('utf-8', 'replace').rstrip('\r\n')
        if line == '':
            if buf:
                yield (ev or 'message', '\n'.join(buf))
            ev, buf = None, []
        elif line.startswith('event:'):
            ev = line[6:].strip()
        elif line.startswith('data:'):
            buf.append(line[5:].strip())


def post(url, obj):
    req = urllib.request.Request(url, data=json.dumps(obj).encode(),
                                  headers={'Content-Type': 'application/json'})
    with urllib.request.urlopen(req, timeout=30) as r:
        return r.read()


def main():
    base = 'http://127.0.0.1:9090'
    # 1) SSE
    resp = urllib.request.urlopen(base + '/sse', timeout=300)
    inbox = []
    def reader():
        for e, d in sse_lines(resp):
            inbox.append((time.time(), e, d))
    threading.Thread(target=reader, daemon=True).start()
    # 等 endpoint 事件
    deadline = time.time() + 5
    endpoint = None
    while time.time() < deadline:
        for _, e, d in inbox:
            if e == 'endpoint':
                endpoint = d
        if endpoint:
            break
        time.sleep(0.1)
    if not endpoint:
        print('no endpoint event; inbox=', inbox[:3])
        sys.exit(1)
    post_url = base + endpoint
    print('endpoint:', post_url)

    def wait_result(rid, timeout=40):
        deadline = time.time() + timeout
        while time.time() < deadline:
            for ts, e, d in inbox:
                if e != 'message':
                    continue
                try:
                    m = json.loads(d)
                except Exception:
                    continue
                if m.get('id') == rid:
                    return m
            time.sleep(0.2)
        return None

    # 2) initialize
    post(post_url, {'jsonrpc': '2.0', 'id': 1, 'method': 'initialize',
                    'params': {'protocolVersion': '2024-11-05', 'capabilities': {},
                               'clientInfo': {'name': 'bridge-test', 'version': '0'}}})
    r = wait_result(1)
    print('initialize:', json.dumps(r)[:200] if r else 'TIMEOUT')
    post(post_url, {'jsonrpc': '2.0', 'method': 'notifications/initialized'})

    # 3) tools/list
    post(post_url, {'jsonrpc': '2.0', 'id': 2, 'method': 'tools/list', 'params': {}})
    r = wait_result(2)
    if r:
        tools = r.get('result', {}).get('tools', [])
        print('tools/list:', len(tools), 'tools')
    else:
        print('tools/list TIMEOUT')
        sys.exit(1)

    # 4) tools/call: 无参=内置电池 encode_decode(ALWAYS_ALLOW 纯本地); 有参=指定工具
    if len(sys.argv) >= 3:
        name, args = sys.argv[1], json.loads(sys.argv[2])
    else:
        name, args = 'encode_decode', {'data': 'aGVsbG8gYXQgbGFi',
                                       'encoding': 'base64', 'operation': 'decode'}
    post(post_url, {'jsonrpc': '2.0', 'id': 3, 'method': 'tools/call',
                    'params': {'name': name, 'arguments': args}})
    r = wait_result(3, timeout=120)
    print('tools/call %s:' % name, json.dumps(r, ensure_ascii=False) if r else 'TIMEOUT')


if __name__ == '__main__':
    main()
