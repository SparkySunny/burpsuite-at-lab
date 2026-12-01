/*
 * Decompiled with CFR 0.152.
 */
package burp;

import burp.Z_3t;
import burp.Z_bs;
import burp.Zccc;
import burp.Zd4k;
import burp.Zdh_;
import burp.Zdmy;
import burp.Zdv0;
import burp.Zgd2;
import burp.Zgdi;
import burp.Zgkh;
import burp.Zjez;
import burp.Zjfn;
import burp.Zn3o;
import burp.Zoxl;
import burp.Zrcf;
import burp.Zrqz;
import burp.Zsfb;
import burp.Zsiq;
import burp.Zsju;
import burp.Zssz;
import burp.Zt4m;
import burp.Zve6;
import burp.Zvgo;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.portswigger.Zhn;
import net.portswigger.Zi9;
import net.portswigger.Zkf;
import net.portswigger.Zwte;
import net.portswigger.Zza;

@Zccc
public class Zgv7 {
    private final Zvgo ZE;
    private final Zsju ZN;
    private final Zgd2 Zh;
    private final Zgdi ZH;
    private final Zdh_ Zi;
    private final Supplier<String> ZO;
    private final Zve6 Zl;
    private final URI Zf;
    private static final String[] a;
    private static final String[] b;

    @Zrcf
    public Zgv7(Zvgo zvgo, @Zgkh Zsju zsju, @Zgkh Zgd2 zgd2, Zgdi zgdi, @Z_bs(value="gatewayUrl") String string, Zdh_ zdh_, @Z_bs(value="burpAi") Zn3o zn3o, Zve6 zve6) {
        String string2;
        this.ZE = zvgo;
        this.ZN = zsju;
        this.Zh = zgd2;
        this.ZH = zgdi;
        int n = Zdv0.ZE();
        try {
            this.Zi = zdh_;
            this.ZO = zn3o;
            this.Zl = zve6;
            string2 = string.endsWith("/") ? string.substring(0, string.length() - 1) : string;
        }
        catch (DateTimeParseException dateTimeParseException) {
            throw Zgv7.a(dateTimeParseException);
        }
        String string3 = string2;
        try {
            this.Zf = URI.create(string3 + Zgv7.a(9080, -676));
            if (n != 0) {
                Zrqz.ZU(new int[5]);
            }
        }
        catch (DateTimeParseException dateTimeParseException) {
            throw Zgv7.a(dateTimeParseException);
        }
    }

    Optional<Zdmy> Zo(String string) {
        try {
            return Zgv7.ZD(this.ZE.ZF(this.Zp(string)));
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            return Optional.empty();
        }
    }

    private Zjfn Zp(String string) throws Exception {
        Zsiq zsiq = new Zsiq(this.Zf.toURL(), this.Zh);
        Zssz zssz = this.ZH.ZS().ZD(Zjez.PUT).Zt(zsiq).ZC(this.ZB()).ZD(Zsfb.Zo(this.Zc(string))).Zk();
        return this.ZN.Z_(zsiq.ZnB(), zssz);
    }

    private byte[] Zc(String string) {
        Zhn zhn;
        block5: {
            zhn = Zza.Zu();
            int n = Zdv0.ZI();
            zhn.ZT(Zgv7.a(9087, 31263), (String)this.Zi.get());
            int n2 = n;
            try {
                block4: {
                    try {
                        if (string == null) break block4;
                        zhn.ZT(Zgv7.a(9086, -30971), string);
                        if (n2 != 0) break block5;
                    }
                    catch (DateTimeParseException dateTimeParseException) {
                        throw Zgv7.a(dateTimeParseException);
                    }
                }
                zhn.ZB(Zgv7.a(9075, -29003), true);
            }
            catch (DateTimeParseException dateTimeParseException) {
                throw Zgv7.a(dateTimeParseException);
            }
        }
        return zhn.toString().getBytes(StandardCharsets.UTF_8);
    }

    private List<Zoxl> ZB() {
        Stream<Zoxl> stream = this.Zl.Ze(Z_3t.Zc()).map(Zgv7::lambda$baseHeaders$0).stream();
        return Stream.concat(stream, Stream.of(new Zoxl(Zgv7.a(9084, -10727), Zgv7.a(9082, 17241)), new Zoxl(Zgv7.a(9083, 17806), this.ZO.get()))).toList();
    }

    private static Optional<Zdmy> ZD(Zd4k zd4k) {
        block12: {
            block11: {
                try {
                    try {
                        if (zd4k != null && zd4k.ZX() != null) break block11;
                    }
                    catch (DateTimeParseException dateTimeParseException) {
                        throw Zgv7.a(dateTimeParseException);
                    }
                    return Optional.empty();
                }
                catch (DateTimeParseException dateTimeParseException) {
                    throw Zgv7.a(dateTimeParseException);
                }
            }
            short s = zd4k.ZX().Zb();
            try {
                try {
                    if (s >= 200 && s < 300) break block12;
                }
                catch (DateTimeParseException dateTimeParseException) {
                    throw Zgv7.a(dateTimeParseException);
                }
                return Optional.empty();
            }
            catch (DateTimeParseException dateTimeParseException) {
                throw Zgv7.a(dateTimeParseException);
            }
        }
        Zi9 zi9 = Zza.ZR(zd4k.ZX().ZX());
        String string = zi9.ZE(Zgv7.a(9073, -12495)).Zd(null);
        try {
            if (string == null) {
                return Optional.empty();
            }
        }
        catch (DateTimeParseException dateTimeParseException) {
            throw Zgv7.a(dateTimeParseException);
        }
        return Optional.of(new Zdmy(string, zi9.ZE(Zgv7.a(9079, 8916)).Zd(null), Optional.ofNullable(zi9.ZE(Zgv7.a(9076, -13870)).Zd(null)).flatMap(Zt4m::Zo).orElse(null), zi9.ZE(Zgv7.a(9072, -7839)).Zd(null), zi9.ZE(Zgv7.a(9081, -14259)).Zd(null), Zgv7.Zi(zi9.ZE(Zgv7.a(9085, 23739)).Zd(null))));
    }

    private static Instant Zi(String string) {
        try {
            if (string == null) {
                return null;
            }
        }
        catch (DateTimeParseException dateTimeParseException) {
            throw Zgv7.a(dateTimeParseException);
        }
        try {
            return OffsetDateTime.parse(string).toInstant();
        }
        catch (DateTimeParseException dateTimeParseException) {
            Zwte.ZQ(dateTimeParseException, Zkf.UNEXPECTED);
            return null;
        }
    }

    private static Zoxl lambda$baseHeaders$0(String string) {
        return new Zoxl(Zgv7.a(9074, -9455), Zgv7.a(9078, 28648) + string);
    }

    private static DateTimeParseException a(DateTimeParseException dateTimeParseException) {
        return dateTimeParseException;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[15];
                var3_1 = 0;
                var2_2 = "\u0000\u001et&\u00ff\u0013f\u009a\u00bb\u008f\u00aa:\u00c9B\u00f2h\u0019Y\u00eaJ\\`S\u00c4\u0017\u00e8E\u0013*I\u0004\u00d2x\u0002\u00c7\u00c7\u00e9TYl\u0085\u0012\u0013x\u00dc\u00fcH\u00a8nR\u00d9k\u00d64~?[\u0082\u0094\u00b7\u00d8@\t\u00eb3\n\u00e9H\u00d5\u00e0\u00ace\u000b\u008c.\u00c8\u00a4\u00a8\u0010 <\u0015]\u0085\n\u00ff\r\u00de\u00a6\u0005\u00d8L:\u000bq\f\u00fc\u00a6\u0093\u00d5\u00d2{[b\u0096\u00f4\u008b\u00cb\u0014\u00a7!\u0083\u00aby\u009d\u00c6\u00a5\u00a1 \u0005\u00aeLw\u0006\u009c\u00c6\u00f2\u00c2\u00cb\r\u00ee\u00b9\u0089s\u00c2,\u000f@\u0097\u0000!\u00f3[\u000f\u00d8\u00c7\u00dc\u00e6\n\u00ffyr\u00ad\u0017\u00d4S\u001e_\u00fd\r\u009f?\u00aa\u0086\u00e4T\u00a9\u00b4$K\u00a6\u00c1\u00a9\u0002O\u0015\u0007\u00c8Q;f)\u00d7p";
                var4_3 = "\u0000\u001et&\u00ff\u0013f\u009a\u00bb\u008f\u00aa:\u00c9B\u00f2h\u0019Y\u00eaJ\\`S\u00c4\u0017\u00e8E\u0013*I\u0004\u00d2x\u0002\u00c7\u00c7\u00e9TYl\u0085\u0012\u0013x\u00dc\u00fcH\u00a8nR\u00d9k\u00d64~?[\u0082\u0094\u00b7\u00d8@\t\u00eb3\n\u00e9H\u00d5\u00e0\u00ace\u000b\u008c.\u00c8\u00a4\u00a8\u0010 <\u0015]\u0085\n\u00ff\r\u00de\u00a6\u0005\u00d8L:\u000bq\f\u00fc\u00a6\u0093\u00d5\u00d2{[b\u0096\u00f4\u008b\u00cb\u0014\u00a7!\u0083\u00aby\u009d\u00c6\u00a5\u00a1 \u0005\u00aeLw\u0006\u009c\u00c6\u00f2\u00c2\u00cb\r\u00ee\u00b9\u0089s\u00c2,\u000f@\u0097\u0000!\u00f3[\u000f\u00d8\u00c7\u00dc\u00e6\n\u00ffyr\u00ad\u0017\u00d4S\u001e_\u00fd\r\u009f?\u00aa\u0086\u00e4T\u00a9\u00b4$K\u00a6\u00c1\u00a9\u0002O\u0015\u0007\u00c8Q;f)\u00d7p".length();
                var1_4 = 16;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 67;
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
                    var2_2 = "y\u00a7m\u008e\u0007N\u00ce\u00ec\u00d3\\F\r\u00dc\u00f3\u00d9\u0004\u0091\u001f\u001c\u00c6\u0089\u001c\u0000qa";
                    var4_3 = "y\u00a7m\u008e\u0007N\u00ce\u00ec\u00d3\\F\r\u00dc\u00f3\u00d9\u0004\u0091\u001f\u001c\u00c6\u0089\u001c\u0000qa".length();
                    var1_4 = 11;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 91;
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
                            v15 = 11;
                            break;
                        }
                        case 1: {
                            v15 = 62;
                            break;
                        }
                        case 2: {
                            v15 = 3;
                            break;
                        }
                        case 3: {
                            v15 = 27;
                            break;
                        }
                        case 4: {
                            v15 = 45;
                            break;
                        }
                        case 5: {
                            v15 = 29;
                            break;
                        }
                        default: {
                            v15 = 50;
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
        Zgv7.a = var5;
        Zgv7.b = new String[15];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x237A) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 3;
                case 1 -> 145;
                case 2 -> 174;
                case 3 -> 72;
                case 4 -> 178;
                case 5 -> 175;
                case 6 -> 51;
                case 7 -> 195;
                case 8 -> 143;
                case 9 -> 13;
                case 10 -> 86;
                case 11 -> 82;
                case 12 -> 211;
                case 13 -> 49;
                case 14 -> 118;
                case 15 -> 76;
                case 16 -> 251;
                case 17 -> 77;
                case 18 -> 114;
                case 19 -> 104;
                case 20 -> 220;
                case 21 -> 4;
                case 22 -> 89;
                case 23 -> 121;
                case 24 -> 70;
                case 25 -> 196;
                case 26 -> 234;
                case 27 -> 40;
                case 28 -> 119;
                case 29 -> 41;
                case 30 -> 56;
                case 31 -> 108;
                case 32 -> 225;
                case 33 -> 103;
                case 34 -> 172;
                case 35 -> 199;
                case 36 -> 166;
                case 37 -> 134;
                case 38 -> 97;
                case 39 -> 254;
                case 40 -> 19;
                case 41 -> 123;
                case 42 -> 67;
                case 43 -> 35;
                case 44 -> 140;
                case 45 -> 14;
                case 46 -> 180;
                case 47 -> 25;
                case 48 -> 61;
                case 49 -> 148;
                case 50 -> 44;
                case 51 -> 69;
                case 52 -> 43;
                case 53 -> 21;
                case 54 -> 106;
                case 55 -> 15;
                case 56 -> 208;
                case 57 -> 250;
                case 58 -> 1;
                case 59 -> 99;
                case 60 -> 124;
                case 61 -> 227;
                case 62 -> 182;
                case 63 -> 163;
                case 64 -> 96;
                case 65 -> 204;
                case 66 -> 202;
                case 67 -> 162;
                case 68 -> 126;
                case 69 -> 226;
                case 70 -> 224;
                case 71 -> 112;
                case 72 -> 48;
                case 73 -> 125;
                case 74 -> 239;
                case 75 -> 50;
                case 76 -> 229;
                case 77 -> 209;
                case 78 -> 122;
                case 79 -> 147;
                case 80 -> 6;
                case 81 -> 146;
                case 82 -> 168;
                case 83 -> 111;
                case 84 -> 16;
                case 85 -> 26;
                case 86 -> 24;
                case 87 -> 230;
                case 88 -> 9;
                case 89 -> 127;
                case 90 -> 183;
                case 91 -> 107;
                case 92 -> 88;
                case 93 -> 207;
                case 94 -> 161;
                case 95 -> 191;
                case 96 -> 22;
                case 97 -> 231;
                case 98 -> 71;
                case 99 -> 253;
                case 100 -> 12;
                case 101 -> 228;
                case 102 -> 213;
                case 103 -> 66;
                case 104 -> 137;
                case 105 -> 255;
                case 106 -> 223;
                case 107 -> 154;
                case 108 -> 62;
                case 109 -> 130;
                case 110 -> 115;
                case 111 -> 105;
                case 112 -> 193;
                case 113 -> 160;
                case 114 -> 27;
                case 115 -> 54;
                case 116 -> 136;
                case 117 -> 173;
                case 118 -> 221;
                case 119 -> 201;
                case 120 -> 10;
                case 121 -> 98;
                case 122 -> 187;
                case 123 -> 63;
                case 124 -> 65;
                case 125 -> 216;
                case 126 -> 181;
                case 127 -> 90;
                case 128 -> 38;
                case 129 -> 198;
                case 130 -> 46;
                case 131 -> 33;
                case 132 -> 135;
                case 133 -> 169;
                case 134 -> 20;
                case 135 -> 176;
                case 136 -> 252;
                case 137 -> 247;
                case 138 -> 188;
                case 139 -> 165;
                case 140 -> 214;
                case 141 -> 215;
                case 142 -> 212;
                case 143 -> 129;
                case 144 -> 185;
                case 145 -> 18;
                case 146 -> 30;
                case 147 -> 241;
                case 148 -> 205;
                case 149 -> 244;
                case 150 -> 128;
                case 151 -> 164;
                case 152 -> 200;
                case 153 -> 116;
                case 154 -> 74;
                case 155 -> 36;
                case 156 -> 153;
                case 157 -> 59;
                case 158 -> 101;
                case 159 -> 73;
                case 160 -> 177;
                case 161 -> 120;
                case 162 -> 60;
                case 163 -> 139;
                case 164 -> 232;
                case 165 -> 131;
                case 166 -> 42;
                case 167 -> 31;
                case 168 -> 102;
                case 169 -> 156;
                case 170 -> 248;
                case 171 -> 184;
                case 172 -> 93;
                case 173 -> 240;
                case 174 -> 155;
                case 175 -> 58;
                case 176 -> 167;
                case 177 -> 171;
                case 178 -> 157;
                case 179 -> 218;
                case 180 -> 34;
                case 181 -> 141;
                case 182 -> 246;
                case 183 -> 91;
                case 184 -> 151;
                case 185 -> 55;
                case 186 -> 192;
                case 187 -> 5;
                case 188 -> 57;
                case 189 -> 109;
                case 190 -> 94;
                case 191 -> 194;
                case 192 -> 17;
                case 193 -> 138;
                case 194 -> 190;
                case 195 -> 23;
                case 196 -> 81;
                case 197 -> 237;
                case 198 -> 29;
                case 199 -> 0;
                case 200 -> 179;
                case 201 -> 2;
                case 202 -> 84;
                case 203 -> 222;
                case 204 -> 110;
                case 205 -> 100;
                case 206 -> 249;
                case 207 -> 158;
                case 208 -> 219;
                case 209 -> 117;
                case 210 -> 235;
                case 211 -> 8;
                case 212 -> 210;
                case 213 -> 47;
                case 214 -> 85;
                case 215 -> 186;
                case 216 -> 189;
                case 217 -> 203;
                case 218 -> 245;
                case 219 -> 150;
                case 220 -> 39;
                case 221 -> 170;
                case 222 -> 95;
                case 223 -> 132;
                case 224 -> 37;
                case 225 -> 92;
                case 226 -> 52;
                case 227 -> 233;
                case 228 -> 142;
                case 229 -> 78;
                case 230 -> 64;
                case 231 -> 133;
                case 232 -> 152;
                case 233 -> 28;
                case 234 -> 113;
                case 235 -> 242;
                case 236 -> 238;
                case 237 -> 243;
                case 238 -> 80;
                case 239 -> 45;
                case 240 -> 11;
                case 241 -> 83;
                case 242 -> 7;
                case 243 -> 206;
                case 244 -> 197;
                case 245 -> 217;
                case 246 -> 87;
                case 247 -> 32;
                case 248 -> 53;
                case 249 -> 75;
                case 250 -> 236;
                case 251 -> 68;
                case 252 -> 144;
                case 253 -> 79;
                case 254 -> 159;
                default -> 149;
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
            Zgv7.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

