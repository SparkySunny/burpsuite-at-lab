#!/usr/bin/env python3
"""AT Lab control core: the single implementation of every start/stop/diagnose
behavior. All platform differences are digested inside this file; the six entry
pairs (start_atlab / stop_lab / status / restart_bridge / setup_env /
launch_burp_atlab, each .bat + .sh) are one-line shims over it.

usage: python atlab.py start | stop | status | restart | setup | burp
"""

import http.client
import json
import os
import shlex
import shutil
import subprocess
import sys
import time

LAB = os.path.dirname(os.path.abspath(__file__))
INSTALL = os.path.dirname(LAB)  # Burp Suite install dir (this folder sits inside it)
LOGS = os.path.join(LAB, 'logs')
CLOUD_LOG = os.path.join(LOGS, 'fake_cloud_stdout.log')
DAEMON_LOG = os.path.join(LOGS, 'auto_bind_stdout.log')
BURP_LOG = os.path.join(LOGS, 'burp_console.log')
DOMAINS = ['ai.portswigger.net', 'login.portswigger.com', 'login.portswigger.net']

WIN = os.name == 'nt'
LINUX = sys.platform.startswith('linux')
DARWIN = sys.platform == 'darwin'

# DETACHED_PROCESS | CREATE_NEW_PROCESS_GROUP: no console, survives parent exit
# (the Start-Process -WindowStyle Hidden equivalent).
DETACHED = 0x00000008 | 0x00000200


def say(tag, msg):
    print('[%s] %s' % (tag, msg), flush=True)


def get_status(timeout=2):
    """GET /status -> dict, or None when the cloud is down / not answering."""
    try:
        c = http.client.HTTPConnection('127.0.0.1', 9090, timeout=timeout)
        c.request('GET', '/status')
        r = c.getresponse()
        body = r.read().decode('utf-8', 'replace')
        c.close()
        if r.status != 200:
            return None
        return json.loads(body)
    except Exception:
        return None


def _num(v):
    try:
        return float(v)
    except (TypeError, ValueError):
        return None


def spawn_bg(cmd, log=None, env=None):
    """Spawn detached from this process lifetime (Windows: no console;
    POSIX: setsid = nohup semantics), stdout appended to log (append, never
    truncate: a redundant spawn must not wipe the running instance's
    crash evidence)."""
    os.makedirs(LOGS, exist_ok=True)
    f = open(log, 'ab') if log else None
    out = f if f else subprocess.DEVNULL
    try:
        kw = dict(stdout=out, stderr=subprocess.STDOUT,
                  stdin=subprocess.DEVNULL, cwd=LAB, env=env or os.environ)
        if WIN:
            subprocess.Popen(cmd, creationflags=DETACHED, **kw)
        else:
            subprocess.Popen(cmd, start_new_session=True, **kw)
    finally:
        if f:
            f.close()


def spawn_py(script, log):
    """Spawn a lab python component (cloud / daemon) in the background."""
    # Windows: force UTF-8 child stdio -- cp936 pipes mojibake crash logs.
    env = dict(os.environ, PYTHONIOENCODING='utf-8') if WIN else None
    spawn_bg([sys.executable, '-u', script], log, env=env)


def spawn_cloud():
    if LINUX:
        # Port 443 is privileged: the cloud must run as root. The sudo password
        # prompt has to land on THIS terminal (/dev/tty) -- a detached sudo has
        # no terminal to ask on -- so root-up happens inside sudo, nohup-detached.
        os.makedirs(LOGS, exist_ok=True)
        open(CLOUD_LOG, 'ab').close()  # pre-touch as this user: root only appends
        inner = 'cd %s && nohup %s -u fake_cloud.py >> %s 2>&1 &' % (
            shlex.quote(LAB), shlex.quote(sys.executable), shlex.quote(CLOUD_LOG))
        subprocess.call(['sudo', 'sh', '-c', inner])
    else:  # Windows / macOS: no privileged port, plain detached spawn
        spawn_py(os.path.join(LAB, 'fake_cloud.py'), CLOUD_LOG)


def spawn_daemon():
    # A redundant instance is declined by the in-process lock; the append-mode
    # log keeps the live daemon's crash evidence intact.
    spawn_py(os.path.join(LAB, 'auto_bind.py'), DAEMON_LOG)


def spawn_burp():
    # Spawns the launcher SHIM (not atlab.py directly): the shim sources the
    # gitignored launch_extra.bat/.sh, which may set JAVA_EXTRA.
    if WIN:
        # The bat chain runs console-app grandchildren (python, java). A fully
        # DETACHED cmd has no console, and every console-app grandchild then
        # gets a fresh VISIBLE console that steals its stdio (java's log ends
        # up empty and a window flashes on screen). Start-Process -WindowStyle
        # Hidden equivalent: a real console with a hidden window -- handles
        # then flow through the whole chain.
        si = subprocess.STARTUPINFO()
        si.dwFlags |= subprocess.STARTF_USESHOWWINDOW
        si.wShowWindow = 0  # SW_HIDE
        subprocess.Popen(['cmd', '/c', os.path.join(LAB, 'launch_burp_atlab.bat')],
                         creationflags=subprocess.CREATE_NEW_CONSOLE, startupinfo=si,
                         stdout=subprocess.DEVNULL, stderr=subprocess.STDOUT,
                         stdin=subprocess.DEVNULL, cwd=LAB)
    else:
        spawn_bg(['sh', os.path.join(LAB, 'launch_burp_atlab.sh')])


def run_out(cmd, timeout=15):
    """Run + capture stdout, decode-tolerant: Windows system tools emit ANSI headers
    on non-English locales (netstat's header line is cp936 on Chinese Windows, which
    crashes a plain UTF-8 text=True decode). The lines we parse are pure ASCII, so
    'replace' never touches them; behavior is identical with or without -X utf8."""
    try:
        return subprocess.run(cmd, capture_output=True, timeout=timeout
                              ).stdout.decode('utf-8', 'replace')
    except Exception:
        return ''


def burp_pids():
    """PIDs of running Burp JVMs (empty list = Burp not running)."""
    if WIN:
        out = run_out(['powershell', '-NoProfile', '-Command',
                       "(Get-CimInstance Win32_Process -Filter \"name='java.exe'\" | "
                       "Where-Object {$_.CommandLine -match 'burp'}).ProcessId"])
    else:
        out = run_out(['pgrep', '-f', 'burpsuite_pro.jar'])
    return [int(x) for x in out.split() if x.isdigit()]


def kill_cloud():
    """Kill the cloud by port 9090 (443 + 9090 are the same process)."""
    try:
        if WIN:
            out = run_out(['netstat', '-ano'])
            pids = set()
            for line in out.splitlines():
                t = line.split()
                if len(t) >= 5 and t[3] == 'LISTENING' and t[1].endswith(':9090'):
                    pids.add(t[4])
            for pid in pids:
                subprocess.call(['taskkill', '/F', '/PID', pid],
                                stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
        elif LINUX:
            # Root cloud needs root to die. -n so a no-tty exit hook fails fast
            # instead of hanging on a password prompt nobody can answer.
            if subprocess.call(['sudo', '-n', 'fuser', '-k', '9090/tcp'],
                               stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL) != 0:
                if sys.stdin.isatty():
                    subprocess.call(['sudo', 'fuser', '-k', '9090/tcp'])
                else:
                    say('stop', 'WARN: root cloud not killed (no sudo ticket without a tty).')
                    say('stop', 'manual fix: sudo fuser -k 9090/tcp')
        else:  # macOS
            out = run_out(['lsof', '-t', '-iTCP:9090', '-sTCP:LISTEN'])
            for pid in out.split():
                subprocess.call(['kill', pid],
                                stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
    except Exception:
        say('stop', 'WARN: cloud kill step failed (see logs).')


def kill_daemon():
    try:
        if WIN:
            subprocess.run(
                ['powershell', '-NoProfile', '-Command',
                 "Get-CimInstance Win32_Process -Filter \"name='python.exe'\" | "
                 "Where-Object {$_.CommandLine -match 'auto_bind'} | "
                 "ForEach-Object { Stop-Process -Id $_.ProcessId -Force }"],
                stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL, timeout=30)
        else:
            subprocess.call(['pkill', '-f', 'auto_bind.py'],
                            stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
    except Exception:
        say('stop', 'WARN: daemon kill step failed (see logs).')


def cmd_start():
    if get_status():
        say('atlab', 'fake cloud already running.')
    else:
        say('atlab', 'starting fake cloud + bridge on 443/9090 ...')
        spawn_cloud()
        say('atlab', 'waiting for port 9090, max 15s ...')
        up = False
        for _ in range(15):
            if get_status():
                up = True
                break
            time.sleep(1)
        if not up:
            say('atlab', 'FAIL: port 9090 not answering after 15s -- cloud died on startup.')
            say('atlab', 'crash log: %s' % CLOUD_LOG)
            sys.exit(1)
        say('atlab', 'fake cloud is up.')
    # Daemon: always spawn; a redundant instance exits by the in-process lock.
    say('atlab', 'starting auto-bind daemon ...')
    spawn_daemon()
    if burp_pids():
        # Idempotency guard: a second start must never launch a second Burp
        # onto the same project file (project lock conflict).
        say('atlab', 'Burp already running, skip launch.')
    else:
        say('atlab', 'starting Burp (patched classpath) ...')
        spawn_burp()
    say('atlab', 'all components started -- only Burp will be visible.')
    say('atlab', 'login once inside Burp AT panel if needed, then open the AT panel.')
    say('atlab', 'if anything looks dead: atlab.py status (status.bat / status.sh)')
    if WIN:
        time.sleep(3)  # keep the double-clicked console open briefly


def cmd_stop():
    say('stop', 'killing fake cloud by port 9090 ...')
    kill_cloud()
    say('stop', 'killing auto-bind daemon ...')
    kill_daemon()
    say('stop', 'lab stack stopped.')


def cmd_restart():
    say('restart', 'killing cloud by port 9090 ...')
    kill_cloud()
    say('restart', 'killing daemon (auto_bind) ...')
    kill_daemon()
    time.sleep(2)
    if get_status():
        say('restart', 'FAIL: port 9090 still answering after kill, abort.')
        sys.exit(1)
    say('restart', 'starting cloud + daemon ...')
    spawn_cloud()
    spawn_daemon()
    say('restart', 'waiting for engine to reconnect (max 60s) ...')
    deadline = time.time() + 60
    while time.time() < deadline:
        st = get_status()
        if st and st.get('engine_alive'):
            say('restart', 'OK engine_alive=true stage=%s' % st.get('stage'))
            return
        time.sleep(2)
    say('restart', 'FAIL: engine not back in 60s - run atlab.py status')
    sys.exit(1)


def cmd_status():
    print('==== AT Lab chain status ====')
    st = get_status(3)
    pids = burp_pids()
    print('[%s] cloud bridge 9090' % ('ok' if st else 'DEAD'))
    if pids:
        print('[ok] Burp JVM pid %s' % ','.join(str(p) for p in pids))
    else:
        print('[DEAD] Burp JVM')
    if not st:
        print('bridge /status unreachable -- cloud not running')
        print('FIX: restart_bridge (restart_bridge.bat / restart_bridge.sh)')
        sys.exit(1)
    print('engine_alive  = %s   stage = %s' % (st.get('engine_alive'), st.get('stage')))
    print('sid           = %s' % st.get('sid'))
    print('probe_age     = %s   (driver page heartbeat; >30s = AT panel/page gone)' % st.get('probe_age'))
    print('daemon_age    = %s   (auto_bind daemon heartbeat; >30s = daemon dead)' % st.get('daemon_age'))
    print('nonce_age     = %s   (nonce mint age; >60s = tool auth will fail)' % st.get('nonce_age'))
    print('bridge_clients= %s   (0 = no MCP client; reconnect with /mcp)' % st.get('bridge_clients'))
    print()
    print('==== verdict ====')
    v = []
    if not st.get('engine_alive'):
        if pids:
            v.append('engine line dead (Burp running): open the AT panel in Burp (daemon rebinds in 10s); still dead -> restart_bridge')
        else:
            v.append('Burp not running: start_atlab (start_atlab.bat / start_atlab.sh)')
    for key, limit, hint in (('probe_age', 30, 'driver page / AT panel gone: open the AT panel in Burp'),
                            ('daemon_age', 30, 'daemon dead: restart_bridge'),
                            ('nonce_age', 60, 'nonce stale: reopen the AT panel, recheck in 10s')):
        n = _num(st.get(key))
        if n is not None and n > limit:
            v.append(hint)
    if not v:
        bc = _num(st.get('bridge_clients'))
        if bc is not None and bc < 1:
            v.append('chain OK, but no MCP client connected: run /mcp in Claude Code')
        else:
            v.append('ALL GREEN')
    for line in v:
        print(line)


def _hosts_path():
    if WIN:
        return os.path.join(os.environ.get('SystemRoot', r'C:\Windows'),
                           'System32', 'drivers', 'etc', 'hosts')
    return '/etc/hosts'


def _hosts_has(lines, ip, d):
    for l in lines:
        t = l.split('#')[0].split()
        if t and t[0] == ip and d in t[1:]:
            return True
    return False


def write_hosts():
    hp = _hosts_path()
    with open(hp, encoding='utf-8', errors='replace') as f:
        lines = f.read().splitlines()
    need = []
    for d in DOMAINS:
        for ip in ('127.0.0.1', '::1'):
            if not _hosts_has(lines, ip, d):
                need.append((ip, d))
    if need:
        with open(hp, 'a', encoding='utf-8') as f:
            for ip, d in need:
                f.write('%s %s\n' % (ip, d))
        say('setup', 'hosts: %d entries written' % len(need))
    else:
        say('setup', 'hosts: entries already present')


def flush_dns():
    if WIN:
        subprocess.call(['ipconfig', '/flushdns'],
                        stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
    elif DARWIN:
        subprocess.call(['dscacheutil', '-flushcache'],
                        stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
        subprocess.call(['killall', '-HUP', 'mDNSResponder'],
                        stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)


def trust_system_ca():
    ca = os.path.join(LAB, 'certs', 'ca.pem')
    if WIN:
        subprocess.call(['certutil', '-user', '-addstore', 'Root', ca])
        subprocess.call(['certutil', '-addstore', 'Root', ca])
    elif DARWIN:
        subprocess.call(['security', 'add-trusted-cert', '-d', '-r', 'trustRoot',
                         '-k', '/Library/Keychains/System.keychain', ca])
    else:  # Debian family (Kali/Ubuntu/Debian); RHEL family uses update-ca-trust.
        if shutil.which('update-ca-certificates'):
            os.makedirs('/usr/local/share/ca-certificates', exist_ok=True)
            shutil.copy(ca, '/usr/local/share/ca-certificates/atlab-ca.crt')
            subprocess.call(['update-ca-certificates'])
        else:
            say('setup', 'no update-ca-certificates (RHEL family?). Manual equivalent:')
            say('setup', '  cp %s /etc/pki/ca-trust/source/anchors/ && update-ca-trust' % ca)
            sys.exit(1)


def trust_jre_ca():
    # Same keytool call on every OS; the alias delete makes re-runs clean.
    kt = os.path.join(INSTALL, 'jre', 'bin', 'keytool.exe' if WIN else 'keytool')
    cacerts = os.path.join(INSTALL, 'jre', 'lib', 'security', 'cacerts')
    if not os.path.isfile(kt):
        say('setup', 'FAIL: Burp bundled keytool not found: %s' % kt)
        say('setup', 'this folder must sit inside the Burp Suite install dir (next to burpsuite_pro.jar).')
        sys.exit(1)
    ca = os.path.join(LAB, 'certs', 'ca.pem')
    subprocess.call([kt, '-delete', '-alias', 'atlab-ca', '-keystore', cacerts,
                     '-storepass', 'changeit'],
                    stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
    subprocess.call([kt, '-importcert', '-noprompt', '-alias', 'atlab-ca', '-file', ca,
                     '-keystore', cacerts, '-storepass', 'changeit'])


def _is_admin_win():
    try:
        import ctypes
        return bool(ctypes.windll.shell32.IsUserAnAdmin())
    except Exception:
        return False


def _elevate_win():
    # UAC re-runs this command elevated in a fresh console (which pauses at
    # the end); the un-elevated caller just exits.
    import ctypes
    params = '"%s" setup' % os.path.abspath(__file__)
    ret = ctypes.windll.shell32.ShellExecuteW(
        None, 'runas', sys.executable, params, None, 1)
    if ret <= 32:
        say('setup', 'FAIL: UAC elevation declined or failed (code %s).' % ret)
        sys.exit(1)
    sys.exit(0)


def cmd_setup():
    if WIN:
        if not _is_admin_win():
            say('setup', 'admin rights needed, requesting UAC ...')
            _elevate_win()
    elif os.geteuid() != 0:
        os.execvp('sudo', ['sudo', sys.executable,
                           os.path.abspath(__file__), 'setup'])
    say('setup', 'hosts: three domains -> loopback (both address families) ...')
    write_hosts()
    flush_dns()
    say('setup', 'CA: system trust store ...')
    trust_system_ca()
    say('setup', 'CA: Burp bundled JRE cacerts ...')
    trust_jre_ca()
    say('setup', 'done. System proxy note: with clash etc., bypass *.portswigger.net *.portswigger.com *.internal.')
    say('setup', 'python deps: pip install -r requirements.txt')
    say('setup', 'daily start: atlab.py start (start_atlab.bat / start_atlab.sh)')
    if WIN:
        try:
            input('\n[setup] press Enter to close ...')
        except EOFError:
            pass


def cmd_burp():
    java = os.path.join(INSTALL, 'jre', 'bin', 'java.exe' if WIN else 'java')
    if not os.path.isfile(java):
        msg = 'FAIL: Burp bundled JRE java not found: %s' % java
        say('burp', msg)
        try:  # detached launches have no console: leave the reason in the log too
            os.makedirs(LOGS, exist_ok=True)
            with open(BURP_LOG, 'a', encoding='utf-8') as f:
                f.write('[burp] %s\n' % msg)
        except OSError:
            pass
        sys.exit(1)
    # Main jar name differs by official package: burpsuite_pro.jar (Windows
    # installers), burpsuite.jar (Linux/macOS packages).
    jar = next((n for n in ('burpsuite_pro.jar', 'burpsuite.jar')
                if os.path.isfile(os.path.join(INSTALL, n))), None)
    if not jar:
        say('burp', 'FAIL: main jar not found in %s (burpsuite_pro.jar / burpsuite.jar)' % INSTALL)
        sys.exit(1)
    # os.pathsep digests the one real classpath difference: ';' on Windows, ':' elsewhere.
    cp = os.pathsep.join([os.path.join(LAB, 'patch'),
                          os.path.join(INSTALL, jar),
                          os.path.join(LAB, 'lib', 'slf4j-simple.jar')])
    extra = os.environ.get('JAVA_EXTRA', '')
    extra = extra.split() if WIN else shlex.split(extra)  # cmd vs sh word-splitting
    cmd = ([java, '-XX:+UseG1GC', '-XX:+UseStringDeduplication',
            '-XX:+IgnoreUnrecognizedVMOptions', '-XX:MaxRAMPercentage=50'] + extra +
           ['--add-opens=java.desktop/javax.swing=ALL-UNNAMED',
            '--add-opens=java.base/java.lang=ALL-UNNAMED',
            '-Dfile.encoding=UTF-8', '-noverify', '--enable-native-access=ALL-UNNAMED',
            '-Dorg.slf4j.simpleLogger.defaultLogLevel=trace',
            '-cp', cp, 'burp.StartBurp',
            '--project-file=%s' % os.path.join(LAB, 'lab_project.burp'),
            '--disable-auto-update'])
    os.makedirs(LOGS, exist_ok=True)
    with open(BURP_LOG, 'wb') as f:  # fresh per launch
        rc = subprocess.call(cmd, cwd=INSTALL, stdout=f, stderr=subprocess.STDOUT)
    # Burp exited: a closed Burp must not leave hidden cloud/daemon orphans behind.
    cmd_stop()
    sys.exit(rc)


COMMANDS = {'start': cmd_start, 'stop': cmd_stop, 'status': cmd_status,
            'restart': cmd_restart, 'setup': cmd_setup, 'burp': cmd_burp}


def main():
    if len(sys.argv) < 2 or sys.argv[1] not in COMMANDS:
        print('usage: python atlab.py start | stop | status | restart | setup | burp')
        sys.exit(2)
    COMMANDS[sys.argv[1]]()


if __name__ == '__main__':
    main()
