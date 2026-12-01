"""AT Lab 自动绑定守护: 引擎线死了 → 自动重新触发 engagement binding。

启动: start_atlab.bat / start_atlab.sh(或手动 python auto_bind.py)
原理: 每 10s 查桥 /status ——
  - 引擎 SSE 不在 → CDP 在 AT 面板驱动页调 __burpHostEngagementBinding(新 UUID) 触发重连;
  - nonce 断流(驱动页死了) → 把死页导航回驱动页(不重新 binding, 避免换 engagement);
  - 9091 端口 = 单实例锁(被占即已有守护在跑)。锁端口带 listen: 端口是守护的身份,
    atlab.py stop 按端口击杀(命令行字符串匹配会误杀 tail/编辑器等旁观进程,
    且 bind-only 不 listen 的 TCP socket 在 netstat 里根本不可见)。
"""
import glob
import json
import os
import socket
import sys
import tempfile
import time
import urllib.request

import websocket

HERE = os.path.dirname(os.path.abspath(__file__))
LOG = os.path.join(HERE, 'logs', 'auto_bind.log')
os.makedirs(os.path.join(HERE, 'logs'), exist_ok=True)


def log(msg):
    line = time.strftime('[%Y-%m-%d %H:%M:%S] ') + msg
    # 只在真终端 print: 后台拉起时 stdout 被捕获进第二份文件 = 每行双写;
    # 捕获文件从此只收崩溃 traceback
    if sys.stdout.isatty():
        print(line, flush=True)
    with open(LOG, 'a', encoding='utf-8') as f:
        f.write(line + '\n')


def engine_status():
    """桥 /status 快照 / None = 伪云未运行"""
    try:
        with urllib.request.urlopen('http://127.0.0.1:9090/status?daemon=1', timeout=5) as r:
            return json.loads(r.read())
    except Exception:
        return None


def browser_ws():
    """最新内嵌浏览器(AT 面板 WebView)的 CDP WS 地址; None = 面板未开"""
    ports = sorted(glob.glob(os.path.join(tempfile.gettempdir(), 'burp*.tmp', 'DevToolsActivePort')),
                   key=os.path.getmtime)
    if not ports:
        return None
    try:
        port, path = open(ports[-1], encoding='ascii').read().split()[:2]
        return 'ws://127.0.0.1:%s%s' % (port, path)
    except Exception:
        return None


BIND_JS = """(() => {
  if (typeof window.__burpHostEngagementBinding !== 'function') return 'no-binding-fn';
  const u = 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, c => {
    const r = Math.random()*16|0; return (c==='x'?r:(r&0x3|0x8)).toString(16); });
  try { window.__burpHostEngagementBinding(u); return 'bound ' + u; }
  catch(e) { return 'ERR ' + e; }
})()"""

# 错误页也有宿主注入的 binding 函数, 必须按驱动页标记判断死活
CHECK_JS = "document.title === 'AT Lab Driver' ? 'driver-ok' : 'not-driver'"

DRIVER_URL = 'http://burpai.internal/burpai/'


def panel_maintenance(do_bind):
    """遍历 CDP 页面 target: 死页(非驱动页)导航回驱动页; 健康驱动页在 do_bind 时重新 binding。
    返回是否至少成功 binding 一次。"""
    ws_url = browser_ws()
    if not ws_url:
        log('无 DevToolsActivePort —— AT面板未打开,等下轮')
        return False
    try:
        ws = websocket.create_connection(ws_url, timeout=25, suppress_origin=True)
    except Exception as e:
        log('CDP连接失败: %r —— 内嵌浏览器不在(AT面板被关闭?); 在 Burp 里重新打开 AT 面板即自动恢复' % e)
        return False
    try:
        mid = 0

        def send(cmd, sid=None):
            nonlocal mid
            mid += 1
            c = {'id': mid, **cmd}
            if sid:
                c['sessionId'] = sid
            ws.send(json.dumps(c))
            while True:   # 跳过事件帧, 只取本命令应答
                r = json.loads(ws.recv())
                if r.get('id') == mid:
                    return r

        r = send({'method': 'Target.getTargets'})
        bound = False
        for t in r.get('result', {}).get('targetInfos', []):
            if t.get('type') != 'page':
                continue
            try:
                url = t.get('url', '')
                r2 = send({'method': 'Target.attachToTarget',
                           'params': {'targetId': t['targetId'], 'flatten': True}})
                sid = r2['result']['sessionId']
                r3 = send({'method': 'Runtime.evaluate',
                           'params': {'expression': CHECK_JS, 'returnByValue': True}}, sid)
                if str(r3.get('result', {}).get('result', {}).get('value', '')) != 'driver-ok':
                    # 死页(错误页/空白页) -> 导航回驱动页(下一轮恢复健康后再 binding)
                    send({'method': 'Page.navigate', 'params': {'url': DRIVER_URL}}, sid)
                    log('%s -> 死页,导航回驱动页' % url[:60])
                    continue
                if not do_bind:
                    log('%s -> 驱动页健康' % url[:70])
                    continue
                r4 = send({'method': 'Runtime.evaluate',
                           'params': {'expression': BIND_JS, 'returnByValue': True}}, sid)
                v = str(r4.get('result', {}).get('result', {}).get('value', ''))
                log('%s -> %s' % (url[:70], v))
                if v.startswith('bound'):
                    bound = True
            except Exception as e:
                log('target处理失败: %r' % e)
        return bound
    finally:
        try:
            ws.close()
        except Exception:
            pass


def main():
    lock = socket.socket()   # 9091 单实例锁: 端口被占 = 已有守护在跑
    try:
        lock.bind(('127.0.0.1', 9091))
        # listen 让锁端口对 netstat/fuser 可见(端口 = 守护身份, atlab.py stop
        # 按端口击杀); bind-only 的 TCP socket 在 netstat 里不可见
        lock.listen(1)
    except OSError:
        log('已有守护实例在运行,退出')
        return
    log('auto_bind 守护启动 (10s轮询)')
    last_heart = 0.0   # 健康态心跳: 不发这条, 健康=日志零输出, 几小时静默会被误判"守护死了"
    while True:
        try:
            st = engine_status()
            if st is None:
                log('伪云未运行(9090不通),等待...')
            elif not st.get('engine_alive'):
                log('引擎线死亡 -> 重新binding...')
                if panel_maintenance(do_bind=True):
                    log('binding已触发,等引擎重连...')
                else:
                    log('binding未成功(面板未开/未登录?),下轮再试')
            elif st.get('nonce_age') is None or st.get('nonce_age', 0) > 60:
                # 引擎活着但 nonce 断流(面板驱动页死了) -> 拉活驱动页(不重新binding,避免换engagement)
                log('nonce 断流(age=%s) -> 检查/拉活驱动页...' % st.get('nonce_age'))
                panel_maintenance(do_bind=False)
            elif time.time() - last_heart > 300:   # 全健康: 每5分钟一条心跳
                log('heart: engine alive, nonce_age=%ss' % round(st['nonce_age']))
                last_heart = time.time()
        except Exception as e:
            log('守护异常: %r' % e)
        time.sleep(10)


if __name__ == '__main__':
    # 协议日志启动封顶: 单一实现从 atlab.py 导入(与 fake_cloud 同一配方,
    # 守护 10s 一行的故障风暴同样能写满磁盘)
    from atlab import trim_log
    trim_log(LOG)
    main()
