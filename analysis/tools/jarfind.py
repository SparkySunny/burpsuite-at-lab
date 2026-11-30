"""在 jar 的全部 .class 常量池里搜明文字符串（常量池 UTF8 子串 = 引用关系 xref）。
用法: python jarfind.py [--jar 路径] "needle1" "needle2" ...
     默认 jar = 本目录向上三级的 burpsuite_pro.jar
输出: 每个命中的 needle -> 宿主 class 列表(截断40)
局限: 只能搜明文常量; 混淆串(a(II)池)用同目录 ZZ.java 解码。"""
import argparse
import os
import zipfile

DEFAULT_JAR = os.path.join(os.path.dirname(os.path.abspath(__file__)),
                           '..', '..', '..', 'burpsuite_pro.jar')

ap = argparse.ArgumentParser(
    description='在 jar 的全部 .class 常量池里搜明文字符串（引用关系 xref）。'
                '默认 jar = burpsuite_pro.jar')
ap.add_argument('needles', nargs='+', help='明文子串')
ap.add_argument('--jar', default=os.path.normpath(DEFAULT_JAR),
               help='目标 jar（默认: %(default)s）')
a = ap.parse_args()

needles = [n.encode() for n in a.needles]
hits = {n: [] for n in a.needles}

with zipfile.ZipFile(a.jar) as z:
    for name in z.namelist():
        if not name.endswith('.class'):
            continue
        b = z.read(name)
        for n, nd in zip(a.needles, needles):
            if nd in b:
                hits[n].append(name)

for n in a.needles:
    print('### %-40s %d classes' % (n, len(hits[n])))
    for c in hits[n][:40]:
        print('   ', c)
