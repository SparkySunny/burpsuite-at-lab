(() => {
  const $ = id => document.getElementById(id);
  const BEAT_MS = 10000;   /* 心跳协议节奏 */
  const HUNT_MS = 2000;    /* 无 sid 时加速找会话(面板刚开, 引擎线要几秒才连) */
  const FAST_MS = 3000;    /* 状态非绿时快采, 尽快翻绿 */
  const GRACE_MS = 30000;  /* 启动宽限: 链条要 10-20 秒才齐, 刚开别喊"失败"教人关面板 */
  const T0 = Date.now();
  const booting = () => Date.now() - T0 < GRACE_MS;

  let st = {got: false}, noSession = false, sidShown = null, lastErr = null, fetchFailed = false;
  let nullSid = 0, bindCount = 0, lastBind = 0;

  const set = (id, text, cls) => { const el = $(id); if (!el) return;
    if (text != null) el.textContent = text;
    if (cls !== undefined) el.className = cls; };
  const setDot = (id, cls) => set(id, null, 'dot' + (cls ? ' ' + cls : ''));
  /* CSP 注意: 面板上下文 require-trusted-types-for 'script' 拦 innerHTML,
     一律用 textContent / createElement 等 DOM API 渲染 */
  const fmtAge = s => { s = Math.max(0, Math.round(s));
    return s < 60 ? s + ' 秒前' : Math.floor(s / 60) + ' 分 ' + (s % 60) + ' 秒前'; };
  const fmtDur = ms => ms == null ? '—' : ms < 1000 ? Math.round(ms) + 'ms' : (ms / 1000).toFixed(1) + 's';

  /* ---- 大状态横幅：只报“通/不通”，坏了给下一步；刚开面板先给宽限 ---- */
  function paintBanner() {
    const b = $('banner'); if (!b) return;
    let cls = '', icon = '○', text = '未检测', act = '';
    if (fetchFailed) {
      cls = 'bad'; icon = '✕'; text = '状态取不到';
      act = '桥 9090 不通？跑本夹 status.bat / status.sh';
    } else if (st.got) {
      const nonceOk = typeof st.nonce_age === 'number' && st.nonce_age < 25;
      const daemonOk = typeof st.daemon_age === 'number' && st.daemon_age < 25;
      if (st.engine_alive === false || noSession) {
        if (booting()) {
          text = '连接中';
          act = '自动连接中 — 勿关闭本页（守护自动重绑，约 10 秒）';
        } else if (!daemonOk) {
          cls = 'bad'; icon = '✕'; text = '引擎未连接';
          act = '守护未运行 — 跑本夹 restart_bridge.bat / .sh';
        } else {
          cls = 'bad'; icon = '✕'; text = '引擎未连接';
          act = '守护自动重连中，请稍候；1 分钟未恢复再重开 AT 面板';
        }
      } else if (!nonceOk) {
        if (booting()) {
          text = '连接中';
          act = 'nonce 自动跟上 — 勿关闭本页';
        } else {
          cls = 'bad'; icon = '✕'; text = 'nonce 断流';
          act = st.nonce_age == null ? '驱动页未采到 nonce' : '重开 AT 面板；仍断 → 本夹 restart_bridge.bat / .sh';
        }
      } else if (!daemonOk) {
        cls = 'warn'; icon = '▲'; text = '守护未运行';
        act = '跑本夹 restart_bridge.bat / .sh';
      } else if (st.bridge_clients === 0) {
        cls = 'warn'; icon = '▲'; text = '桥无客户端';
        act = '在 MCP 客户端里重连，Claude Code 是 /mcp';
      } else {
        cls = 'good'; icon = '●'; text = '全链正常';
      }
    }
    b.className = 'banner' + (cls ? ' ' + cls : '');
    set('bicon', icon); set('btext', text); set('bact', act, 'bact');
  }

  /* ---- 逐层：引擎 / nonce / 守护 / 桥；刚开面板的层显示“连接中”而非红“未连接” ---- */
  const chip = (dot, val, text, cls, age) => {
    setDot(dot, cls);
    const el = $(val); if (!el) return;
    el.textContent = text;
    if (age != null) { const a = document.createElement('span');
      a.className = 'age'; a.textContent = age; el.appendChild(a); }
    el.className = 'cval' + (cls ? ' ' + cls : '');
  };
  function paintChain() {
    if (!st.got) return;
    if (st.engine_alive === true) chip('dEngine', 'vEngine', '已连接', 'good');
    else if (booting()) chip('dEngine', 'vEngine', '连接中', '');
    else chip('dEngine', 'vEngine', '未连接', 'bad');

    if (typeof st.nonce_age === 'number' && isFinite(st.nonce_age)) {
      const ok = st.nonce_age < 25;
      chip('dNonce', 'vNonce', ok ? '正常' : '断流', ok ? 'good' : 'bad', Math.round(st.nonce_age) + 's');
    } else if (st.nonce_age === null) chip('dNonce', 'vNonce', booting() ? '连接中' : '断流', booting() ? '' : 'bad');

    if (typeof st.daemon_age === 'number' && isFinite(st.daemon_age)) {
      const ok = st.daemon_age < 25;
      chip('dDaemon', 'vDaemon', ok ? '运行中' : '未运行', ok ? 'good' : 'bad', Math.round(st.daemon_age) + 's');
    } else if (st.daemon_age === null) chip('dDaemon', 'vDaemon', '未运行', 'bad');

    if (typeof st.bridge_clients === 'number') {
      chip('dBridge', 'vBridge', st.bridge_clients >= 1 ? '已连接' : '未连接',
           st.bridge_clients >= 1 ? 'good' : 'warn', st.bridge_clients + ' 个');
    }
  }

  /* ---- 工具调用：累计 / 进行中 / 最近一次 / 近 5 次 ---- */
  function paintTools() {
    if (!st.got) return;
    const total = st.tools_total | 0;
    let sum = '累计 ' + total + ' 次';
    if (st.tools_running) sum += ' · 进行中 ' + st.tools_running;
    set('tTotal', sum, 'v');
    const L = st.tools_last;
    if (!L) set('tLast', '尚无调用', 'v');
    else {
      const state = L.ok === null ? '进行中' : L.ok ? '成功' : '失败';
      set('tLast', L.name + ' · ' + fmtAge(L.age) + ' · ' + state +
          (L.ok !== null && L.ms != null ? ' · ' + fmtDur(L.ms) : ''),
          'v' + (L.ok === null ? ' warn' : L.ok ? '' : ' bad'));
    }
    const rows = (st.tools_recent || []).slice().reverse();
    const el = $('tRows'); if (!el) return;
    el.textContent = '';
    for (const r of rows) {
      let res, cls;
      if (r.ok === null) { res = '进行中'; cls = 'run'; }
      else if (r.ok) { res = '✓ ' + fmtDur(r.ms); cls = 'ok'; }
      else { res = '✕ ' + (r.ms != null ? fmtDur(r.ms) : '失败'); cls = 'bad'; }
      const row = document.createElement('div'); row.className = 'tlist';
      const nm = document.createElement('span'); nm.className = 'tname';
      nm.title = r.name || ''; nm.textContent = r.name || '';
      const rs = document.createElement('span'); rs.className = 'tres ' + cls; rs.textContent = res;
      row.appendChild(nm); row.appendChild(rs); el.appendChild(row);
    }
  }

  function paintKv() {
    if (typeof st.nonce_age === 'number' && isFinite(st.nonce_age)) {
      const ok = st.nonce_age < 25;
      set('vBeat', fmtAge(st.nonce_age), 'v ' + (ok ? 'good' : 'bad'));
    } else if (st.got) set('vBeat', st.nonce_age === null ? (booting() ? '连接中' : '断流') : '—',
                           'v' + (booting() ? '' : ' bad'));
    set('err', lastErr || '—', lastErr ? 'v bad' : 'v');
    const e = $('err'); if (e) e.title = lastErr || '';
  }

  function paintSid() {
    const full = noSession ? null : sidShown;
    set('sid', full ? full.slice(0, 8) + '…' + full.slice(-4) : '—');
    const b = $('sidbtn'); if (b) { b.disabled = !full; b.title = full ? '点击复制 ' + full : ''; }
  }

  const paintAll = () => { paintBanner(); paintChain(); paintTools(); paintKv(); };

  /* ---- 自绑定：面板刚开/引擎线死时页面直调宿主注入的 binding(与守护 CDP 同一函数),
     不用干等守护 10 秒轮询周期。防抖: 间隔>=5 秒, 本页生命周期最多 3 次, 之后守护兜底 ---- */
  function selfBind() {
    if (typeof window.__burpHostEngagementBinding !== 'function' || bindCount >= 3) return;
    const now = Date.now();
    if (now - lastBind < 5000) return;
    const u = 'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g, c => {
      const r = Math.random() * 16 | 0; return (c === 'x' ? r : (r & 0x3 | 0x8)).toString(16); });
    try { window.__burpHostEngagementBinding(u); bindCount++; lastBind = now; nullSid = 0; }
    catch (e) { lastErr = 'bind: ' + e + ' · ' + new Date().toLocaleTimeString(); paintKv(); }
  }

  const later = (fn, ms) => { clearTimeout(fn._t); fn._t = setTimeout(fn, ms); };

  /* ---- 状态轮询（自适应：绿了 10 秒，没绿 3 秒快采尽快翻绿） ---- */
  const allGreen = () => st.got && st.engine_alive === true
    && typeof st.nonce_age === 'number' && st.nonce_age < 25
    && typeof st.daemon_age === 'number' && st.daemon_age < 25
    && st.bridge_clients >= 1;
  const poll = () => fetch('/burpai/status', {cache: 'no-store'}).then(r => r.json()).then(s => {
    fetchFailed = false; st = s || {}; st.got = true;
    paintAll();
    later(poll, allGreen() ? 10000 : FAST_MS);
  }).catch(() => { fetchFailed = true; paintBanner(); later(poll, FAST_MS); });
  poll();

  /* ---- 心跳（自适应：无 sid 时 2 秒加速找, 拿到后回 10 秒协议节奏） ---- */
  const tick = () => fetch('/burpai/nonce-target', {cache: 'no-store'}).then(r => r.json()).then(j => {
    if (j && j.sid) {
      nullSid = 0; noSession = false; sidShown = j.sid; paintSid();
      later(tick, BEAT_MS);
      return fetch('/api/v1/sessions/' + j.sid + '/messages', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({t: Date.now(), driver: 'atlab-v7'})
      });
    }
    noSession = true; nullSid++; paintSid(); paintBanner();
    if (nullSid >= 2) selfBind();
    later(tick, HUNT_MS);
  }).catch(e => {
    lastErr = String(e) + ' · ' + new Date().toLocaleTimeString();
    paintKv(); paintBanner();
    later(tick, BEAT_MS);
  });
  tick();

  /* ---- 45 秒自刷新（自愈兜底，机制不变） ---- */
  setTimeout(() => location.reload(), 45000);

  /* ---- 主题切换 ---- */
  const tbtn = $('themebtn');
  if (tbtn) tbtn.addEventListener('click', () => {
    const next = document.documentElement.getAttribute('data-theme') === 'light' ? 'dark' : 'light';
    document.documentElement.setAttribute('data-theme', next);
    try { document.cookie = 'burpai_theme=' + next + ';path=/;max-age=31536000'; } catch (e) {} });

  /* ---- 会话 id 点击复制 ---- */
  const sbtn = $('sidbtn');
  if (sbtn) sbtn.addEventListener('click', () => {
    if (!sidShown || noSession) return;
    const fallback = () => { try { const ta = document.createElement('textarea');
      ta.value = sidShown; ta.style.cssText = 'position:fixed;opacity:0';
      document.body.appendChild(ta); ta.select();
      const ok = document.execCommand('copy'); ta.remove(); return ok; } catch (e) { return false; } };
    const done = ok => { set('sid', ok ? '已复制 ✓' : '复制失败'); setTimeout(paintSid, 1200); };
    try {
      if (navigator.clipboard && navigator.clipboard.writeText)
        navigator.clipboard.writeText(sidShown).then(() => done(true), () => done(fallback()));
      else done(fallback());
    } catch (e) { done(fallback()); } });

  paintBanner(); paintSid();
})();
