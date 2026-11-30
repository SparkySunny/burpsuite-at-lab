"""Burp AT Lab CDP 驱动器:附加到 AT 面板页面,执行任意 JS。
用法: python cdp.py "JS表达式"
"""
import glob
import json
import os
import sys
import tempfile

import websocket


def get_browser_ws():
    ports = sorted(glob.glob(os.path.join(tempfile.gettempdir(), 'burp*.tmp', 'DevToolsActivePort')),
                   key=os.path.getmtime)
    if not ports:
        raise SystemExit('no DevToolsActivePort found')
    data = open(ports[-1], encoding='ascii').read().split()
    port, path = data[0], data[1]
    return f'ws://127.0.0.1:{port}{path}'


def main():
    expr = sys.argv[1] if len(sys.argv) > 1 else 'location.href'
    ws = websocket.create_connection(get_browser_ws(), timeout=25, suppress_origin=True)

    def send(cmd, session_id=None):
        mid = send._i = getattr(send, '_i', 0) + 1
        c = {'id': mid, **cmd}
        if session_id:
            c['sessionId'] = session_id
        ws.send(json.dumps(c))
        while True:
            r = json.loads(ws.recv())
            if r.get('id') == mid:
                return r
            # 其他事件忽略

    # 找 page target
    r = send({'method': 'Target.getTargets'})
    page = next((t for t in r['result']['targetInfos'] if t['type'] == 'page'), None)
    if not page:
        raise SystemExit('no page target found')
    # 附加
    r = send({'method': 'Target.attachToTarget', 'params': {'targetId': page['targetId'], 'flatten': True}})
    sid = r['result']['sessionId']
    # evaluate
    r = send({'method': 'Runtime.evaluate',
              'params': {'expression': expr, 'returnByValue': True, 'awaitPromise': True}}, sid)
    res = r.get('result', {})
    if 'exceptionDetails' in res or 'exceptionDetails' in r:
        print('EXCEPTION:', json.dumps(r.get('exceptionDetails', {}), ensure_ascii=False)[:800])
    val = res.get('result', {})
    if 'value' in val:
        v = val['value']
        print(v if isinstance(v, str) else json.dumps(v, ensure_ascii=False, indent=1)[:3000])
    else:
        print(val)
    ws.close()


if __name__ == '__main__':
    main()
