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
import burp.Zjre;
import burp.Zmqe;
import burp.Zn3o;
import burp.Zoxl;
import burp.Zrcf;
import burp.Zrlf;
import burp.Zrqz;
import burp.Zsfb;
import burp.Zsiq;
import burp.Zsju;
import burp.Zssz;
import burp.Zve6;
import burp.Zvgo;
import burp.Zvhj;
import burp.agentic.Zbx;
import burp.agentic.Zf5;
import burp.agentic.Zr8;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.zip.GZIPOutputStream;
import net.portswigger.Zkf;
import net.portswigger.Zwte;

@Zccc
class Zo8 {
    private static final Zoxl Zw;
    private static final Zoxl Zt;
    private final Zvgo ZA;
    private final Zsju ZU;
    private final Zgd2 ZQ;
    private final Zgdi ZB;
    private final Supplier<String> ZI;
    private final Zve6 ZM;
    private final Zmqe ZL;
    private final Zf5 Zz;
    private final String ZY;
    private static final String[] a;
    private static final String[] b;

    @Zrcf
    Zo8(Zvgo zvgo, @Zgkh Zsju zsju, @Zgkh Zgd2 zgd2, Zgdi zgdi, @Z_bs(value="gatewayUrl") String string, @Z_bs(value="burpAi") Zn3o zn3o, Zve6 zve6, Zmqe zmqe) {
        this(zvgo, zsju, zgd2, zgdi, string, zn3o, zve6, zmqe, Zf5.Zj());
    }

    Zo8(Zvgo zvgo, Zsju zsju, Zgd2 zgd2, Zgdi zgdi, String string, Zn3o zn3o, Zve6 zve6, Zmqe zmqe, Zf5 zf5) {
        String string2;
        this.ZA = zvgo;
        this.ZU = zsju;
        int n = Zr8.ZpH();
        try {
            this.ZQ = zgd2;
            this.ZB = zgdi;
            this.ZI = zn3o;
            this.ZM = zve6;
            this.ZL = zmqe;
            this.Zz = zf5;
            Zo8 zo8 = this;
            string2 = string.endsWith("/") ? string.substring(0, string.length() - 1) : string;
        }
        catch (NumberFormatException numberFormatException) {
            throw Zo8.a(numberFormatException);
        }
        try {
            zo8.ZY = string2;
            if (Zrqz.Zkc() == null) {
                Zr8.ZD(++n);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw Zo8.a(numberFormatException);
        }
    }

    Zbx ZT(String string, String string2) throws Exception {
        return this.Zy(Zjez.GET, string, null, this.Zb(string2));
    }

    Zbx ZC(Zjre zjre, String string, byte[] byArray, String string2) throws Exception {
        return this.Zy(zjre, string, byArray, this.Zb(string2));
    }

    Zbx ZZ(Zjre zjre, String string, byte[] byArray, String string2) throws Exception {
        List<Zoxl> list = Stream.concat(this.Zb(string2).stream(), Stream.of(Zw)).toList();
        return this.Zy(zjre, string, Zo8.ZW(byArray), list);
    }

    private static byte[] ZW(byte[] byArray) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try (GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);){
            gZIPOutputStream.write(byArray);
        }
        return byteArrayOutputStream.toByteArray();
    }

    private Zbx Zy(Zjre zjre, String string, byte[] byArray, List<Zoxl> list) throws Exception {
        return this.Zz.ZU(() -> this.lambda$request$0(zjre, string, byArray, list));
    }

    private Zbx Zc(Zjre zjre, String string, byte[] byArray, List<Zoxl> list) throws Exception {
        Zd4k zd4k;
        block7: {
            URI uRI = URI.create(this.ZY + string);
            Zsiq zsiq = new Zsiq(uRI.toURL(), this.ZQ);
            Zvhj zvhj = this.ZB.ZS().ZD(zjre).Zt(zsiq).ZC(list);
            try {
                if (byArray != null) {
                    zvhj.ZD(Zsfb.Zo(byArray));
                }
            }
            catch (Exception exception) {
                throw Zo8.a(exception);
            }
            Zssz zssz = zvhj.Zk();
            zd4k = this.ZA.ZF(this.ZU.Z_(zsiq.ZnB(), zssz));
            try {
                try {
                    if (zd4k != null && zd4k.ZX() != null) break block7;
                }
                catch (Exception exception) {
                    throw Zo8.a(exception);
                }
                return Zbx.Zm;
            }
            catch (Exception exception) {
                throw Zo8.a(exception);
            }
        }
        return new Zbx(zd4k.ZX().Zb(), zd4k.ZX().ZX(), Zo8.ZN(zd4k.ZX()));
    }

    private static Optional<Duration> ZN(Zrlf zrlf) {
        try {
            return zrlf.ZW(Zo8.a(5201, 27569)).map(Zo8::lambda$retryAfterOf$0);
        }
        catch (NumberFormatException numberFormatException) {
            Zwte.ZQ(numberFormatException, Zkf.IGNORED);
            return Optional.empty();
        }
    }

    private List<Zoxl> Zb(String string) {
        Stream<Zoxl> stream = Optional.ofNullable((String)this.ZL.get()).map(Zo8::lambda$headersFor$0).stream();
        return Stream.concat(this.ZJ().stream(), Stream.concat(Stream.of(new Zoxl(Zo8.a(5213, -28553), string)), stream)).toList();
    }

    private List<Zoxl> ZJ() {
        Stream<Zoxl> stream = this.ZM.Ze(Z_3t.Zc()).map(Zo8::lambda$baseHeaders$0).stream();
        return Stream.concat(stream, Stream.of(new Zoxl(Zo8.a(5200, 31780), Zo8.a(5202, 13446)), new Zoxl(Zo8.a(5208, -4473), this.ZI.get()), Zt)).toList();
    }

    private static Zoxl lambda$baseHeaders$0(String string) {
        return new Zoxl(Zo8.a(5212, 25511), Zo8.a(5214, -18764) + string);
    }

    private static Zoxl lambda$headersFor$0(String string) {
        return new Zoxl(Zo8.a(5203, -10366), string);
    }

    private static Duration lambda$retryAfterOf$0(String string) {
        return Duration.ofSeconds(Long.parseLong(string.trim()));
    }

    private Zbx lambda$request$0(Zjre zjre, String string, byte[] byArray, List list) throws Exception {
        return this.Zc(zjre, string, byArray, list);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[12];
                var3_1 = 0;
                var2_2 = "\u00de;\u00bfa\u0004@\u0006l\u00c6\u000f\u00f5\u00b82>s\u00e2\u008f\u00fd\u0012\u00b7\u00cd\u00d7\u00ca\u00ced\u0019\u00a5\"\u001a\u00f1F+\u000e\u0085\u00e7\u00d8F\u00b5.\u00f9\u00a3\u0091\u00e3N\u00d7\u0015X[\u00bb\n\\\u0010\u00ff\u00a4<!\u000b(n\u0095w\u00d2#\u00dc\u0097\u00c2j~\u0007\u00df\u00a5\u0016L\u00a0_O\u0014\u00a6\u00f5*VRE\u0098\u00b7\u00f0\u00fa\u009f\u00f9Ck\u00da\u00c6`\u0015\u00f5\u00d6\r\u00eeIF\u00d9\u0017\u00b4\u00bb\u00ceW\u001e\u008d\u001c\u0003\u001b\u00b8;\u00e9\u008f*~\u0097\u00d0\u0011\u0016\u00a3d\u00c4\u00d8*\u00b0~\u00db>\u0018oe\u0087\u0097\u00e6-n\u0010\u00fcL$\u00d8\u00d9\u0001\u00acE\u00b4\u00bb\u00ff\u0090\u00ae\u0019\u0083U";
                var4_3 = "\u00de;\u00bfa\u0004@\u0006l\u00c6\u000f\u00f5\u00b82>s\u00e2\u008f\u00fd\u0012\u00b7\u00cd\u00d7\u00ca\u00ced\u0019\u00a5\"\u001a\u00f1F+\u000e\u0085\u00e7\u00d8F\u00b5.\u00f9\u00a3\u0091\u00e3N\u00d7\u0015X[\u00bb\n\\\u0010\u00ff\u00a4<!\u000b(n\u0095w\u00d2#\u00dc\u0097\u00c2j~\u0007\u00df\u00a5\u0016L\u00a0_O\u0014\u00a6\u00f5*VRE\u0098\u00b7\u00f0\u00fa\u009f\u00f9Ck\u00da\u00c6`\u0015\u00f5\u00d6\r\u00eeIF\u00d9\u0017\u00b4\u00bb\u00ceW\u001e\u008d\u001c\u0003\u001b\u00b8;\u00e9\u008f*~\u0097\u00d0\u0011\u0016\u00a3d\u00c4\u00d8*\u00b0~\u00db>\u0018oe\u0087\u0097\u00e6-n\u0010\u00fcL$\u00d8\u00d9\u0001\u00acE\u00b4\u00bb\u00ff\u0090\u00ae\u0019\u0083U".length();
                var1_4 = 4;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 50;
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
                    var2_2 = "\u00ac\u0002\u0085B\u0083;/m\u0007\u001e\u00d1\f\u0096\u009d\u00eb\u00fc\u000bi\u0094G\u00c3eo/";
                    var4_3 = "\u00ac\u0002\u0085B\u0083;/m\u0007\u001e\u00d1\f\u0096\u009d\u00eb\u00fc\u000bi\u0094G\u00c3eo/".length();
                    var1_4 = 11;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 70;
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
                            v15 = 7;
                            break;
                        }
                        case 1: {
                            v15 = 88;
                            break;
                        }
                        case 2: {
                            v15 = 18;
                            break;
                        }
                        case 3: {
                            v15 = 60;
                            break;
                        }
                        case 4: {
                            v15 = 124;
                            break;
                        }
                        case 5: {
                            v15 = 107;
                            break;
                        }
                        default: {
                            v15 = 73;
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
        Zo8.a = var5;
        Zo8.b = new String[12];
        Zo8.Zw = new Zoxl(Zo8.a(5215, -10048), Zo8.a(5211, 26568));
        Zo8.Zt = new Zoxl(Zo8.a(5209, 31820), Zo8.a(5210, -16196));
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x145B) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 38;
                case 1 -> 156;
                case 2 -> 172;
                case 3 -> 175;
                case 4 -> 114;
                case 5 -> 167;
                case 6 -> 129;
                case 7 -> 196;
                case 8 -> 137;
                case 9 -> 165;
                case 10 -> 39;
                case 11 -> 31;
                case 12 -> 135;
                case 13 -> 75;
                case 14 -> 97;
                case 15 -> 231;
                case 16 -> 210;
                case 17 -> 198;
                case 18 -> 36;
                case 19 -> 188;
                case 20 -> 131;
                case 21 -> 20;
                case 22 -> 207;
                case 23 -> 125;
                case 24 -> 17;
                case 25 -> 63;
                case 26 -> 88;
                case 27 -> 220;
                case 28 -> 150;
                case 29 -> 49;
                case 30 -> 10;
                case 31 -> 182;
                case 32 -> 104;
                case 33 -> 92;
                case 34 -> 237;
                case 35 -> 53;
                case 36 -> 14;
                case 37 -> 219;
                case 38 -> 90;
                case 39 -> 93;
                case 40 -> 3;
                case 41 -> 191;
                case 42 -> 54;
                case 43 -> 215;
                case 44 -> 226;
                case 45 -> 169;
                case 46 -> 45;
                case 47 -> 201;
                case 48 -> 173;
                case 49 -> 213;
                case 50 -> 120;
                case 51 -> 200;
                case 52 -> 113;
                case 53 -> 204;
                case 54 -> 187;
                case 55 -> 80;
                case 56 -> 73;
                case 57 -> 235;
                case 58 -> 152;
                case 59 -> 89;
                case 60 -> 209;
                case 61 -> 11;
                case 62 -> 214;
                case 63 -> 40;
                case 64 -> 138;
                case 65 -> 249;
                case 66 -> 254;
                case 67 -> 51;
                case 68 -> 224;
                case 69 -> 41;
                case 70 -> 180;
                case 71 -> 84;
                case 72 -> 211;
                case 73 -> 151;
                case 74 -> 15;
                case 75 -> 99;
                case 76 -> 107;
                case 77 -> 127;
                case 78 -> 122;
                case 79 -> 76;
                case 80 -> 157;
                case 81 -> 83;
                case 82 -> 124;
                case 83 -> 81;
                case 84 -> 250;
                case 85 -> 223;
                case 86 -> 2;
                case 87 -> 29;
                case 88 -> 133;
                case 89 -> 25;
                case 90 -> 95;
                case 91 -> 246;
                case 92 -> 241;
                case 93 -> 70;
                case 94 -> 59;
                case 95 -> 94;
                case 96 -> 58;
                case 97 -> 66;
                case 98 -> 61;
                case 99 -> 91;
                case 100 -> 247;
                case 101 -> 112;
                case 102 -> 101;
                case 103 -> 177;
                case 104 -> 230;
                case 105 -> 149;
                case 106 -> 69;
                case 107 -> 52;
                case 108 -> 87;
                case 109 -> 4;
                case 110 -> 123;
                case 111 -> 67;
                case 112 -> 244;
                case 113 -> 132;
                case 114 -> 108;
                case 115 -> 85;
                case 116 -> 154;
                case 117 -> 170;
                case 118 -> 86;
                case 119 -> 16;
                case 120 -> 145;
                case 121 -> 35;
                case 122 -> 183;
                case 123 -> 171;
                case 124 -> 141;
                case 125 -> 251;
                case 126 -> 78;
                case 127 -> 155;
                case 128 -> 248;
                case 129 -> 197;
                case 130 -> 253;
                case 131 -> 119;
                case 132 -> 163;
                case 133 -> 22;
                case 134 -> 130;
                case 135 -> 64;
                case 136 -> 44;
                case 137 -> 24;
                case 138 -> 193;
                case 139 -> 205;
                case 140 -> 79;
                case 141 -> 179;
                case 142 -> 202;
                case 143 -> 134;
                case 144 -> 199;
                case 145 -> 98;
                case 146 -> 245;
                case 147 -> 166;
                case 148 -> 111;
                case 149 -> 160;
                case 150 -> 82;
                case 151 -> 115;
                case 152 -> 216;
                case 153 -> 206;
                case 154 -> 185;
                case 155 -> 128;
                case 156 -> 189;
                case 157 -> 243;
                case 158 -> 33;
                case 159 -> 118;
                case 160 -> 228;
                case 161 -> 181;
                case 162 -> 28;
                case 163 -> 225;
                case 164 -> 174;
                case 165 -> 21;
                case 166 -> 159;
                case 167 -> 184;
                case 168 -> 7;
                case 169 -> 57;
                case 170 -> 103;
                case 171 -> 46;
                case 172 -> 50;
                case 173 -> 139;
                case 174 -> 62;
                case 175 -> 19;
                case 176 -> 117;
                case 177 -> 106;
                case 178 -> 56;
                case 179 -> 186;
                case 180 -> 190;
                case 181 -> 234;
                case 182 -> 217;
                case 183 -> 71;
                case 184 -> 1;
                case 185 -> 255;
                case 186 -> 218;
                case 187 -> 105;
                case 188 -> 121;
                case 189 -> 42;
                case 190 -> 109;
                case 191 -> 233;
                case 192 -> 203;
                case 193 -> 136;
                case 194 -> 229;
                case 195 -> 47;
                case 196 -> 5;
                case 197 -> 239;
                case 198 -> 140;
                case 199 -> 68;
                case 200 -> 116;
                case 201 -> 222;
                case 202 -> 55;
                case 203 -> 146;
                case 204 -> 164;
                case 205 -> 0;
                case 206 -> 143;
                case 207 -> 142;
                case 208 -> 161;
                case 209 -> 238;
                case 210 -> 18;
                case 211 -> 9;
                case 212 -> 32;
                case 213 -> 208;
                case 214 -> 37;
                case 215 -> 144;
                case 216 -> 147;
                case 217 -> 252;
                case 218 -> 148;
                case 219 -> 13;
                case 220 -> 236;
                case 221 -> 194;
                case 222 -> 65;
                case 223 -> 100;
                case 224 -> 8;
                case 225 -> 23;
                case 226 -> 240;
                case 227 -> 26;
                case 228 -> 168;
                case 229 -> 232;
                case 230 -> 195;
                case 231 -> 72;
                case 232 -> 212;
                case 233 -> 110;
                case 234 -> 12;
                case 235 -> 60;
                case 236 -> 153;
                case 237 -> 242;
                case 238 -> 126;
                case 239 -> 158;
                case 240 -> 102;
                case 241 -> 96;
                case 242 -> 43;
                case 243 -> 221;
                case 244 -> 34;
                case 245 -> 77;
                case 246 -> 6;
                case 247 -> 74;
                case 248 -> 227;
                case 249 -> 178;
                case 250 -> 27;
                case 251 -> 48;
                case 252 -> 192;
                case 253 -> 162;
                case 254 -> 176;
                default -> 30;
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
            Zo8.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

