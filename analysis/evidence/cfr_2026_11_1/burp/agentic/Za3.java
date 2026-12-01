/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Z_3t;
import burp.Z_bs;
import burp.Zccc;
import burp.Zd4k;
import burp.Zgd2;
import burp.Zgdi;
import burp.Zgkh;
import burp.Zjez;
import burp.Zjfn;
import burp.Zn3o;
import burp.Zoxl;
import burp.Zrcf;
import burp.Zsiq;
import burp.Zsju;
import burp.Zssz;
import burp.Zve6;
import burp.Zvgo;
import burp.agentic.Za4;
import burp.agentic.Zu7;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.portswigger.Zi9;
import net.portswigger.Zkf;
import net.portswigger.Zsu;
import net.portswigger.Zwte;
import net.portswigger.Zza;

@Zccc
public class Za3 {
    private final Zvgo ZK;
    private final Zsju Zj;
    private final Zgd2 ZO;
    private final Zgdi Zy;
    private final Supplier<String> ZF;
    private final Zve6 ZH;
    private final URI Zb;
    private static final String[] a;
    private static final String[] b;

    @Zrcf
    public Za3(Zvgo zvgo, @Zgkh Zsju zsju, @Zgkh Zgd2 zgd2, Zgdi zgdi, @Z_bs(value="gatewayUrl") String string, @Z_bs(value="burpAi") Zn3o zn3o, Zve6 zve6) {
        this.ZK = zvgo;
        this.Zj = zsju;
        this.ZO = zgd2;
        this.Zy = zgdi;
        this.ZF = zn3o;
        this.ZH = zve6;
        String string2 = string.endsWith("/") ? string.substring(0, string.length() - 1) : string;
        this.Zb = URI.create(string2 + Za3.a(-25578, -6103));
    }

    public Optional<Zu7> Zy() {
        try {
            return Za3.ZC(this.ZK.ZF(this.Zb()));
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            return Optional.empty();
        }
    }

    private Zjfn Zb() throws Exception {
        Zsiq zsiq = new Zsiq(this.Zb.toURL(), this.ZO);
        Zssz zssz = this.Zy.ZS().ZD(Zjez.GET).Zt(zsiq).ZC(this.Zr()).Zk();
        return this.Zj.Z_(zsiq.ZnB(), zssz);
    }

    private List<Zoxl> Zr() {
        Stream<Zoxl> stream = this.ZH.Ze(Z_3t.Zc()).map(Za3::lambda$baseHeaders$0).stream();
        return Stream.concat(stream, Stream.of(new Zoxl(Za3.a(-25583, -22631), this.ZF.get()))).toList();
    }

    private static Optional<Zu7> ZC(Zd4k zd4k) {
        if (zd4k == null || zd4k.ZX() == null) {
            return Optional.empty();
        }
        short s = zd4k.ZX().Zb();
        if (s < 200 || s >= 300) {
            return Optional.empty();
        }
        Zi9 zi9 = Zza.ZR(zd4k.ZX().ZX());
        return Optional.of(new Zu7(zi9.ZE(Za3.a(-25579, 5723)).ZA(false), Za3.ZG(zi9)));
    }

    private static Za4 ZG(Zi9 zi9) {
        Optional<Zi9> optional = zi9.Zg(Za3.a(-25582, 11676)).filter(Zi9::Zu);
        if (optional.isEmpty() || !optional.get().ZE(Za3.a(-25576, -13875)).ZA(false)) {
            return Za4.ZT;
        }
        return new Za4(true, Za3.ZE(optional.get(), Za3.a(-25581, 10823)), Za3.ZE(optional.get(), Za3.a(-25584, -10012)));
    }

    private static Optional<String> ZE(Zi9 zi9, String string) {
        return zi9.Zg(string).filter(Zi9::Zs).map(Zsu::ZR).map(String::strip).filter(Za3::lambda$label$0);
    }

    private static boolean lambda$label$0(String string) {
        return !string.isEmpty();
    }

    private static Zoxl lambda$baseHeaders$0(String string) {
        return new Zoxl(Za3.a(-25577, -25808), Za3.a(-25580, -22167) + string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[9];
                var3_1 = 0;
                var2_2 = "\u00a7\u00ddV\u0092v$\u00bf\u00f5\u0012\u0019\u00c5\u00bd\u00ef[\u008bh\u00d3\u00aa\u00fe\u00c4<Ew\u0083\u00cf|\u0097\u00aa*\u009f\u0083Mb1>\u0016\u009fX\u0017\u00b3\u00b2\u0091\n\u00bb\u00fd`\u00039\u0018\u00a4\u00ce\u0010G\u00e6\u00af\u00fd\u00b6r\f\u008c\u00cc\u008fo\u000e\u00a3\u00aani\u0015\u001f\u00d9\u0007\u00ecZ\u0089\u00ea \u009d;\u0013C\u00b8[\u00ab^\rHl\u008d\u001fA+\u00aee\u0000\u00ca^\bw\u0013]\u0081n\u000e\u00a5}\u0099a\u00f0\u00e0j\u0007\u00bb\u00a1\u00ca:\u00c0\u007f\u00ed";
                var4_3 = "\u00a7\u00ddV\u0092v$\u00bf\u00f5\u0012\u0019\u00c5\u00bd\u00ef[\u008bh\u00d3\u00aa\u00fe\u00c4<Ew\u0083\u00cf|\u0097\u00aa*\u009f\u0083Mb1>\u0016\u009fX\u0017\u00b3\u00b2\u0091\n\u00bb\u00fd`\u00039\u0018\u00a4\u00ce\u0010G\u00e6\u00af\u00fd\u00b6r\f\u008c\u00cc\u008fo\u000e\u00a3\u00aani\u0015\u001f\u00d9\u0007\u00ecZ\u0089\u00ea \u009d;\u0013C\u00b8[\u00ab^\rHl\u008d\u001fA+\u00aee\u0000\u00ca^\bw\u0013]\u0081n\u000e\u00a5}\u0099a\u00f0\u00e0j\u0007\u00bb\u00a1\u00ca:\u00c0\u007f\u00ed".length();
                var1_4 = 9;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 25;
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
                    var2_2 = "\u0004\u0014\u009fV\".\u0004\u00a7\u007f\u00b7\u00ac'L\u0007\u000ehk\u00ab\b\u00cd/";
                    var4_3 = "\u0004\u0014\u009fV\".\u0004\u00a7\u007f\u00b7\u00ac'L\u0007\u000ehk\u00ab\b\u00cd/".length();
                    var1_4 = 13;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 35;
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
                            v15 = 105;
                            break;
                        }
                        case 1: {
                            v15 = 56;
                            break;
                        }
                        case 2: {
                            v15 = 104;
                            break;
                        }
                        case 3: {
                            v15 = 39;
                            break;
                        }
                        case 4: {
                            v15 = 14;
                            break;
                        }
                        case 5: {
                            v15 = 80;
                            break;
                        }
                        default: {
                            v15 = 45;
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
        Za3.a = var5;
        Za3.b = new String[9];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFF9C10) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 80;
                case 1 -> 183;
                case 2 -> 186;
                case 3 -> 56;
                case 4 -> 21;
                case 5 -> 171;
                case 6 -> 38;
                case 7 -> 36;
                case 8 -> 66;
                case 9 -> 156;
                case 10 -> 3;
                case 11 -> 18;
                case 12 -> 40;
                case 13 -> 63;
                case 14 -> 15;
                case 15 -> 45;
                case 16 -> 115;
                case 17 -> 81;
                case 18 -> 34;
                case 19 -> 46;
                case 20 -> 105;
                case 21 -> 209;
                case 22 -> 198;
                case 23 -> 229;
                case 24 -> 106;
                case 25 -> 190;
                case 26 -> 117;
                case 27 -> 94;
                case 28 -> 137;
                case 29 -> 161;
                case 30 -> 204;
                case 31 -> 224;
                case 32 -> 127;
                case 33 -> 79;
                case 34 -> 138;
                case 35 -> 216;
                case 36 -> 111;
                case 37 -> 49;
                case 38 -> 86;
                case 39 -> 220;
                case 40 -> 41;
                case 41 -> 225;
                case 42 -> 13;
                case 43 -> 189;
                case 44 -> 170;
                case 45 -> 39;
                case 46 -> 57;
                case 47 -> 182;
                case 48 -> 149;
                case 49 -> 10;
                case 50 -> 75;
                case 51 -> 26;
                case 52 -> 16;
                case 53 -> 2;
                case 54 -> 128;
                case 55 -> 24;
                case 56 -> 173;
                case 57 -> 196;
                case 58 -> 202;
                case 59 -> 99;
                case 60 -> 219;
                case 61 -> 102;
                case 62 -> 50;
                case 63 -> 253;
                case 64 -> 177;
                case 65 -> 163;
                case 66 -> 44;
                case 67 -> 65;
                case 68 -> 172;
                case 69 -> 242;
                case 70 -> 249;
                case 71 -> 223;
                case 72 -> 69;
                case 73 -> 70;
                case 74 -> 48;
                case 75 -> 73;
                case 76 -> 246;
                case 77 -> 132;
                case 78 -> 33;
                case 79 -> 107;
                case 80 -> 19;
                case 81 -> 201;
                case 82 -> 227;
                case 83 -> 54;
                case 84 -> 0;
                case 85 -> 243;
                case 86 -> 8;
                case 87 -> 122;
                case 88 -> 52;
                case 89 -> 152;
                case 90 -> 87;
                case 91 -> 178;
                case 92 -> 255;
                case 93 -> 64;
                case 94 -> 247;
                case 95 -> 239;
                case 96 -> 104;
                case 97 -> 43;
                case 98 -> 244;
                case 99 -> 155;
                case 100 -> 118;
                case 101 -> 7;
                case 102 -> 194;
                case 103 -> 124;
                case 104 -> 9;
                case 105 -> 6;
                case 106 -> 147;
                case 107 -> 164;
                case 108 -> 167;
                case 109 -> 112;
                case 110 -> 217;
                case 111 -> 68;
                case 112 -> 25;
                case 113 -> 174;
                case 114 -> 35;
                case 115 -> 233;
                case 116 -> 108;
                case 117 -> 85;
                case 118 -> 212;
                case 119 -> 158;
                case 120 -> 230;
                case 121 -> 74;
                case 122 -> 213;
                case 123 -> 98;
                case 124 -> 91;
                case 125 -> 84;
                case 126 -> 93;
                case 127 -> 231;
                case 128 -> 103;
                case 129 -> 71;
                case 130 -> 23;
                case 131 -> 133;
                case 132 -> 169;
                case 133 -> 159;
                case 134 -> 179;
                case 135 -> 176;
                case 136 -> 146;
                case 137 -> 76;
                case 138 -> 141;
                case 139 -> 191;
                case 140 -> 252;
                case 141 -> 116;
                case 142 -> 228;
                case 143 -> 61;
                case 144 -> 72;
                case 145 -> 89;
                case 146 -> 208;
                case 147 -> 53;
                case 148 -> 166;
                case 149 -> 250;
                case 150 -> 77;
                case 151 -> 148;
                case 152 -> 188;
                case 153 -> 144;
                case 154 -> 130;
                case 155 -> 101;
                case 156 -> 139;
                case 157 -> 226;
                case 158 -> 234;
                case 159 -> 181;
                case 160 -> 55;
                case 161 -> 119;
                case 162 -> 126;
                case 163 -> 113;
                case 164 -> 59;
                case 165 -> 12;
                case 166 -> 22;
                case 167 -> 203;
                case 168 -> 20;
                case 169 -> 192;
                case 170 -> 162;
                case 171 -> 5;
                case 172 -> 123;
                case 173 -> 240;
                case 174 -> 110;
                case 175 -> 232;
                case 176 -> 154;
                case 177 -> 135;
                case 178 -> 238;
                case 179 -> 142;
                case 180 -> 248;
                case 181 -> 180;
                case 182 -> 205;
                case 183 -> 151;
                case 184 -> 165;
                case 185 -> 175;
                case 186 -> 121;
                case 187 -> 251;
                case 188 -> 95;
                case 189 -> 207;
                case 190 -> 145;
                case 191 -> 221;
                case 192 -> 14;
                case 193 -> 160;
                case 194 -> 60;
                case 195 -> 109;
                case 196 -> 143;
                case 197 -> 214;
                case 198 -> 37;
                case 199 -> 78;
                case 200 -> 150;
                case 201 -> 31;
                case 202 -> 195;
                case 203 -> 83;
                case 204 -> 29;
                case 205 -> 241;
                case 206 -> 185;
                case 207 -> 134;
                case 208 -> 222;
                case 209 -> 235;
                case 210 -> 32;
                case 211 -> 97;
                case 212 -> 58;
                case 213 -> 254;
                case 214 -> 1;
                case 215 -> 67;
                case 216 -> 131;
                case 217 -> 215;
                case 218 -> 27;
                case 219 -> 199;
                case 220 -> 11;
                case 221 -> 211;
                case 222 -> 245;
                case 223 -> 28;
                case 224 -> 197;
                case 225 -> 82;
                case 226 -> 62;
                case 227 -> 96;
                case 228 -> 114;
                case 229 -> 210;
                case 230 -> 120;
                case 231 -> 129;
                case 232 -> 136;
                case 233 -> 42;
                case 234 -> 157;
                case 235 -> 187;
                case 236 -> 51;
                case 237 -> 92;
                case 238 -> 47;
                case 239 -> 17;
                case 240 -> 88;
                case 241 -> 237;
                case 242 -> 193;
                case 243 -> 153;
                case 244 -> 4;
                case 245 -> 140;
                case 246 -> 184;
                case 247 -> 200;
                case 248 -> 100;
                case 249 -> 206;
                case 250 -> 236;
                case 251 -> 30;
                case 252 -> 168;
                case 253 -> 218;
                case 254 -> 125;
                default -> 90;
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
            Za3.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

