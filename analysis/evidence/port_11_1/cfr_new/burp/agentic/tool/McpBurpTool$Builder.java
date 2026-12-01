/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

import burp.agentic.tool.BurpProduct;
import burp.agentic.tool.DeterministicTier;
import burp.agentic.tool.ExecutionContract;
import burp.agentic.tool.ExecutionContract$Lifecycle;
import burp.agentic.tool.Hint;
import burp.agentic.tool.ToolGroup;
import burp.agentic.tool.Withholding;
import burp.agentic.tool.WithholdingReason;
import java.time.Duration;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

final class McpBurpTool$Builder {
    private static final Duration SYNC_WINDOW;
    private final String id;
    private String uid;
    private String displayName;
    private String description;
    private String shortDescription;
    private String safetyClassification;
    private String dastDescription;
    private String dastSafetyClassification;
    private DeterministicTier planSafety;
    private DeterministicTier deterministicTier = DeterministicTier.UNSPECIFIED;
    private ExecutionContract executionContract = ExecutionContract.NONE;
    private List<ToolGroup> groups = List.of();
    private Hint[] hints = new Hint[0];
    private String[] previewArgs = new String[0];
    private String[] artifactArgs = new String[0];
    private String[] previewDriftIgnore = new String[0];
    private boolean longRunning;
    private Duration syncWindow;
    private final Set<BurpProduct> availableIn = EnumSet.noneOf(BurpProduct.class);
    private final Map<BurpProduct, Withholding> withheld = new EnumMap<BurpProduct, Withholding>(BurpProduct.class);
    private static final String[] a;
    private static final String[] b;

    private McpBurpTool$Builder(String string) {
        this.id = string;
    }

    private McpBurpTool$Builder uid(String string) {
        this.uid = string;
        return this;
    }

    private McpBurpTool$Builder longRunning() {
        this.longRunning = true;
        return this;
    }

    private McpBurpTool$Builder syncWindow() {
        this.syncWindow = SYNC_WINDOW;
        return this;
    }

    private McpBurpTool$Builder name(String string) {
        this.displayName = string;
        return this;
    }

    private McpBurpTool$Builder description(String string) {
        this.description = string;
        return this;
    }

    private McpBurpTool$Builder dastDescription(String string) {
        this.dastDescription = string;
        return this;
    }

    private McpBurpTool$Builder shortDescription(String string) {
        this.shortDescription = string;
        return this;
    }

    private McpBurpTool$Builder safety(String string) {
        this.safetyClassification = string;
        return this;
    }

    private McpBurpTool$Builder dastSafety(String string) {
        this.dastSafetyClassification = string;
        return this;
    }

    private McpBurpTool$Builder planSafety(DeterministicTier deterministicTier) {
        this.planSafety = Objects.requireNonNull(deterministicTier);
        return this;
    }

    private McpBurpTool$Builder deterministicTier(DeterministicTier deterministicTier) {
        this.deterministicTier = deterministicTier;
        return this;
    }

    private McpBurpTool$Builder group(ToolGroup ... toolGroupArray) {
        this.groups = List.of(toolGroupArray);
        return this;
    }

    private McpBurpTool$Builder scanExecution(ExecutionContract$Lifecycle executionContract$Lifecycle) {
        this.executionContract = ExecutionContract.required(executionContract$Lifecycle, List.of(McpBurpTool$Builder.a(22926, 22431)), List.of(McpBurpTool$Builder.a(22925, 28375)), McpBurpTool$Builder.a(22927, -25878));
        return this;
    }

    private McpBurpTool$Builder hints(Hint ... hintArray) {
        this.hints = hintArray;
        return this;
    }

    private McpBurpTool$Builder previewArgs(String ... stringArray) {
        this.previewArgs = stringArray;
        return this;
    }

    private McpBurpTool$Builder artifactArgs(String ... stringArray) {
        this.artifactArgs = stringArray;
        return this;
    }

    private McpBurpTool$Builder previewDriftIgnore(String ... stringArray) {
        this.previewDriftIgnore = stringArray;
        return this;
    }

    private McpBurpTool$Builder availableIn(BurpProduct ... burpProductArray) {
        this.availableIn.addAll(List.of(burpProductArray));
        return this;
    }

    private McpBurpTool$Builder withheldFrom(BurpProduct burpProduct, WithholdingReason withholdingReason, String string) {
        this.withheld.put(burpProduct, new Withholding(withholdingReason, string));
        return this;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var5 = new String[3];
            var3_1 = 0;
            var2_2 = "?\u0000\u00bf\u0096\u00028\u008bY\u00cc\u00b3\u0015#\u001bI=Q\r\u0092\u00e0\u000f\u00ec\u0086\u0086a\r\u0016G\u0015\r{\u00cc7\u000f\t\u0016\u00ae$\u00c0\u00db]\t\u00ad\u0006\u008f\u0080\u00bf\u00e1\u00b2l";
            var4_3 = "?\u0000\u00bf\u0096\u00028\u008bY\u00cc\u00b3\u0015#\u001bI=Q\r\u0092\u00e0\u000f\u00ec\u0086\u0086a\r\u0016G\u0015\r{\u00cc7\u000f\t\u0016\u00ae$\u00c0\u00db]\t\u00ad\u0006\u008f\u0080\u00bf\u00e1\u00b2l".length();
            var1_4 = 28;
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
            v4 = 95;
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
                            v11 = 69;
                            break;
                        }
                        case 1: {
                            v11 = 58;
                            break;
                        }
                        case 2: {
                            v11 = 56;
                            break;
                        }
                        case 3: {
                            v11 = 4;
                            break;
                        }
                        case 4: {
                            v11 = 84;
                            break;
                        }
                        case 5: {
                            v11 = 24;
                            break;
                        }
                        default: {
                            v11 = 57;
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
        McpBurpTool$Builder.a = var5;
        McpBurpTool$Builder.b = new String[3];
        McpBurpTool$Builder.SYNC_WINDOW = Duration.ofSeconds(15L);
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x598F) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 200;
                case 1 -> 244;
                case 2 -> 69;
                case 3 -> 212;
                case 4 -> 117;
                case 5 -> 109;
                case 6 -> 6;
                case 7 -> 101;
                case 8 -> 185;
                case 9 -> 161;
                case 10 -> 215;
                case 11 -> 226;
                case 12 -> 90;
                case 13 -> 251;
                case 14 -> 3;
                case 15 -> 24;
                case 16 -> 202;
                case 17 -> 19;
                case 18 -> 155;
                case 19 -> 249;
                case 20 -> 56;
                case 21 -> 106;
                case 22 -> 132;
                case 23 -> 78;
                case 24 -> 173;
                case 25 -> 81;
                case 26 -> 135;
                case 27 -> 127;
                case 28 -> 105;
                case 29 -> 243;
                case 30 -> 169;
                case 31 -> 250;
                case 32 -> 63;
                case 33 -> 153;
                case 34 -> 115;
                case 35 -> 162;
                case 36 -> 221;
                case 37 -> 148;
                case 38 -> 37;
                case 39 -> 152;
                case 40 -> 208;
                case 41 -> 66;
                case 42 -> 111;
                case 43 -> 39;
                case 44 -> 55;
                case 45 -> 87;
                case 46 -> 75;
                case 47 -> 95;
                case 48 -> 217;
                case 49 -> 58;
                case 50 -> 60;
                case 51 -> 23;
                case 52 -> 201;
                case 53 -> 231;
                case 54 -> 228;
                case 55 -> 128;
                case 56 -> 125;
                case 57 -> 118;
                case 58 -> 216;
                case 59 -> 247;
                case 60 -> 54;
                case 61 -> 42;
                case 62 -> 113;
                case 63 -> 160;
                case 64 -> 154;
                case 65 -> 107;
                case 66 -> 33;
                case 67 -> 174;
                case 68 -> 255;
                case 69 -> 149;
                case 70 -> 92;
                case 71 -> 120;
                case 72 -> 110;
                case 73 -> 242;
                case 74 -> 171;
                case 75 -> 47;
                case 76 -> 21;
                case 77 -> 133;
                case 78 -> 16;
                case 79 -> 192;
                case 80 -> 232;
                case 81 -> 189;
                case 82 -> 49;
                case 83 -> 199;
                case 84 -> 137;
                case 85 -> 52;
                case 86 -> 29;
                case 87 -> 146;
                case 88 -> 65;
                case 89 -> 98;
                case 90 -> 36;
                case 91 -> 57;
                case 92 -> 172;
                case 93 -> 102;
                case 94 -> 233;
                case 95 -> 46;
                case 96 -> 227;
                case 97 -> 141;
                case 98 -> 197;
                case 99 -> 204;
                case 100 -> 211;
                case 101 -> 140;
                case 102 -> 104;
                case 103 -> 188;
                case 104 -> 41;
                case 105 -> 64;
                case 106 -> 151;
                case 107 -> 7;
                case 108 -> 18;
                case 109 -> 44;
                case 110 -> 195;
                case 111 -> 80;
                case 112 -> 194;
                case 113 -> 9;
                case 114 -> 32;
                case 115 -> 124;
                case 116 -> 13;
                case 117 -> 187;
                case 118 -> 229;
                case 119 -> 114;
                case 120 -> 20;
                case 121 -> 240;
                case 122 -> 168;
                case 123 -> 214;
                case 124 -> 178;
                case 125 -> 85;
                case 126 -> 14;
                case 127 -> 30;
                case 128 -> 50;
                case 129 -> 203;
                case 130 -> 182;
                case 131 -> 97;
                case 132 -> 176;
                case 133 -> 116;
                case 134 -> 1;
                case 135 -> 89;
                case 136 -> 8;
                case 137 -> 183;
                case 138 -> 223;
                case 139 -> 181;
                case 140 -> 166;
                case 141 -> 238;
                case 142 -> 67;
                case 143 -> 253;
                case 144 -> 48;
                case 145 -> 219;
                case 146 -> 230;
                case 147 -> 82;
                case 148 -> 220;
                case 149 -> 225;
                case 150 -> 138;
                case 151 -> 59;
                case 152 -> 72;
                case 153 -> 158;
                case 154 -> 198;
                case 155 -> 22;
                case 156 -> 130;
                case 157 -> 26;
                case 158 -> 210;
                case 159 -> 119;
                case 160 -> 86;
                case 161 -> 34;
                case 162 -> 83;
                case 163 -> 68;
                case 164 -> 224;
                case 165 -> 254;
                case 166 -> 207;
                case 167 -> 252;
                case 168 -> 179;
                case 169 -> 4;
                case 170 -> 0;
                case 171 -> 196;
                case 172 -> 134;
                case 173 -> 150;
                case 174 -> 129;
                case 175 -> 61;
                case 176 -> 121;
                case 177 -> 74;
                case 178 -> 77;
                case 179 -> 53;
                case 180 -> 235;
                case 181 -> 248;
                case 182 -> 205;
                case 183 -> 184;
                case 184 -> 136;
                case 185 -> 94;
                case 186 -> 131;
                case 187 -> 126;
                case 188 -> 12;
                case 189 -> 245;
                case 190 -> 28;
                case 191 -> 246;
                case 192 -> 51;
                case 193 -> 147;
                case 194 -> 222;
                case 195 -> 35;
                case 196 -> 177;
                case 197 -> 234;
                case 198 -> 142;
                case 199 -> 38;
                case 200 -> 139;
                case 201 -> 213;
                case 202 -> 45;
                case 203 -> 91;
                case 204 -> 143;
                case 205 -> 190;
                case 206 -> 17;
                case 207 -> 93;
                case 208 -> 159;
                case 209 -> 145;
                case 210 -> 165;
                case 211 -> 144;
                case 212 -> 76;
                case 213 -> 122;
                case 214 -> 27;
                case 215 -> 2;
                case 216 -> 191;
                case 217 -> 218;
                case 218 -> 237;
                case 219 -> 209;
                case 220 -> 79;
                case 221 -> 157;
                case 222 -> 43;
                case 223 -> 25;
                case 224 -> 186;
                case 225 -> 180;
                case 226 -> 123;
                case 227 -> 236;
                case 228 -> 170;
                case 229 -> 70;
                case 230 -> 99;
                case 231 -> 103;
                case 232 -> 88;
                case 233 -> 10;
                case 234 -> 175;
                case 235 -> 241;
                case 236 -> 163;
                case 237 -> 40;
                case 238 -> 100;
                case 239 -> 239;
                case 240 -> 5;
                case 241 -> 62;
                case 242 -> 108;
                case 243 -> 167;
                case 244 -> 71;
                case 245 -> 11;
                case 246 -> 15;
                case 247 -> 156;
                case 248 -> 73;
                case 249 -> 164;
                case 250 -> 206;
                case 251 -> 112;
                case 252 -> 84;
                case 253 -> 31;
                case 254 -> 193;
                default -> 96;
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
            McpBurpTool$Builder.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

