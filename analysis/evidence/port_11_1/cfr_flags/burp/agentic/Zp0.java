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
import burp.agentic.Zgy;
import burp.agentic.Zqf;
import burp.agentic.Zxi;
import burp.agentic.Zyr;
import com.google.inject.Zm;
import com.google.inject.Zn;
import com.google.inject.name.Zx;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import net.portswigger.Zkf;
import net.portswigger.Zwte;

@Zn
public class Zp0
implements Zyr {
    private final Zten ZN;
    private final ScheduledExecutorService Zy;
    private final Zxi Zm;
    private boolean Zz;
    private static final String[] a;
    private static final String[] b;

    @Zm
    Zp0(Zten zten, Ztku ztku, Zam zam, Zj0e zj0e, Zu9c zu9c, Zcg zcg, Zcmc zcmc, @Zx(value="toolboxConnectionReconciler") ScheduledExecutorService scheduledExecutorService) {
        this.ZN = zten;
        this.Zy = scheduledExecutorService;
        this.Zm = new Zxi(zten, ztku, zam, zj0e, zu9c, zcg, zcmc, new Zgy(this));
    }

    @Override
    public synchronized void Zv() {
        try {
            if (this.Zz) {
                throw new IllegalStateException(Zp0.a(-7291, 27968));
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Zp0.a(illegalStateException);
        }
        this.Zz = true;
        Zqf.Zx(Zp0.a(-7290, -28415));
        this.ZN.Zq(this::lambda$start$0);
        this.ZN.Zw(this::lambda$start$2);
    }

    private void ZY(Runnable runnable) {
        try {
            this.Zy.execute(() -> Zp0.lambda$reconcileLater$0(runnable));
        }
        catch (RejectedExecutionException rejectedExecutionException) {
            Zqf.Zx(Zp0.a(-7293, 4801));
            Zwte.ZQ(rejectedExecutionException, Zkf.IGNORED);
        }
    }

    private void ZL(Runnable runnable, long l) {
        try {
            this.Zy.schedule(() -> Zp0.lambda$reconcileAfter$0(runnable), l, TimeUnit.MILLISECONDS);
        }
        catch (RejectedExecutionException rejectedExecutionException) {
            Zqf.Zx(Zp0.a(-7292, 11846));
            Zwte.ZQ(rejectedExecutionException, Zkf.IGNORED);
        }
    }

    private static void ZA(Runnable runnable) {
        try {
            runnable.run();
        }
        catch (RuntimeException runtimeException) {
            Zqf.ZC(Zp0.a(-7289, -22617), runtimeException.getClass().getSimpleName());
            Zwte.ZQ(runtimeException, Zkf.UNEXPECTED);
        }
    }

    @Override
    public void ZF() {
        this.Zm.Zk();
        try {
            this.Zy.submit(this.Zm::ZL).get(30L, TimeUnit.SECONDS);
        }
        catch (TimeoutException timeoutException) {
            Zwte.ZQ(timeoutException, Zkf.COMMON_RUNTIME_FAILURE);
            this.Zy.shutdownNow();
        }
        catch (ExecutionException | RejectedExecutionException exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
        }
        catch (InterruptedException interruptedException) {
            Zwte.ZQ(interruptedException, Zkf.COMMON_RUNTIME_FAILURE);
            Thread.currentThread().interrupt();
        }
        finally {
            this.Zy.shutdown();
        }
    }

    @Override
    public boolean ZI() {
        return true;
    }

    private static void lambda$reconcileAfter$0(Runnable runnable) {
        Zp0.ZA(runnable);
    }

    private static void lambda$reconcileLater$0(Runnable runnable) {
        Zp0.ZA(runnable);
    }

    private void lambda$start$2(Zivq zivq) {
        Zqf.Zx(Zp0.a(-7294, 17297));
        this.ZY(() -> this.lambda$start$3(zivq));
    }

    private void lambda$start$3(Zivq zivq) {
        this.Zm.ZE(zivq);
    }

    private void lambda$start$0(Zv7u zv7u) {
        this.ZY(() -> this.lambda$start$1(zv7u));
    }

    private void lambda$start$1(Zv7u zv7u) {
        this.Zm.Zm(zv7u);
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[6];
                var3_1 = 0;
                var2_2 = "iw\u00e7\u00ae\u0002c\u00ef\u0017\u00d9\u00cf\u00d2\u00bfA\u0083Z\u00faq\u00ae\u0096\u008c\u00ca\u0082\u000b\u0006O\u00ee\u00f5\u00b1M\u00a5\u0017_?\u00f2?\u0002%\u00f3R7/\u00fa\u0098[\u001d\u008d\u00ab0$\u0097\u00ad\u007f((\u00b7I)\u00b2\u0005\u001e:/\u00c8\u0093:\u00ff\u00d4l\u00c9\u001fitEP-\u0095\u00e9\u00a9\u00e4T\u00cf 0\u00a5\u00a3c\u000b\u00c8\u00179%3\u00b5-U}\\6\u00b8W\u008d\u008f\u00e5\u001cE\u00ddV\u00d9z\u00fb\u00cf\u00d03\u00df\u00a91u\u00d8\u0018\u00b4x\u00b2\"\u00bf\u0002\u00ec4\u00ef\u001a\u00c7iN\u008d\u0018Z\u00db\u00aa\u0094\u0014\f\u001a\u00b9\u00b8/\u0094{\u009a\u00b2\u001fM:\u00d0\u001c\u00ab\\\u0091\u00ce\b!\u00b3X2\u00b8\u00e9";
                var4_3 = "iw\u00e7\u00ae\u0002c\u00ef\u0017\u00d9\u00cf\u00d2\u00bfA\u0083Z\u00faq\u00ae\u0096\u008c\u00ca\u0082\u000b\u0006O\u00ee\u00f5\u00b1M\u00a5\u0017_?\u00f2?\u0002%\u00f3R7/\u00fa\u0098[\u001d\u008d\u00ab0$\u0097\u00ad\u007f((\u00b7I)\u00b2\u0005\u001e:/\u00c8\u0093:\u00ff\u00d4l\u00c9\u001fitEP-\u0095\u00e9\u00a9\u00e4T\u00cf 0\u00a5\u00a3c\u000b\u00c8\u00179%3\u00b5-U}\\6\u00b8W\u008d\u008f\u00e5\u001cE\u00ddV\u00d9z\u00fb\u00cf\u00d03\u00df\u00a91u\u00d8\u0018\u00b4x\u00b2\"\u00bf\u0002\u00ec4\u00ef\u001a\u00c7iN\u008d\u0018Z\u00db\u00aa\u0094\u0014\f\u001a\u00b9\u00b8/\u0094{\u009a\u00b2\u001fM:\u00d0\u001c\u00ab\\\u0091\u00ce\b!\u00b3X2\u00b8\u00e9".length();
                var1_4 = 40;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 74;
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
                    var2_2 = "w\u001a\u00ed\u00ca\u008a&7v\u000b*A\u00ca\u00fa\u00e4\u00e4\u00dfo\u00c3\u009c\u00e8B\u00c7\u00d3g\u009d\u000bf\u00c4\u00f6\u00c2\u00bbz)\u0098(w\u00bc\n\\\u00d2\u00c7\u0000v7\u00cd-\u00ba,`\u00faj\u00ed\u00a0Y4\u00a4T)1w\u00df\u00e8\u00c0*\u00e8\u00e8\u0083:=2\u00917\u00ac\u00be\u00e3\u0091l1u\u001b\u0007\u00eb)\naR\u00bfP\u000f@\u00e1\u00d4\u0097\u00a2gh\u00df=\u001a";
                    var4_3 = "w\u001a\u00ed\u00ca\u008a&7v\u000b*A\u00ca\u00fa\u00e4\u00e4\u00dfo\u00c3\u009c\u00e8B\u00c7\u00d3g\u009d\u000bf\u00c4\u00f6\u00c2\u00bbz)\u0098(w\u00bc\n\\\u00d2\u00c7\u0000v7\u00cd-\u00ba,`\u00faj\u00ed\u00a0Y4\u00a4T)1w\u00df\u00e8\u00c0*\u00e8\u00e8\u0083:=2\u00917\u00ac\u00be\u00e3\u0091l1u\u001b\u0007\u00eb)\naR\u00bfP\u000f@\u00e1\u00d4\u0097\u00a2gh\u00df=\u001a".length();
                    var1_4 = 43;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 47;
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
                            v15 = 17;
                            break;
                        }
                        case 1: {
                            v15 = 52;
                            break;
                        }
                        case 2: {
                            v15 = 90;
                            break;
                        }
                        case 3: {
                            v15 = 43;
                            break;
                        }
                        case 4: {
                            v15 = 86;
                            break;
                        }
                        case 5: {
                            v15 = 94;
                            break;
                        }
                        default: {
                            v15 = 48;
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
        Zp0.a = var5;
        Zp0.b = new String[6];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFFE387) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 174;
                case 1 -> 224;
                case 2 -> 158;
                case 3 -> 85;
                case 4 -> 100;
                case 5 -> 200;
                case 6 -> 186;
                case 7 -> 195;
                case 8 -> 148;
                case 9 -> 147;
                case 10 -> 116;
                case 11 -> 121;
                case 12 -> 160;
                case 13 -> 103;
                case 14 -> 196;
                case 15 -> 216;
                case 16 -> 246;
                case 17 -> 169;
                case 18 -> 134;
                case 19 -> 19;
                case 20 -> 188;
                case 21 -> 250;
                case 22 -> 183;
                case 23 -> 226;
                case 24 -> 7;
                case 25 -> 241;
                case 26 -> 165;
                case 27 -> 155;
                case 28 -> 15;
                case 29 -> 66;
                case 30 -> 99;
                case 31 -> 78;
                case 32 -> 219;
                case 33 -> 64;
                case 34 -> 222;
                case 35 -> 190;
                case 36 -> 230;
                case 37 -> 203;
                case 38 -> 154;
                case 39 -> 150;
                case 40 -> 249;
                case 41 -> 108;
                case 42 -> 124;
                case 43 -> 102;
                case 44 -> 181;
                case 45 -> 16;
                case 46 -> 55;
                case 47 -> 91;
                case 48 -> 123;
                case 49 -> 68;
                case 50 -> 65;
                case 51 -> 112;
                case 52 -> 31;
                case 53 -> 87;
                case 54 -> 98;
                case 55 -> 161;
                case 56 -> 138;
                case 57 -> 227;
                case 58 -> 75;
                case 59 -> 170;
                case 60 -> 58;
                case 61 -> 248;
                case 62 -> 245;
                case 63 -> 156;
                case 64 -> 136;
                case 65 -> 231;
                case 66 -> 22;
                case 67 -> 81;
                case 68 -> 211;
                case 69 -> 11;
                case 70 -> 84;
                case 71 -> 1;
                case 72 -> 191;
                case 73 -> 164;
                case 74 -> 253;
                case 75 -> 69;
                case 76 -> 149;
                case 77 -> 104;
                case 78 -> 238;
                case 79 -> 115;
                case 80 -> 215;
                case 81 -> 42;
                case 82 -> 37;
                case 83 -> 193;
                case 84 -> 182;
                case 85 -> 86;
                case 86 -> 46;
                case 87 -> 18;
                case 88 -> 209;
                case 89 -> 57;
                case 90 -> 106;
                case 91 -> 236;
                case 92 -> 133;
                case 93 -> 48;
                case 94 -> 153;
                case 95 -> 131;
                case 96 -> 3;
                case 97 -> 38;
                case 98 -> 47;
                case 99 -> 2;
                case 100 -> 239;
                case 101 -> 145;
                case 102 -> 127;
                case 103 -> 90;
                case 104 -> 141;
                case 105 -> 34;
                case 106 -> 235;
                case 107 -> 201;
                case 108 -> 113;
                case 109 -> 89;
                case 110 -> 229;
                case 111 -> 208;
                case 112 -> 119;
                case 113 -> 39;
                case 114 -> 223;
                case 115 -> 114;
                case 116 -> 29;
                case 117 -> 111;
                case 118 -> 168;
                case 119 -> 221;
                case 120 -> 237;
                case 121 -> 126;
                case 122 -> 166;
                case 123 -> 130;
                case 124 -> 252;
                case 125 -> 4;
                case 126 -> 9;
                case 127 -> 45;
                case 128 -> 192;
                case 129 -> 6;
                case 130 -> 189;
                case 131 -> 36;
                case 132 -> 118;
                case 133 -> 163;
                case 134 -> 151;
                case 135 -> 172;
                case 136 -> 24;
                case 137 -> 180;
                case 138 -> 228;
                case 139 -> 35;
                case 140 -> 220;
                case 141 -> 198;
                case 142 -> 117;
                case 143 -> 44;
                case 144 -> 10;
                case 145 -> 214;
                case 146 -> 70;
                case 147 -> 251;
                case 148 -> 43;
                case 149 -> 59;
                case 150 -> 56;
                case 151 -> 30;
                case 152 -> 53;
                case 153 -> 54;
                case 154 -> 139;
                case 155 -> 120;
                case 156 -> 101;
                case 157 -> 83;
                case 158 -> 140;
                case 159 -> 128;
                case 160 -> 107;
                case 161 -> 14;
                case 162 -> 8;
                case 163 -> 71;
                case 164 -> 247;
                case 165 -> 187;
                case 166 -> 242;
                case 167 -> 142;
                case 168 -> 202;
                case 169 -> 41;
                case 170 -> 152;
                case 171 -> 179;
                case 172 -> 194;
                case 173 -> 33;
                case 174 -> 177;
                case 175 -> 23;
                case 176 -> 225;
                case 177 -> 197;
                case 178 -> 62;
                case 179 -> 92;
                case 180 -> 28;
                case 181 -> 52;
                case 182 -> 82;
                case 183 -> 95;
                case 184 -> 125;
                case 185 -> 17;
                case 186 -> 20;
                case 187 -> 157;
                case 188 -> 77;
                case 189 -> 210;
                case 190 -> 233;
                case 191 -> 199;
                case 192 -> 135;
                case 193 -> 60;
                case 194 -> 185;
                case 195 -> 76;
                case 196 -> 207;
                case 197 -> 50;
                case 198 -> 240;
                case 199 -> 213;
                case 200 -> 63;
                case 201 -> 146;
                case 202 -> 51;
                case 203 -> 143;
                case 204 -> 93;
                case 205 -> 129;
                case 206 -> 212;
                case 207 -> 96;
                case 208 -> 26;
                case 209 -> 25;
                case 210 -> 97;
                case 211 -> 73;
                case 212 -> 74;
                case 213 -> 105;
                case 214 -> 67;
                case 215 -> 159;
                case 216 -> 40;
                case 217 -> 109;
                case 218 -> 88;
                case 219 -> 132;
                case 220 -> 21;
                case 221 -> 27;
                case 222 -> 94;
                case 223 -> 80;
                case 224 -> 137;
                case 225 -> 204;
                case 226 -> 171;
                case 227 -> 218;
                case 228 -> 49;
                case 229 -> 205;
                case 230 -> 184;
                case 231 -> 72;
                case 232 -> 232;
                case 233 -> 206;
                case 234 -> 13;
                case 235 -> 79;
                case 236 -> 162;
                case 237 -> 167;
                case 238 -> 61;
                case 239 -> 244;
                case 240 -> 5;
                case 241 -> 254;
                case 242 -> 173;
                case 243 -> 234;
                case 244 -> 178;
                case 245 -> 243;
                case 246 -> 144;
                case 247 -> 32;
                case 248 -> 110;
                case 249 -> 255;
                case 250 -> 0;
                case 251 -> 12;
                case 252 -> 175;
                case 253 -> 122;
                case 254 -> 217;
                default -> 176;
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
            Zp0.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

