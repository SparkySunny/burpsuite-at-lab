/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.agentic.Zq2;
import io.modelcontextprotocol.spec.McpSchema;
import java.util.Map;

public final class Zof {
    private static final String[] a;
    private static final String[] b;

    public static String Zh(McpSchema.CallToolRequest callToolRequest) {
        return Zof.Zj(callToolRequest, Zof.a(-21409, 23013));
    }

    public static String Zo(McpSchema.CallToolRequest callToolRequest) {
        return Zof.Zj(callToolRequest, Zof.a(-21412, 30854));
    }

    public static String ZH(McpSchema.CallToolRequest callToolRequest) {
        return Zof.Zj(callToolRequest, Zof.a(-21410, 17018));
    }

    public static Zq2 Zr(String string, McpSchema.CallToolRequest callToolRequest, String string2) {
        return Zq2.Z_(string, Zof.Zo(callToolRequest), string2, callToolRequest.arguments());
    }

    private static String Zj(McpSchema.CallToolRequest callToolRequest, String string) {
        String string2;
        Object object;
        Map<String, Object> map2 = callToolRequest.meta();
        return map2 != null && (object = map2.get(string)) instanceof String ? (string2 = (String)object) : null;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var5 = new String[3];
            var3_1 = 0;
            var2_2 = "t\u0015cd\u00c5\u00d9@\u000b\u00a0\nN\u00c9\u00a0\u00ea\u008a=t\u0014L\u00e1d\u00fa%\n\\q:I8\u001f\u00a3i\u00f2\u00cf\u009c\u00ad\u00c3\u001c\u000fcT\u0081L\u0099\u00dc\u00cb\u00ab\u00c8\b{luO-";
            var4_3 = "t\u0015cd\u00c5\u00d9@\u000b\u00a0\nN\u00c9\u00a0\u00ea\u008a=t\u0014L\u00e1d\u00fa%\n\\q:I8\u001f\u00a3i\u00f2\u00cf\u009c\u00ad\u00c3\u001c\u000fcT\u0081L\u0099\u00dc\u00cb\u00ab\u00c8\b{luO-".length();
            var1_4 = 17;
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
            v4 = 52;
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
                            v11 = 65;
                            break;
                        }
                        case 1: {
                            v11 = 113;
                            break;
                        }
                        case 2: {
                            v11 = 121;
                            break;
                        }
                        case 3: {
                            v11 = 118;
                            break;
                        }
                        case 4: {
                            v11 = 69;
                            break;
                        }
                        case 5: {
                            v11 = 5;
                            break;
                        }
                        default: {
                            v11 = 18;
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
        Zof.a = var5;
        Zof.b = new String[3];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFFAC5E) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 65;
                case 1 -> 17;
                case 2 -> 107;
                case 3 -> 185;
                case 4 -> 110;
                case 5 -> 78;
                case 6 -> 77;
                case 7 -> 41;
                case 8 -> 211;
                case 9 -> 222;
                case 10 -> 237;
                case 11 -> 140;
                case 12 -> 215;
                case 13 -> 72;
                case 14 -> 63;
                case 15 -> 90;
                case 16 -> 190;
                case 17 -> 55;
                case 18 -> 22;
                case 19 -> 227;
                case 20 -> 35;
                case 21 -> 109;
                case 22 -> 8;
                case 23 -> 221;
                case 24 -> 134;
                case 25 -> 125;
                case 26 -> 84;
                case 27 -> 3;
                case 28 -> 189;
                case 29 -> 251;
                case 30 -> 118;
                case 31 -> 136;
                case 32 -> 131;
                case 33 -> 213;
                case 34 -> 254;
                case 35 -> 7;
                case 36 -> 145;
                case 37 -> 96;
                case 38 -> 69;
                case 39 -> 183;
                case 40 -> 5;
                case 41 -> 191;
                case 42 -> 39;
                case 43 -> 196;
                case 44 -> 128;
                case 45 -> 86;
                case 46 -> 83;
                case 47 -> 207;
                case 48 -> 61;
                case 49 -> 199;
                case 50 -> 220;
                case 51 -> 127;
                case 52 -> 205;
                case 53 -> 138;
                case 54 -> 173;
                case 55 -> 235;
                case 56 -> 161;
                case 57 -> 148;
                case 58 -> 164;
                case 59 -> 226;
                case 60 -> 28;
                case 61 -> 116;
                case 62 -> 200;
                case 63 -> 178;
                case 64 -> 11;
                case 65 -> 93;
                case 66 -> 58;
                case 67 -> 228;
                case 68 -> 15;
                case 69 -> 174;
                case 70 -> 34;
                case 71 -> 26;
                case 72 -> 45;
                case 73 -> 172;
                case 74 -> 158;
                case 75 -> 82;
                case 76 -> 73;
                case 77 -> 67;
                case 78 -> 144;
                case 79 -> 248;
                case 80 -> 51;
                case 81 -> 44;
                case 82 -> 0;
                case 83 -> 246;
                case 84 -> 239;
                case 85 -> 111;
                case 86 -> 249;
                case 87 -> 203;
                case 88 -> 179;
                case 89 -> 16;
                case 90 -> 9;
                case 91 -> 236;
                case 92 -> 43;
                case 93 -> 56;
                case 94 -> 106;
                case 95 -> 151;
                case 96 -> 104;
                case 97 -> 231;
                case 98 -> 24;
                case 99 -> 29;
                case 100 -> 170;
                case 101 -> 21;
                case 102 -> 52;
                case 103 -> 79;
                case 104 -> 115;
                case 105 -> 92;
                case 106 -> 159;
                case 107 -> 176;
                case 108 -> 114;
                case 109 -> 169;
                case 110 -> 103;
                case 111 -> 238;
                case 112 -> 1;
                case 113 -> 50;
                case 114 -> 217;
                case 115 -> 157;
                case 116 -> 4;
                case 117 -> 197;
                case 118 -> 25;
                case 119 -> 188;
                case 120 -> 123;
                case 121 -> 195;
                case 122 -> 98;
                case 123 -> 85;
                case 124 -> 250;
                case 125 -> 54;
                case 126 -> 121;
                case 127 -> 112;
                case 128 -> 244;
                case 129 -> 31;
                case 130 -> 113;
                case 131 -> 252;
                case 132 -> 182;
                case 133 -> 150;
                case 134 -> 70;
                case 135 -> 149;
                case 136 -> 97;
                case 137 -> 135;
                case 138 -> 192;
                case 139 -> 194;
                case 140 -> 163;
                case 141 -> 117;
                case 142 -> 2;
                case 143 -> 206;
                case 144 -> 155;
                case 145 -> 42;
                case 146 -> 91;
                case 147 -> 48;
                case 148 -> 124;
                case 149 -> 75;
                case 150 -> 160;
                case 151 -> 14;
                case 152 -> 204;
                case 153 -> 101;
                case 154 -> 27;
                case 155 -> 40;
                case 156 -> 223;
                case 157 -> 89;
                case 158 -> 108;
                case 159 -> 152;
                case 160 -> 229;
                case 161 -> 210;
                case 162 -> 165;
                case 163 -> 154;
                case 164 -> 122;
                case 165 -> 216;
                case 166 -> 19;
                case 167 -> 153;
                case 168 -> 156;
                case 169 -> 33;
                case 170 -> 100;
                case 171 -> 232;
                case 172 -> 88;
                case 173 -> 102;
                case 174 -> 49;
                case 175 -> 20;
                case 176 -> 242;
                case 177 -> 126;
                case 178 -> 6;
                case 179 -> 143;
                case 180 -> 62;
                case 181 -> 177;
                case 182 -> 23;
                case 183 -> 59;
                case 184 -> 80;
                case 185 -> 32;
                case 186 -> 214;
                case 187 -> 234;
                case 188 -> 218;
                case 189 -> 253;
                case 190 -> 171;
                case 191 -> 201;
                case 192 -> 167;
                case 193 -> 53;
                case 194 -> 180;
                case 195 -> 225;
                case 196 -> 64;
                case 197 -> 219;
                case 198 -> 74;
                case 199 -> 120;
                case 200 -> 187;
                case 201 -> 60;
                case 202 -> 137;
                case 203 -> 10;
                case 204 -> 130;
                case 205 -> 133;
                case 206 -> 141;
                case 207 -> 233;
                case 208 -> 224;
                case 209 -> 139;
                case 210 -> 94;
                case 211 -> 57;
                case 212 -> 147;
                case 213 -> 198;
                case 214 -> 209;
                case 215 -> 37;
                case 216 -> 208;
                case 217 -> 47;
                case 218 -> 202;
                case 219 -> 175;
                case 220 -> 129;
                case 221 -> 12;
                case 222 -> 46;
                case 223 -> 255;
                case 224 -> 193;
                case 225 -> 87;
                case 226 -> 212;
                case 227 -> 186;
                case 228 -> 142;
                case 229 -> 240;
                case 230 -> 247;
                case 231 -> 166;
                case 232 -> 146;
                case 233 -> 38;
                case 234 -> 76;
                case 235 -> 168;
                case 236 -> 18;
                case 237 -> 181;
                case 238 -> 119;
                case 239 -> 36;
                case 240 -> 81;
                case 241 -> 132;
                case 242 -> 245;
                case 243 -> 99;
                case 244 -> 105;
                case 245 -> 95;
                case 246 -> 241;
                case 247 -> 13;
                case 248 -> 230;
                case 249 -> 68;
                case 250 -> 162;
                case 251 -> 184;
                case 252 -> 71;
                case 253 -> 30;
                case 254 -> 243;
                default -> 66;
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
            Zof.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

