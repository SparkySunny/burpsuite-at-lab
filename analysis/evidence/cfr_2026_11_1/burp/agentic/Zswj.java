/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.agentic.Zig;
import java.net.URI;
import java.util.Arrays;
import java.util.Base64;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;

public final class Zswj
implements Zig {
    public static final Map<String, List<String>> ZF;
    private static final byte[] Za;
    private final Map<String, List<Ed25519PublicKeyParameters>> ZH;
    private final Supplier<Optional<String>> ZU;
    private static final String[] a;
    private static final String[] b;

    public Zswj(Map<String, List<String>> map2, Supplier<Optional<String>> supplier) {
        this.ZH = map2.entrySet().stream().collect(Collectors.toUnmodifiableMap(Map.Entry::getKey, Zswj::lambda$new$0));
        this.ZU = supplier;
    }

    @Override
    public List<Ed25519PublicKeyParameters> Zj() {
        return this.ZU.get().map(Zswj::ZG).map(this::lambda$keys$0).orElse(List.of());
    }

    private static String ZG(String string) {
        URI uRI = URI.create(string);
        return uRI.getScheme() + Zswj.a(31192, 3401) + uRI.getRawAuthority();
    }

    private static Ed25519PublicKeyParameters Zg(String string) {
        byte[] byArray;
        block7: {
            byArray = Base64.getDecoder().decode(string);
            try {
                block6: {
                    try {
                        try {
                            if (byArray.length != 44 || !Arrays.equals(Arrays.copyOf(byArray, 12), Za)) break block6;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw Zswj.a(illegalArgumentException);
                        }
                        if (Base64.getEncoder().encodeToString(byArray).equals(string)) break block7;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zswj.a(illegalArgumentException);
                    }
                }
                throw new IllegalArgumentException(Zswj.a(31195, -26019));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zswj.a(illegalArgumentException);
            }
        }
        return new Ed25519PublicKeyParameters(byArray, 12);
    }

    private List lambda$keys$0(String string) {
        return this.ZH.getOrDefault(string, List.of());
    }

    private static List lambda$new$0(Map.Entry entry) {
        return ((List)entry.getValue()).stream().map(Zswj::Zg).toList();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[9];
                var3_1 = 0;
                var2_2 = "/\n\u00b0\u00bb\u0094\u0003h\u00ccc\u00b9\u00bev\u00b6\u0087i\u00b0M\u00a1\u0080\u009a\u0090G6\u00e5\u00ecy\u0084\u00ac\u00b5\u00fc_\u00ae\u000f\u00e0\u00e3O\u0019L\u00fa\u0013\u00df\u0013W\u0012\u00aa,`\u00db\u00de]\u009dP\u00c07\u00d2W( \u00be_\u0003P[\u0086\u001f\u001f\u0099+W\u00f3rR\u00b9\u00b0\u00a9o\u00aa\u0010^;\u00ab\u00f4\u00a7\u00ae[~\u00e8\u00c9\u00df(\u00fe;\u0012\u0090T\u00b3<Kz<\u00b5\u0005\u00c2Z\u00f4%\u00bev\u0096\u00af\u009bJ3\u0016\u00c86\u0085\u009d\u00dbm\u00f3\u00ac\u0017\u008e\u0090\u00a5Z\u00b8\u001al|\u00f6b\u00e9om*\u00b1\u00be\u0086$\u00ea\u00ff\u00aa\u00b4n\u00dc\u00e6?\u00a3\u0000D9\u00b8T\u0088\u008d!\u00a9R\u00faf\u00944\tG\u00dd\u009b5\u00d4\u00a7\u00bd\u00f0\u000bp\u00e6B\u00e4\u00ed\u00f9\u00a5lf1Sa\u0000\u009c\u008c\u00bb\u0004:\u0090-\u00dd\u0089p\u00c9\u0095\u00f8JeR(~\u0015\u0012\u00e2\u00d3\u00db\bcCO\u001d+\u00ff`\u001b\u0086}\"\u00c8eD\u0085\n\u00b6\u00ce\u00e7n\u000e\u008by\u00ba\u00d4\u0011\u00b8l]k\u00b5N\u0096L~\u00cc\u0081_\u00e3<\u00f3\u00fd+E\u00e7\u00dc\u00067\u00ae\u00c6\u0007\u0099\u0081z\u008f\u000f\u00aeO!u\u007f\u00c510'o\u00ff\u009f\u008b\u00bb}&\u00d4\u00fb\u00e1\u0092\u000bq1\u00e9:\u00c6\u00f7+\u00c4\u001eo\u0088\u00d6[\u00f1\u00cfA\u001e\u0018\u00fa3,\u00f9\u0082";
                var4_3 = "/\n\u00b0\u00bb\u0094\u0003h\u00ccc\u00b9\u00bev\u00b6\u0087i\u00b0M\u00a1\u0080\u009a\u0090G6\u00e5\u00ecy\u0084\u00ac\u00b5\u00fc_\u00ae\u000f\u00e0\u00e3O\u0019L\u00fa\u0013\u00df\u0013W\u0012\u00aa,`\u00db\u00de]\u009dP\u00c07\u00d2W( \u00be_\u0003P[\u0086\u001f\u001f\u0099+W\u00f3rR\u00b9\u00b0\u00a9o\u00aa\u0010^;\u00ab\u00f4\u00a7\u00ae[~\u00e8\u00c9\u00df(\u00fe;\u0012\u0090T\u00b3<Kz<\u00b5\u0005\u00c2Z\u00f4%\u00bev\u0096\u00af\u009bJ3\u0016\u00c86\u0085\u009d\u00dbm\u00f3\u00ac\u0017\u008e\u0090\u00a5Z\u00b8\u001al|\u00f6b\u00e9om*\u00b1\u00be\u0086$\u00ea\u00ff\u00aa\u00b4n\u00dc\u00e6?\u00a3\u0000D9\u00b8T\u0088\u008d!\u00a9R\u00faf\u00944\tG\u00dd\u009b5\u00d4\u00a7\u00bd\u00f0\u000bp\u00e6B\u00e4\u00ed\u00f9\u00a5lf1Sa\u0000\u009c\u008c\u00bb\u0004:\u0090-\u00dd\u0089p\u00c9\u0095\u00f8JeR(~\u0015\u0012\u00e2\u00d3\u00db\bcCO\u001d+\u00ff`\u001b\u0086}\"\u00c8eD\u0085\n\u00b6\u00ce\u00e7n\u000e\u008by\u00ba\u00d4\u0011\u00b8l]k\u00b5N\u0096L~\u00cc\u0081_\u00e3<\u00f3\u00fd+E\u00e7\u00dc\u00067\u00ae\u00c6\u0007\u0099\u0081z\u008f\u000f\u00aeO!u\u007f\u00c510'o\u00ff\u009f\u008b\u00bb}&\u00d4\u00fb\u00e1\u0092\u000bq1\u00e9:\u00c6\u00f7+\u00c4\u001eo\u0088\u00d6[\u00f1\u00cfA\u001e\u0018\u00fa3,\u00f9\u0082".length();
                var1_4 = 60;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 71;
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
                    var2_2 = "GXcc\u00e3\u00d0\u00a3\u009f\u00c8\u00cdFy\u00b8{\u008ek\u0004\u00ae\u00b6\u0089\u00d0V+L}\u00c8\u000f\u00d7\u00bbLT\u00ec\u0093\u00f0\u00b4\\]\u00feX}\u001e\u00dc\u00f3@`\u00e6\u00fck\u00ff\u00ce\u0012`N\u00f3\u00d6\u00c6\u0089\u0018\u00bb\u0017\u008aW\u0010o\u008a9D\u0018l\u00c6q\u0002\u00bbH*H\u00a2\u00f4\u00bd-\u00e0\u0018";
                    var4_3 = "GXcc\u00e3\u00d0\u00a3\u009f\u00c8\u00cdFy\u00b8{\u008ek\u0004\u00ae\u00b6\u0089\u00d0V+L}\u00c8\u000f\u00d7\u00bbLT\u00ec\u0093\u00f0\u00b4\\]\u00feX}\u001e\u00dc\u00f3@`\u00e6\u00fck\u00ff\u00ce\u0012`N\u00f3\u00d6\u00c6\u0089\u0018\u00bb\u0017\u008aW\u0010o\u008a9D\u0018l\u00c6q\u0002\u00bbH*H\u00a2\u00f4\u00bd-\u00e0\u0018".length();
                    var1_4 = 57;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 46;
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
                            v15 = 114;
                            break;
                        }
                        case 1: {
                            v15 = 16;
                            break;
                        }
                        case 2: {
                            v15 = 63;
                            break;
                        }
                        case 3: {
                            v15 = 11;
                            break;
                        }
                        case 4: {
                            v15 = 10;
                            break;
                        }
                        case 5: {
                            v15 = 114;
                            break;
                        }
                        default: {
                            v15 = 71;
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
        Zswj.a = var5;
        Zswj.b = new String[9];
        Zswj.ZF = Map.of(Zswj.a(31198, 6265), List.of(Zswj.a(31193, 828)), Zswj.a(31196, 30261), List.of(Zswj.a(31199, -13202)), Zswj.a(31197, 2701), List.of(Zswj.a(31194, -20620)));
        Zswj.Za = HexFormat.of().parseHex(Zswj.a(31185, 2757));
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x79D9) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 244;
                case 1 -> 140;
                case 2 -> 189;
                case 3 -> 248;
                case 4 -> 81;
                case 5 -> 178;
                case 6 -> 201;
                case 7 -> 132;
                case 8 -> 60;
                case 9 -> 59;
                case 10 -> 115;
                case 11 -> 175;
                case 12 -> 87;
                case 13 -> 216;
                case 14 -> 110;
                case 15 -> 247;
                case 16 -> 185;
                case 17 -> 148;
                case 18 -> 182;
                case 19 -> 25;
                case 20 -> 134;
                case 21 -> 160;
                case 22 -> 15;
                case 23 -> 109;
                case 24 -> 235;
                case 25 -> 215;
                case 26 -> 229;
                case 27 -> 6;
                case 28 -> 21;
                case 29 -> 119;
                case 30 -> 219;
                case 31 -> 209;
                case 32 -> 26;
                case 33 -> 43;
                case 34 -> 184;
                case 35 -> 90;
                case 36 -> 207;
                case 37 -> 168;
                case 38 -> 210;
                case 39 -> 246;
                case 40 -> 129;
                case 41 -> 2;
                case 42 -> 250;
                case 43 -> 52;
                case 44 -> 106;
                case 45 -> 38;
                case 46 -> 193;
                case 47 -> 183;
                case 48 -> 230;
                case 49 -> 191;
                case 50 -> 214;
                case 51 -> 22;
                case 52 -> 139;
                case 53 -> 142;
                case 54 -> 50;
                case 55 -> 149;
                case 56 -> 177;
                case 57 -> 254;
                case 58 -> 91;
                case 59 -> 222;
                case 60 -> 232;
                case 61 -> 170;
                case 62 -> 145;
                case 63 -> 202;
                case 64 -> 236;
                case 65 -> 100;
                case 66 -> 80;
                case 67 -> 41;
                case 68 -> 35;
                case 69 -> 155;
                case 70 -> 54;
                case 71 -> 212;
                case 72 -> 239;
                case 73 -> 86;
                case 74 -> 39;
                case 75 -> 71;
                case 76 -> 137;
                case 77 -> 187;
                case 78 -> 57;
                case 79 -> 68;
                case 80 -> 85;
                case 81 -> 213;
                case 82 -> 206;
                case 83 -> 19;
                case 84 -> 186;
                case 85 -> 211;
                case 86 -> 20;
                case 87 -> 53;
                case 88 -> 224;
                case 89 -> 188;
                case 90 -> 128;
                case 91 -> 171;
                case 92 -> 1;
                case 93 -> 196;
                case 94 -> 249;
                case 95 -> 133;
                case 96 -> 10;
                case 97 -> 23;
                case 98 -> 194;
                case 99 -> 73;
                case 100 -> 204;
                case 101 -> 234;
                case 102 -> 217;
                case 103 -> 51;
                case 104 -> 94;
                case 105 -> 17;
                case 106 -> 130;
                case 107 -> 144;
                case 108 -> 174;
                case 109 -> 125;
                case 110 -> 82;
                case 111 -> 95;
                case 112 -> 126;
                case 113 -> 66;
                case 114 -> 4;
                case 115 -> 36;
                case 116 -> 237;
                case 117 -> 56;
                case 118 -> 164;
                case 119 -> 245;
                case 120 -> 242;
                case 121 -> 118;
                case 122 -> 127;
                case 123 -> 44;
                case 124 -> 240;
                case 125 -> 218;
                case 126 -> 65;
                case 127 -> 122;
                case 128 -> 3;
                case 129 -> 55;
                case 130 -> 173;
                case 131 -> 192;
                case 132 -> 37;
                case 133 -> 117;
                case 134 -> 120;
                case 135 -> 231;
                case 136 -> 78;
                case 137 -> 84;
                case 138 -> 18;
                case 139 -> 108;
                case 140 -> 102;
                case 141 -> 226;
                case 142 -> 49;
                case 143 -> 208;
                case 144 -> 143;
                case 145 -> 64;
                case 146 -> 79;
                case 147 -> 123;
                case 148 -> 152;
                case 149 -> 233;
                case 150 -> 27;
                case 151 -> 156;
                case 152 -> 8;
                case 153 -> 77;
                case 154 -> 76;
                case 155 -> 114;
                case 156 -> 153;
                case 157 -> 40;
                case 158 -> 166;
                case 159 -> 75;
                case 160 -> 63;
                case 161 -> 42;
                case 162 -> 200;
                case 163 -> 74;
                case 164 -> 154;
                case 165 -> 104;
                case 166 -> 111;
                case 167 -> 223;
                case 168 -> 138;
                case 169 -> 221;
                case 170 -> 136;
                case 171 -> 124;
                case 172 -> 34;
                case 173 -> 99;
                case 174 -> 45;
                case 175 -> 29;
                case 176 -> 16;
                case 177 -> 83;
                case 178 -> 131;
                case 179 -> 89;
                case 180 -> 67;
                case 181 -> 165;
                case 182 -> 157;
                case 183 -> 167;
                case 184 -> 24;
                case 185 -> 225;
                case 186 -> 252;
                case 187 -> 48;
                case 188 -> 176;
                case 189 -> 58;
                case 190 -> 69;
                case 191 -> 112;
                case 192 -> 161;
                case 193 -> 203;
                case 194 -> 70;
                case 195 -> 172;
                case 196 -> 179;
                case 197 -> 92;
                case 198 -> 227;
                case 199 -> 97;
                case 200 -> 243;
                case 201 -> 31;
                case 202 -> 251;
                case 203 -> 105;
                case 204 -> 158;
                case 205 -> 205;
                case 206 -> 253;
                case 207 -> 9;
                case 208 -> 113;
                case 209 -> 47;
                case 210 -> 88;
                case 211 -> 98;
                case 212 -> 93;
                case 213 -> 197;
                case 214 -> 61;
                case 215 -> 12;
                case 216 -> 11;
                case 217 -> 121;
                case 218 -> 255;
                case 219 -> 163;
                case 220 -> 180;
                case 221 -> 5;
                case 222 -> 103;
                case 223 -> 14;
                case 224 -> 13;
                case 225 -> 220;
                case 226 -> 101;
                case 227 -> 96;
                case 228 -> 228;
                case 229 -> 238;
                case 230 -> 72;
                case 231 -> 241;
                case 232 -> 62;
                case 233 -> 199;
                case 234 -> 28;
                case 235 -> 190;
                case 236 -> 30;
                case 237 -> 151;
                case 238 -> 135;
                case 239 -> 159;
                case 240 -> 146;
                case 241 -> 147;
                case 242 -> 198;
                case 243 -> 162;
                case 244 -> 150;
                case 245 -> 32;
                case 246 -> 46;
                case 247 -> 141;
                case 248 -> 181;
                case 249 -> 33;
                case 250 -> 7;
                case 251 -> 169;
                case 252 -> 195;
                case 253 -> 107;
                case 254 -> 0;
                default -> 116;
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
            Zswj.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

