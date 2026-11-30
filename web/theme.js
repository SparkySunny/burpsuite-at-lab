/* 主题先行(?theme= 参数 > burpai_theme cookie > 暗色),刷新不闪色。
   外置文件: burpai.internal 面板 CSP 只放行同源 script(script-src 'self'), 内联 script 会被拦。 */
(function(){try{var q=/[?&]theme=(light|dark)/.exec(location.search);
var m=/(?:^|;\s*)burpai_theme=(light|dark)(?:;|$)/.exec(document.cookie);
document.documentElement.setAttribute('data-theme',(q&&q[1])||(m&&m[1])||'dark');}catch(e){}})();
