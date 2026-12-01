/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

import burp.agentic.tool.WithholdingReason;
import java.util.Objects;
import java.util.regex.Pattern;

public record Withholding(WithholdingReason reason, String ticket) {
    private static final Pattern JIRA_KEY;
    private static final String[] a;
    private static final String[] b;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public Withholding {
        Objects.requireNonNull(withholdingReason, Withholding.a(2442, 226));
        if (string == null) throw new IllegalArgumentException(Withholding.a(2440, 14350) + string + "'");
        try {
            if (!JIRA_KEY.matcher(string).matches()) {
                throw new IllegalArgumentException(Withholding.a(2440, 14350) + string + "'");
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Withholding.a(illegalArgumentException);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var5 = new String[3];
            var3_1 = 0;
            var2_2 = "\u0012h\u00c3\u00a6_\u00f2\u00b3\u00e4I\u00ae\u000e\u0083\u0080/Dq\u009b\u0099\n\u0096\u00b6\u00fc\u00a5\u00cez\u00f3\u00f8\u00f8:l[&\u00d0\u00eb\u00cc\u00fe\u00e2\u00d9\u0095\u009b\u00caPmp\u00a9\u00f9\u0092\u00ab\u00d9D\u00ad|r\u00c9\u00adr_\u0010\u00ae#T\u00b9\u00e2P\u0015\u00e4\u0087\u001e%\u00dc\u00e4\u00e6;\u00d9@\u00e1\u00cd\u00e3G\u001d\u00ea\u0084\u00a6U\u000bU\u001e\u00f5W?A\u00c0\u000e@{7]\u00c1\u00fdy\u00e0{\u0088\u007f\u00b6\u00e3q\f\\\u00cb\u0010\u00a0\u0089CA\u00f0m";
            var4_3 = "\u0012h\u00c3\u00a6_\u00f2\u00b3\u00e4I\u00ae\u000e\u0083\u0080/Dq\u009b\u0099\n\u0096\u00b6\u00fc\u00a5\u00cez\u00f3\u00f8\u00f8:l[&\u00d0\u00eb\u00cc\u00fe\u00e2\u00d9\u0095\u009b\u00caPmp\u00a9\u00f9\u0092\u00ab\u00d9D\u00ad|r\u00c9\u00adr_\u0010\u00ae#T\u00b9\u00e2P\u0015\u00e4\u0087\u001e%\u00dc\u00e4\u00e6;\u00d9@\u00e1\u00cd\u00e3G\u001d\u00ea\u0084\u00a6U\u000bU\u001e\u00f5W?A\u00c0\u000e@{7]\u00c1\u00fdy\u00e0{\u0088\u007f\u00b6\u00e3q\f\\\u00cb\u0010\u00a0\u0089CA\u00f0m".length();
            var1_4 = 64;
            var0_5 = -1;
lbl7:
            // 2 sources

            while (true) {
                continue;
                break;
            }
lbl9:
            // 1 sources

            while (true) {
                var5[var3_1++] = new String(v0).intern();
                if ((var0_5 += var1_4) < var4_3) {
                    var1_4 = var2_2.charAt(var0_5);
                    ** continue;
                }
                break block13;
                break;
            }
            v1 = ++var0_5;
            v2 = var2_2.substring(v1, v1 + var1_4).toCharArray();
            v3 = v2.length;
            var6_6 = 0;
            v4 = 59;
            v5 = v2;
            v6 = v3;
            if (v3 > 1) ** GOTO lbl67
            do {
                v7 = v4;
                v5 = v5;
                v8 = v5;
                v9 = v4;
                v10 = var6_6;
                while (true) {
                    switch (var6_6 % 7) {
                        case 0: {
                            v11 = 100;
                            break;
                        }
                        case 1: {
                            v11 = 69;
                            break;
                        }
                        case 2: {
                            v11 = 79;
                            break;
                        }
                        case 3: {
                            v11 = 18;
                            break;
                        }
                        case 4: {
                            v11 = 127;
                            break;
                        }
                        case 5: {
                            v11 = 20;
                            break;
                        }
                        default: {
                            v11 = 121;
                        }
                    }
                    v8[v10] = (char)(v8[v10] ^ (v9 ^ v11));
                    ++var6_6;
                    v4 = v7;
                    if (v7 != 0) break;
                    v7 = v4;
                    v5 = v5;
                    v10 = v4;
                    v8 = v5;
                    v9 = v4;
                }
lbl67:
                // 2 sources

                v0 = v5;
                v6 = v6;
            } while (v6 > var6_6);
            ** while (true)
        }
        Withholding.a = var5;
        Withholding.b = new String[3];
        Withholding.JIRA_KEY = Pattern.compile(Withholding.a(2441, 25740));
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x988) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 112;
                case 1 -> 30;
                case 2 -> 48;
                case 3 -> 181;
                case 4 -> 155;
                case 5 -> 51;
                case 6 -> 207;
                case 7 -> 136;
                case 8 -> 225;
                case 9 -> 179;
                case 10 -> 90;
                case 11 -> 200;
                case 12 -> 15;
                case 13 -> 14;
                case 14 -> 21;
                case 15 -> 130;
                case 16 -> 148;
                case 17 -> 208;
                case 18 -> 87;
                case 19 -> 122;
                case 20 -> 242;
                case 21 -> 84;
                case 22 -> 224;
                case 23 -> 69;
                case 24 -> 28;
                case 25 -> 110;
                case 26 -> 235;
                case 27 -> 60;
                case 28 -> 115;
                case 29 -> 128;
                case 30 -> 0;
                case 31 -> 58;
                case 32 -> 204;
                case 33 -> 26;
                case 34 -> 149;
                case 35 -> 11;
                case 36 -> 35;
                case 37 -> 139;
                case 38 -> 250;
                case 39 -> 177;
                case 40 -> 171;
                case 41 -> 240;
                case 42 -> 27;
                case 43 -> 245;
                case 44 -> 210;
                case 45 -> 134;
                case 46 -> 91;
                case 47 -> 255;
                case 48 -> 219;
                case 49 -> 196;
                case 50 -> 198;
                case 51 -> 133;
                case 52 -> 95;
                case 53 -> 117;
                case 54 -> 5;
                case 55 -> 16;
                case 56 -> 162;
                case 57 -> 147;
                case 58 -> 20;
                case 59 -> 38;
                case 60 -> 233;
                case 61 -> 6;
                case 62 -> 168;
                case 63 -> 178;
                case 64 -> 78;
                case 65 -> 31;
                case 66 -> 146;
                case 67 -> 92;
                case 68 -> 218;
                case 69 -> 55;
                case 70 -> 203;
                case 71 -> 163;
                case 72 -> 236;
                case 73 -> 98;
                case 74 -> 82;
                case 75 -> 39;
                case 76 -> 73;
                case 77 -> 2;
                case 78 -> 25;
                case 79 -> 63;
                case 80 -> 72;
                case 81 -> 34;
                case 82 -> 138;
                case 83 -> 238;
                case 84 -> 244;
                case 85 -> 152;
                case 86 -> 83;
                case 87 -> 150;
                case 88 -> 167;
                case 89 -> 211;
                case 90 -> 131;
                case 91 -> 100;
                case 92 -> 158;
                case 93 -> 59;
                case 94 -> 164;
                case 95 -> 116;
                case 96 -> 154;
                case 97 -> 176;
                case 98 -> 249;
                case 99 -> 99;
                case 100 -> 160;
                case 101 -> 214;
                case 102 -> 231;
                case 103 -> 226;
                case 104 -> 42;
                case 105 -> 175;
                case 106 -> 114;
                case 107 -> 18;
                case 108 -> 129;
                case 109 -> 40;
                case 110 -> 77;
                case 111 -> 228;
                case 112 -> 206;
                case 113 -> 127;
                case 114 -> 43;
                case 115 -> 142;
                case 116 -> 202;
                case 117 -> 209;
                case 118 -> 182;
                case 119 -> 125;
                case 120 -> 216;
                case 121 -> 85;
                case 122 -> 57;
                case 123 -> 76;
                case 124 -> 191;
                case 125 -> 215;
                case 126 -> 187;
                case 127 -> 252;
                case 128 -> 243;
                case 129 -> 23;
                case 130 -> 74;
                case 131 -> 101;
                case 132 -> 52;
                case 133 -> 54;
                case 134 -> 241;
                case 135 -> 135;
                case 136 -> 239;
                case 137 -> 195;
                case 138 -> 10;
                case 139 -> 32;
                case 140 -> 17;
                case 141 -> 232;
                case 142 -> 102;
                case 143 -> 186;
                case 144 -> 71;
                case 145 -> 41;
                case 146 -> 37;
                case 147 -> 217;
                case 148 -> 192;
                case 149 -> 67;
                case 150 -> 197;
                case 151 -> 89;
                case 152 -> 50;
                case 153 -> 169;
                case 154 -> 188;
                case 155 -> 9;
                case 156 -> 97;
                case 157 -> 159;
                case 158 -> 49;
                case 159 -> 22;
                case 160 -> 19;
                case 161 -> 184;
                case 162 -> 108;
                case 163 -> 201;
                case 164 -> 254;
                case 165 -> 80;
                case 166 -> 174;
                case 167 -> 96;
                case 168 -> 56;
                case 169 -> 46;
                case 170 -> 247;
                case 171 -> 237;
                case 172 -> 213;
                case 173 -> 230;
                case 174 -> 153;
                case 175 -> 165;
                case 176 -> 137;
                case 177 -> 145;
                case 178 -> 104;
                case 179 -> 123;
                case 180 -> 222;
                case 181 -> 141;
                case 182 -> 3;
                case 183 -> 140;
                case 184 -> 105;
                case 185 -> 1;
                case 186 -> 170;
                case 187 -> 172;
                case 188 -> 173;
                case 189 -> 113;
                case 190 -> 4;
                case 191 -> 161;
                case 192 -> 88;
                case 193 -> 65;
                case 194 -> 94;
                case 195 -> 61;
                case 196 -> 70;
                case 197 -> 229;
                case 198 -> 75;
                case 199 -> 120;
                case 200 -> 103;
                case 201 -> 185;
                case 202 -> 143;
                case 203 -> 86;
                case 204 -> 29;
                case 205 -> 189;
                case 206 -> 156;
                case 207 -> 111;
                case 208 -> 119;
                case 209 -> 109;
                case 210 -> 246;
                case 211 -> 121;
                case 212 -> 81;
                case 213 -> 93;
                case 214 -> 132;
                case 215 -> 126;
                case 216 -> 223;
                case 217 -> 221;
                case 218 -> 190;
                case 219 -> 183;
                case 220 -> 118;
                case 221 -> 180;
                case 222 -> 251;
                case 223 -> 44;
                case 224 -> 8;
                case 225 -> 220;
                case 226 -> 227;
                case 227 -> 166;
                case 228 -> 151;
                case 229 -> 106;
                case 230 -> 194;
                case 231 -> 68;
                case 232 -> 47;
                case 233 -> 124;
                case 234 -> 66;
                case 235 -> 12;
                case 236 -> 13;
                case 237 -> 7;
                case 238 -> 64;
                case 239 -> 253;
                case 240 -> 79;
                case 241 -> 234;
                case 242 -> 107;
                case 243 -> 62;
                case 244 -> 193;
                case 245 -> 33;
                case 246 -> 144;
                case 247 -> 157;
                case 248 -> 199;
                case 249 -> 24;
                case 250 -> 45;
                case 251 -> 53;
                case 252 -> 205;
                case 253 -> 248;
                case 254 -> 212;
                default -> 36;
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
            Withholding.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

