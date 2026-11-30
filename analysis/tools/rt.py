#!/usr/bin/env python3
"""RE 工具箱单入口 —— jar/class/APK 逆向一律先跑本工具，禁止从零手写解析器（除非说明理由）。

用法:
  rt xref <类名> [jar]        谁引用了这个类（jarfind 常量池 xref；burp.Zvba -> 搜内部名 burp/Zvba）
  rt find <子串> [jar]        原始常量池子串搜索（jarfind 直通，明文字符串/类名定位）
  rt src  <类名> [jar]        CFR 反编译单类 -> Java 源码（快读；反编译器在 finally/synthetic 边角上会错）
  rt bc   <类名> [jar]        javap -c -p 字节码（定案，唯一权威）
  rt apk  <文件> [输出目录]    jadx 反编译 APK/Dex（jadx 主场；jar 场景一律用 src/bc）

类名 = 全限定（burp.Zvba）；jar 省略 = 默认 burpsuite_pro.jar（本目录向上三级）。
标准工作流: xref/find 定引用者 -> src 快读结构 -> bc 定案方法体 -> 对活目标反射验证。
"""
import os
import shutil
import subprocess
import sys
import tempfile

TOOLS = os.path.dirname(os.path.abspath(__file__))
DEFAULT_JAR = os.path.normpath(os.path.join(TOOLS, '..', '..', '..', 'burpsuite_pro.jar'))
CFR = os.path.join(TOOLS, 'cfr.jar')
JARFIND = os.path.join(TOOLS, 'jarfind.py')
JADX_FALLBACK = os.environ.get('JADX', '')   # 兜底: set/export JADX=<jadx 启动器绝对路径>


def jar_of(argv):
    jar = argv[1] if len(argv) > 1 else DEFAULT_JAR
    if not os.path.isfile(jar):
        sys.exit('jar not found: %s' % jar)
    return jar


def run_xref(argv):
    if not argv:
        sys.exit(__doc__)
    subprocess.call([sys.executable, JARFIND, '--jar', jar_of(argv),
                     argv[0].replace('.', '/')])


def run_find(argv):
    if not argv:
        sys.exit(__doc__)
    subprocess.call([sys.executable, JARFIND, '--jar', jar_of(argv), argv[0]])


def run_src(argv):
    if not argv:
        sys.exit(__doc__)
    cls, jar = argv[0], jar_of(argv)
    inner = cls.replace('.', '/') + '.class'
    with tempfile.TemporaryDirectory() as d:
        r = subprocess.run(['jar', 'xf', os.path.abspath(jar), inner], cwd=d,
                           capture_output=True, text=True)
        if not os.path.isfile(os.path.join(d, inner)):
            sys.exit('class not in jar: %s (%s)' % (cls, r.stderr.strip() or jar))
        subprocess.call(['java', '-jar', CFR, inner, '--silent', 'true'], cwd=d)


def run_bc(argv):
    if not argv:
        sys.exit(__doc__)
    subprocess.call(['javap', '-c', '-p', '-cp', jar_of(argv), argv[0]])


def run_apk(argv):
    if not argv:
        sys.exit(__doc__)
    jadx = shutil.which('jadx') or (JADX_FALLBACK if JADX_FALLBACK and os.path.isfile(JADX_FALLBACK) else None)
    if jadx is None:
        sys.exit('jadx not found: PATH 或 JADX 环境变量')
    if len(argv) > 1:
        out = argv[1]
    else:   # 默认输出挨着输入文件——cwd 可能是用户工作目录(MCP 场景),不能往那倒
        f = os.path.abspath(argv[0])
        out = os.path.join(os.path.dirname(f), os.path.splitext(os.path.basename(f))[0] + '-src')
    subprocess.call([jadx, '-d', out, argv[0]])
    print('sources -> %s' % out)


CMDS = {'xref': run_xref, 'find': run_find, 'src': run_src, 'bc': run_bc, 'apk': run_apk}


def main():
    # Windows 管道默认 cp936：中文在 Git Bash 乱码、rt_mcp 按 UTF-8 收会变问号 —— 统一 UTF-8。
    # stderr 同改（sys.exit 的中文走 stderr）；PYTHONIOENCODING 让 python 子进程（jarfind）同规则。
    sys.stdout.reconfigure(encoding='utf-8')
    sys.stderr.reconfigure(encoding='utf-8')
    os.environ['PYTHONIOENCODING'] = 'utf-8'
    argv = sys.argv[1:]
    if not argv or argv[0] in ('help', '-h', '--help'):
        print(__doc__)
        return
    fn = CMDS.get(argv[0])
    if fn is None:
        sys.exit('unknown command: %s\n\n%s' % (argv[0], __doc__))
    fn(argv[1:])


if __name__ == '__main__':
    main()
