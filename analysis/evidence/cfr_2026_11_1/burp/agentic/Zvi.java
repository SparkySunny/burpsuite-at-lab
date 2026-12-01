/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zcmc;
import burp.Zd4k;
import burp.Zga4;
import burp.Zjfn;
import burp.Zmth;
import burp.agentic.Zbo;
import burp.agentic.Zc;
import burp.agentic.Zd4;
import burp.agentic.Zeo;
import burp.agentic.Zip;
import burp.agentic.Zl8;
import burp.agentic.Zpt;
import burp.agentic.Zqf;
import burp.agentic.Zte;
import burp.agentic.Zw6;
import burp.ai.sdk.mcp.network.SseConnection;
import com.google.inject.Zm;
import com.google.inject.Zn;
import java.util.function.Consumer;
import net.portswigger.Zkf;
import net.portswigger.Zqx;
import net.portswigger.Zwte;

@Zn
public class Zvi {
    private final Zmth ZV;
    private final Zbo ZB;
    private final Zqx Zl;
    private final Zcmc Zw;
    private final Zd4 ZN;
    private final Zeo ZT;
    private static final String[] a;
    private static final String[] b;

    @Zm
    protected Zvi(Zmth zmth, Zbo zbo, Zqx zqx, Zcmc zcmc, Zd4 zd4, Zeo zeo) {
        this.ZV = zmth;
        this.ZB = zbo;
        this.Zl = zqx;
        this.Zw = zcmc;
        this.ZN = zd4;
        this.ZT = zeo;
    }

    public Zl8 ZK(String string, Zw6 zw6, Consumer<String> consumer, Zpt zpt) {
        Zip zip2 = new Zip(this.Zl, this.Zw, this.ZN);
        Zc zc = this.ZT.Zo(zip2);
        Zl8 zl8 = new Zl8(consumer, zc, zpt);
        Zw6 zw62 = zw6.ZT(Zvi.a(6397, -11177), Zvi.a(6387, -28849)).ZT(Zvi.a(6386, 14180), Zvi.a(6392, -4694)).ZT(Zvi.a(6398, -20772), zip2.Zj());
        try {
            Zjfn zjfn = this.ZB.Zz(string, zw62);
            Thread.ofVirtual().start(() -> this.lambda$openSse$0(zjfn, zl8));
        }
        catch (Exception exception) {
            Zqf.ZC(Zvi.a(6399, -5263), exception.getClass().getSimpleName());
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            zl8.Zb(SseConnection.TerminationReason.READ_ERROR);
        }
        return zl8;
    }

    private static void Zk(Zl8 zl8, Zd4k zd4k) {
        if (zd4k != null && zd4k.Z_() == Zga4.RESPONSE_RECEIVED && zd4k.ZX() != null) {
            zl8.Zm(zd4k.ZX().Zb());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void lambda$openSse$0(Zjfn zjfn, Zl8 zl8) {
        try {
            Object object;
            Object[] objectArray;
            String string;
            Zqf.Zx(Zvi.a(6393, -586));
            Zd4k zd4k = this.ZV.Zv(zjfn, new Zte(zl8, this.ZV::Zl), 60000);
            try {
                string = Zvi.a(6394, 30474);
                Object[] objectArray2 = new Object[1];
                Object[] objectArray3 = objectArray2;
                objectArray = objectArray2;
                int n = 0;
                object = zd4k == null ? Zvi.a(6395, 14774) : zd4k.Z_();
            }
            catch (Exception exception) {
                throw Zvi.a(exception);
            }
            objectArray3[n] = object;
            Zqf.ZC(string, objectArray);
            Zvi.Zk(zl8, zd4k);
        }
        catch (Exception exception) {
            Zqf.ZC(Zvi.a(6396, 10909), exception.getClass().getSimpleName());
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            zl8.Zb(SseConnection.TerminationReason.READ_ERROR);
        }
        finally {
            zl8.Zb(SseConnection.TerminationReason.EOF);
        }
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[10];
                var3_1 = 0;
                var2_2 = "\f\u00fd\u00fdE\u0093\u00d3\n\u00a8G\u009c\u00ce\b@\u00ee*D\u00f98U\u00b7\u00df\u0092\u00a5@\u001dz\u0004\u00ad?\u00b2\u00a1\b\u00d4\u0092\u00dcBW(\u00cb\u00a4\u001f\u00eb\u0082\u00a6\u00c9\u0085\u0080\u0097X\u00b1\u00a4s\u00bak$\u00da\u0018\u0010\u00b3\u00f0\u00c4\u008f\u00b8\u009d\u00c36\u001c\u0087;\u0001JU\u0011\u00be\u0093\u000e~\u009ch\u0086\u00f9\u00a8\u00eaW\u00af\u00cd\u0016\u009b\u00a6} C=\u0014]\u00ae\u00d0\u00ad\u00c8\u00af\u0090I\u008b\u001f\u00dd\u0095\u0003\u00f3\u00d02\u00aa\u00c8e\u0084!\u00a2 y\u0085\u0017\u00fdr\u0019\"\u00a67\u00a8\u001c9\u00f8_\u00cd\u00ed0\u009b\u009d\u00ea\\\u007f\u0012S\u00f2\u0002\u00ee~\u00be\u00f7\"\u0093$\u00bd\u00a1]4\u0090\u00bfo\u00ac\u0006\u00b0\u001d\u00d48\u00c0\u00b6";
                var4_3 = "\f\u00fd\u00fdE\u0093\u00d3\n\u00a8G\u009c\u00ce\b@\u00ee*D\u00f98U\u00b7\u00df\u0092\u00a5@\u001dz\u0004\u00ad?\u00b2\u00a1\b\u00d4\u0092\u00dcBW(\u00cb\u00a4\u001f\u00eb\u0082\u00a6\u00c9\u0085\u0080\u0097X\u00b1\u00a4s\u00bak$\u00da\u0018\u0010\u00b3\u00f0\u00c4\u008f\u00b8\u009d\u00c36\u001c\u0087;\u0001JU\u0011\u00be\u0093\u000e~\u009ch\u0086\u00f9\u00a8\u00eaW\u00af\u00cd\u0016\u009b\u00a6} C=\u0014]\u00ae\u00d0\u00ad\u00c8\u00af\u0090I\u008b\u001f\u00dd\u0095\u0003\u00f3\u00d02\u00aa\u00c8e\u0084!\u00a2 y\u0085\u0017\u00fdr\u0019\"\u00a67\u00a8\u001c9\u00f8_\u00cd\u00ed0\u009b\u009d\u00ea\\\u007f\u0012S\u00f2\u0002\u00ee~\u00be\u00f7\"\u0093$\u00bd\u00a1]4\u0090\u00bfo\u00ac\u0006\u00b0\u001d\u00d48\u00c0\u00b6".length();
                var1_4 = 26;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 39;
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
                    var2_2 = "\u00fb \u00b1\u009e7\u00d9&YJ['\u0095\u00f6\u0011m6\u00a9\u00c4\u0006E6\u0081\u00db\u000bJ\u0083\u00f7U\u00e4<\u00be";
                    var4_3 = "\u00fb \u00b1\u009e7\u00d9&YJ['\u0095\u00f6\u0011m6\u00a9\u00c4\u0006E6\u0081\u00db\u000bJ\u0083\u00f7U\u00e4<\u00be".length();
                    var1_4 = 13;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 12;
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
                            v15 = 40;
                            break;
                        }
                        case 1: {
                            v15 = 34;
                            break;
                        }
                        case 2: {
                            v15 = 14;
                            break;
                        }
                        case 3: {
                            v15 = 118;
                            break;
                        }
                        case 4: {
                            v15 = 39;
                            break;
                        }
                        case 5: {
                            v15 = 1;
                            break;
                        }
                        default: {
                            v15 = 35;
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
        Zvi.a = var5;
        Zvi.b = new String[10];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x18FA) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 50;
                case 1 -> 145;
                case 2 -> 24;
                case 3 -> 188;
                case 4 -> 150;
                case 5 -> 95;
                case 6 -> 64;
                case 7 -> 215;
                case 8 -> 161;
                case 9 -> 68;
                case 10 -> 182;
                case 11 -> 57;
                case 12 -> 140;
                case 13 -> 14;
                case 14 -> 180;
                case 15 -> 23;
                case 16 -> 227;
                case 17 -> 108;
                case 18 -> 142;
                case 19 -> 139;
                case 20 -> 86;
                case 21 -> 72;
                case 22 -> 37;
                case 23 -> 246;
                case 24 -> 94;
                case 25 -> 179;
                case 26 -> 102;
                case 27 -> 162;
                case 28 -> 98;
                case 29 -> 237;
                case 30 -> 153;
                case 31 -> 171;
                case 32 -> 155;
                case 33 -> 10;
                case 34 -> 62;
                case 35 -> 223;
                case 36 -> 80;
                case 37 -> 99;
                case 38 -> 173;
                case 39 -> 6;
                case 40 -> 254;
                case 41 -> 110;
                case 42 -> 159;
                case 43 -> 48;
                case 44 -> 130;
                case 45 -> 170;
                case 46 -> 238;
                case 47 -> 193;
                case 48 -> 154;
                case 49 -> 125;
                case 50 -> 83;
                case 51 -> 7;
                case 52 -> 184;
                case 53 -> 65;
                case 54 -> 118;
                case 55 -> 224;
                case 56 -> 71;
                case 57 -> 77;
                case 58 -> 176;
                case 59 -> 210;
                case 60 -> 91;
                case 61 -> 15;
                case 62 -> 189;
                case 63 -> 69;
                case 64 -> 211;
                case 65 -> 92;
                case 66 -> 169;
                case 67 -> 1;
                case 68 -> 66;
                case 69 -> 81;
                case 70 -> 13;
                case 71 -> 54;
                case 72 -> 119;
                case 73 -> 18;
                case 74 -> 175;
                case 75 -> 42;
                case 76 -> 112;
                case 77 -> 149;
                case 78 -> 194;
                case 79 -> 103;
                case 80 -> 127;
                case 81 -> 163;
                case 82 -> 166;
                case 83 -> 115;
                case 84 -> 78;
                case 85 -> 134;
                case 86 -> 219;
                case 87 -> 128;
                case 88 -> 121;
                case 89 -> 248;
                case 90 -> 5;
                case 91 -> 25;
                case 92 -> 52;
                case 93 -> 230;
                case 94 -> 109;
                case 95 -> 124;
                case 96 -> 70;
                case 97 -> 39;
                case 98 -> 232;
                case 99 -> 135;
                case 100 -> 106;
                case 101 -> 233;
                case 102 -> 33;
                case 103 -> 167;
                case 104 -> 138;
                case 105 -> 192;
                case 106 -> 207;
                case 107 -> 123;
                case 108 -> 45;
                case 109 -> 157;
                case 110 -> 53;
                case 111 -> 221;
                case 112 -> 183;
                case 113 -> 17;
                case 114 -> 177;
                case 115 -> 190;
                case 116 -> 117;
                case 117 -> 100;
                case 118 -> 63;
                case 119 -> 144;
                case 120 -> 51;
                case 121 -> 206;
                case 122 -> 148;
                case 123 -> 0;
                case 124 -> 217;
                case 125 -> 186;
                case 126 -> 143;
                case 127 -> 75;
                case 128 -> 242;
                case 129 -> 111;
                case 130 -> 105;
                case 131 -> 214;
                case 132 -> 107;
                case 133 -> 241;
                case 134 -> 178;
                case 135 -> 202;
                case 136 -> 82;
                case 137 -> 172;
                case 138 -> 249;
                case 139 -> 197;
                case 140 -> 41;
                case 141 -> 204;
                case 142 -> 3;
                case 143 -> 174;
                case 144 -> 90;
                case 145 -> 104;
                case 146 -> 152;
                case 147 -> 239;
                case 148 -> 93;
                case 149 -> 165;
                case 150 -> 196;
                case 151 -> 225;
                case 152 -> 146;
                case 153 -> 213;
                case 154 -> 191;
                case 155 -> 59;
                case 156 -> 113;
                case 157 -> 22;
                case 158 -> 253;
                case 159 -> 76;
                case 160 -> 247;
                case 161 -> 60;
                case 162 -> 234;
                case 163 -> 164;
                case 164 -> 133;
                case 165 -> 240;
                case 166 -> 11;
                case 167 -> 216;
                case 168 -> 132;
                case 169 -> 185;
                case 170 -> 56;
                case 171 -> 168;
                case 172 -> 84;
                case 173 -> 43;
                case 174 -> 136;
                case 175 -> 47;
                case 176 -> 199;
                case 177 -> 243;
                case 178 -> 34;
                case 179 -> 12;
                case 180 -> 97;
                case 181 -> 27;
                case 182 -> 255;
                case 183 -> 226;
                case 184 -> 195;
                case 185 -> 32;
                case 186 -> 74;
                case 187 -> 36;
                case 188 -> 44;
                case 189 -> 141;
                case 190 -> 79;
                case 191 -> 89;
                case 192 -> 20;
                case 193 -> 235;
                case 194 -> 30;
                case 195 -> 49;
                case 196 -> 126;
                case 197 -> 38;
                case 198 -> 40;
                case 199 -> 160;
                case 200 -> 208;
                case 201 -> 218;
                case 202 -> 101;
                case 203 -> 131;
                case 204 -> 181;
                case 205 -> 31;
                case 206 -> 16;
                case 207 -> 198;
                case 208 -> 21;
                case 209 -> 229;
                case 210 -> 46;
                case 211 -> 203;
                case 212 -> 137;
                case 213 -> 122;
                case 214 -> 96;
                case 215 -> 158;
                case 216 -> 222;
                case 217 -> 228;
                case 218 -> 120;
                case 219 -> 245;
                case 220 -> 4;
                case 221 -> 61;
                case 222 -> 236;
                case 223 -> 200;
                case 224 -> 2;
                case 225 -> 209;
                case 226 -> 88;
                case 227 -> 212;
                case 228 -> 9;
                case 229 -> 87;
                case 230 -> 147;
                case 231 -> 220;
                case 232 -> 151;
                case 233 -> 250;
                case 234 -> 187;
                case 235 -> 35;
                case 236 -> 58;
                case 237 -> 129;
                case 238 -> 85;
                case 239 -> 55;
                case 240 -> 67;
                case 241 -> 114;
                case 242 -> 29;
                case 243 -> 19;
                case 244 -> 252;
                case 245 -> 116;
                case 246 -> 205;
                case 247 -> 8;
                case 248 -> 26;
                case 249 -> 28;
                case 250 -> 244;
                case 251 -> 251;
                case 252 -> 201;
                case 253 -> 231;
                case 254 -> 156;
                default -> 73;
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
            Zvi.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

