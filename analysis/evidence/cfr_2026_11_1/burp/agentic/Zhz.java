/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.function.Supplier;
import java.util.regex.Pattern;

public final class Zhz
extends Record {
    private final String zjN;
    private final String zjg;
    private final String zjt;
    private final Supplier<Map<String, String>> zj2;
    private static final Pattern Zc;
    private static String ZE;
    private static final String[] a;
    private static final String[] b;

    public Zhz(String string, String string2, String string3, Supplier<Map<String, String>> supplier) {
        this.zjN = string;
        this.zjg = string2;
        this.zjt = string3;
        this.zj2 = supplier;
    }

    public static Zhz ZR(String string, Supplier<Map<String, String>> supplier) {
        String string2;
        String string3;
        try {
            string3 = string;
            string2 = string.endsWith("/") ? "" : "/";
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zhz.a(illegalArgumentException);
        }
        String string4 = string3 + string2 + Zhz.a(-31514, 6382);
        String string5 = string4 + Zhz.a(-31515, 25242);
        return new Zhz(string4, string4, string5, supplier);
    }

    public static Zhz Zb(String string, String string2, Supplier<Map<String, String>> supplier) {
        String string3;
        block6: {
            try {
                try {
                    if (string2 != null && Zc.matcher(string2).matches()) break block6;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zhz.a(illegalArgumentException);
                }
                throw new IllegalArgumentException(Zhz.a(-31518, -30742));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zhz.a(illegalArgumentException);
            }
        }
        try {
            string3 = string.endsWith("/") ? string.substring(0, string.length() - 1) : string;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zhz.a(illegalArgumentException);
        }
        String string4 = string3;
        String string5 = string4 + Zhz.a(-31519, 3705) + string2;
        return new Zhz(string5, string5 + Zhz.a(-31517, 28744), string5 + Zhz.a(-31516, -19955), supplier);
    }

    public static Zhz ZF(Supplier<Map<String, String>> supplier) {
        return new Zhz("", "", "", supplier);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Zhz.class, "zjN;zjg;zjt;zj2", "zjN", "zjg", "zjt", "zj2"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Zhz.class, "zjN;zjg;zjt;zj2", "zjN", "zjg", "zjt", "zj2"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Zhz.class, "zjN;zjg;zjt;zj2", "zjN", "zjg", "zjt", "zj2"}, this, object);
    }

    public String ZjN() {
        return this.zjN;
    }

    public String Zjg() {
        return this.zjg;
    }

    public String Zjt() {
        return this.zjt;
    }

    public Supplier<Map<String, String>> Zj2() {
        return this.zj2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[7];
                var3_1 = 0;
                var2_2 = "\u0011\u00f7\u00c7\u00a1\u00e4\u00f5I\u00ba.\u00a0~\u00d2\u00db\u001b\r\u009bI$\u000f\u00dd\u00d6\u00e3?S\u00a5\u00fd9p03o\u00d7w\u00b1\u00c9t\u00c5\u00f5\u00c1\u0085\u00a9>\u009c\u00ac.\u00f6\u00ad\u0015\u00053?\u00b6\u00f1{w\u00d8\u00a5a\u00e4x\u009fEW\u0096\u00bfUJ\u00cc\u0099\u00be\u00c7*\u009d\u00191xf\n\u00edL\u00ea\u00aa\u0011\u00da\u00d0\u0016\u00c3T#^\u009b\u009cq\u00dc\u00a7\u000bb\u008f8\u00fbZ\u00e3\u00f5k\u00fc\u0082\u00e1\u0092\u0010\u00de\u0004\u00b0\nPi=\u001f\";\r\u00ad:\u00c0\u0085";
                var4_3 = "\u0011\u00f7\u00c7\u00a1\u00e4\u00f5I\u00ba.\u00a0~\u00d2\u00db\u001b\r\u009bI$\u000f\u00dd\u00d6\u00e3?S\u00a5\u00fd9p03o\u00d7w\u00b1\u00c9t\u00c5\u00f5\u00c1\u0085\u00a9>\u009c\u00ac.\u00f6\u00ad\u0015\u00053?\u00b6\u00f1{w\u00d8\u00a5a\u00e4x\u009fEW\u0096\u00bfUJ\u00cc\u0099\u00be\u00c7*\u009d\u00191xf\n\u00edL\u00ea\u00aa\u0011\u00da\u00d0\u0016\u00c3T#^\u009b\u009cq\u00dc\u00a7\u000bb\u008f8\u00fbZ\u00e3\u00f5k\u00fc\u0082\u00e1\u0092\u0010\u00de\u0004\u00b0\nPi=\u001f\";\r\u00ad:\u00c0\u0085".length();
                Zhz.Zh(null);
                var1_4 = 14;
                var0_5 = -1;
lbl8:
                // 2 sources

                while (true) {
                    v0 = 20;
                    v1 = ++var0_5;
                    v2 = var2_2.substring(v1, v1 + var1_4);
                    v3 = -1;
                    break block19;
                    break;
                }
lbl14:
                // 1 sources

                while (true) {
                    var5[var3_1++] = v4.intern();
                    if ((var0_5 += var1_4) < var4_3) {
                        var1_4 = var2_2.charAt(var0_5);
                        ** continue;
                    }
                    var2_2 = "8\u00189h\u0001\u00ed\u00d9B\u00bcU\u00f4\u009ek\u0004\u0013\u00ab\u00e4b7\t\u0003Nb*c\u00042\u00db\u00aa\u00cau\u00fa\\C \n\u00bb\u00e4\u00c2\u00c8\u00f6v\u00c2a\u0087\r";
                    var4_3 = "8\u00189h\u0001\u00ed\u00d9B\u00bcU\u00f4\u009ek\u0004\u0013\u00ab\u00e4b7\t\u0003Nb*c\u00042\u00db\u00aa\u00cau\u00fa\\C \n\u00bb\u00e4\u00c2\u00c8\u00f6v\u00c2a\u0087\r".length();
                    var1_4 = 35;
                    var0_5 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v0 = 85;
                        v5 = ++var0_5;
                        v2 = var2_2.substring(v5, v5 + var1_4);
                        v3 = 0;
                        break block19;
                        break;
                    }
                    break;
                }
lbl29:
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
            if (v7 > 1) ** GOTO lbl86
            do {
                v11 = v8;
                v9 = v9;
                v12 = v9;
                v13 = v8;
                v14 = var6_6;
                while (true) {
                    switch (var6_6 % 7) {
                        case 0: {
                            v15 = 43;
                            break;
                        }
                        case 1: {
                            v15 = 15;
                            break;
                        }
                        case 2: {
                            v15 = 11;
                            break;
                        }
                        case 3: {
                            v15 = 27;
                            break;
                        }
                        case 4: {
                            v15 = 2;
                            break;
                        }
                        case 5: {
                            v15 = 8;
                            break;
                        }
                        default: {
                            v15 = 52;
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
lbl86:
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
lbl96:
                // 1 sources

                ** continue;
            }
        }
        Zhz.a = var5;
        Zhz.b = new String[7];
        Zhz.Zc = Pattern.compile(Zhz.a(-31520, 26158));
    }

    public static void Zh(String string) {
        ZE = string;
    }

    public static String ZjI() {
        return ZE;
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFF84E0) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 248;
                case 1 -> 15;
                case 2 -> 202;
                case 3 -> 14;
                case 4 -> 167;
                case 5 -> 214;
                case 6 -> 136;
                case 7 -> 141;
                case 8 -> 170;
                case 9 -> 92;
                case 10 -> 118;
                case 11 -> 8;
                case 12 -> 108;
                case 13 -> 217;
                case 14 -> 168;
                case 15 -> 198;
                case 16 -> 64;
                case 17 -> 11;
                case 18 -> 203;
                case 19 -> 230;
                case 20 -> 231;
                case 21 -> 78;
                case 22 -> 208;
                case 23 -> 127;
                case 24 -> 160;
                case 25 -> 2;
                case 26 -> 101;
                case 27 -> 207;
                case 28 -> 144;
                case 29 -> 100;
                case 30 -> 93;
                case 31 -> 134;
                case 32 -> 150;
                case 33 -> 77;
                case 34 -> 155;
                case 35 -> 120;
                case 36 -> 254;
                case 37 -> 44;
                case 38 -> 215;
                case 39 -> 102;
                case 40 -> 166;
                case 41 -> 237;
                case 42 -> 122;
                case 43 -> 31;
                case 44 -> 171;
                case 45 -> 246;
                case 46 -> 185;
                case 47 -> 131;
                case 48 -> 197;
                case 49 -> 99;
                case 50 -> 204;
                case 51 -> 133;
                case 52 -> 47;
                case 53 -> 86;
                case 54 -> 53;
                case 55 -> 196;
                case 56 -> 174;
                case 57 -> 24;
                case 58 -> 224;
                case 59 -> 251;
                case 60 -> 104;
                case 61 -> 32;
                case 62 -> 194;
                case 63 -> 148;
                case 64 -> 52;
                case 65 -> 106;
                case 66 -> 123;
                case 67 -> 16;
                case 68 -> 163;
                case 69 -> 129;
                case 70 -> 49;
                case 71 -> 130;
                case 72 -> 29;
                case 73 -> 249;
                case 74 -> 39;
                case 75 -> 30;
                case 76 -> 42;
                case 77 -> 232;
                case 78 -> 241;
                case 79 -> 66;
                case 80 -> 82;
                case 81 -> 190;
                case 82 -> 33;
                case 83 -> 252;
                case 84 -> 158;
                case 85 -> 205;
                case 86 -> 173;
                case 87 -> 43;
                case 88 -> 143;
                case 89 -> 162;
                case 90 -> 19;
                case 91 -> 88;
                case 92 -> 4;
                case 93 -> 81;
                case 94 -> 112;
                case 95 -> 218;
                case 96 -> 146;
                case 97 -> 191;
                case 98 -> 116;
                case 99 -> 60;
                case 100 -> 91;
                case 101 -> 140;
                case 102 -> 46;
                case 103 -> 183;
                case 104 -> 41;
                case 105 -> 199;
                case 106 -> 177;
                case 107 -> 137;
                case 108 -> 87;
                case 109 -> 109;
                case 110 -> 126;
                case 111 -> 17;
                case 112 -> 58;
                case 113 -> 3;
                case 114 -> 84;
                case 115 -> 70;
                case 116 -> 57;
                case 117 -> 161;
                case 118 -> 124;
                case 119 -> 20;
                case 120 -> 221;
                case 121 -> 80;
                case 122 -> 73;
                case 123 -> 28;
                case 124 -> 227;
                case 125 -> 107;
                case 126 -> 59;
                case 127 -> 54;
                case 128 -> 235;
                case 129 -> 228;
                case 130 -> 55;
                case 131 -> 247;
                case 132 -> 9;
                case 133 -> 164;
                case 134 -> 189;
                case 135 -> 234;
                case 136 -> 83;
                case 137 -> 56;
                case 138 -> 211;
                case 139 -> 151;
                case 140 -> 206;
                case 141 -> 115;
                case 142 -> 96;
                case 143 -> 154;
                case 144 -> 27;
                case 145 -> 209;
                case 146 -> 193;
                case 147 -> 181;
                case 148 -> 236;
                case 149 -> 85;
                case 150 -> 255;
                case 151 -> 184;
                case 152 -> 229;
                case 153 -> 62;
                case 154 -> 105;
                case 155 -> 153;
                case 156 -> 26;
                case 157 -> 139;
                case 158 -> 243;
                case 159 -> 89;
                case 160 -> 114;
                case 161 -> 21;
                case 162 -> 50;
                case 163 -> 169;
                case 164 -> 238;
                case 165 -> 94;
                case 166 -> 240;
                case 167 -> 138;
                case 168 -> 216;
                case 169 -> 37;
                case 170 -> 40;
                case 171 -> 244;
                case 172 -> 117;
                case 173 -> 121;
                case 174 -> 79;
                case 175 -> 6;
                case 176 -> 180;
                case 177 -> 182;
                case 178 -> 212;
                case 179 -> 97;
                case 180 -> 187;
                case 181 -> 242;
                case 182 -> 128;
                case 183 -> 69;
                case 184 -> 98;
                case 185 -> 76;
                case 186 -> 22;
                case 187 -> 12;
                case 188 -> 172;
                case 189 -> 13;
                case 190 -> 72;
                case 191 -> 219;
                case 192 -> 18;
                case 193 -> 245;
                case 194 -> 223;
                case 195 -> 90;
                case 196 -> 201;
                case 197 -> 74;
                case 198 -> 111;
                case 199 -> 152;
                case 200 -> 210;
                case 201 -> 23;
                case 202 -> 67;
                case 203 -> 10;
                case 204 -> 61;
                case 205 -> 110;
                case 206 -> 142;
                case 207 -> 95;
                case 208 -> 145;
                case 209 -> 157;
                case 210 -> 75;
                case 211 -> 200;
                case 212 -> 5;
                case 213 -> 188;
                case 214 -> 175;
                case 215 -> 225;
                case 216 -> 239;
                case 217 -> 125;
                case 218 -> 233;
                case 219 -> 176;
                case 220 -> 36;
                case 221 -> 25;
                case 222 -> 220;
                case 223 -> 48;
                case 224 -> 34;
                case 225 -> 103;
                case 226 -> 186;
                case 227 -> 68;
                case 228 -> 192;
                case 229 -> 253;
                case 230 -> 7;
                case 231 -> 147;
                case 232 -> 250;
                case 233 -> 165;
                case 234 -> 159;
                case 235 -> 178;
                case 236 -> 226;
                case 237 -> 213;
                case 238 -> 195;
                case 239 -> 179;
                case 240 -> 38;
                case 241 -> 1;
                case 242 -> 222;
                case 243 -> 156;
                case 244 -> 63;
                case 245 -> 113;
                case 246 -> 45;
                case 247 -> 132;
                case 248 -> 135;
                case 249 -> 149;
                case 250 -> 71;
                case 251 -> 0;
                case 252 -> 51;
                case 253 -> 119;
                case 254 -> 65;
                default -> 35;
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
            Zhz.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

