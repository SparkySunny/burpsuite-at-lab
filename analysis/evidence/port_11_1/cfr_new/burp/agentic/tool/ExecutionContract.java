/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

import burp.agentic.tool.ExecutionContract$Lifecycle;
import burp.agentic.tool.ExecutionContract$Requirement;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public record ExecutionContract(ExecutionContract$Requirement requirement, ExecutionContract$Lifecycle lifecycle, List<String> previewFactsPath, List<String> componentFactsPath, String resolutionMetaKey) {
    public static final ExecutionContract NONE;
    private static final String[] a;
    private static final String[] b;

    public ExecutionContract {
        block24: {
            block22: {
                Objects.requireNonNull(executionContract$Requirement);
                list = List.copyOf(list);
                list2 = List.copyOf(list2);
                try {
                    block23: {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (executionContract$Requirement != ExecutionContract$Requirement.REQUIRED) break block22;
                                                Objects.requireNonNull(executionContract$Lifecycle);
                                                if (list.isEmpty()) break block23;
                                            }
                                            catch (IllegalArgumentException illegalArgumentException) {
                                                throw ExecutionContract.a(illegalArgumentException);
                                            }
                                            if (list2.isEmpty()) break block23;
                                        }
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            throw ExecutionContract.a(illegalArgumentException);
                                        }
                                        if (list.stream().anyMatch(String::isBlank)) break block23;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw ExecutionContract.a(illegalArgumentException);
                                    }
                                    if (list2.stream().anyMatch(String::isBlank)) break block23;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw ExecutionContract.a(illegalArgumentException);
                                }
                                if (string == null) break block23;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw ExecutionContract.a(illegalArgumentException);
                            }
                            if (!string.isBlank()) break block24;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw ExecutionContract.a(illegalArgumentException);
                        }
                    }
                    throw new IllegalArgumentException(ExecutionContract.a(7944, -2975));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ExecutionContract.a(illegalArgumentException);
                }
            }
            try {
                block25: {
                    try {
                        try {
                            try {
                                if (executionContract$Lifecycle != null || !list.isEmpty()) break block25;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw ExecutionContract.a(illegalArgumentException);
                            }
                            if (!list2.isEmpty()) break block25;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw ExecutionContract.a(illegalArgumentException);
                        }
                        if (string == null) break block24;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ExecutionContract.a(illegalArgumentException);
                    }
                }
                throw new IllegalArgumentException(ExecutionContract.a(7948, -18018));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw ExecutionContract.a(illegalArgumentException);
            }
        }
    }

    public static ExecutionContract required(ExecutionContract$Lifecycle executionContract$Lifecycle, List<String> list, List<String> list2, String string) {
        return new ExecutionContract(ExecutionContract$Requirement.REQUIRED, executionContract$Lifecycle, list, list2, string);
    }

    public Map<String, Object> projection() {
        try {
            if (this.requirement == ExecutionContract$Requirement.NONE) {
                return Map.of(ExecutionContract.a(7947, -20641), 1, ExecutionContract.a(7950, 31796), this.requirement.name());
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ExecutionContract.a(illegalArgumentException);
        }
        return Map.of(ExecutionContract.a(7939, -14916), 1, ExecutionContract.a(7949, -936), this.requirement.name(), ExecutionContract.a(7946, -1493), this.lifecycle.name().toLowerCase(Locale.ROOT), ExecutionContract.a(7938, -23925), this.previewFactsPath, ExecutionContract.a(7945, -7621), this.componentFactsPath, ExecutionContract.a(7951, -4124), this.resolutionMetaKey);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[10];
                var3_1 = 0;
                var2_2 = "\u00e7\u00e4\u00df\u00d5\u00f5\u0084\u0096\u0013\u0093\r\u00c5riL\u00e2\u00af\u008ed\u0014\u0092\u00bf\u00e7SM\u00c0{\u00a7F~\u00fa\u00bdO\u00bd\u00156\u00e8\u0014\u00f5/):\u00ff\u0015[D\u0012\u00e8\u0087\u0083\u00e6e\u00c7,\u00fc\u00b6\u00a6\u00a2\u00f5-\u0094\u00ce\u00177\u0098\u00a2\u00cb\u00d0\u00d8\u0081#\u00c00'\u00fa\u0006\u00c2\u00d4Eh\u00a6\u009d|\u008d\u00a69\u00fc\u0012\u00d1\u00fc,bh`\u0087\u00f4o\u0092\u001b\u00b9q_\u0012s\u00b7\u00a8l}\u0013\f\u0016\u0017\u0083\u0011Z\u0095s\u00a19\u00bej\u000bS\u008b\u0083\u00a5\u0081\u0093U\u009a-Yp\u0011\u0098\u008f\u00f8?\u00a9\u009e\u00e4\u00d8\"\u0095\u00e3\u00b3b\u009aDPwCJ7\u00a4D\u0019#\u00b4\u00e0\u00af\u00af\u001f\u0017\u0000\u0087\u00f2\u001aVw\u00a1t\u00ccL\u0000\u00b8Br\u0006A\u0018\u00f5vMV\u001e\u00a1\u00e3Z\u00b9\u0000<Ya\fF\u00ae\u0005|\u00bd\u00e3\u0012\u00ec\u00a7\u00ba\u0095\u00a8\u00019\u00b9\u0016u\u00a7\u00e5\u00fd\u00ca\u00bcPm\u000b\u00c1\u00dd\u00d1o\u00cb\u00ca\u001c\u00b1\u0004<U";
                var4_3 = "\u00e7\u00e4\u00df\u00d5\u00f5\u0084\u0096\u0013\u0093\r\u00c5riL\u00e2\u00af\u008ed\u0014\u0092\u00bf\u00e7SM\u00c0{\u00a7F~\u00fa\u00bdO\u00bd\u00156\u00e8\u0014\u00f5/):\u00ff\u0015[D\u0012\u00e8\u0087\u0083\u00e6e\u00c7,\u00fc\u00b6\u00a6\u00a2\u00f5-\u0094\u00ce\u00177\u0098\u00a2\u00cb\u00d0\u00d8\u0081#\u00c00'\u00fa\u0006\u00c2\u00d4Eh\u00a6\u009d|\u008d\u00a69\u00fc\u0012\u00d1\u00fc,bh`\u0087\u00f4o\u0092\u001b\u00b9q_\u0012s\u00b7\u00a8l}\u0013\f\u0016\u0017\u0083\u0011Z\u0095s\u00a19\u00bej\u000bS\u008b\u0083\u00a5\u0081\u0093U\u009a-Yp\u0011\u0098\u008f\u00f8?\u00a9\u009e\u00e4\u00d8\"\u0095\u00e3\u00b3b\u009aDPwCJ7\u00a4D\u0019#\u00b4\u00e0\u00af\u00af\u001f\u0017\u0000\u0087\u00f2\u001aVw\u00a1t\u00ccL\u0000\u00b8Br\u0006A\u0018\u00f5vMV\u001e\u00a1\u00e3Z\u00b9\u0000<Ya\fF\u00ae\u0005|\u00bd\u00e3\u0012\u00ec\u00a7\u00ba\u0095\u00a8\u00019\u00b9\u0016u\u00a7\u00e5\u00fd\u00ca\u00bcPm\u000b\u00c1\u00dd\u00d1o\u00cb\u00ca\u001c\u00b1\u0004<U".length();
                var1_4 = 9;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 6;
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
                    var2_2 = "\u00da\u00d4\u00ac\u00f0\u00ba\u0005h\u00de\u0096\u00da\u00cb\u00a8\u0015e}\u00ea\r\rc8&\u0080\u00aa\u008a\u008c\u00dc\u00c7\u00ee\u00051";
                    var4_3 = "\u00da\u00d4\u00ac\u00f0\u00ba\u0005h\u00de\u0096\u00da\u00cb\u00a8\u0015e}\u00ea\r\rc8&\u0080\u00aa\u008a\u008c\u00dc\u00c7\u00ee\u00051".length();
                    var1_4 = 16;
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
                            v15 = 90;
                            break;
                        }
                        case 1: {
                            v15 = 45;
                            break;
                        }
                        case 2: {
                            v15 = 41;
                            break;
                        }
                        case 3: {
                            v15 = 11;
                            break;
                        }
                        case 4: {
                            v15 = 36;
                            break;
                        }
                        case 5: {
                            v15 = 41;
                            break;
                        }
                        default: {
                            v15 = 6;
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
        ExecutionContract.a = var5;
        ExecutionContract.b = new String[10];
        ExecutionContract.NONE = new ExecutionContract(ExecutionContract$Requirement.NONE, null, List.of(), List.of(), null);
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x1F0A) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 124;
                case 1 -> 240;
                case 2 -> 73;
                case 3 -> 93;
                case 4 -> 102;
                case 5 -> 32;
                case 6 -> 123;
                case 7 -> 142;
                case 8 -> 181;
                case 9 -> 53;
                case 10 -> 29;
                case 11 -> 206;
                case 12 -> 133;
                case 13 -> 8;
                case 14 -> 77;
                case 15 -> 183;
                case 16 -> 112;
                case 17 -> 90;
                case 18 -> 153;
                case 19 -> 252;
                case 20 -> 204;
                case 21 -> 86;
                case 22 -> 71;
                case 23 -> 128;
                case 24 -> 193;
                case 25 -> 119;
                case 26 -> 235;
                case 27 -> 57;
                case 28 -> 122;
                case 29 -> 156;
                case 30 -> 113;
                case 31 -> 135;
                case 32 -> 63;
                case 33 -> 187;
                case 34 -> 185;
                case 35 -> 168;
                case 36 -> 149;
                case 37 -> 246;
                case 38 -> 58;
                case 39 -> 196;
                case 40 -> 170;
                case 41 -> 12;
                case 42 -> 137;
                case 43 -> 247;
                case 44 -> 96;
                case 45 -> 50;
                case 46 -> 24;
                case 47 -> 239;
                case 48 -> 216;
                case 49 -> 199;
                case 50 -> 141;
                case 51 -> 220;
                case 52 -> 192;
                case 53 -> 97;
                case 54 -> 81;
                case 55 -> 98;
                case 56 -> 233;
                case 57 -> 160;
                case 58 -> 9;
                case 59 -> 241;
                case 60 -> 62;
                case 61 -> 189;
                case 62 -> 108;
                case 63 -> 151;
                case 64 -> 17;
                case 65 -> 198;
                case 66 -> 1;
                case 67 -> 146;
                case 68 -> 20;
                case 69 -> 75;
                case 70 -> 180;
                case 71 -> 244;
                case 72 -> 248;
                case 73 -> 120;
                case 74 -> 209;
                case 75 -> 255;
                case 76 -> 217;
                case 77 -> 215;
                case 78 -> 82;
                case 79 -> 242;
                case 80 -> 251;
                case 81 -> 6;
                case 82 -> 243;
                case 83 -> 88;
                case 84 -> 228;
                case 85 -> 130;
                case 86 -> 157;
                case 87 -> 28;
                case 88 -> 169;
                case 89 -> 194;
                case 90 -> 56;
                case 91 -> 30;
                case 92 -> 26;
                case 93 -> 76;
                case 94 -> 4;
                case 95 -> 229;
                case 96 -> 200;
                case 97 -> 150;
                case 98 -> 59;
                case 99 -> 31;
                case 100 -> 166;
                case 101 -> 83;
                case 102 -> 95;
                case 103 -> 131;
                case 104 -> 234;
                case 105 -> 106;
                case 106 -> 42;
                case 107 -> 54;
                case 108 -> 109;
                case 109 -> 222;
                case 110 -> 49;
                case 111 -> 172;
                case 112 -> 116;
                case 113 -> 134;
                case 114 -> 147;
                case 115 -> 11;
                case 116 -> 91;
                case 117 -> 5;
                case 118 -> 178;
                case 119 -> 210;
                case 120 -> 203;
                case 121 -> 164;
                case 122 -> 22;
                case 123 -> 249;
                case 124 -> 89;
                case 125 -> 25;
                case 126 -> 236;
                case 127 -> 186;
                case 128 -> 100;
                case 129 -> 114;
                case 130 -> 55;
                case 131 -> 125;
                case 132 -> 145;
                case 133 -> 65;
                case 134 -> 188;
                case 135 -> 23;
                case 136 -> 179;
                case 137 -> 136;
                case 138 -> 148;
                case 139 -> 191;
                case 140 -> 52;
                case 141 -> 80;
                case 142 -> 212;
                case 143 -> 66;
                case 144 -> 218;
                case 145 -> 69;
                case 146 -> 165;
                case 147 -> 47;
                case 148 -> 27;
                case 149 -> 177;
                case 150 -> 18;
                case 151 -> 21;
                case 152 -> 68;
                case 153 -> 117;
                case 154 -> 174;
                case 155 -> 211;
                case 156 -> 132;
                case 157 -> 105;
                case 158 -> 143;
                case 159 -> 162;
                case 160 -> 19;
                case 161 -> 197;
                case 162 -> 158;
                case 163 -> 173;
                case 164 -> 139;
                case 165 -> 3;
                case 166 -> 101;
                case 167 -> 35;
                case 168 -> 231;
                case 169 -> 7;
                case 170 -> 45;
                case 171 -> 223;
                case 172 -> 111;
                case 173 -> 201;
                case 174 -> 225;
                case 175 -> 37;
                case 176 -> 99;
                case 177 -> 163;
                case 178 -> 159;
                case 179 -> 74;
                case 180 -> 48;
                case 181 -> 87;
                case 182 -> 250;
                case 183 -> 138;
                case 184 -> 92;
                case 185 -> 227;
                case 186 -> 154;
                case 187 -> 84;
                case 188 -> 167;
                case 189 -> 41;
                case 190 -> 155;
                case 191 -> 36;
                case 192 -> 118;
                case 193 -> 232;
                case 194 -> 254;
                case 195 -> 115;
                case 196 -> 46;
                case 197 -> 44;
                case 198 -> 213;
                case 199 -> 40;
                case 200 -> 34;
                case 201 -> 39;
                case 202 -> 205;
                case 203 -> 214;
                case 204 -> 171;
                case 205 -> 38;
                case 206 -> 15;
                case 207 -> 219;
                case 208 -> 176;
                case 209 -> 245;
                case 210 -> 43;
                case 211 -> 94;
                case 212 -> 140;
                case 213 -> 202;
                case 214 -> 207;
                case 215 -> 238;
                case 216 -> 184;
                case 217 -> 33;
                case 218 -> 60;
                case 219 -> 226;
                case 220 -> 230;
                case 221 -> 13;
                case 222 -> 110;
                case 223 -> 237;
                case 224 -> 107;
                case 225 -> 253;
                case 226 -> 103;
                case 227 -> 175;
                case 228 -> 14;
                case 229 -> 79;
                case 230 -> 121;
                case 231 -> 64;
                case 232 -> 2;
                case 233 -> 182;
                case 234 -> 126;
                case 235 -> 144;
                case 236 -> 208;
                case 237 -> 78;
                case 238 -> 0;
                case 239 -> 152;
                case 240 -> 61;
                case 241 -> 161;
                case 242 -> 85;
                case 243 -> 16;
                case 244 -> 129;
                case 245 -> 70;
                case 246 -> 190;
                case 247 -> 10;
                case 248 -> 221;
                case 249 -> 67;
                case 250 -> 51;
                case 251 -> 224;
                case 252 -> 72;
                case 253 -> 104;
                case 254 -> 127;
                default -> 195;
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
            ExecutionContract.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

