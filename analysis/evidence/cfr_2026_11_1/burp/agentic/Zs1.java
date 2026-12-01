/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import java.util.regex.Pattern;
import java.util.stream.Stream;

final class Zs1
extends Enum<Zs1> {
    public static final /* enum */ Zs1 SERVER_NONCE;
    public static final /* enum */ Zs1 SESSION_ID;
    public static final /* enum */ Zs1 TIMESTAMP;
    public static final /* enum */ Zs1 SIGNATURE;
    final String Zo;
    private final Pattern Zw;
    private static final Zs1[] Zz;
    private static final String[] a;
    private static final String[] b;

    public static Zs1[] values() {
        return (Zs1[])Zz.clone();
    }

    public static Zs1 valueOf(String string) {
        return Enum.valueOf(Zs1.class, string);
    }

    private Zs1(String string2, String string3) {
        this.Zo = string2;
        this.Zw = Pattern.compile(string3);
    }

    void Zt(String string) {
        try {
            if (!this.Zw.matcher(string).matches()) {
                throw new IllegalArgumentException(Zs1.a(26250, 20109) + this.Zo + Zs1.a(26251, -4984));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zs1.a(illegalArgumentException);
        }
    }

    static Zs1 Zl(String string) {
        return Stream.of(Zs1.values()).filter(arg_0 -> Zs1.lambda$forName$0(string, arg_0)).findFirst().orElse(null);
    }

    private static Zs1[] Zz() {
        return new Zs1[]{SERVER_NONCE, SESSION_ID, TIMESTAMP, SIGNATURE};
    }

    private static boolean lambda$forName$0(String string, Zs1 zs1) {
        return zs1.Zo.equalsIgnoreCase(string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[14];
                var3_1 = 0;
                var2_2 = "\u00c3}4\u001c\u00de\u0085Oo\u0016\u00ad?B|,1\f\u00de\u00a4\u00eda\u00c0O/_\u001c\u007f(\r\n\u00f9\u00d8\b\u00ebQ\u00a6\u0081\u00cd\u00fc\u0014\u000e/\u00cc\u00a9*mC9\u00b7\u00d8\u00b6\u00e6!ZZ\u0018\u0097I\u00b2T\u009f\u001bA;25\u00ab\u00b7\u00cb\u00c2]|\u00ae\u00c8a\u001d\u0003{f\u00e6\u000e\u0093\u00d7>I\u009f/g:\u0013\u0007\u009f\u0017o\u009c\t\u008c\u00d1\u00b2Z\u00985\u00aa\u00ca\u00ed\u000f\u00a7\u0088\u00b8\u00a2OR}\u0095P\u00f2\u00f7\u00a9eQ\u0011\u0002\u00873\u0013Z\u00ed\u000b\u00c0\u00a8\u0089\u00a7i\u00ee\u007f0\u00fe\u00b8\u00eb9]8(\u00c8\t\n<\u008f\u00ecf\u00891B\u001d\u0005`\u00ec\u0085ol";
                var4_3 = "\u00c3}4\u001c\u00de\u0085Oo\u0016\u00ad?B|,1\f\u00de\u00a4\u00eda\u00c0O/_\u001c\u007f(\r\n\u00f9\u00d8\b\u00ebQ\u00a6\u0081\u00cd\u00fc\u0014\u000e/\u00cc\u00a9*mC9\u00b7\u00d8\u00b6\u00e6!ZZ\u0018\u0097I\u00b2T\u009f\u001bA;25\u00ab\u00b7\u00cb\u00c2]|\u00ae\u00c8a\u001d\u0003{f\u00e6\u000e\u0093\u00d7>I\u009f/g:\u0013\u0007\u009f\u0017o\u009c\t\u008c\u00d1\u00b2Z\u00985\u00aa\u00ca\u00ed\u000f\u00a7\u0088\u00b8\u00a2OR}\u0095P\u00f2\u00f7\u00a9eQ\u0011\u0002\u00873\u0013Z\u00ed\u000b\u00c0\u00a8\u0089\u00a7i\u00ee\u007f0\u00fe\u00b8\u00eb9]8(\u00c8\t\n<\u008f\u00ecf\u00891B\u001d\u0005`\u00ec\u0085ol".length();
                var1_4 = 15;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 48;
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
                    var2_2 = "\u00f3v\\+\u0016\u0085\u00ab]\u00062\u00a37\u0087\u0097\u00b0";
                    var4_3 = "\u00f3v\\+\u0016\u0085\u00ab]\u00062\u00a37\u0087\u0097\u00b0".length();
                    var1_4 = 8;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 113;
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
                            v15 = 89;
                            break;
                        }
                        case 1: {
                            v15 = 58;
                            break;
                        }
                        case 2: {
                            v15 = 64;
                            break;
                        }
                        case 3: {
                            v15 = 63;
                            break;
                        }
                        case 4: {
                            v15 = 30;
                            break;
                        }
                        case 5: {
                            v15 = 124;
                            break;
                        }
                        default: {
                            v15 = 112;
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
        Zs1.a = var5;
        Zs1.b = new String[14];
        Zs1.SERVER_NONCE = new Zs1(Zs1.a(26245, -15627), Zs1.a(26242, -18855));
        Zs1.SESSION_ID = new Zs1(Zs1.a(26241, -23670), Zs1.a(26254, -16274));
        Zs1.TIMESTAMP = new Zs1(Zs1.a(26243, -19354), Zs1.a(26253, 25261));
        Zs1.SIGNATURE = new Zs1(Zs1.a(26246, 2722), Zs1.a(26255, 3535));
        Zs1.Zz = Zs1.Zz();
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x6686) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 191;
                case 1 -> 125;
                case 2 -> 33;
                case 3 -> 132;
                case 4 -> 44;
                case 5 -> 170;
                case 6 -> 61;
                case 7 -> 75;
                case 8 -> 148;
                case 9 -> 137;
                case 10 -> 2;
                case 11 -> 235;
                case 12 -> 8;
                case 13 -> 99;
                case 14 -> 236;
                case 15 -> 120;
                case 16 -> 206;
                case 17 -> 73;
                case 18 -> 28;
                case 19 -> 194;
                case 20 -> 71;
                case 21 -> 25;
                case 22 -> 127;
                case 23 -> 23;
                case 24 -> 26;
                case 25 -> 112;
                case 26 -> 78;
                case 27 -> 84;
                case 28 -> 113;
                case 29 -> 166;
                case 30 -> 5;
                case 31 -> 160;
                case 32 -> 168;
                case 33 -> 208;
                case 34 -> 156;
                case 35 -> 96;
                case 36 -> 153;
                case 37 -> 90;
                case 38 -> 188;
                case 39 -> 80;
                case 40 -> 74;
                case 41 -> 48;
                case 42 -> 129;
                case 43 -> 164;
                case 44 -> 237;
                case 45 -> 138;
                case 46 -> 51;
                case 47 -> 64;
                case 48 -> 100;
                case 49 -> 69;
                case 50 -> 140;
                case 51 -> 103;
                case 52 -> 147;
                case 53 -> 55;
                case 54 -> 20;
                case 55 -> 209;
                case 56 -> 202;
                case 57 -> 183;
                case 58 -> 232;
                case 59 -> 7;
                case 60 -> 242;
                case 61 -> 175;
                case 62 -> 145;
                case 63 -> 122;
                case 64 -> 105;
                case 65 -> 173;
                case 66 -> 56;
                case 67 -> 97;
                case 68 -> 66;
                case 69 -> 115;
                case 70 -> 215;
                case 71 -> 117;
                case 72 -> 119;
                case 73 -> 250;
                case 74 -> 186;
                case 75 -> 144;
                case 76 -> 10;
                case 77 -> 169;
                case 78 -> 248;
                case 79 -> 83;
                case 80 -> 190;
                case 81 -> 152;
                case 82 -> 198;
                case 83 -> 187;
                case 84 -> 130;
                case 85 -> 31;
                case 86 -> 199;
                case 87 -> 162;
                case 88 -> 205;
                case 89 -> 0;
                case 90 -> 3;
                case 91 -> 124;
                case 92 -> 121;
                case 93 -> 243;
                case 94 -> 16;
                case 95 -> 214;
                case 96 -> 171;
                case 97 -> 218;
                case 98 -> 65;
                case 99 -> 146;
                case 100 -> 161;
                case 101 -> 49;
                case 102 -> 200;
                case 103 -> 19;
                case 104 -> 47;
                case 105 -> 93;
                case 106 -> 108;
                case 107 -> 163;
                case 108 -> 224;
                case 109 -> 213;
                case 110 -> 220;
                case 111 -> 114;
                case 112 -> 177;
                case 113 -> 123;
                case 114 -> 192;
                case 115 -> 226;
                case 116 -> 179;
                case 117 -> 255;
                case 118 -> 53;
                case 119 -> 87;
                case 120 -> 181;
                case 121 -> 37;
                case 122 -> 17;
                case 123 -> 172;
                case 124 -> 106;
                case 125 -> 154;
                case 126 -> 135;
                case 127 -> 46;
                case 128 -> 104;
                case 129 -> 59;
                case 130 -> 29;
                case 131 -> 133;
                case 132 -> 207;
                case 133 -> 241;
                case 134 -> 139;
                case 135 -> 40;
                case 136 -> 30;
                case 137 -> 185;
                case 138 -> 102;
                case 139 -> 141;
                case 140 -> 58;
                case 141 -> 43;
                case 142 -> 178;
                case 143 -> 149;
                case 144 -> 254;
                case 145 -> 184;
                case 146 -> 81;
                case 147 -> 204;
                case 148 -> 197;
                case 149 -> 234;
                case 150 -> 134;
                case 151 -> 62;
                case 152 -> 128;
                case 153 -> 68;
                case 154 -> 221;
                case 155 -> 193;
                case 156 -> 45;
                case 157 -> 39;
                case 158 -> 252;
                case 159 -> 70;
                case 160 -> 12;
                case 161 -> 89;
                case 162 -> 165;
                case 163 -> 24;
                case 164 -> 15;
                case 165 -> 253;
                case 166 -> 35;
                case 167 -> 91;
                case 168 -> 182;
                case 169 -> 86;
                case 170 -> 176;
                case 171 -> 222;
                case 172 -> 216;
                case 173 -> 223;
                case 174 -> 110;
                case 175 -> 98;
                case 176 -> 227;
                case 177 -> 85;
                case 178 -> 57;
                case 179 -> 158;
                case 180 -> 201;
                case 181 -> 94;
                case 182 -> 63;
                case 183 -> 14;
                case 184 -> 217;
                case 185 -> 13;
                case 186 -> 41;
                case 187 -> 50;
                case 188 -> 143;
                case 189 -> 159;
                case 190 -> 249;
                case 191 -> 212;
                case 192 -> 76;
                case 193 -> 21;
                case 194 -> 34;
                case 195 -> 18;
                case 196 -> 38;
                case 197 -> 157;
                case 198 -> 92;
                case 199 -> 195;
                case 200 -> 111;
                case 201 -> 240;
                case 202 -> 246;
                case 203 -> 22;
                case 204 -> 155;
                case 205 -> 88;
                case 206 -> 244;
                case 207 -> 42;
                case 208 -> 60;
                case 209 -> 230;
                case 210 -> 189;
                case 211 -> 245;
                case 212 -> 126;
                case 213 -> 9;
                case 214 -> 151;
                case 215 -> 77;
                case 216 -> 131;
                case 217 -> 233;
                case 218 -> 150;
                case 219 -> 251;
                case 220 -> 27;
                case 221 -> 203;
                case 222 -> 247;
                case 223 -> 136;
                case 224 -> 229;
                case 225 -> 239;
                case 226 -> 225;
                case 227 -> 211;
                case 228 -> 52;
                case 229 -> 79;
                case 230 -> 238;
                case 231 -> 32;
                case 232 -> 6;
                case 233 -> 118;
                case 234 -> 54;
                case 235 -> 219;
                case 236 -> 4;
                case 237 -> 72;
                case 238 -> 174;
                case 239 -> 36;
                case 240 -> 101;
                case 241 -> 11;
                case 242 -> 167;
                case 243 -> 231;
                case 244 -> 95;
                case 245 -> 142;
                case 246 -> 210;
                case 247 -> 67;
                case 248 -> 107;
                case 249 -> 228;
                case 250 -> 196;
                case 251 -> 116;
                case 252 -> 109;
                case 253 -> 82;
                case 254 -> 180;
                default -> 1;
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
            Zs1.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

