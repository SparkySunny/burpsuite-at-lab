/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zrqz;
import burp.Zs83;
import burp.agentic.tool.AiTool;
import burp.agentic.tool.AiToolMetadata;
import burp.agentic.tool.McpBurpTool;
import burp.agentic.tool.ToolInvocation;
import burp.agentic.tool.ToolResult;
import burp.agentic.toolargs.SpawnMintArgs;
import burp.agentic.toolresults.SpawnNonceMinterResult;
import com.google.inject.Zm;
import com.google.inject.Zn;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Zn
@AiToolMetadata(value=McpBurpTool.SPAWN_SUBTASK_AGENT)
public class Zna
implements AiTool<SpawnMintArgs, SpawnNonceMinterResult> {
    private final Zs83 Zb;
    private static String ZH;
    private static final String[] a;
    private static final String[] b;

    @Zm
    public Zna(Zs83 zs83) {
        this.Zb = zs83;
        String string = Zna.ZX();
        if (Zrqz.Zkc() == null) {
            Zna.ZO("bqjnT");
        }
    }

    public ToolInvocation<SpawnNonceMinterResult> Zj(SpawnMintArgs spawnMintArgs) {
        List<String> list = Zna.ZE(spawnMintArgs);
        String string = Zna.ZX();
        if (list == null) {
            return ToolInvocation.immediate(ToolResult.error(Zna.a(-5917, 22358)));
        }
        if (list.isEmpty()) {
            return ToolInvocation.immediate(ToolResult.error(Zna.a(-5919, 1486)));
        }
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        for (String string2 : list) {
            linkedHashMap.put(string2, this.Zb.ZH(string2));
            if (string != null) continue;
            Zrqz.ZU(new int[2]);
            break;
        }
        return ToolInvocation.immediate(ToolResult.successWithMeta(new SpawnNonceMinterResult(linkedHashMap.size()), Map.of(Zna.a(-5918, 24937), linkedHashMap)).withText(Zna.a(-5920, 14003).formatted(linkedHashMap.size())));
    }

    private static List<String> ZE(SpawnMintArgs spawnMintArgs) {
        String string = Zna.ZX();
        if (spawnMintArgs.childSessionIds() == null) {
            return List.of();
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (Object object : spawnMintArgs.childSessionIds()) {
            String string2;
            if (!(object instanceof String) || (string2 = (String)object).isBlank()) {
                return null;
            }
            arrayList.add(string2);
            if (string != null) continue;
        }
        return arrayList;
    }

    public static void ZO(String string) {
        ZH = string;
    }

    public static String ZX() {
        return ZH;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[4];
                var3_1 = 0;
                var2_2 = "\u00bcC\u00e5\u00da\u00cbG\u00a6\u00e8OD\u00f0h\u00e3\u00cd\u00ec\u008f\u000b\u00c9\u00a4\u00c9\u0088V\u0007y\u00af\u007f\u00b1\u00feA\u0000\u00e35\u00913m\u0005PD5e\u00c3\u00cf+&]\u0086\u0014!\u00a7l\u00958L\u00a0\u0013\u0007LM\u00b1\u00ce\u0096\u00a98\u00a02\u00b6\u0099\u0087\u00a3\u00d2\u0000\u00a7\u001d\u0087\u00d4\u007f\u001edQ\u00b7\u00d2v/\u0006\u00ea";
                var4_3 = "\u00bcC\u00e5\u00da\u00cbG\u00a6\u00e8OD\u00f0h\u00e3\u00cd\u00ec\u008f\u000b\u00c9\u00a4\u00c9\u0088V\u0007y\u00af\u007f\u00b1\u00feA\u0000\u00e35\u00913m\u0005PD5e\u00c3\u00cf+&]\u0086\u0014!\u00a7l\u00958L\u00a0\u0013\u0007LM\u00b1\u00ce\u0096\u00a98\u00a02\u00b6\u0099\u0087\u00a3\u00d2\u0000\u00a7\u001d\u0087\u00d4\u007f\u001edQ\u00b7\u00d2v/\u0006\u00ea".length();
                var1_4 = 31;
                Zna.ZO("nJDPpc");
                var0_5 = -1;
lbl8:
                // 2 sources

                while (true) {
                    v0 = 73;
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
                    var2_2 = "\u00ef\u00b6I:\u00ab\u00ab\u00f1\u0099\u008e\u0001\u00a1\u0083\u00e4\u00df\u00de\u0083\u00a7\u00e0\u00bc\r\u00ac\u0097~X\u00fe>Va\u0004!V\u00b3dV\u007fZv2\u00fd\u00cd\u00b1\u00d8\u0010`D\u00b4\u009f@\u00e4\u00d0(v\u00aa\u00a25gD\u00e8\u00d6\u001d\u00d2\u00cb\u00d1\u00ce\u00cc\u007fc\u000f\u00a6\u00f5\u009cj\u00e9\u00ca\u008f\u0007\u00a3\u00b3\u001e\u0081\u00f8\u0088!#l]Qy\u00af\u00b1\u0017\u00d0\u0010\u0095~T8l\u00c8\u0095\u008b\nf\u0097\u00d8o\u009f}o\u00fc\u00cb3m";
                    var4_3 = "\u00ef\u00b6I:\u00ab\u00ab\u00f1\u0099\u008e\u0001\u00a1\u0083\u00e4\u00df\u00de\u0083\u00a7\u00e0\u00bc\r\u00ac\u0097~X\u00fe>Va\u0004!V\u00b3dV\u007fZv2\u00fd\u00cd\u00b1\u00d8\u0010`D\u00b4\u009f@\u00e4\u00d0(v\u00aa\u00a25gD\u00e8\u00d6\u001d\u00d2\u00cb\u00d1\u00ce\u00cc\u007fc\u000f\u00a6\u00f5\u009cj\u00e9\u00ca\u008f\u0007\u00a3\u00b3\u001e\u0081\u00f8\u0088!#l]Qy\u00af\u00b1\u0017\u00d0\u0010\u0095~T8l\u00c8\u0095\u008b\nf\u0097\u00d8o\u009f}o\u00fc\u00cb3m".length();
                    var1_4 = 26;
                    var0_5 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v0 = 75;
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
                            v15 = 100;
                            break;
                        }
                        case 1: {
                            v15 = 60;
                            break;
                        }
                        case 2: {
                            v15 = 20;
                            break;
                        }
                        case 3: {
                            v15 = 101;
                            break;
                        }
                        case 4: {
                            v15 = 83;
                            break;
                        }
                        case 5: {
                            v15 = 78;
                            break;
                        }
                        default: {
                            v15 = 60;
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
        Zna.a = var5;
        Zna.b = new String[4];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFFE8E0) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 143;
                case 1 -> 76;
                case 2 -> 4;
                case 3 -> 161;
                case 4 -> 249;
                case 5 -> 126;
                case 6 -> 199;
                case 7 -> 92;
                case 8 -> 102;
                case 9 -> 222;
                case 10 -> 242;
                case 11 -> 50;
                case 12 -> 142;
                case 13 -> 175;
                case 14 -> 87;
                case 15 -> 12;
                case 16 -> 95;
                case 17 -> 49;
                case 18 -> 132;
                case 19 -> 170;
                case 20 -> 34;
                case 21 -> 9;
                case 22 -> 39;
                case 23 -> 67;
                case 24 -> 21;
                case 25 -> 167;
                case 26 -> 15;
                case 27 -> 101;
                case 28 -> 180;
                case 29 -> 35;
                case 30 -> 206;
                case 31 -> 44;
                case 32 -> 211;
                case 33 -> 69;
                case 34 -> 169;
                case 35 -> 80;
                case 36 -> 111;
                case 37 -> 186;
                case 38 -> 6;
                case 39 -> 216;
                case 40 -> 97;
                case 41 -> 112;
                case 42 -> 37;
                case 43 -> 164;
                case 44 -> 194;
                case 45 -> 202;
                case 46 -> 22;
                case 47 -> 240;
                case 48 -> 75;
                case 49 -> 184;
                case 50 -> 178;
                case 51 -> 230;
                case 52 -> 187;
                case 53 -> 237;
                case 54 -> 56;
                case 55 -> 57;
                case 56 -> 210;
                case 57 -> 153;
                case 58 -> 223;
                case 59 -> 235;
                case 60 -> 119;
                case 61 -> 155;
                case 62 -> 248;
                case 63 -> 162;
                case 64 -> 244;
                case 65 -> 163;
                case 66 -> 13;
                case 67 -> 41;
                case 68 -> 123;
                case 69 -> 124;
                case 70 -> 241;
                case 71 -> 133;
                case 72 -> 115;
                case 73 -> 91;
                case 74 -> 130;
                case 75 -> 227;
                case 76 -> 177;
                case 77 -> 214;
                case 78 -> 60;
                case 79 -> 113;
                case 80 -> 122;
                case 81 -> 250;
                case 82 -> 64;
                case 83 -> 18;
                case 84 -> 203;
                case 85 -> 141;
                case 86 -> 191;
                case 87 -> 156;
                case 88 -> 226;
                case 89 -> 208;
                case 90 -> 85;
                case 91 -> 79;
                case 92 -> 62;
                case 93 -> 201;
                case 94 -> 89;
                case 95 -> 200;
                case 96 -> 159;
                case 97 -> 209;
                case 98 -> 136;
                case 99 -> 251;
                case 100 -> 152;
                case 101 -> 74;
                case 102 -> 2;
                case 103 -> 70;
                case 104 -> 253;
                case 105 -> 54;
                case 106 -> 27;
                case 107 -> 90;
                case 108 -> 120;
                case 109 -> 127;
                case 110 -> 185;
                case 111 -> 46;
                case 112 -> 55;
                case 113 -> 171;
                case 114 -> 100;
                case 115 -> 40;
                case 116 -> 32;
                case 117 -> 154;
                case 118 -> 188;
                case 119 -> 28;
                case 120 -> 51;
                case 121 -> 219;
                case 122 -> 157;
                case 123 -> 234;
                case 124 -> 77;
                case 125 -> 93;
                case 126 -> 148;
                case 127 -> 236;
                case 128 -> 182;
                case 129 -> 245;
                case 130 -> 176;
                case 131 -> 196;
                case 132 -> 192;
                case 133 -> 7;
                case 134 -> 116;
                case 135 -> 10;
                case 136 -> 254;
                case 137 -> 166;
                case 138 -> 45;
                case 139 -> 231;
                case 140 -> 217;
                case 141 -> 137;
                case 142 -> 225;
                case 143 -> 8;
                case 144 -> 53;
                case 145 -> 215;
                case 146 -> 59;
                case 147 -> 247;
                case 148 -> 134;
                case 149 -> 0;
                case 150 -> 174;
                case 151 -> 17;
                case 152 -> 96;
                case 153 -> 190;
                case 154 -> 140;
                case 155 -> 213;
                case 156 -> 128;
                case 157 -> 239;
                case 158 -> 98;
                case 159 -> 168;
                case 160 -> 1;
                case 161 -> 71;
                case 162 -> 118;
                case 163 -> 16;
                case 164 -> 78;
                case 165 -> 139;
                case 166 -> 88;
                case 167 -> 84;
                case 168 -> 31;
                case 169 -> 212;
                case 170 -> 146;
                case 171 -> 23;
                case 172 -> 147;
                case 173 -> 117;
                case 174 -> 103;
                case 175 -> 3;
                case 176 -> 150;
                case 177 -> 109;
                case 178 -> 61;
                case 179 -> 73;
                case 180 -> 129;
                case 181 -> 221;
                case 182 -> 58;
                case 183 -> 149;
                case 184 -> 160;
                case 185 -> 135;
                case 186 -> 125;
                case 187 -> 233;
                case 188 -> 220;
                case 189 -> 19;
                case 190 -> 82;
                case 191 -> 158;
                case 192 -> 193;
                case 193 -> 172;
                case 194 -> 86;
                case 195 -> 42;
                case 196 -> 38;
                case 197 -> 63;
                case 198 -> 83;
                case 199 -> 238;
                case 200 -> 228;
                case 201 -> 94;
                case 202 -> 106;
                case 203 -> 189;
                case 204 -> 229;
                case 205 -> 181;
                case 206 -> 165;
                case 207 -> 68;
                case 208 -> 48;
                case 209 -> 25;
                case 210 -> 246;
                case 211 -> 121;
                case 212 -> 29;
                case 213 -> 43;
                case 214 -> 52;
                case 215 -> 144;
                case 216 -> 204;
                case 217 -> 224;
                case 218 -> 243;
                case 219 -> 108;
                case 220 -> 104;
                case 221 -> 197;
                case 222 -> 66;
                case 223 -> 5;
                case 224 -> 232;
                case 225 -> 195;
                case 226 -> 26;
                case 227 -> 65;
                case 228 -> 131;
                case 229 -> 30;
                case 230 -> 151;
                case 231 -> 183;
                case 232 -> 173;
                case 233 -> 218;
                case 234 -> 179;
                case 235 -> 114;
                case 236 -> 255;
                case 237 -> 207;
                case 238 -> 81;
                case 239 -> 99;
                case 240 -> 11;
                case 241 -> 72;
                case 242 -> 107;
                case 243 -> 110;
                case 244 -> 198;
                case 245 -> 33;
                case 246 -> 20;
                case 247 -> 138;
                case 248 -> 14;
                case 249 -> 36;
                case 250 -> 252;
                case 251 -> 24;
                case 252 -> 47;
                case 253 -> 205;
                case 254 -> 105;
                default -> 145;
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
            Zna.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

