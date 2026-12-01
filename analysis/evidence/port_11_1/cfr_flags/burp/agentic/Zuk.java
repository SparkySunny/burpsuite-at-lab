/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import io.modelcontextprotocol.spec.McpSchema;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

final class Zuk {
    private static final Pattern ZE;
    private static final String[] a;
    private static final String[] b;

    static boolean ZL(McpSchema.CallToolRequest callToolRequest) {
        return callToolRequest.meta() != null && callToolRequest.meta().containsKey(Zuk.a(13244, 18208));
    }

    static Optional<String> ZS(McpSchema.CallToolRequest callToolRequest) {
        String string;
        Map map2;
        Object object;
        if (callToolRequest.meta() != null && (object = callToolRequest.meta().get(Zuk.a(13246, 14845))) instanceof Map && (object = (map2 = (Map)object).get(Zuk.a(13245, -24859))) instanceof String && ZE.matcher(string = (String)object).matches()) {
            return Optional.of(string);
        }
        return Optional.empty();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[4];
                var3_1 = 0;
                var2_2 = "{F\u00cb7\n\u0095.\u0086\u009d%\u00ebR\u00d5\u00a3\r\u00f1\u00e87\u00cd\u00a1\u0088\u00cd3\u0012`:\u0092\u0088[<_T\u0084\"\u00e5\u00e84~I5\n\u0080g\u0092)\u00e0\u009c";
                var4_3 = "{F\u00cb7\n\u0095.\u0086\u009d%\u00ebR\u00d5\u00a3\r\u00f1\u00e87\u00cd\u00a1\u0088\u00cd3\u0012`:\u0092\u0088[<_T\u0084\"\u00e5\u00e84~I5\n\u0080g\u0092)\u00e0\u009c".length();
                var1_4 = 9;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 54;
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
                    var2_2 = "=b/YTF\u00bb\u00a10\u008e\u00c9|\u00a9\u00fc\u0087\u00d6\u00dd\u00dd\u00ec\f\u00b4\n\u009fS\u00c6\u00e7s$\u00a7\u00db\u00e8\u00d9Xj\u00f8\u00de\u00f4\u0087\u0003\u0087\u00eb\u001f\u001fJ\u00e9\u00da\u00dd\u0018\u00aeJ&\u00f7\u0017!\u0093\u00eb'\u007f\u0018j\u00d2\u00ab]\u00da\u0082\u00fda.\u00f5\u00f0\u00cb++YW%\u00fb\u00df\u0088M\u00f9s)8\u00aa\u001f;E\u001a\\\u001a\u00ac\u0082\u0005\u0006\u00d2\u00ab\u00d6E-\u0082V\u0087\u00f6`{p\u0016w\u001ft\u000eh";
                    var4_3 = "=b/YTF\u00bb\u00a10\u008e\u00c9|\u00a9\u00fc\u0087\u00d6\u00dd\u00dd\u00ec\f\u00b4\n\u009fS\u00c6\u00e7s$\u00a7\u00db\u00e8\u00d9Xj\u00f8\u00de\u00f4\u0087\u0003\u0087\u00eb\u001f\u001fJ\u00e9\u00da\u00dd\u0018\u00aeJ&\u00f7\u0017!\u0093\u00eb'\u007f\u0018j\u00d2\u00ab]\u00da\u0082\u00fda.\u00f5\u00f0\u00cb++YW%\u00fb\u00df\u0088M\u00f9s)8\u00aa\u001f;E\u001a\\\u001a\u00ac\u0082\u0005\u0006\u00d2\u00ab\u00d6E-\u0082V\u0087\u00f6`{p\u0016w\u001ft\u000eh".length();
                    var1_4 = 75;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 71;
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
                            v15 = 97;
                            break;
                        }
                        case 1: {
                            v15 = 13;
                            break;
                        }
                        case 2: {
                            v15 = 22;
                            break;
                        }
                        case 3: {
                            v15 = 20;
                            break;
                        }
                        case 4: {
                            v15 = 53;
                            break;
                        }
                        case 5: {
                            v15 = 115;
                            break;
                        }
                        default: {
                            v15 = 19;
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
        Zuk.a = var5;
        Zuk.b = new String[4];
        Zuk.ZE = Pattern.compile(Zuk.a(13247, 17002));
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x33BD) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 28;
                case 1 -> 5;
                case 2 -> 229;
                case 3 -> 135;
                case 4 -> 71;
                case 5 -> 124;
                case 6 -> 166;
                case 7 -> 92;
                case 8 -> 153;
                case 9 -> 175;
                case 10 -> 167;
                case 11 -> 250;
                case 12 -> 6;
                case 13 -> 194;
                case 14 -> 102;
                case 15 -> 40;
                case 16 -> 55;
                case 17 -> 129;
                case 18 -> 170;
                case 19 -> 139;
                case 20 -> 82;
                case 21 -> 116;
                case 22 -> 156;
                case 23 -> 117;
                case 24 -> 21;
                case 25 -> 208;
                case 26 -> 192;
                case 27 -> 42;
                case 28 -> 174;
                case 29 -> 81;
                case 30 -> 0;
                case 31 -> 118;
                case 32 -> 100;
                case 33 -> 77;
                case 34 -> 179;
                case 35 -> 54;
                case 36 -> 48;
                case 37 -> 39;
                case 38 -> 79;
                case 39 -> 152;
                case 40 -> 99;
                case 41 -> 209;
                case 42 -> 230;
                case 43 -> 24;
                case 44 -> 134;
                case 45 -> 87;
                case 46 -> 49;
                case 47 -> 74;
                case 48 -> 96;
                case 49 -> 221;
                case 50 -> 84;
                case 51 -> 236;
                case 52 -> 217;
                case 53 -> 185;
                case 54 -> 140;
                case 55 -> 159;
                case 56 -> 254;
                case 57 -> 10;
                case 58 -> 69;
                case 59 -> 128;
                case 60 -> 144;
                case 61 -> 57;
                case 62 -> 245;
                case 63 -> 120;
                case 64 -> 53;
                case 65 -> 126;
                case 66 -> 108;
                case 67 -> 215;
                case 68 -> 130;
                case 69 -> 198;
                case 70 -> 101;
                case 71 -> 68;
                case 72 -> 51;
                case 73 -> 106;
                case 74 -> 133;
                case 75 -> 241;
                case 76 -> 50;
                case 77 -> 146;
                case 78 -> 85;
                case 79 -> 214;
                case 80 -> 216;
                case 81 -> 104;
                case 82 -> 7;
                case 83 -> 38;
                case 84 -> 168;
                case 85 -> 105;
                case 86 -> 16;
                case 87 -> 239;
                case 88 -> 37;
                case 89 -> 59;
                case 90 -> 235;
                case 91 -> 103;
                case 92 -> 29;
                case 93 -> 255;
                case 94 -> 13;
                case 95 -> 3;
                case 96 -> 64;
                case 97 -> 231;
                case 98 -> 8;
                case 99 -> 222;
                case 100 -> 205;
                case 101 -> 157;
                case 102 -> 218;
                case 103 -> 56;
                case 104 -> 114;
                case 105 -> 109;
                case 106 -> 191;
                case 107 -> 138;
                case 108 -> 203;
                case 109 -> 20;
                case 110 -> 123;
                case 111 -> 15;
                case 112 -> 93;
                case 113 -> 162;
                case 114 -> 232;
                case 115 -> 244;
                case 116 -> 147;
                case 117 -> 234;
                case 118 -> 122;
                case 119 -> 204;
                case 120 -> 18;
                case 121 -> 165;
                case 122 -> 75;
                case 123 -> 97;
                case 124 -> 14;
                case 125 -> 31;
                case 126 -> 30;
                case 127 -> 12;
                case 128 -> 212;
                case 129 -> 45;
                case 130 -> 36;
                case 131 -> 220;
                case 132 -> 163;
                case 133 -> 233;
                case 134 -> 19;
                case 135 -> 131;
                case 136 -> 172;
                case 137 -> 186;
                case 138 -> 23;
                case 139 -> 181;
                case 140 -> 44;
                case 141 -> 86;
                case 142 -> 70;
                case 143 -> 238;
                case 144 -> 252;
                case 145 -> 41;
                case 146 -> 177;
                case 147 -> 178;
                case 148 -> 155;
                case 149 -> 197;
                case 150 -> 171;
                case 151 -> 182;
                case 152 -> 89;
                case 153 -> 95;
                case 154 -> 188;
                case 155 -> 17;
                case 156 -> 190;
                case 157 -> 67;
                case 158 -> 27;
                case 159 -> 240;
                case 160 -> 180;
                case 161 -> 61;
                case 162 -> 83;
                case 163 -> 113;
                case 164 -> 60;
                case 165 -> 73;
                case 166 -> 169;
                case 167 -> 196;
                case 168 -> 176;
                case 169 -> 110;
                case 170 -> 33;
                case 171 -> 127;
                case 172 -> 206;
                case 173 -> 149;
                case 174 -> 187;
                case 175 -> 247;
                case 176 -> 151;
                case 177 -> 80;
                case 178 -> 121;
                case 179 -> 211;
                case 180 -> 43;
                case 181 -> 137;
                case 182 -> 125;
                case 183 -> 199;
                case 184 -> 237;
                case 185 -> 90;
                case 186 -> 224;
                case 187 -> 94;
                case 188 -> 65;
                case 189 -> 253;
                case 190 -> 136;
                case 191 -> 107;
                case 192 -> 4;
                case 193 -> 195;
                case 194 -> 112;
                case 195 -> 62;
                case 196 -> 246;
                case 197 -> 150;
                case 198 -> 228;
                case 199 -> 164;
                case 200 -> 154;
                case 201 -> 201;
                case 202 -> 58;
                case 203 -> 242;
                case 204 -> 26;
                case 205 -> 243;
                case 206 -> 34;
                case 207 -> 88;
                case 208 -> 207;
                case 209 -> 1;
                case 210 -> 22;
                case 211 -> 76;
                case 212 -> 249;
                case 213 -> 210;
                case 214 -> 46;
                case 215 -> 141;
                case 216 -> 142;
                case 217 -> 219;
                case 218 -> 143;
                case 219 -> 223;
                case 220 -> 145;
                case 221 -> 63;
                case 222 -> 2;
                case 223 -> 98;
                case 224 -> 91;
                case 225 -> 35;
                case 226 -> 158;
                case 227 -> 9;
                case 228 -> 173;
                case 229 -> 119;
                case 230 -> 11;
                case 231 -> 213;
                case 232 -> 202;
                case 233 -> 115;
                case 234 -> 225;
                case 235 -> 226;
                case 236 -> 189;
                case 237 -> 32;
                case 238 -> 200;
                case 239 -> 111;
                case 240 -> 227;
                case 241 -> 66;
                case 242 -> 52;
                case 243 -> 25;
                case 244 -> 47;
                case 245 -> 148;
                case 246 -> 183;
                case 247 -> 160;
                case 248 -> 193;
                case 249 -> 251;
                case 250 -> 248;
                case 251 -> 161;
                case 252 -> 78;
                case 253 -> 184;
                case 254 -> 72;
                default -> 132;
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
            Zuk.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

