/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

import burp.agentic.tool.BurpProduct;
import burp.agentic.tool.Withholding;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class ProductAvailability {
    private final Set<BurpProduct> availableIn;
    private final Map<BurpProduct, Withholding> withheld;
    private static final String[] a;
    private static final String[] b;

    private ProductAvailability(Set<BurpProduct> set, Map<BurpProduct, Withholding> map2) {
        this.availableIn = set;
        this.withheld = map2;
    }

    public static ProductAvailability declare(String string, Set<BurpProduct> set, Map<BurpProduct, Withholding> map2) {
        for (BurpProduct burpProduct : BurpProduct.values()) {
            ProductAvailability.requireExactlyOneDeclaration(string, burpProduct, set.contains((Object)burpProduct), map2.containsKey((Object)burpProduct));
        }
        return new ProductAvailability(Set.copyOf(set), Map.copyOf(map2));
    }

    public boolean isAvailableIn(BurpProduct burpProduct) {
        return this.availableIn.contains((Object)burpProduct);
    }

    public Optional<Withholding> withholdingFrom(BurpProduct burpProduct) {
        return Optional.ofNullable(this.withheld.get((Object)burpProduct));
    }

    private static void requireExactlyOneDeclaration(String string, BurpProduct burpProduct, boolean bl, boolean bl2) {
        block9: {
            block8: {
                try {
                    try {
                        if (!bl || !bl2) break block8;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw ProductAvailability.a(illegalStateException);
                    }
                    throw new IllegalStateException(string + ProductAvailability.a(18042, 15521) + String.valueOf((Object)burpProduct));
                }
                catch (IllegalStateException illegalStateException) {
                    throw ProductAvailability.a(illegalStateException);
                }
            }
            try {
                try {
                    if (bl || bl2) break block9;
                }
                catch (IllegalStateException illegalStateException) {
                    throw ProductAvailability.a(illegalStateException);
                }
                throw new IllegalStateException(string + ProductAvailability.a(18043, -15005) + String.valueOf((Object)burpProduct));
            }
            catch (IllegalStateException illegalStateException) {
                throw ProductAvailability.a(illegalStateException);
            }
        }
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var5 = new String[2];
            var3_1 = 0;
            var2_2 = "\u0019\u0088\u0080\u001b\u0018\u00fd&\u00c4B\u00ff\u000e\u00d6\u00f7\u00fekms\u0019\u001b\u00ae\u00e1\u00da\u00f5\u008aS\u0001\u00feO\u00a1K\u00a4\u00c5\u00afN\u00d8\u0088\u00be\b\u0095\u00e2m\u00fb\u00deV\u00a1\u00f2\u0080\u00d0\u001c:$\u00b6!\u000b\u00fa\u0083o\u00ef\u008e\u00ac\u00d1w\u00cd\\\u00d9/3\u009a\u00b6\u0013oUP\u000e\u0000#\u0088\u00ae\u00b3o\u00aeR\u0085\u00b0\u009d\u00e9\u0010\b\u00cc:\"%\u00cc\u00ee&\u00feX,7[\u00072O\u00b9`\\\u0083\u00c1";
            var4_3 = "\u0019\u0088\u0080\u001b\u0018\u00fd&\u00c4B\u00ff\u000e\u00d6\u00f7\u00fekms\u0019\u001b\u00ae\u00e1\u00da\u00f5\u008aS\u0001\u00feO\u00a1K\u00a4\u00c5\u00afN\u00d8\u0088\u00be\b\u0095\u00e2m\u00fb\u00deV\u00a1\u00f2\u0080\u00d0\u001c:$\u00b6!\u000b\u00fa\u0083o\u00ef\u008e\u00ac\u00d1w\u00cd\\\u00d9/3\u009a\u00b6\u0013oUP\u000e\u0000#\u0088\u00ae\u00b3o\u00aeR\u0085\u00b0\u009d\u00e9\u0010\b\u00cc:\"%\u00cc\u00ee&\u00feX,7[\u00072O\u00b9`\\\u0083\u00c1".length();
            var1_4 = 49;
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
            v4 = 21;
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
                            v11 = 41;
                            break;
                        }
                        case 1: {
                            v11 = 84;
                            break;
                        }
                        case 2: {
                            v11 = 102;
                            break;
                        }
                        case 3: {
                            v11 = 83;
                            break;
                        }
                        case 4: {
                            v11 = 10;
                            break;
                        }
                        case 5: {
                            v11 = 2;
                            break;
                        }
                        default: {
                            v11 = 88;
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
        ProductAvailability.a = var5;
        ProductAvailability.b = new String[2];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x467A) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 118;
                case 1 -> 50;
                case 2 -> 244;
                case 3 -> 163;
                case 4 -> 138;
                case 5 -> 188;
                case 6 -> 75;
                case 7 -> 37;
                case 8 -> 60;
                case 9 -> 248;
                case 10 -> 112;
                case 11 -> 229;
                case 12 -> 74;
                case 13 -> 167;
                case 14 -> 185;
                case 15 -> 32;
                case 16 -> 9;
                case 17 -> 84;
                case 18 -> 99;
                case 19 -> 165;
                case 20 -> 177;
                case 21 -> 80;
                case 22 -> 216;
                case 23 -> 52;
                case 24 -> 43;
                case 25 -> 73;
                case 26 -> 187;
                case 27 -> 69;
                case 28 -> 253;
                case 29 -> 2;
                case 30 -> 70;
                case 31 -> 104;
                case 32 -> 0;
                case 33 -> 3;
                case 34 -> 143;
                case 35 -> 55;
                case 36 -> 110;
                case 37 -> 156;
                case 38 -> 103;
                case 39 -> 18;
                case 40 -> 82;
                case 41 -> 166;
                case 42 -> 129;
                case 43 -> 16;
                case 44 -> 14;
                case 45 -> 251;
                case 46 -> 139;
                case 47 -> 63;
                case 48 -> 212;
                case 49 -> 199;
                case 50 -> 87;
                case 51 -> 249;
                case 52 -> 164;
                case 53 -> 142;
                case 54 -> 38;
                case 55 -> 34;
                case 56 -> 45;
                case 57 -> 210;
                case 58 -> 107;
                case 59 -> 1;
                case 60 -> 61;
                case 61 -> 41;
                case 62 -> 5;
                case 63 -> 54;
                case 64 -> 240;
                case 65 -> 85;
                case 66 -> 100;
                case 67 -> 189;
                case 68 -> 137;
                case 69 -> 151;
                case 70 -> 186;
                case 71 -> 225;
                case 72 -> 101;
                case 73 -> 202;
                case 74 -> 12;
                case 75 -> 95;
                case 76 -> 200;
                case 77 -> 49;
                case 78 -> 230;
                case 79 -> 125;
                case 80 -> 183;
                case 81 -> 102;
                case 82 -> 226;
                case 83 -> 136;
                case 84 -> 237;
                case 85 -> 39;
                case 86 -> 77;
                case 87 -> 81;
                case 88 -> 215;
                case 89 -> 122;
                case 90 -> 148;
                case 91 -> 79;
                case 92 -> 227;
                case 93 -> 98;
                case 94 -> 124;
                case 95 -> 213;
                case 96 -> 231;
                case 97 -> 56;
                case 98 -> 173;
                case 99 -> 68;
                case 100 -> 255;
                case 101 -> 27;
                case 102 -> 15;
                case 103 -> 203;
                case 104 -> 7;
                case 105 -> 59;
                case 106 -> 91;
                case 107 -> 120;
                case 108 -> 252;
                case 109 -> 47;
                case 110 -> 242;
                case 111 -> 206;
                case 112 -> 25;
                case 113 -> 205;
                case 114 -> 20;
                case 115 -> 106;
                case 116 -> 130;
                case 117 -> 192;
                case 118 -> 172;
                case 119 -> 153;
                case 120 -> 33;
                case 121 -> 191;
                case 122 -> 232;
                case 123 -> 64;
                case 124 -> 221;
                case 125 -> 17;
                case 126 -> 19;
                case 127 -> 155;
                case 128 -> 30;
                case 129 -> 158;
                case 130 -> 201;
                case 131 -> 149;
                case 132 -> 161;
                case 133 -> 236;
                case 134 -> 190;
                case 135 -> 10;
                case 136 -> 121;
                case 137 -> 198;
                case 138 -> 140;
                case 139 -> 224;
                case 140 -> 117;
                case 141 -> 57;
                case 142 -> 243;
                case 143 -> 184;
                case 144 -> 48;
                case 145 -> 233;
                case 146 -> 92;
                case 147 -> 157;
                case 148 -> 53;
                case 149 -> 66;
                case 150 -> 28;
                case 151 -> 241;
                case 152 -> 90;
                case 153 -> 6;
                case 154 -> 150;
                case 155 -> 218;
                case 156 -> 160;
                case 157 -> 76;
                case 158 -> 141;
                case 159 -> 175;
                case 160 -> 108;
                case 161 -> 162;
                case 162 -> 46;
                case 163 -> 133;
                case 164 -> 58;
                case 165 -> 51;
                case 166 -> 4;
                case 167 -> 62;
                case 168 -> 135;
                case 169 -> 168;
                case 170 -> 89;
                case 171 -> 176;
                case 172 -> 193;
                case 173 -> 134;
                case 174 -> 234;
                case 175 -> 217;
                case 176 -> 246;
                case 177 -> 128;
                case 178 -> 23;
                case 179 -> 13;
                case 180 -> 211;
                case 181 -> 127;
                case 182 -> 145;
                case 183 -> 126;
                case 184 -> 88;
                case 185 -> 115;
                case 186 -> 197;
                case 187 -> 109;
                case 188 -> 78;
                case 189 -> 222;
                case 190 -> 179;
                case 191 -> 195;
                case 192 -> 223;
                case 193 -> 220;
                case 194 -> 209;
                case 195 -> 152;
                case 196 -> 214;
                case 197 -> 204;
                case 198 -> 8;
                case 199 -> 208;
                case 200 -> 181;
                case 201 -> 97;
                case 202 -> 146;
                case 203 -> 71;
                case 204 -> 228;
                case 205 -> 94;
                case 206 -> 194;
                case 207 -> 170;
                case 208 -> 86;
                case 209 -> 169;
                case 210 -> 21;
                case 211 -> 182;
                case 212 -> 67;
                case 213 -> 174;
                case 214 -> 24;
                case 215 -> 132;
                case 216 -> 35;
                case 217 -> 26;
                case 218 -> 93;
                case 219 -> 111;
                case 220 -> 180;
                case 221 -> 40;
                case 222 -> 29;
                case 223 -> 171;
                case 224 -> 65;
                case 225 -> 42;
                case 226 -> 119;
                case 227 -> 178;
                case 228 -> 219;
                case 229 -> 105;
                case 230 -> 147;
                case 231 -> 44;
                case 232 -> 36;
                case 233 -> 196;
                case 234 -> 238;
                case 235 -> 245;
                case 236 -> 131;
                case 237 -> 154;
                case 238 -> 116;
                case 239 -> 254;
                case 240 -> 144;
                case 241 -> 123;
                case 242 -> 159;
                case 243 -> 83;
                case 244 -> 114;
                case 245 -> 207;
                case 246 -> 113;
                case 247 -> 239;
                case 248 -> 235;
                case 249 -> 11;
                case 250 -> 22;
                case 251 -> 31;
                case 252 -> 72;
                case 253 -> 96;
                case 254 -> 247;
                default -> 250;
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
            ProductAvailability.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

