/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Z_3t;
import burp.Z_bs;
import burp.Zc6z;
import burp.Zccc;
import burp.Zd4k;
import burp.Zgd2;
import burp.Zgdi;
import burp.Zgkh;
import burp.Zjdr;
import burp.Zjfn;
import burp.Zjre;
import burp.Zn3o;
import burp.Zot3;
import burp.Zoxl;
import burp.Zrcf;
import burp.Zsfb;
import burp.Zsiq;
import burp.Zsju;
import burp.Zve6;
import burp.Zvgo;
import burp.Zvhj;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.portswigger.Zkf;
import net.portswigger.Zwte;

@Zccc
public class Zvm {
    private final Zvgo Zv;
    private final Zsju ZC;
    private final Zgd2 Zf;
    private final Zgdi ZM;
    private final Supplier<String> Zu;
    private final Supplier<String> Zs;
    private final Zve6 Zr;
    private final Zjdr ZQ;
    private final String Zo;
    private static final String[] a;
    private static final String[] b;

    @Zrcf
    public Zvm(Zvgo zvgo, @Zgkh Zsju zsju, @Zgkh Zgd2 zgd2, Zgdi zgdi, @Z_bs(value="gatewayUrl") String string, @Z_bs(value="burpAi") Zn3o zn3o, Zot3 zot3, Zve6 zve6, Zjdr zjdr) {
        this.Zv = zvgo;
        this.ZC = zsju;
        this.Zf = zgd2;
        this.ZM = zgdi;
        this.Zu = zn3o;
        this.Zs = zot3;
        this.Zr = zve6;
        this.ZQ = zjdr;
        this.Zo = string.replaceAll(Zvm.a(4615, -30690), "");
    }

    /*
     * Loose catch block
     */
    public Optional<String> ZH(Zjre zjre, String string, byte[] byArray) {
        try {
            String string2;
            Zd4k zd4k;
            block14: {
                block13: {
                    block15: {
                        Zsiq zsiq = new Zsiq(URI.create(this.Zo + string).toURL(), this.Zf);
                        Zvhj zvhj = this.ZM.ZS().ZD(zjre).Zt(zsiq).ZC(this.ZY());
                        try {
                            if (byArray != null) {
                                zvhj.ZD(Zsfb.Zo(byArray));
                            }
                        }
                        catch (Exception exception) {
                            throw Zvm.a(exception);
                        }
                        Zjfn zjfn = this.ZC.Z_(zsiq.ZnB(), zvhj.Zk());
                        zd4k = this.Zv.ZF(zjfn);
                        if (zd4k == null) break block13;
                        if (zd4k.ZX() == null) break block13;
                        break block15;
                        catch (Exception exception) {
                            throw Zvm.a(exception);
                        }
                    }
                    try {
                        block16: {
                            if (zd4k.ZX().Zb() < 200) break block13;
                            break block16;
                            catch (Exception exception) {
                                throw Zvm.a(exception);
                            }
                        }
                        if (zd4k.ZX().Zb() < 300) break block14;
                    }
                    catch (Exception exception) {
                        throw Zvm.a(exception);
                    }
                }
                return Optional.empty();
            }
            try {
                string2 = zd4k.ZX().Zh() == null ? "" : zd4k.ZX().Zh().Ze(StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                throw Zvm.a(exception);
            }
            return Optional.of(string2);
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.IGNORED);
            return Optional.empty();
        }
    }

    private List<Zoxl> ZY() {
        Stream<Zoxl> stream = this.Zr.Ze(Z_3t.Zc()).map(Zvm::lambda$baseHeaders$0).stream();
        String string = Zc6z.ZP(this.Zs.get());
        Stream stream2 = string == null ? Stream.empty() : Stream.of(new Zoxl(Zvm.a(4622, 17593), string));
        return Stream.concat(stream, Stream.concat(Stream.of(new Zoxl(Zvm.a(4613, 80), Zvm.a(4614, -5911)), new Zoxl(Zvm.a(4611, 9480), this.ZQ.Ze6()), new Zoxl(Zvm.a(4608, -4899), this.ZQ.ZeK()), new Zoxl(Zvm.a(4623, 23108), this.ZQ.Zef()), new Zoxl(Zvm.a(4609, 15985), this.Zu.get())), stream2)).toList();
    }

    private static Zoxl lambda$baseHeaders$0(String string) {
        return new Zoxl(Zvm.a(4610, -12643), Zvm.a(4612, -38) + string);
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
                var2_2 = "^\u00dd\u001a\u0010\u00d1\u00d88f\u00a6\u00f2-m\u00b9\u0007r\u00fb;\u001ag\b\f\u00fb\u009e\u0005J\u00d0a{\u00ea\u00f9\u0093\u00fe\u00f7\u0007\u0001\u001at\u0097\u0010\u00007\u0016@E\u001f1\u001a\u0017\u00ebTf[Z9\u0089\u0006\u0001S\u000e9\u008a\u00f8:w\r\u00ea6\u007f\u001a\u00cc\u00e8\u00ae\u0013\u00c8\u001cR\u00a0\u00dc\u0019\u00e6\u00f7\u00cbg\u0080\u00dd\u00b8\r\fp\u0017\\ \u00aa4\u00c6\u00a8\u0088B\u00e9\u0084\u0092\u001d\u008a\u00a4\u0018\u00e76\u00eb_\u0084\u00da8\u00ed\u001cl\u0015\u00df`\u00da<\u00c8\u00a9^n\u0099\u00ab.?\u00d0";
                var4_3 = "^\u00dd\u001a\u0010\u00d1\u00d88f\u00a6\u00f2-m\u00b9\u0007r\u00fb;\u001ag\b\f\u00fb\u009e\u0005J\u00d0a{\u00ea\u00f9\u0093\u00fe\u00f7\u0007\u0001\u001at\u0097\u0010\u00007\u0016@E\u001f1\u001a\u0017\u00ebTf[Z9\u0089\u0006\u0001S\u000e9\u008a\u00f8:w\r\u00ea6\u007f\u001a\u00cc\u00e8\u00ae\u0013\u00c8\u001cR\u00a0\u00dc\u0019\u00e6\u00f7\u00cbg\u0080\u00dd\u00b8\r\fp\u0017\\ \u00aa4\u00c6\u00a8\u0088B\u00e9\u0084\u0092\u001d\u008a\u00a4\u0018\u00e76\u00eb_\u0084\u00da8\u00ed\u001cl\u0015\u00df`\u00da<\u00c8\u00a9^n\u0099\u00ab.?\u00d0".length();
                var1_4 = 3;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 5;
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
                    var2_2 = "\u0013#Q\u00d9\u00f7.rWq\u001f\u009c\u0095u\u00b7\u00baA]T\u00df\u0001\u00d40\u0010<\u00c9\u0080\u0085}\u00f6\u001c29z\u008c\u0007\u00e6i\u008eL\u00a9\u00fd\u00e5";
                    var4_3 = "\u0013#Q\u00d9\u00f7.rWq\u001f\u009c\u0095u\u00b7\u00baA]T\u00df\u0001\u00d40\u0010<\u00c9\u0080\u0085}\u00f6\u001c29z\u008c\u0007\u00e6i\u008eL\u00a9\u00fd\u00e5".length();
                    var1_4 = 34;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 37;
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
                            v15 = 78;
                            break;
                        }
                        case 1: {
                            v15 = 87;
                            break;
                        }
                        case 2: {
                            v15 = 83;
                            break;
                        }
                        case 3: {
                            v15 = 32;
                            break;
                        }
                        case 4: {
                            v15 = 121;
                            break;
                        }
                        case 5: {
                            v15 = 29;
                            break;
                        }
                        default: {
                            v15 = 86;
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
        Zvm.a = var5;
        Zvm.b = new String[10];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x1207) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 213;
                case 1 -> 117;
                case 2 -> 23;
                case 3 -> 24;
                case 4 -> 130;
                case 5 -> 160;
                case 6 -> 203;
                case 7 -> 194;
                case 8 -> 216;
                case 9 -> 0;
                case 10 -> 99;
                case 11 -> 173;
                case 12 -> 30;
                case 13 -> 140;
                case 14 -> 81;
                case 15 -> 104;
                case 16 -> 131;
                case 17 -> 218;
                case 18 -> 97;
                case 19 -> 188;
                case 20 -> 234;
                case 21 -> 228;
                case 22 -> 46;
                case 23 -> 48;
                case 24 -> 150;
                case 25 -> 109;
                case 26 -> 66;
                case 27 -> 136;
                case 28 -> 126;
                case 29 -> 239;
                case 30 -> 107;
                case 31 -> 10;
                case 32 -> 192;
                case 33 -> 5;
                case 34 -> 120;
                case 35 -> 108;
                case 36 -> 83;
                case 37 -> 39;
                case 38 -> 128;
                case 39 -> 142;
                case 40 -> 82;
                case 41 -> 161;
                case 42 -> 198;
                case 43 -> 92;
                case 44 -> 171;
                case 45 -> 253;
                case 46 -> 60;
                case 47 -> 40;
                case 48 -> 78;
                case 49 -> 174;
                case 50 -> 85;
                case 51 -> 70;
                case 52 -> 112;
                case 53 -> 122;
                case 54 -> 8;
                case 55 -> 119;
                case 56 -> 4;
                case 57 -> 53;
                case 58 -> 177;
                case 59 -> 17;
                case 60 -> 106;
                case 61 -> 89;
                case 62 -> 252;
                case 63 -> 165;
                case 64 -> 13;
                case 65 -> 22;
                case 66 -> 9;
                case 67 -> 96;
                case 68 -> 186;
                case 69 -> 178;
                case 70 -> 187;
                case 71 -> 255;
                case 72 -> 191;
                case 73 -> 220;
                case 74 -> 210;
                case 75 -> 166;
                case 76 -> 251;
                case 77 -> 211;
                case 78 -> 86;
                case 79 -> 168;
                case 80 -> 12;
                case 81 -> 113;
                case 82 -> 58;
                case 83 -> 159;
                case 84 -> 111;
                case 85 -> 121;
                case 86 -> 149;
                case 87 -> 226;
                case 88 -> 217;
                case 89 -> 52;
                case 90 -> 184;
                case 91 -> 1;
                case 92 -> 14;
                case 93 -> 114;
                case 94 -> 249;
                case 95 -> 243;
                case 96 -> 172;
                case 97 -> 73;
                case 98 -> 201;
                case 99 -> 77;
                case 100 -> 205;
                case 101 -> 41;
                case 102 -> 148;
                case 103 -> 183;
                case 104 -> 153;
                case 105 -> 6;
                case 106 -> 101;
                case 107 -> 209;
                case 108 -> 50;
                case 109 -> 254;
                case 110 -> 158;
                case 111 -> 215;
                case 112 -> 208;
                case 113 -> 124;
                case 114 -> 240;
                case 115 -> 170;
                case 116 -> 110;
                case 117 -> 164;
                case 118 -> 221;
                case 119 -> 227;
                case 120 -> 28;
                case 121 -> 16;
                case 122 -> 33;
                case 123 -> 32;
                case 124 -> 67;
                case 125 -> 19;
                case 126 -> 20;
                case 127 -> 224;
                case 128 -> 195;
                case 129 -> 51;
                case 130 -> 127;
                case 131 -> 138;
                case 132 -> 214;
                case 133 -> 102;
                case 134 -> 204;
                case 135 -> 79;
                case 136 -> 139;
                case 137 -> 123;
                case 138 -> 21;
                case 139 -> 98;
                case 140 -> 185;
                case 141 -> 202;
                case 142 -> 71;
                case 143 -> 11;
                case 144 -> 246;
                case 145 -> 180;
                case 146 -> 134;
                case 147 -> 74;
                case 148 -> 45;
                case 149 -> 147;
                case 150 -> 91;
                case 151 -> 248;
                case 152 -> 143;
                case 153 -> 242;
                case 154 -> 238;
                case 155 -> 37;
                case 156 -> 34;
                case 157 -> 146;
                case 158 -> 233;
                case 159 -> 56;
                case 160 -> 63;
                case 161 -> 189;
                case 162 -> 15;
                case 163 -> 94;
                case 164 -> 125;
                case 165 -> 169;
                case 166 -> 57;
                case 167 -> 163;
                case 168 -> 84;
                case 169 -> 236;
                case 170 -> 182;
                case 171 -> 245;
                case 172 -> 225;
                case 173 -> 116;
                case 174 -> 200;
                case 175 -> 212;
                case 176 -> 93;
                case 177 -> 47;
                case 178 -> 132;
                case 179 -> 137;
                case 180 -> 133;
                case 181 -> 103;
                case 182 -> 167;
                case 183 -> 29;
                case 184 -> 36;
                case 185 -> 247;
                case 186 -> 207;
                case 187 -> 229;
                case 188 -> 141;
                case 189 -> 26;
                case 190 -> 144;
                case 191 -> 75;
                case 192 -> 155;
                case 193 -> 176;
                case 194 -> 100;
                case 195 -> 219;
                case 196 -> 65;
                case 197 -> 69;
                case 198 -> 42;
                case 199 -> 196;
                case 200 -> 135;
                case 201 -> 190;
                case 202 -> 197;
                case 203 -> 95;
                case 204 -> 2;
                case 205 -> 35;
                case 206 -> 49;
                case 207 -> 156;
                case 208 -> 68;
                case 209 -> 105;
                case 210 -> 231;
                case 211 -> 25;
                case 212 -> 199;
                case 213 -> 162;
                case 214 -> 235;
                case 215 -> 118;
                case 216 -> 244;
                case 217 -> 18;
                case 218 -> 181;
                case 219 -> 152;
                case 220 -> 54;
                case 221 -> 206;
                case 222 -> 55;
                case 223 -> 72;
                case 224 -> 230;
                case 225 -> 115;
                case 226 -> 250;
                case 227 -> 87;
                case 228 -> 237;
                case 229 -> 76;
                case 230 -> 157;
                case 231 -> 241;
                case 232 -> 88;
                case 233 -> 232;
                case 234 -> 43;
                case 235 -> 59;
                case 236 -> 61;
                case 237 -> 129;
                case 238 -> 62;
                case 239 -> 90;
                case 240 -> 3;
                case 241 -> 38;
                case 242 -> 44;
                case 243 -> 154;
                case 244 -> 223;
                case 245 -> 151;
                case 246 -> 222;
                case 247 -> 27;
                case 248 -> 145;
                case 249 -> 31;
                case 250 -> 80;
                case 251 -> 193;
                case 252 -> 179;
                case 253 -> 64;
                case 254 -> 175;
                default -> 7;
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
            Zvm.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

