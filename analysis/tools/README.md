# analysis/tools —— 逆向工具箱

**jar/class/APK 逆向一律先跑本工具箱（`rt help`），禁止从零手写解析器（除非说明理由）。**

## 单入口 rt.py

    rt xref <类名> [jar]       谁引用了这个类（常量池 xref；burp.Zvba → 内部名 burp/Zvba）
    rt find <子串> [jar]       原始常量池子串搜索（明文字符串定位）
    rt src  <类名> [jar]       CFR 反编译单类 → Java 源码（快读）
    rt bc   <类名> [jar]       javap -c -p 字节码（定案——反编译器边角会错，字节码唯一权威）
    rt apk  <文件> [输出目录]   jadx 反编译 APK/Dex（jadx 主场；jar 场景用 src/bc；目录省略 = 输入文件旁 <file>-src）

jar 省略 = 默认 burpsuite_pro.jar（本目录向上三级）。javap/jar/java 走系统 JDK PATH。

## 标准工作流

xref/find 定引用者 → src 快读结构 → bc 定案方法体 → 对活目标反射验证（Burp 活体经 run_custom_script，剪枝铁律见 PRINCIPLES §9）。

## Agent 入口 rt_mcp.py

stdio MCP server（`re-toolbox`）：initialize 时把上面的规则注入会话，工具面 = xref/find/src/bytecode/apk。
工作目录注册（.mcp.json）：

    "re-toolbox": {"command": "python", "args": ["<at_lab>/analysis/tools/rt_mcp.py"]}

零依赖纯标准库，每会话按需拉起、结束即死。

已知边界：串行处理（一次一个 tools/call，够用——逆向调用本身分钟级）；180s 到点即杀（超大 APK 的 jadx 全量反编译可能超——先 `rt apk` 落目录再按文件读）；输出超 100k 字符保头 60k 保尾 30k、中间标注省略。

## 其余工具（内部/调试）

- jarfind.py —— xref/find 的引擎（`--jar` 可选）
- cfr.jar —— src 的引擎（Maven Central, 0.152）
- Dump* / ZZ.java —— 混淆串 a(II) 池解码
- cdp.py —— 面板 WebView 的 CDP 操作
- bridge_test.py / parallel_test.py —— 伪云桥联测
