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
import socket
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
# Fallback CGNAT address for Linux machines with none (a VM without Tailscale):
# spawn_cloud's sudo adds it to lo (a local /32 -- nothing leaves the machine).
# 100.64/10 is non-loopback AND non-site-local per Java InetAddress, so it passes
# both 11.1 engine gate variants (cgnat_addrs documents the gate).
CGNAT_LO_ADDR = '100.64.0.1'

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


def trim_log(path, cap=32 * 1024 * 1024, keep=2 * 1024 * 1024):
    """Cap an append-mode log: over cap, keep only the last keep bytes.
    Crash evidence is the recent tail; deep history lives in analysis/evidence/.
    Best effort -- a root-owned log (Linux cloud) may refuse, then it is skipped."""
    try:
        size = os.path.getsize(path)
        if size <= cap:
            return
        with open(path, 'rb') as f:
            f.seek(size - keep)
            tail = f.read()
        with open(path, 'wb') as f:
            f.write(('[trimmed at startup, kept last %dMB]\n' % (keep // 1048576)).encode() + tail)
    except OSError:
        pass


def spawn_py(script, log):
    """Spawn a lab python component (cloud / daemon) in the background.
    Trim the capture log first: append-mode capture grows forever (an error
    storm can print tracebacks for hours), and only the recent tail is
    evidence -- the component is down here by definition, the file is free."""
    trim_log(log)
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
        pre = ''
        if not cgnat_addrs():
            # No CGNAT address (a VM without Tailscale): create one inside the
            # SAME sudo session -- one password, two privileged steps. Idempotent:
            # the grep guard skips the add when the address already exists.
            pre = ("ip -o -4 addr show | grep -q ' %s/' || "
                   "ip addr add %s/32 dev lo; " % (CGNAT_LO_ADDR, CGNAT_LO_ADDR))
        inner = 'cd %s && %snohup %s -u fake_cloud.py >> %s 2>&1 &' % (
            shlex.quote(LAB), pre, shlex.quote(sys.executable), shlex.quote(CLOUD_LOG))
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


def main_jar():
    """Main jar name differs by official package: burpsuite_pro.jar (Windows
    installers / custom bundles), burpsuite.jar (Linux/macOS packages)."""
    for name in ('burpsuite_pro.jar', 'burpsuite.jar'):
        if os.path.isfile(os.path.join(INSTALL, name)):
            return name
    return None


def burp_pids():
    """PIDs of running Burp JVMs (empty list = Burp not running). Both platforms
    match the main jar name only (burpsuite_pro.jar / burpsuite.jar): a loose
    'burp' substring also matches unrelated java tools (loaders, keygens,
    anything with 'burp' in an arg) and makes start skip the Burp launch."""
    if WIN:
        out = run_out(['powershell', '-NoProfile', '-Command',
                       "(Get-CimInstance Win32_Process -Filter \"name='java.exe'\" | "
                       "Where-Object {$_.CommandLine -match 'burpsuite(_pro)?[.]jar'}).ProcessId"])
    else:
        # ERE matches both package names (burpsuite_pro.jar / burpsuite.jar).
        out = run_out(['pgrep', '-f', 'burpsuite(_pro)?[.]jar'])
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
    """Kill the daemon by its lock port 9091: the single-instance lock IS the
    daemon's identity (the same port-identity convention as kill_cloud's 9090),
    and it only holds the port while listening (auto_bind's lock calls listen).
    A cmdline string match kills bystanders instead: a tail/grep/editor with
    auto_bind in its argv is not the daemon (phase-1 contrast, tmp/ audit)."""
    try:
        if WIN:
            out = run_out(['netstat', '-ano'])
            pids = set()
            for line in out.splitlines():
                t = line.split()
                if len(t) >= 5 and t[3] == 'LISTENING' and t[1].endswith(':9091'):
                    pids.add(t[4])
            for pid in pids:
                subprocess.call(['taskkill', '/F', '/PID', pid],
                                stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
        elif LINUX:
            # Probe first: fuser exit 1 = nothing on the port = silently done
            # (a kill ladder on an empty port would fall through to sudo noise).
            if subprocess.call(['fuser', '9091/tcp'],
                               stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL) != 0:
                return
            # Plain kill first (the canonical daemon runs as this user); a
            # sudo-started daemon needs the sudo -n ladder like kill_cloud.
            if subprocess.call(['fuser', '-k', '9091/tcp'],
                               stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL) != 0:
                if subprocess.call(['sudo', '-n', 'fuser', '-k', '9091/tcp'],
                                   stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL) != 0:
                    if sys.stdin.isatty():
                        subprocess.call(['sudo', 'fuser', '-k', '9091/tcp'])
                    else:
                        say('stop', 'WARN: daemon not killed (no sudo ticket without a tty).')
                        say('stop', 'manual fix: sudo fuser -k 9091/tcp')
        else:  # macOS
            out = run_out(['lsof', '-t', '-iTCP:9091', '-sTCP:LISTEN'])
            for pid in out.split():
                subprocess.call(['kill', pid],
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
    print('bridge_clients= %s   (0 = no MCP client; reconnect your MCP client)' % st.get('bridge_clients'))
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
            v.append('chain OK, but no MCP client connected: reconnect your MCP client (Claude Code: /mcp)')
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
    # The alias delete makes re-runs clean. keytool access to the cacerts
    # file differs by bundled JRE age: newer keytools (Burp 2026.11.1) REFUSE
    # "-keystore <cacerts path>" and demand the "-cacerts" convenience
    # option; older keytools (Burp 2026.7.2) do not know "-cacerts" and need
    # the explicit path. Try -cacerts first, fall back for old keytools.
    # Returns False on failure: engine TLS to the fake cloud rides on the JRE
    # cacerts, so a failed import must stop setup, not print "done" after it.
    kt = os.path.join(INSTALL, 'jre', 'bin', 'keytool.exe' if WIN else 'keytool')
    cacerts = os.path.join(INSTALL, 'jre', 'lib', 'security', 'cacerts')
    if not os.path.isfile(kt):
        say('setup', 'FAIL: Burp bundled keytool not found: %s' % kt)
        say('setup', 'this folder must sit inside the Burp Suite install dir (next to the main jar).')
        sys.exit(1)
    ca = os.path.join(LAB, 'certs', 'ca.pem')
    for mode in (['-cacerts'], ['-keystore', cacerts]):
        subprocess.call([kt, '-delete', '-alias', 'atlab-ca'] + mode +
                        ['-storepass', 'changeit'],
                        stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
        rc = subprocess.call([kt, '-importcert', '-noprompt', '-alias', 'atlab-ca',
                               '-file', ca] + mode + ['-storepass', 'changeit'])
        if rc == 0:
            return True
    say('setup', 'FAIL: could not import the CA into the bundled JRE cacerts (both keytool modes failed).')
    return False


def _pause_win():
    # Keep a double-clicked console open so FAIL text stays readable; a piped
    # stdin (EOF) just falls through.
    try:
        input('\n[setup] press Enter to close ...')
    except EOFError:
        pass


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


def _dep_check():
    """True when both hard imports (cryptography, websocket) resolve."""
    try:
        import cryptography  # noqa: F401
        import websocket  # noqa: F401
        return True
    except ImportError:
        return False


def ensure_deps():
    """The two hard python deps, checked and -- if missing -- pip-installed:
    keeps first-time setup one action on every platform. Context matters:
    the USER pass installs at user level (daemon + user-run components), the
    ELEVATED re-run installs at system level -- the Linux cloud runs as root
    (443), and root does not see ~/.local user site-packages, so a user-level
    install alone would crash the root cloud on import.
    Returns False on failure: the cloud imports cryptography at startup, so a
    missing dep must stop setup, not let it print "done" and crash later."""
    if _dep_check():
        say('setup', 'python deps: cryptography + websocket-client present.')
        return True
    req = os.path.join(LAB, 'requirements.txt')
    if WIN:
        tries = [[sys.executable, '-m', 'pip', 'install', '-r', req]]
    elif os.geteuid() == 0:
        # Root context: system-wide -- this is what the root cloud imports.
        tries = [[sys.executable, '-m', 'pip', 'install', '-r', req],
                 [sys.executable, '-m', 'pip', 'install',
                  '--break-system-packages', '-r', req]]
    else:
        # Debian-family pythons (Kali in) are PEP 668 externally-managed:
        # plain user installs are refused; --break-system-packages is the way.
        tries = [[sys.executable, '-m', 'pip', 'install', '--user', '-r', req],
                 [sys.executable, '-m', 'pip', 'install', '--user',
                  '--break-system-packages', '-r', req]]
    for cmd in tries:
        try:
            rc = subprocess.call(cmd)
        except OSError as exc:
            say('setup', 'pip not runnable: %s' % exc)
            break
        if rc == 0 and _dep_check():
            say('setup', 'python deps: installed.')
            return True
    say('setup', 'FAIL: python deps not installed. Manual, then re-run setup:')
    say('setup', '  %s -m pip install -r requirements.txt' % sys.executable)
    if not WIN:
        say('setup', '  or: sudo apt install python3-cryptography python3-websocket')
    return False


def cmd_setup():
    # One-click order: fail fast on a misplaced folder, then the deps at their
    # own context level, only then the privileged hosts/CA work. Every FAIL
    # below stops setup -- a "done." after a failed step is a false success.
    jar = main_jar()
    if not jar:
        say('setup', 'FAIL: main jar not found in %s (burpsuite_pro.jar / burpsuite.jar)' % INSTALL)
        say('setup', 'this folder must sit inside the Burp Suite install dir (next to the main jar).')
        if WIN:
            _pause_win()
        sys.exit(1)
    if not ensure_deps():
        if WIN:
            _pause_win()
        sys.exit(1)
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
    if not trust_jre_ca():
        if WIN:
            _pause_win()
        sys.exit(1)
    say('setup', 'done. System proxy note: with clash etc., bypass *.portswigger.net *.portswigger.com *.internal.')
    say('setup', 'daily start: atlab.py start (start_atlab.bat / start_atlab.sh)')
    if WIN:
        _pause_win()


def cgnat_addrs():
    """Local CGNAT (100.64/10, e.g. Tailscale) addresses: non-loopback -- passes
    the Burp 11.1 engine network gate (Z_ua/Zuvc reject loopback/anylocal/
    linklocal; the stricter variant also site-local + ULA) -- yet not routable
    on the LAN, so binding there adds no exposure."""
    ips = set()
    try:
        ips.update(socket.gethostbyname_ex(socket.gethostname())[2])
    except OSError:
        pass
    try:
        s = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
        try:
            # Tailscale MagicDNS: a UDP connect only picks the route, sends nothing
            s.connect(('100.100.100.100', 53))
            ips.add(s.getsockname()[0])
        finally:
            s.close()
    except OSError:
        pass
    if LINUX:
        # Third source on Linux: interface addresses. Hostname resolution and the
        # route probe both miss an address that only exists on an interface (e.g.
        # CGNAT_LO_ADDR added to lo by spawn_cloud's sudo) -- on a VM without
        # Tailscale that is the only CGNAT address there is.
        try:
            addr_out = subprocess.run(['ip', '-o', '-4', 'addr', 'show'],
                                       capture_output=True, timeout=5
                                       ).stdout.decode('utf-8', 'replace')
            for line in addr_out.splitlines():
                parts = line.split()
                if len(parts) >= 4 and parts[2] == 'inet':
                    ips.add(parts[3].split('/')[0])
        except Exception:
            pass
    out = []
    for ip in ips:
        p = ip.split('.')
        try:
            if len(p) == 4 and int(p[0]) == 100 and 64 <= int(p[1]) <= 127:
                out.append(ip)
        except ValueError:
            pass
    return sorted(set(out))


def write_jvm_hosts():
    """Generate LAB/jvm_hosts for -Djdk.net.hosts.file: point every portswigger
    domain at a local CGNAT address. The 11.1 engine gate rejects loopback
    destinations (system hosts pointing ai at 127.0.0.1 makes the engine spin
    ~800/s), and the JVM-level override replaces the system hosts for this
    process only -- no admin edit needed. The gate only guards the engine's
    ai.* connection, but routing login.* to the same address keeps every path
    off the loopback 443 bind (which local proxy connection pools that never
    complete a TLS handshake can wedge permanently).
    Returns the JVM property string, or '' when no CGNAT address exists."""
    ai_addr = os.environ.get('ATLAB_AI_ADDR', '').strip() or (cgnat_addrs() or [''])[0]
    if not ai_addr:
        say('burp', 'WARN: no local CGNAT address found -- the 11.1 engine gate '
                    'will reject the loopback fake cloud. Install/start Tailscale, '
                    'set ATLAB_AI_ADDR, or (Linux) start the cloud once first: '
                    'atlab.py start adds a local CGNAT address to lo.')
        return ''
    path = os.path.join(LAB, 'jvm_hosts')
    try:
        with open(path, 'w') as f:
            f.write('# generated by atlab.py on every Burp launch -- jdk.net.hosts.file\n')
            for dom in DOMAINS:
                f.write('%s %s\n' % (ai_addr, dom))
    except OSError as e:
        say('burp', 'WARN: jvm_hosts write failed (%s) -- engine stays on loopback.' % e)
        return ''
    return '-Djdk.net.hosts.file=' + path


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
    # Main jar name by official package (burpsuite_pro.jar / burpsuite.jar).
    jar = main_jar()
    if not jar:
        say('burp', 'FAIL: main jar not found in %s (burpsuite_pro.jar / burpsuite.jar)' % INSTALL)
        sys.exit(1)
    # os.pathsep digests the one real classpath difference: ';' on Windows, ':' elsewhere.
    cp = os.pathsep.join([os.path.join(LAB, 'patch'),
                          os.path.join(INSTALL, jar),
                          os.path.join(LAB, 'lib', 'slf4j-simple.jar')])
    extra = os.environ.get('JAVA_EXTRA', '')
    extra = extra.split() if WIN else shlex.split(extra)  # cmd vs sh word-splitting
    hosts_prop = write_jvm_hosts()
    cmd = ([java, '-XX:+UseG1GC', '-XX:+UseStringDeduplication',
            '-XX:+IgnoreUnrecognizedVMOptions', '-XX:MaxRAMPercentage=50'] + extra +
           ([hosts_prop] if hosts_prop else []) +
           ['--add-opens=java.desktop/javax.swing=ALL-UNNAMED',
            '--add-opens=java.base/java.lang=ALL-UNNAMED',
            '-Dfile.encoding=UTF-8', '-noverify', '--enable-native-access=ALL-UNNAMED',
            '-Dorg.slf4j.simpleLogger.defaultLogLevel=trace',
            # 11.1 engine-side MCP reconnect chain has a built-in System.err telemetry
            # tap (Zqf), gated by burp.agentic.mcp.debug; without it, hundreds of failed
            # reconnects per second leave no log at all (mandatory for SSE
            # disconnect-storm diagnosis).
            '-Dburp.agentic.mcp.debug=true',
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
