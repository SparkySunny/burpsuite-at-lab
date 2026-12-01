/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zcmc;
import burp.Zivq;
import burp.Zj0e;
import burp.Zten;
import burp.Ztku;
import burp.Zu9c;
import burp.Zv7u;
import burp.agentic.Zam;
import burp.agentic.Zcg;
import burp.agentic.Zhz;
import burp.agentic.Zn;
import burp.agentic.Zn2;
import burp.agentic.Zqf;
import burp.agentic.Zxf;
import burp.ai.sdk.mcp.ActivationResult;
import java.time.Instant;
import net.portswigger.Zkf;
import net.portswigger.Zwte;
import net.portswigger.Zxz;
import org.slf4j.Zg;
import org.slf4j.Zm;

final class Zxi {
    static final Zxz Zh;
    private static final Zm ZS;
    private final Zten ZZ;
    private final Ztku ZJ;
    private final Zam ZH;
    private final Zj0e ZE;
    private final Zu9c ZT;
    private final Zcg Zm;
    private final Zcmc ZF;
    private final long Zg;
    private final Zxf Zp;
    private volatile boolean ZU;
    private int Zt;
    private Zn2 ZR;
    private Zivq Zx;
    private Zn ZG;
    private static final String[] a;
    private static final String[] b;

    Zxi(Zten zten, Ztku ztku, Zam zam, Zj0e zj0e, Zu9c zu9c, Zcg zcg, Zcmc zcmc, Zxf zxf) {
        this(zten, ztku, zam, zj0e, zu9c, zcg, zcmc, 20000L, zxf);
    }

    Zxi(Zten zten, Ztku ztku, Zam zam, Zj0e zj0e, Zu9c zu9c, Zcg zcg, Zcmc zcmc, long l, Zxf zxf) {
        this.ZZ = zten;
        this.ZJ = ztku;
        this.ZH = zam;
        this.ZE = zj0e;
        this.ZT = zu9c;
        this.Zm = zcg;
        this.ZF = zcmc;
        this.Zg = l;
        this.Zp = zxf;
    }

    void ZE(Zivq zivq) {
        try {
            if (this.ZU) {
                Zqf.Zx(Zxi.a(-7066, 9901));
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zxi.a(runtimeException);
        }
        try {
            if (this.ZR != null) {
                Zqf.Zx(Zxi.a(-7065, 15722));
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zxi.a(runtimeException);
        }
        try {
            if (!this.Zz(zivq)) {
                Zqf.Zx(Zxi.a(-7068, 4880));
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zxi.a(runtimeException);
        }
        this.ZS(zivq);
    }

    void Zm(Zv7u zv7u) {
        block10: {
            String string;
            block8: {
                string = Zhz.ZjI();
                try {
                    try {
                        if (!this.ZU && zv7u.ZoA() == this.ZZ.ZH()) break block8;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zxi.a(runtimeException);
                    }
                    return;
                }
                catch (RuntimeException runtimeException) {
                    throw Zxi.a(runtimeException);
                }
            }
            try {
                block9: {
                    try {
                        this.Zi();
                        if (!this.Zg(zv7u.ZoW())) break block9;
                        this.ZH(zv7u);
                        if (string == null) break block10;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zxi.a(runtimeException);
                    }
                }
                this.Zj(zv7u);
            }
            catch (RuntimeException runtimeException) {
                throw Zxi.a(runtimeException);
            }
        }
    }

    void Zk() {
        this.ZU = true;
    }

    void ZL() {
        try {
            this.ZU = true;
            this.Zi();
            if (this.ZR != null) {
                this.ZR.ZF();
                this.ZR = null;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zxi.a(runtimeException);
        }
    }

    private boolean Zg(Zivq zivq) {
        boolean bl;
        block7: {
            block6: {
                try {
                    try {
                        try {
                            if (this.ZR == null || !this.ZR.ZK()) break block6;
                        }
                        catch (RuntimeException runtimeException) {
                            throw Zxi.a(runtimeException);
                        }
                        if (!zivq.ZY(this.Zx)) break block6;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zxi.a(runtimeException);
                    }
                    bl = true;
                    break block7;
                }
                catch (RuntimeException runtimeException) {
                    throw Zxi.a(runtimeException);
                }
            }
            bl = false;
        }
        return bl;
    }

    private boolean Zz(Zivq zivq) {
        return this.ZZ.ZG().filter(zivq::equals).isPresent();
    }

    private void ZH(Zv7u zv7u) {
        Zn zn;
        int n = zv7u.ZoA();
        Runnable runnable = zv7u.ZoP().get();
        this.ZG = zn = new Zn(n, zv7u.ZoW(), runnable);
        this.ZZ.ZV(n);
        this.ZJ.Zj(zv7u.ZoW());
        zn.Zr.update(this.ZR.Zx().subscribe(arg_0 -> this.lambda$beginHandover$0(zn, arg_0), arg_0 -> this.lambda$beginHandover$2(zn, arg_0)));
    }

    private void Zn(Zn zn) {
        try {
            if (this.ZG != zn) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zxi.a(runtimeException);
        }
        this.ZG = null;
        this.Zx = zn.ZG;
        this.ZZ.Zt(zn.Zh);
    }

    private void Zm(Zn zn) {
        try {
            if (this.ZG != zn) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zxi.a(runtimeException);
        }
        this.ZG = null;
        zn.ZI.run();
        this.ZJ.Zj(this.Zx);
        this.ZZ.Z_(zn.Zh, Zh);
    }

    private void Zi() {
        Zn zn = this.ZG;
        try {
            this.ZG = null;
            if (zn == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zxi.a(runtimeException);
        }
        try {
            if (zn.ZD.get()) {
                this.Zx = zn.ZG;
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zxi.a(runtimeException);
        }
        zn.Zr.dispose();
        zn.ZI.run();
        this.ZJ.Zj(this.Zx);
    }

    private void Zj(Zv7u zv7u) {
        int n;
        block9: {
            boolean bl;
            Zn2 zn2;
            block11: {
                block10: {
                    n = zv7u.ZoA();
                    this.ZZ.ZV(n);
                    zn2 = this.ZR;
                    try {
                        try {
                            try {
                                this.ZR = null;
                                if (zn2 == null) break block9;
                                if (this.Zx == null) break block10;
                            }
                            catch (RuntimeException runtimeException) {
                                throw Zxi.a(runtimeException);
                            }
                            if (this.Zx.Zi5().equals(zv7u.ZoW().Zi5())) break block10;
                        }
                        catch (RuntimeException runtimeException) {
                            throw Zxi.a(runtimeException);
                        }
                        bl = true;
                        break block11;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zxi.a(runtimeException);
                    }
                }
                bl = false;
            }
            boolean bl2 = bl;
            this.Zx(zn2, bl2);
            zn2.ZF();
        }
        try {
            zv7u.ZoP().get();
            if (this.ZU) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zxi.a(runtimeException);
        }
        this.ZE.ZD();
        this.ZT.Zi();
        this.ZZ.Zr(n);
        this.ZS(zv7u.ZoW());
    }

    private void Zx(Zn2 zn2, boolean bl) {
        Instant instant = this.ZF.ZI().plusMillis(this.Zg);
        while (true) {
            block10: {
                block11: {
                    block9: {
                        try {
                            try {
                                zn2.Zc();
                                if (this.Zm.ZQ() != 0 || zn2.ZD() != 0) break block9;
                            }
                            catch (RuntimeException runtimeException) {
                                throw Zxi.a(runtimeException);
                            }
                            return;
                        }
                        catch (RuntimeException runtimeException) {
                            throw Zxi.a(runtimeException);
                        }
                    }
                    try {
                        try {
                            if (this.ZF.ZI().isBefore(instant)) break block10;
                            if (!bl) break block11;
                        }
                        catch (RuntimeException runtimeException) {
                            throw Zxi.a(runtimeException);
                        }
                        zn2.Zo();
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zxi.a(runtimeException);
                    }
                }
                return;
            }
            Zxi.Zc(200L);
        }
    }

    private static void Zc(long l) {
        try {
            Thread.sleep(l);
        }
        catch (InterruptedException interruptedException) {
            Zwte.ZQ(interruptedException, Zkf.COMMON_RUNTIME_FAILURE);
            Thread.currentThread().interrupt();
        }
    }

    private void ZS(Zivq zivq) {
        this.Zx = zivq;
        this.ZJ.Zj(zivq);
        try {
            Zqf.Zx(Zxi.a(-7059, -29221));
            this.ZR = this.ZH.Zo(zivq);
            Zqf.Zx(Zxi.a(-7069, 210));
            this.ZR.Zv();
            this.Zt = 0;
        }
        catch (RuntimeException runtimeException) {
            Zwte.ZQ(runtimeException, Zkf.UNEXPECTED);
            this.ZU();
            this.ZE(zivq, runtimeException);
        }
    }

    private void ZU() {
        Zn2 zn2 = this.ZR;
        try {
            this.ZR = null;
            if (zn2 == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zxi.a(runtimeException);
        }
        try {
            zn2.ZF();
        }
        catch (RuntimeException runtimeException) {
            Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
        }
    }

    private void ZE(Zivq zivq, RuntimeException runtimeException) {
        ++this.Zt;
        long l = Zxi.ZG(this.Zt);
        ZS.Zr(Zxi.a(-7067, -13228), this.Zt, l, runtimeException);
        this.Zp.ZS(() -> this.lambda$retryStartLater$0(zivq), l);
    }

    private void ZP(Zivq zivq) {
        block7: {
            try {
                block6: {
                    try {
                        try {
                            if (this.ZU || this.ZR != null) break block6;
                        }
                        catch (RuntimeException runtimeException) {
                            throw Zxi.a(runtimeException);
                        }
                        if (this.Zz(zivq)) break block7;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zxi.a(runtimeException);
                    }
                }
                Zqf.Zx(Zxi.a(-7071, -24402));
                return;
            }
            catch (RuntimeException runtimeException) {
                throw Zxi.a(runtimeException);
            }
        }
        this.ZS(zivq);
    }

    private static long ZG(int n) {
        return Math.min(60000L, 1000L << Math.min(n - 1, 30));
    }

    private static Exception ZN(Throwable throwable) {
        Exception exception;
        if (throwable instanceof Exception) {
            Exception exception2 = (Exception)throwable;
            exception = exception2;
        } else {
            exception = new RuntimeException(throwable);
        }
        return exception;
    }

    private void lambda$retryStartLater$0(Zivq zivq) {
        this.ZP(zivq);
    }

    private void lambda$beginHandover$2(Zn zn, Throwable throwable) {
        Zwte.ZQ(Zxi.ZN(throwable), Zkf.COMMON_RUNTIME_FAILURE);
        this.Zp.ZD(() -> this.lambda$beginHandover$3(zn));
    }

    private void lambda$beginHandover$3(Zn zn) {
        this.Zm(zn);
    }

    private void lambda$beginHandover$0(Zn zn, ActivationResult activationResult) {
        zn.ZD.set(true);
        this.Zp.ZD(() -> this.lambda$beginHandover$1(zn));
    }

    private void lambda$beginHandover$1(Zn zn) {
        this.Zn(zn);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[9];
                var3_1 = 0;
                var2_2 = "\u001d\u00ae\u001be\u00ad\u00e3x\u00ff>\u0091-\u0017\\/\u00ed\u00b6\u0097\u0005w\u00db447\u00fb\u00ca{:1#\u00eeL\u00a2\"|C\u00e5\u00b9D9\u00dan\u00f9\u00f0\u00e6R\u00db]%\u00a7<K\u00d0\u00b6m*\u00dfH\u00deA\u00cd\u00bd\u00fbyf\u0007F\\\u00ac.\u00d6\u00bd\u00e5\u0001\u00b5;]z\u00f2gD:\u0003E\u00e8C\tk7\u00db\\X\u00ef\u00c0\u0098LfHIV\u00d5\u00f1-\u00e2\u00dct\u001f{k\u00fa\u0011n\u00daG\u001b\u008d\u00c3\u00c6\u009f\u0013GZS\u00a0S\u00e50\u00d8\u00e69\u00a7\u00e5\u00ac\u001b\u0010=anu\u00e5\u00b4j\u001dO+\u0002qC8\u00de\u00bd\u00f8\u00d3\u00d4\u001f\u00ce\u0096\u0018W\\\u0016\u00b0U\u00ca\u00d3q\u00fe\u00dbW\u00ee\u0096\u00ec*\u0017\u0015\u008d\r\u0090\u00f4k\u00bd\u0091[\u00bb\u00cf\u00d2\u00af\u00fe\u009f9\u0014\u00ea\u00b8\u0019\u00b2\u000e\u00c55\"\u0081\u001d\u0018\u00b9\u00d5\u00bc\u00b8\u001f\u00fc\u00f7\u009c\u00e8%\u00a7\u0087\u0090;w3\u009b\u00a7\u00f6\u00ab\"N\u00d3\u0015\u0003\u008a\u00e4\u00a4\u0014\u0001\u00fe\u0011'\u00a8\u00b4z8ks\u00bdF\u00c6\\Ib\u0082\u00b5B\u00f2:\u0002(\u0019-9s\u00acl\u001d{\u00b6\u00d4\u00f9\u00e1\u0090a\u00b9gOj*O\u00c3K\u009c\u0017.\u00f1\u00dd)::!=<\u0080\u00fa\u0017P\u00a1u\u00a35&\u00d66x\u00ee\u0013\u00aa\u00cb\u0013w>\u00a5\u00ae\u008e\u00c4:\u0002\u00dd\u00f2\u00a0\u00f4\u00b2\u00b1|\u0005\u00d0\u00b9l\u00d5\u009b0\u00d5Bh\u0002J\u0090\u00bf\u00bben\u00bbj`I\u00cb\b\u00fd\u00922V\"z\f]\nuX\u00a7bQ\u00bc\u00b9\u00d55\u00d0\u00cc\u00ff\u0001\u0011\\\u00df?\u00da\u001f\u0011\u0004sVy^ \u00c9\u008c\u00cf\u0084B\u00bf3X;\u00a0,l\u0003NbO\u00ee\r\u00b2\u000ew\u0094\u0097\u00b1";
                var4_3 = "\u001d\u00ae\u001be\u00ad\u00e3x\u00ff>\u0091-\u0017\\/\u00ed\u00b6\u0097\u0005w\u00db447\u00fb\u00ca{:1#\u00eeL\u00a2\"|C\u00e5\u00b9D9\u00dan\u00f9\u00f0\u00e6R\u00db]%\u00a7<K\u00d0\u00b6m*\u00dfH\u00deA\u00cd\u00bd\u00fbyf\u0007F\\\u00ac.\u00d6\u00bd\u00e5\u0001\u00b5;]z\u00f2gD:\u0003E\u00e8C\tk7\u00db\\X\u00ef\u00c0\u0098LfHIV\u00d5\u00f1-\u00e2\u00dct\u001f{k\u00fa\u0011n\u00daG\u001b\u008d\u00c3\u00c6\u009f\u0013GZS\u00a0S\u00e50\u00d8\u00e69\u00a7\u00e5\u00ac\u001b\u0010=anu\u00e5\u00b4j\u001dO+\u0002qC8\u00de\u00bd\u00f8\u00d3\u00d4\u001f\u00ce\u0096\u0018W\\\u0016\u00b0U\u00ca\u00d3q\u00fe\u00dbW\u00ee\u0096\u00ec*\u0017\u0015\u008d\r\u0090\u00f4k\u00bd\u0091[\u00bb\u00cf\u00d2\u00af\u00fe\u009f9\u0014\u00ea\u00b8\u0019\u00b2\u000e\u00c55\"\u0081\u001d\u0018\u00b9\u00d5\u00bc\u00b8\u001f\u00fc\u00f7\u009c\u00e8%\u00a7\u0087\u0090;w3\u009b\u00a7\u00f6\u00ab\"N\u00d3\u0015\u0003\u008a\u00e4\u00a4\u0014\u0001\u00fe\u0011'\u00a8\u00b4z8ks\u00bdF\u00c6\\Ib\u0082\u00b5B\u00f2:\u0002(\u0019-9s\u00acl\u001d{\u00b6\u00d4\u00f9\u00e1\u0090a\u00b9gOj*O\u00c3K\u009c\u0017.\u00f1\u00dd)::!=<\u0080\u00fa\u0017P\u00a1u\u00a35&\u00d66x\u00ee\u0013\u00aa\u00cb\u0013w>\u00a5\u00ae\u008e\u00c4:\u0002\u00dd\u00f2\u00a0\u00f4\u00b2\u00b1|\u0005\u00d0\u00b9l\u00d5\u009b0\u00d5Bh\u0002J\u0090\u00bf\u00bben\u00bbj`I\u00cb\b\u00fd\u00922V\"z\f]\nuX\u00a7bQ\u00bc\u00b9\u00d55\u00d0\u00cc\u00ff\u0001\u0011\\\u00df?\u00da\u001f\u0011\u0004sVy^ \u00c9\u008c\u00cf\u0084B\u00bf3X;\u00a0,l\u0003NbO\u00ee\r\u00b2\u000ew\u0094\u0097\u00b1".length();
                var1_4 = 74;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 99;
                    v1 = ++var0_5;
                    v2 = var2_2.substring(v1, v1 + var1_4);
                    v3 = -1;
                    break block19;
                    break;
                }
lbl13:
                // 1 sources

                while (true) {
                    var5[var3_1++] = v4.intern();
                    if ((var0_5 += var1_4) < var4_3) {
                        var1_4 = var2_2.charAt(var0_5);
                        ** continue;
                    }
                    var2_2 = "H\u00d3\u00ce\u00cbk-:M\u00c7\u00a0@\u00b9-\u008f\u001f\u00e3\u0000aY\u00e5\u0094\u00e9\u00ca\u00ef\u00f5\u00b2_#\u00ca\u0091^\u00c3\u00daZ\u0087\u00d2\u00a8\u0086\u00edn\u00888j\bnx";
                    var4_3 = "H\u00d3\u00ce\u00cbk-:M\u00c7\u00a0@\u00b9-\u008f\u001f\u00e3\u0000aY\u00e5\u0094\u00e9\u00ca\u00ef\u00f5\u00b2_#\u00ca\u0091^\u00c3\u00daZ\u0087\u00d2\u00a8\u0086\u00edn\u00888j\bnx".length();
                    var1_4 = 14;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 51;
                        v5 = ++var0_5;
                        v2 = var2_2.substring(v5, v5 + var1_4);
                        v3 = 0;
                        break block19;
                        break;
                    }
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var5[var3_1++] = v4.intern();
                    if ((var0_5 += var1_4) < var4_3) {
                        var1_4 = var2_2.charAt(var0_5);
                        ** continue;
                    }
                    break block20;
                    break;
                }
            }
            v6 = v2.toCharArray();
            v7 = v6.length;
            var6_6 = 0;
            v8 = v0;
            v9 = v6;
            v10 = v7;
            if (v7 > 1) ** GOTO lbl85
            do {
                v11 = v8;
                v9 = v9;
                v12 = v9;
                v13 = v8;
                v14 = var6_6;
                while (true) {
                    switch (var6_6 % 7) {
                        case 0: {
                            v15 = 35;
                            break;
                        }
                        case 1: {
                            v15 = 35;
                            break;
                        }
                        case 2: {
                            v15 = 98;
                            break;
                        }
                        case 3: {
                            v15 = 53;
                            break;
                        }
                        case 4: {
                            v15 = 109;
                            break;
                        }
                        case 5: {
                            v15 = 104;
                            break;
                        }
                        default: {
                            v15 = 57;
                        }
                    }
                    v12[v14] = (char)(v12[v14] ^ (v13 ^ v15));
                    ++var6_6;
                    v8 = v11;
                    if (v11 != 0) break;
                    v11 = v8;
                    v9 = v9;
                    v14 = v8;
                    v12 = v9;
                    v13 = v8;
                }
lbl85:
                // 2 sources

                v16 = v9;
                v10 = v10;
            } while (v10 > var6_6);
            v4 = new String(v16);
            switch (v3) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl95:
                // 1 sources

                ** continue;
            }
        }
        Zxi.a = var5;
        Zxi.b = new String[9];
        Zxi.Zh = new Zxz(Zxi.a(-7070, 1146), Zxi.a(-7072, -27981), true);
        Zxi.ZS = org.slf4j.Zg.Zi(Zxi.class);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFFE465) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 231;
                case 1 -> 53;
                case 2 -> 33;
                case 3 -> 17;
                case 4 -> 31;
                case 5 -> 114;
                case 6 -> 254;
                case 7 -> 98;
                case 8 -> 146;
                case 9 -> 200;
                case 10 -> 65;
                case 11 -> 95;
                case 12 -> 88;
                case 13 -> 243;
                case 14 -> 188;
                case 15 -> 198;
                case 16 -> 176;
                case 17 -> 180;
                case 18 -> 45;
                case 19 -> 18;
                case 20 -> 1;
                case 21 -> 50;
                case 22 -> 46;
                case 23 -> 192;
                case 24 -> 175;
                case 25 -> 168;
                case 26 -> 11;
                case 27 -> 220;
                case 28 -> 187;
                case 29 -> 194;
                case 30 -> 66;
                case 31 -> 110;
                case 32 -> 116;
                case 33 -> 248;
                case 34 -> 158;
                case 35 -> 155;
                case 36 -> 105;
                case 37 -> 128;
                case 38 -> 216;
                case 39 -> 89;
                case 40 -> 107;
                case 41 -> 199;
                case 42 -> 68;
                case 43 -> 186;
                case 44 -> 140;
                case 45 -> 34;
                case 46 -> 12;
                case 47 -> 70;
                case 48 -> 210;
                case 49 -> 111;
                case 50 -> 206;
                case 51 -> 152;
                case 52 -> 179;
                case 53 -> 19;
                case 54 -> 238;
                case 55 -> 164;
                case 56 -> 242;
                case 57 -> 253;
                case 58 -> 246;
                case 59 -> 74;
                case 60 -> 32;
                case 61 -> 170;
                case 62 -> 62;
                case 63 -> 3;
                case 64 -> 58;
                case 65 -> 26;
                case 66 -> 157;
                case 67 -> 73;
                case 68 -> 63;
                case 69 -> 141;
                case 70 -> 90;
                case 71 -> 40;
                case 72 -> 109;
                case 73 -> 244;
                case 74 -> 213;
                case 75 -> 169;
                case 76 -> 150;
                case 77 -> 61;
                case 78 -> 4;
                case 79 -> 222;
                case 80 -> 60;
                case 81 -> 208;
                case 82 -> 38;
                case 83 -> 36;
                case 84 -> 2;
                case 85 -> 127;
                case 86 -> 49;
                case 87 -> 218;
                case 88 -> 78;
                case 89 -> 101;
                case 90 -> 71;
                case 91 -> 255;
                case 92 -> 7;
                case 93 -> 75;
                case 94 -> 177;
                case 95 -> 132;
                case 96 -> 21;
                case 97 -> 167;
                case 98 -> 124;
                case 99 -> 92;
                case 100 -> 104;
                case 101 -> 203;
                case 102 -> 35;
                case 103 -> 182;
                case 104 -> 160;
                case 105 -> 131;
                case 106 -> 209;
                case 107 -> 165;
                case 108 -> 219;
                case 109 -> 166;
                case 110 -> 108;
                case 111 -> 22;
                case 112 -> 113;
                case 113 -> 204;
                case 114 -> 252;
                case 115 -> 215;
                case 116 -> 96;
                case 117 -> 195;
                case 118 -> 64;
                case 119 -> 77;
                case 120 -> 234;
                case 121 -> 171;
                case 122 -> 185;
                case 123 -> 191;
                case 124 -> 30;
                case 125 -> 178;
                case 126 -> 183;
                case 127 -> 129;
                case 128 -> 184;
                case 129 -> 172;
                case 130 -> 28;
                case 131 -> 226;
                case 132 -> 148;
                case 133 -> 85;
                case 134 -> 55;
                case 135 -> 197;
                case 136 -> 174;
                case 137 -> 67;
                case 138 -> 227;
                case 139 -> 247;
                case 140 -> 154;
                case 141 -> 138;
                case 142 -> 161;
                case 143 -> 56;
                case 144 -> 221;
                case 145 -> 173;
                case 146 -> 91;
                case 147 -> 10;
                case 148 -> 189;
                case 149 -> 37;
                case 150 -> 139;
                case 151 -> 97;
                case 152 -> 86;
                case 153 -> 149;
                case 154 -> 201;
                case 155 -> 9;
                case 156 -> 249;
                case 157 -> 72;
                case 158 -> 240;
                case 159 -> 24;
                case 160 -> 224;
                case 161 -> 237;
                case 162 -> 80;
                case 163 -> 93;
                case 164 -> 99;
                case 165 -> 84;
                case 166 -> 120;
                case 167 -> 228;
                case 168 -> 83;
                case 169 -> 145;
                case 170 -> 16;
                case 171 -> 115;
                case 172 -> 14;
                case 173 -> 51;
                case 174 -> 13;
                case 175 -> 130;
                case 176 -> 5;
                case 177 -> 196;
                case 178 -> 100;
                case 179 -> 27;
                case 180 -> 151;
                case 181 -> 225;
                case 182 -> 126;
                case 183 -> 29;
                case 184 -> 181;
                case 185 -> 250;
                case 186 -> 156;
                case 187 -> 135;
                case 188 -> 54;
                case 189 -> 142;
                case 190 -> 118;
                case 191 -> 136;
                case 192 -> 133;
                case 193 -> 112;
                case 194 -> 190;
                case 195 -> 214;
                case 196 -> 117;
                case 197 -> 57;
                case 198 -> 137;
                case 199 -> 20;
                case 200 -> 212;
                case 201 -> 230;
                case 202 -> 223;
                case 203 -> 6;
                case 204 -> 23;
                case 205 -> 236;
                case 206 -> 207;
                case 207 -> 81;
                case 208 -> 87;
                case 209 -> 44;
                case 210 -> 119;
                case 211 -> 59;
                case 212 -> 52;
                case 213 -> 47;
                case 214 -> 41;
                case 215 -> 123;
                case 216 -> 94;
                case 217 -> 122;
                case 218 -> 193;
                case 219 -> 8;
                case 220 -> 162;
                case 221 -> 69;
                case 222 -> 211;
                case 223 -> 125;
                case 224 -> 241;
                case 225 -> 232;
                case 226 -> 217;
                case 227 -> 147;
                case 228 -> 76;
                case 229 -> 239;
                case 230 -> 134;
                case 231 -> 235;
                case 232 -> 205;
                case 233 -> 202;
                case 234 -> 144;
                case 235 -> 106;
                case 236 -> 102;
                case 237 -> 143;
                case 238 -> 25;
                case 239 -> 153;
                case 240 -> 82;
                case 241 -> 159;
                case 242 -> 163;
                case 243 -> 43;
                case 244 -> 121;
                case 245 -> 245;
                case 246 -> 48;
                case 247 -> 15;
                case 248 -> 0;
                case 249 -> 42;
                case 250 -> 39;
                case 251 -> 251;
                case 252 -> 79;
                case 253 -> 229;
                case 254 -> 233;
                default -> 103;
            };
            int n6 = (n2 & 0xFF) - n5;
            if (n6 < 0) {
                n6 += 256;
            }
            if ((n4 = ((n2 & 0xFFFF) >>> 8) - n5) < 0) {
                n4 += 256;
            }
            int n7 = 0;
            while (n7 < cArray.length) {
                int n8 = n7 % 2;
                int n9 = n7;
                char[] cArray2 = cArray;
                char c = cArray[n9];
                if (n8 == 0) {
                    cArray2[n9] = (char)(c ^ n6);
                    n6 = ((n6 >>> 3 | n6 << 5) ^ cArray[n7]) & 0xFF;
                } else {
                    cArray2[n9] = (char)(c ^ n4);
                    n4 = ((n4 >>> 3 | n4 << 5) ^ cArray[n7]) & 0xFF;
                }
                ++n7;
            }
            Zxi.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

