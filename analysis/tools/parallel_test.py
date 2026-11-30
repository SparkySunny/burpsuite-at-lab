"""桥并发回归测: 4 个并行 tools/call 必须各拿各的结果(引擎侧 id 分配竞态验证)。
用法: python parallel_test.py   —— PASS = 并发调用无串号
"""
import base64
import json
import threading
import time
import urllib.request

BASE = 'http://127.0.0.1:9090'
MARK = 'para-%02d'
got = {}


def sse_reader(cid_box, done):
    r = urllib.request.urlopen(BASE + '/sse', timeout=360)
    endpoint_seen = False
    for raw in r:
        line = raw.decode().strip()
        if not endpoint_seen and line.startswith('data: /messages?clientId='):
            cid_box.append(line.split('clientId=')[1])
            endpoint_seen = True
        elif line.startswith('data: '):
            try:
                env = json.loads(line[6:])
            except Exception:
                continue
            if 'result' in env:
                got[env.get('id')] = env
        if len(got) >= 4 and endpoint_seen:
            done.set()
            return


cid_box, done = [], threading.Event()
threading.Thread(target=sse_reader, args=(cid_box, done), daemon=True).start()
while not cid_box:
    time.sleep(0.05)
cid = cid_box[0]


def call(n):
    payload = 'parallel-race-check %s' % (MARK % n)
    body = json.dumps({'jsonrpc': '2.0', 'id': 100 + n, 'method': 'tools/call',
                       'params': {'name': 'encode_decode', 'arguments': {
                           'data': base64.b64encode(payload.encode()).decode(),
                           'encoding': 'base64', 'operation': 'decode'}}}).encode()
    req = urllib.request.Request('%s/messages?clientId=%s' % (BASE, cid), data=body,
                                 headers={'Content-Type': 'application/json'})
    urllib.request.urlopen(req, timeout=340).read()


# 4 个并行 tools/call 同拍起跑, 制造 id 分配竞态窗口
threads = [threading.Thread(target=call, args=(i,)) for i in range(4)]
for t in threads:
    t.start()
for t in threads:
    t.join(timeout=345)
done.wait(340)   # 响应走 SSE 异步回, 评前必须等收齐(或超时)

ok = 0
for n in range(4):
    env = got.get(100 + n)
    if not env:
        print('call %d: NO RESPONSE' % n)
        continue
    content = env.get('result', {}).get('content', [])
    text = content[0].get('text', '') if content else ''
    hit = (MARK % n) in text
    print('call %d: %s -> %s' % (n, 'OK' if hit else 'MISMATCH', text[:60]))
    ok += hit

print('PASS' if ok == 4 else 'FAIL: %d/4' % ok)
