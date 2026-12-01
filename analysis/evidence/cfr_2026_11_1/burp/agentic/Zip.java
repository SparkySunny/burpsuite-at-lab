/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zcmc;
import burp.Zrqz;
import burp.agentic.Zd4;
import burp.agentic.Zku;
import burp.agentic.Zsq;
import java.util.Base64;
import java.util.concurrent.TimeUnit;
import net.portswigger.Zqx;

public class Zip {
    static final long Zv;
    private static final Base64.Encoder ZD;
    private final byte[] Zl;
    private final Zcmc ZH;
    private final Zsq Zg = new Zsq();
    private final Zd4 ZX;
    private volatile byte[] Zr;
    private volatile byte[] Zt;
    private volatile String ZG;
    private volatile long ZU;
    private static final String[] a;
    private static final String[] b;

    public Zip(Zqx zqx, Zcmc zcmc, Zd4 zd4) {
        this.Zl = zqx.Ze().Zh(16);
        this.ZH = zcmc;
        this.ZX = zd4;
    }

    public String Zj() {
        return ZD.encodeToString(this.Zl);
    }

    public void ZZ(byte[] byArray) {
        this.Zr = byArray;
    }

    public void Zg(String string) {
        this.ZG = string;
    }

    public void ZL(long l) {
        this.ZU = l;
    }

    public void ZV(byte[] byArray) {
        this.Zt = byArray;
    }

    void ZD() {
        block15: {
            int[] nArray = Zku.ZV();
            try {
                block14: {
                    try {
                        try {
                            try {
                                if (this.Zr == null || this.ZG == null) break block14;
                            }
                            catch (IllegalStateException illegalStateException) {
                                throw Zip.a(illegalStateException);
                            }
                            if (this.Zt == null) break block14;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw Zip.a(illegalStateException);
                        }
                        if (this.ZU != 0L) break block15;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Zip.a(illegalStateException);
                    }
                }
                throw new IllegalStateException(Zip.a(8270, -23606));
            }
            catch (IllegalStateException illegalStateException) {
                throw Zip.a(illegalStateException);
            }
        }
        this.Zo();
        byte[] byArray = this.Zg.ZT(this.Zl, this.Zr, this.ZG, this.ZU);
        try {
            if (!this.ZX.Zq(byArray, this.Zt)) {
                throw new IllegalStateException(Zip.a(8266, -18361));
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Zip.a(illegalStateException);
        }
        try {
            if (Zrqz.Zkc() == null) {
                Zku.Zz(new int[2]);
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Zip.a(illegalStateException);
        }
    }

    private void Zo() {
        long l = Math.abs(this.ZU - this.ZH.Zx());
        if (l > Zv) {
            long l2 = Zv;
            long l3 = l;
            throw new IllegalStateException(Zip.a(8271, 11051) + l3 + Zip.a(8268, -4111) + l2 + Zip.a(8269, 27934));
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[5];
                var3_1 = 0;
                var2_2 = "\u0013w~\u0090\u0089\u00ee\u00ccJf\u00fa\u00a4\u00da\u00df\u0001^\u009aT\u009d\u00a0\u0095y\u00d7U\u00a8\u00ab\u0006\u000f\u00e2N\u00b5/E\u008c\u001a\u00f6f\u0095\u008b\u00e9\u00dcb\u00f3s\u008bz~\u00a1X@\u00fcF\u0015P$\u00c1\u0098{Q\u00dd\nL\u0087\u00c2\u00c0\u00c3\u00ec\u00f6\u00b0\\T\u00b2\u00833(\u009b\u00cd\u00a4\u00cc\u00b8N\u00d1\u0086\u00fe\u00dcD\u0003\u0011\u00ed\u00eayW\u00b2\u00b1]W\u00ad\u0002\u00ad\u000e\u00f1\u001e\u00a5\u00d0\u009a\u00a9\u0011\u00f43\u0013O\u00a3nG\u00a5\u00dd\u00f6u\u0017O\u00ac#\u001av-/\u0086\u00fd'd\u00c2P|\u0080\u00fd\u0096\u00c6\u00d2\u001d\u0082\u00a1\u0018j\u001a\u008fN\u00d7\u00b1\u008f)u\u00ad\u00dc\u00ba\u000e\u0004\u00ec\u00e1*,\u00c5K\u00f2oJ|\u0086\u00ea";
                var4_3 = "\u0013w~\u0090\u0089\u00ee\u00ccJf\u00fa\u00a4\u00da\u00df\u0001^\u009aT\u009d\u00a0\u0095y\u00d7U\u00a8\u00ab\u0006\u000f\u00e2N\u00b5/E\u008c\u001a\u00f6f\u0095\u008b\u00e9\u00dcb\u00f3s\u008bz~\u00a1X@\u00fcF\u0015P$\u00c1\u0098{Q\u00dd\nL\u0087\u00c2\u00c0\u00c3\u00ec\u00f6\u00b0\\T\u00b2\u00833(\u009b\u00cd\u00a4\u00cc\u00b8N\u00d1\u0086\u00fe\u00dcD\u0003\u0011\u00ed\u00eayW\u00b2\u00b1]W\u00ad\u0002\u00ad\u000e\u00f1\u001e\u00a5\u00d0\u009a\u00a9\u0011\u00f43\u0013O\u00a3nG\u00a5\u00dd\u00f6u\u0017O\u00ac#\u001av-/\u0086\u00fd'd\u00c2P|\u0080\u00fd\u0096\u00c6\u00d2\u001d\u0082\u00a1\u0018j\u001a\u008fN\u00d7\u00b1\u008f)u\u00ad\u00dc\u00ba\u000e\u0004\u00ec\u00e1*,\u00c5K\u00f2oJ|\u0086\u00ea".length();
                var1_4 = 60;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 101;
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
                    var2_2 = "\u00d86i\u00a0%\u00c5\u001eFc[\u00f0\u00e0\u00c5i\u00d0\u00df.%y*\u00f7\u00dejz8\u00ee\u0011\u00d7*\u00bb~8\u0080$j\u0003\u0000;\u00f7-ip";
                    var4_3 = "\u00d86i\u00a0%\u00c5\u001eFc[\u00f0\u00e0\u00c5i\u00d0\u00df.%y*\u00f7\u00dejz8\u00ee\u0011\u00d7*\u00bb~8\u0080$j\u0003\u0000;\u00f7-ip".length();
                    var1_4 = 4;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 124;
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
                            v15 = 68;
                            break;
                        }
                        case 1: {
                            v15 = 40;
                            break;
                        }
                        case 2: {
                            v15 = 94;
                            break;
                        }
                        case 3: {
                            v15 = 126;
                            break;
                        }
                        case 4: {
                            v15 = 38;
                            break;
                        }
                        case 5: {
                            v15 = 8;
                            break;
                        }
                        default: {
                            v15 = 92;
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
        Zip.a = var5;
        Zip.b = new String[5];
        Zip.Zv = TimeUnit.MINUTES.toMillis(5L);
        Zip.ZD = Base64.getEncoder();
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x204E) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 162;
                case 1 -> 40;
                case 2 -> 5;
                case 3 -> 214;
                case 4 -> 7;
                case 5 -> 166;
                case 6 -> 23;
                case 7 -> 117;
                case 8 -> 116;
                case 9 -> 208;
                case 10 -> 32;
                case 11 -> 145;
                case 12 -> 42;
                case 13 -> 24;
                case 14 -> 223;
                case 15 -> 82;
                case 16 -> 62;
                case 17 -> 20;
                case 18 -> 209;
                case 19 -> 219;
                case 20 -> 9;
                case 21 -> 21;
                case 22 -> 155;
                case 23 -> 49;
                case 24 -> 165;
                case 25 -> 66;
                case 26 -> 95;
                case 27 -> 73;
                case 28 -> 89;
                case 29 -> 177;
                case 30 -> 235;
                case 31 -> 109;
                case 32 -> 218;
                case 33 -> 81;
                case 34 -> 232;
                case 35 -> 60;
                case 36 -> 202;
                case 37 -> 128;
                case 38 -> 101;
                case 39 -> 139;
                case 40 -> 196;
                case 41 -> 46;
                case 42 -> 51;
                case 43 -> 0;
                case 44 -> 1;
                case 45 -> 108;
                case 46 -> 118;
                case 47 -> 26;
                case 48 -> 74;
                case 49 -> 150;
                case 50 -> 79;
                case 51 -> 96;
                case 52 -> 103;
                case 53 -> 152;
                case 54 -> 189;
                case 55 -> 36;
                case 56 -> 227;
                case 57 -> 99;
                case 58 -> 56;
                case 59 -> 146;
                case 60 -> 186;
                case 61 -> 233;
                case 62 -> 34;
                case 63 -> 180;
                case 64 -> 215;
                case 65 -> 78;
                case 66 -> 198;
                case 67 -> 104;
                case 68 -> 50;
                case 69 -> 251;
                case 70 -> 11;
                case 71 -> 127;
                case 72 -> 134;
                case 73 -> 111;
                case 74 -> 252;
                case 75 -> 246;
                case 76 -> 100;
                case 77 -> 159;
                case 78 -> 175;
                case 79 -> 125;
                case 80 -> 136;
                case 81 -> 231;
                case 82 -> 195;
                case 83 -> 119;
                case 84 -> 88;
                case 85 -> 47;
                case 86 -> 112;
                case 87 -> 247;
                case 88 -> 137;
                case 89 -> 201;
                case 90 -> 213;
                case 91 -> 33;
                case 92 -> 121;
                case 93 -> 240;
                case 94 -> 207;
                case 95 -> 93;
                case 96 -> 221;
                case 97 -> 174;
                case 98 -> 158;
                case 99 -> 71;
                case 100 -> 194;
                case 101 -> 191;
                case 102 -> 183;
                case 103 -> 67;
                case 104 -> 249;
                case 105 -> 164;
                case 106 -> 28;
                case 107 -> 244;
                case 108 -> 217;
                case 109 -> 43;
                case 110 -> 206;
                case 111 -> 98;
                case 112 -> 52;
                case 113 -> 68;
                case 114 -> 120;
                case 115 -> 31;
                case 116 -> 140;
                case 117 -> 167;
                case 118 -> 248;
                case 119 -> 153;
                case 120 -> 91;
                case 121 -> 234;
                case 122 -> 129;
                case 123 -> 65;
                case 124 -> 97;
                case 125 -> 12;
                case 126 -> 123;
                case 127 -> 211;
                case 128 -> 64;
                case 129 -> 245;
                case 130 -> 53;
                case 131 -> 148;
                case 132 -> 45;
                case 133 -> 169;
                case 134 -> 210;
                case 135 -> 255;
                case 136 -> 75;
                case 137 -> 230;
                case 138 -> 84;
                case 139 -> 133;
                case 140 -> 224;
                case 141 -> 29;
                case 142 -> 13;
                case 143 -> 38;
                case 144 -> 181;
                case 145 -> 199;
                case 146 -> 35;
                case 147 -> 154;
                case 148 -> 238;
                case 149 -> 69;
                case 150 -> 161;
                case 151 -> 6;
                case 152 -> 114;
                case 153 -> 132;
                case 154 -> 59;
                case 155 -> 200;
                case 156 -> 237;
                case 157 -> 80;
                case 158 -> 212;
                case 159 -> 188;
                case 160 -> 102;
                case 161 -> 70;
                case 162 -> 205;
                case 163 -> 110;
                case 164 -> 14;
                case 165 -> 55;
                case 166 -> 61;
                case 167 -> 37;
                case 168 -> 86;
                case 169 -> 58;
                case 170 -> 163;
                case 171 -> 170;
                case 172 -> 253;
                case 173 -> 228;
                case 174 -> 160;
                case 175 -> 25;
                case 176 -> 222;
                case 177 -> 239;
                case 178 -> 130;
                case 179 -> 135;
                case 180 -> 19;
                case 181 -> 15;
                case 182 -> 10;
                case 183 -> 77;
                case 184 -> 192;
                case 185 -> 176;
                case 186 -> 48;
                case 187 -> 107;
                case 188 -> 63;
                case 189 -> 171;
                case 190 -> 57;
                case 191 -> 156;
                case 192 -> 18;
                case 193 -> 190;
                case 194 -> 90;
                case 195 -> 185;
                case 196 -> 242;
                case 197 -> 178;
                case 198 -> 83;
                case 199 -> 76;
                case 200 -> 149;
                case 201 -> 225;
                case 202 -> 187;
                case 203 -> 182;
                case 204 -> 172;
                case 205 -> 44;
                case 206 -> 8;
                case 207 -> 113;
                case 208 -> 85;
                case 209 -> 179;
                case 210 -> 138;
                case 211 -> 72;
                case 212 -> 184;
                case 213 -> 142;
                case 214 -> 17;
                case 215 -> 241;
                case 216 -> 220;
                case 217 -> 143;
                case 218 -> 126;
                case 219 -> 226;
                case 220 -> 124;
                case 221 -> 2;
                case 222 -> 197;
                case 223 -> 203;
                case 224 -> 94;
                case 225 -> 173;
                case 226 -> 106;
                case 227 -> 105;
                case 228 -> 157;
                case 229 -> 229;
                case 230 -> 54;
                case 231 -> 27;
                case 232 -> 254;
                case 233 -> 41;
                case 234 -> 144;
                case 235 -> 250;
                case 236 -> 216;
                case 237 -> 16;
                case 238 -> 147;
                case 239 -> 193;
                case 240 -> 115;
                case 241 -> 236;
                case 242 -> 122;
                case 243 -> 243;
                case 244 -> 151;
                case 245 -> 87;
                case 246 -> 30;
                case 247 -> 92;
                case 248 -> 22;
                case 249 -> 4;
                case 250 -> 204;
                case 251 -> 168;
                case 252 -> 3;
                case 253 -> 141;
                case 254 -> 39;
                default -> 131;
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
            Zip.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

