/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Z_3t;
import burp.Zc48;
import burp.Zcmc;
import burp.Zjqm;
import burp.Zm0p;
import burp.Zmpx;
import burp.Zn3o;
import burp.Zs83;
import burp.Ztbk;
import burp.Zve6;
import burp.Zvvw;
import burp.agentic.Zha;
import burp.agentic.Zhs;
import burp.agentic.Zhz;
import burp.agentic.Zig;
import burp.agentic.Zn2;
import burp.agentic.Zni;
import burp.agentic.Zo0;
import burp.agentic.Zs4;
import burp.agentic.Zs6r;
import burp.agentic.Zs_;
import burp.agentic.Zvv;
import burp.agentic.Zw2;
import burp.agentic.Zyr;
import burp.agentic.Zzw;
import burp.ai.sdk.mcp.auth.BurpAIAuth;
import burp.ai.sdk.mcp.transport.AccountScopedMcpSseHub;
import com.google.inject.Zd;
import com.google.inject.Zn;
import com.google.inject.Zz;
import com.google.inject.name.Zx;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import javax.swing.SwingUtilities;
import net.portswigger.opentelemetry.utils.OpenTelemetryReporter;

class Zdi
extends Zz {
    private static final String[] a;
    private static final String[] d;

    Zdi() {
    }

    @Zd
    @Zn
    Zig Zb() {
        return new Zhs();
    }

    @Zd
    @Zx(value="agenticAiTaskCallbackContextRequired")
    boolean ZF() {
        return false;
    }

    @Zd
    @Zx(value="agenticAiTurnNonceEnforced")
    boolean ZV() {
        return Zmpx.Zz();
    }

    @Zd
    @Zn
    Zhz Zs(Zjqm zjqm, @Zx(value="burpAi") Zn3o zn3o, Zve6 zve6) {
        boolean bl;
        BurpAIAuth burpAIAuth = BurpAIAuth.bearer(Zdi.Zq(zve6), (String)zn3o.get());
        String string = zjqm.Zds();
        boolean bl2 = bl = string == null || string.isBlank();
        if (bl) {
            return Zhz.ZF(() -> Zdi.lambda$reverseSseConfig$0(burpAIAuth));
        }
        return Zhz.ZR(string, () -> Zdi.lambda$reverseSseConfig$1(burpAIAuth));
    }

    @Zd
    @Zn
    AccountScopedMcpSseHub ZZ(Zs_ zs_, Zhz zhz) {
        return zs_.ZZ(zhz);
    }

    @Zd
    @Zn
    Zvv ZS(Zzw zzw, Zjqm zjqm, @Zx(value="burpAi") Zn3o zn3o, Zve6 zve6, Zs4 zs4, Zo0 zo0, Zs83 zs83, OpenTelemetryReporter openTelemetryReporter, Zcmc zcmc) {
        BurpAIAuth burpAIAuth = BurpAIAuth.bearer(Zdi.Zq(zve6), (String)zn3o.get());
        Zs6r zs6r = new Zs6r(zzw, zjqm::Zds, () -> Zdi.lambda$taskCompletionDrainer$0(burpAIAuth), zs83::ZH);
        return new Zvv(zs6r, zs4, zo0, 20, zcmc::Zx, new Zw2(openTelemetryReporter));
    }

    @Zd
    @Zn
    Zni Zr(Zc48 zc48) {
        return () -> Zdi.lambda$mcpConnectionReplacementNotifier$0(zc48);
    }

    @Zd
    @Zn
    List<Zyr> Ze(Zn2 zn2, Zha zha) {
        ArrayList<Zyr> arrayList = new ArrayList<Zyr>();
        if (zn2.ZI()) {
            arrayList.add(zn2);
        }
        if (zha.ZI()) {
            arrayList.add(zha);
        }
        return List.copyOf(arrayList);
    }

    static Supplier<String> Zq(Zve6 zve6) {
        return () -> Zdi.lambda$gatewayBearerSupplier$0(zve6);
    }

    private static Optional<String> ZL() {
        if (!Ztbk.Zz) {
            return Optional.empty();
        }
        return Zdi.ZS(System.getProperty(Zdi.b(16642, 17857))).or(Zdi::lambda$mcpBearerOverride$0).map(String::strip);
    }

    private static Optional<String> ZS(String string) {
        return Optional.ofNullable(string).filter(Zdi::lambda$nonBlank$0);
    }

    private static boolean lambda$nonBlank$0(String string) {
        return !string.isBlank();
    }

    private static Optional lambda$mcpBearerOverride$0() {
        return Zdi.ZS(System.getenv(Zdi.b(16643, -24329)));
    }

    private static String lambda$gatewayBearerSupplier$0(Zve6 zve6) {
        return Zdi.ZL().orElseGet(() -> Zdi.lambda$gatewayBearerSupplier$1(zve6));
    }

    private static String lambda$gatewayBearerSupplier$1(Zve6 zve6) {
        return zve6.Ze(Z_3t.Zc()).orElse("");
    }

    private static void lambda$mcpConnectionReplacementNotifier$0(Zc48 zc48) {
        SwingUtilities.invokeLater(() -> Zdi.lambda$mcpConnectionReplacementNotifier$1(zc48));
    }

    private static void lambda$mcpConnectionReplacementNotifier$1(Zc48 zc48) {
        Zvvw.ZG(zc48.ZrM()).ZX(Zm0p.WARNING).ZM(Zdi.b(16640, -374)).Zy(Zdi.b(16641, 20289)).Zs().Zy();
    }

    private static Map lambda$taskCompletionDrainer$0(BurpAIAuth burpAIAuth) {
        return burpAIAuth.mcpHeaderSupplier().get();
    }

    private static Map lambda$reverseSseConfig$1(BurpAIAuth burpAIAuth) {
        return burpAIAuth.mcpHeaderSupplier().get();
    }

    private static Map lambda$reverseSseConfig$0(BurpAIAuth burpAIAuth) {
        return burpAIAuth.mcpHeaderSupplier().get();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[4];
                var3_1 = 0;
                var2_2 = "\u008e\u0014<G\u00eb\u0005\u0018\u009c\u00d5\u0092\u00a4\u007f\u009b\u00f7\u00dd\u00f3D\u0011X\u0087\u00e214\u00cf\u00b6\u00c1\u007f=\u00a4\u008e\u00e4\u00cd6\u00b0=";
                var4_3 = "\u008e\u0014<G\u00eb\u0005\u0018\u009c\u00d5\u0092\u00a4\u007f\u009b\u00f7\u00dd\u00f3D\u0011X\u0087\u00e214\u00cf\u00b6\u00c1\u007f=\u00a4\u008e\u00e4\u00cd6\u00b0=".length();
                var1_4 = 17;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 17;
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
                    var2_2 = "U\u001c\u00cb\u00ect.\u0018\u00ef\u008e\u00cb\u00115\u00120\u00cb\u00c2\u00c9\u009cJ\u0091\u000e\u00de\u0093\u00f9\u00dc\u00b5\u00c9|\u009b\u0090\u00d2j\u0000\u000b\u001fK\u008cE\u00f3\u00b9\u001e%\u00163\u00fa\u008f\u00c0v\u008523hs\u00ab,N2H\u000b\u001d\u0005&p\u007fV\u0094M\u0005\u00cc\u008d\u000b\u0010\u00ae9FA-'\u001cd\u00b8\u00cbq\u00cf:v\u00b4X\u00b7\b\u00ce\u0083&\u00fe3y$\u00143\u0003+v\u00018\u00ea\u00f9E\btu\u00f5K\u000e\u00d1%l\b.e\u00c0\u00a6\u00961r3\u00a9)\u00e7\u00da\u00e4\u00f6\u00d4\u0088\u0015q\u00d3\u00f2\u00e98\u008b\u0013\u00fe\u0091I\u0013$\u00072\u00c5Y\u00ab\u00d0f\u00eb";
                    var4_3 = "U\u001c\u00cb\u00ect.\u0018\u00ef\u008e\u00cb\u00115\u00120\u00cb\u00c2\u00c9\u009cJ\u0091\u000e\u00de\u0093\u00f9\u00dc\u00b5\u00c9|\u009b\u0090\u00d2j\u0000\u000b\u001fK\u008cE\u00f3\u00b9\u001e%\u00163\u00fa\u008f\u00c0v\u008523hs\u00ab,N2H\u000b\u001d\u0005&p\u007fV\u0094M\u0005\u00cc\u008d\u000b\u0010\u00ae9FA-'\u001cd\u00b8\u00cbq\u00cf:v\u00b4X\u00b7\b\u00ce\u0083&\u00fe3y$\u00143\u0003+v\u00018\u00ea\u00f9E\btu\u00f5K\u000e\u00d1%l\b.e\u00c0\u00a6\u00961r3\u00a9)\u00e7\u00da\u00e4\u00f6\u00d4\u0088\u0015q\u00d3\u00f2\u00e98\u008b\u0013\u00fe\u0091I\u0013$\u00072\u00c5Y\u00ab\u00d0f\u00eb".length();
                    var1_4 = 146;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 108;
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
                            v15 = 103;
                            break;
                        }
                        case 1: {
                            v15 = 51;
                            break;
                        }
                        case 2: {
                            v15 = 106;
                            break;
                        }
                        case 3: {
                            v15 = 63;
                            break;
                        }
                        case 4: {
                            v15 = 75;
                            break;
                        }
                        case 5: {
                            v15 = 42;
                            break;
                        }
                        default: {
                            v15 = 9;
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
        Zdi.a = var5;
        Zdi.d = new String[4];
    }

    private static String b(int n, int n2) {
        int n3 = (n ^ 0x4103) & 0xFFFF;
        if (d[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 51;
                case 1 -> 178;
                case 2 -> 114;
                case 3 -> 226;
                case 4 -> 97;
                case 5 -> 85;
                case 6 -> 186;
                case 7 -> 42;
                case 8 -> 56;
                case 9 -> 148;
                case 10 -> 252;
                case 11 -> 13;
                case 12 -> 6;
                case 13 -> 50;
                case 14 -> 22;
                case 15 -> 249;
                case 16 -> 109;
                case 17 -> 1;
                case 18 -> 190;
                case 19 -> 180;
                case 20 -> 9;
                case 21 -> 176;
                case 22 -> 40;
                case 23 -> 150;
                case 24 -> 100;
                case 25 -> 107;
                case 26 -> 227;
                case 27 -> 206;
                case 28 -> 123;
                case 29 -> 172;
                case 30 -> 255;
                case 31 -> 68;
                case 32 -> 164;
                case 33 -> 25;
                case 34 -> 194;
                case 35 -> 149;
                case 36 -> 236;
                case 37 -> 55;
                case 38 -> 14;
                case 39 -> 140;
                case 40 -> 220;
                case 41 -> 130;
                case 42 -> 156;
                case 43 -> 91;
                case 44 -> 199;
                case 45 -> 16;
                case 46 -> 117;
                case 47 -> 3;
                case 48 -> 163;
                case 49 -> 239;
                case 50 -> 36;
                case 51 -> 18;
                case 52 -> 4;
                case 53 -> 73;
                case 54 -> 116;
                case 55 -> 76;
                case 56 -> 101;
                case 57 -> 15;
                case 58 -> 135;
                case 59 -> 20;
                case 60 -> 201;
                case 61 -> 30;
                case 62 -> 230;
                case 63 -> 94;
                case 64 -> 106;
                case 65 -> 112;
                case 66 -> 160;
                case 67 -> 29;
                case 68 -> 87;
                case 69 -> 215;
                case 70 -> 224;
                case 71 -> 131;
                case 72 -> 124;
                case 73 -> 177;
                case 74 -> 193;
                case 75 -> 228;
                case 76 -> 175;
                case 77 -> 58;
                case 78 -> 214;
                case 79 -> 69;
                case 80 -> 157;
                case 81 -> 189;
                case 82 -> 32;
                case 83 -> 77;
                case 84 -> 198;
                case 85 -> 144;
                case 86 -> 67;
                case 87 -> 141;
                case 88 -> 64;
                case 89 -> 54;
                case 90 -> 72;
                case 91 -> 204;
                case 92 -> 248;
                case 93 -> 48;
                case 94 -> 34;
                case 95 -> 35;
                case 96 -> 84;
                case 97 -> 122;
                case 98 -> 202;
                case 99 -> 221;
                case 100 -> 70;
                case 101 -> 208;
                case 102 -> 242;
                case 103 -> 195;
                case 104 -> 145;
                case 105 -> 103;
                case 106 -> 235;
                case 107 -> 246;
                case 108 -> 95;
                case 109 -> 161;
                case 110 -> 187;
                case 111 -> 207;
                case 112 -> 209;
                case 113 -> 62;
                case 114 -> 43;
                case 115 -> 89;
                case 116 -> 125;
                case 117 -> 203;
                case 118 -> 5;
                case 119 -> 88;
                case 120 -> 213;
                case 121 -> 105;
                case 122 -> 8;
                case 123 -> 104;
                case 124 -> 143;
                case 125 -> 75;
                case 126 -> 241;
                case 127 -> 113;
                case 128 -> 83;
                case 129 -> 10;
                case 130 -> 31;
                case 131 -> 44;
                case 132 -> 222;
                case 133 -> 229;
                case 134 -> 162;
                case 135 -> 28;
                case 136 -> 247;
                case 137 -> 65;
                case 138 -> 136;
                case 139 -> 154;
                case 140 -> 78;
                case 141 -> 2;
                case 142 -> 133;
                case 143 -> 147;
                case 144 -> 134;
                case 145 -> 132;
                case 146 -> 169;
                case 147 -> 184;
                case 148 -> 153;
                case 149 -> 24;
                case 150 -> 71;
                case 151 -> 38;
                case 152 -> 167;
                case 153 -> 108;
                case 154 -> 99;
                case 155 -> 21;
                case 156 -> 146;
                case 157 -> 118;
                case 158 -> 223;
                case 159 -> 168;
                case 160 -> 243;
                case 161 -> 74;
                case 162 -> 110;
                case 163 -> 188;
                case 164 -> 121;
                case 165 -> 41;
                case 166 -> 7;
                case 167 -> 155;
                case 168 -> 237;
                case 169 -> 165;
                case 170 -> 49;
                case 171 -> 173;
                case 172 -> 211;
                case 173 -> 151;
                case 174 -> 234;
                case 175 -> 166;
                case 176 -> 185;
                case 177 -> 47;
                case 178 -> 27;
                case 179 -> 102;
                case 180 -> 142;
                case 181 -> 93;
                case 182 -> 219;
                case 183 -> 129;
                case 184 -> 60;
                case 185 -> 79;
                case 186 -> 96;
                case 187 -> 250;
                case 188 -> 196;
                case 189 -> 23;
                case 190 -> 171;
                case 191 -> 197;
                case 192 -> 37;
                case 193 -> 159;
                case 194 -> 126;
                case 195 -> 254;
                case 196 -> 120;
                case 197 -> 39;
                case 198 -> 253;
                case 199 -> 212;
                case 200 -> 152;
                case 201 -> 240;
                case 202 -> 181;
                case 203 -> 53;
                case 204 -> 92;
                case 205 -> 200;
                case 206 -> 231;
                case 207 -> 191;
                case 208 -> 217;
                case 209 -> 81;
                case 210 -> 218;
                case 211 -> 183;
                case 212 -> 19;
                case 213 -> 57;
                case 214 -> 225;
                case 215 -> 251;
                case 216 -> 139;
                case 217 -> 232;
                case 218 -> 33;
                case 219 -> 90;
                case 220 -> 210;
                case 221 -> 115;
                case 222 -> 174;
                case 223 -> 233;
                case 224 -> 12;
                case 225 -> 0;
                case 226 -> 192;
                case 227 -> 127;
                case 228 -> 238;
                case 229 -> 63;
                case 230 -> 46;
                case 231 -> 205;
                case 232 -> 216;
                case 233 -> 119;
                case 234 -> 82;
                case 235 -> 59;
                case 236 -> 182;
                case 237 -> 45;
                case 238 -> 17;
                case 239 -> 244;
                case 240 -> 128;
                case 241 -> 111;
                case 242 -> 137;
                case 243 -> 98;
                case 244 -> 66;
                case 245 -> 11;
                case 246 -> 52;
                case 247 -> 179;
                case 248 -> 61;
                case 249 -> 245;
                case 250 -> 86;
                case 251 -> 80;
                case 252 -> 26;
                case 253 -> 158;
                case 254 -> 138;
                default -> 170;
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
            Zdi.d[n3] = new String(cArray).intern();
        }
        return d[n3];
    }
}

