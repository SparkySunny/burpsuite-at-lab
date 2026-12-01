/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zrqz;
import burp.agentic.Zb;
import burp.agentic.Zc2;
import burp.agentic.Zm;
import burp.agentic.Zoo;
import burp.agentic.Zqs;
import burp.agentic.Zr3;
import burp.agentic.Zs66;
import burp.ai.sdk.mcp.network.McpNetworkProvider;
import burp.ai.sdk.mcp.network.PostResponse;
import java.time.Duration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalLong;
import java.util.function.Function;
import java.util.function.Supplier;
import net.portswigger.Zi9;
import net.portswigger.Zkf;
import net.portswigger.Zwte;
import net.portswigger.Zza;

public class Zs6r
implements Zr3 {
    private static final Duration ZE;
    private final McpNetworkProvider ZH;
    private final Supplier<String> ZX;
    private final Supplier<Map<String, String>> Zg;
    private final Function<String, String> ZJ;
    private final Zm ZM;
    private final Duration Zh;
    private static String[] ZN;
    private static final String[] b;
    private static final String[] c;

    public Zs6r(McpNetworkProvider mcpNetworkProvider, Supplier<String> supplier, Supplier<Map<String, String>> supplier2, Function<String, String> function) {
        this(mcpNetworkProvider, supplier, supplier2, function, Zm.Zh);
    }

    public Zs6r(McpNetworkProvider mcpNetworkProvider, Supplier<String> supplier, Supplier<Map<String, String>> supplier2, Function<String, String> function, Zm zm) {
        this(mcpNetworkProvider, supplier, supplier2, function, zm, ZE);
    }

    Zs6r(McpNetworkProvider mcpNetworkProvider, Supplier<String> supplier, Supplier<Map<String, String>> supplier2, Function<String, String> function, Zm zm, Duration duration) {
        this.ZH = mcpNetworkProvider;
        this.ZX = supplier;
        this.Zg = supplier2;
        this.ZJ = function;
        this.ZM = zm;
        this.Zh = duration;
    }

    @Override
    public Zb ZQ(String string, Zqs zqs) {
        return this.Zl(Zs6r.ZN(string), zqs.Zt(), Map.of());
    }

    @Override
    public Zb Zz(String string, String string2, Zc2 zc2) {
        return this.Zl(Zs6r.ZN(string) + "/" + string2 + Zs6r.a(-25060, -18499), zc2.Zb(), this.Zn(string));
    }

    @Override
    public Zb Zs(String string, String string2, String string3, List<Zs66> list) {
        Zb zb;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        String[] stringArray = Zs6r.Zj();
        try {
            linkedHashMap.put(Zs6r.a(-25067, 6162), list.stream().map(Zs66::Zz).toList());
            if (string3 != null) {
                linkedHashMap.put(Zs6r.a(-25057, -13562), string3);
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zs6r.a(runtimeException);
        }
        try {
            zb = this.Zl(Zs6r.ZN(string) + "/" + string2 + Zs6r.a(-25065, 13516), Zoo.ZJ(linkedHashMap), this.Zn(string));
            if (stringArray == null) {
                Zrqz.ZU(new int[5]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zs6r.a(runtimeException);
        }
        return zb;
    }

    static String ZN(String string) {
        return Zs6r.a(-25059, 22536) + string + Zs6r.a(-25062, -4972);
    }

    private Map<String, String> Zn(String string) {
        Map<String, String> map2;
        block5: {
            String string2;
            block4: {
                string2 = this.ZJ.apply(string);
                try {
                    try {
                        if (string2 != null && !string2.isBlank()) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zs6r.a(runtimeException);
                    }
                    map2 = Map.of();
                    break block5;
                }
                catch (RuntimeException runtimeException) {
                    throw Zs6r.a(runtimeException);
                }
            }
            map2 = Map.of(Zs6r.a(-25064, -31310), string2);
        }
        return map2;
    }

    private Zb Zl(String string, String string2, Map<String, String> map2) {
        String string3;
        block4: {
            string3 = this.ZX.get();
            try {
                try {
                    if (string3 != null && !string3.isBlank()) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw Zs6r.a(runtimeException);
                }
                return new Zb(0);
            }
            catch (RuntimeException runtimeException) {
                throw Zs6r.a(runtimeException);
            }
        }
        Zb zb = this.Zp(string3 + string, string2, map2);
        this.ZM.ZQ(zb.ZN8());
        return zb;
    }

    private Zb Zp(String string, String string2, Map<String, String> map2) {
        try {
            HashMap<String, String> hashMap = new HashMap<String, String>(this.Zg.get());
            hashMap.putAll(map2);
            PostResponse postResponse = this.ZH.sendPost(string, string2, hashMap).block(this.Zh);
            if (postResponse == null) {
                return new Zb(0);
            }
            return new Zb(postResponse.statusCode(), Zs6r.Za(postResponse.headers()), Zs6r.Z_(postResponse.statusCode(), postResponse.body()));
        }
        catch (RuntimeException runtimeException) {
            Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
            return new Zb(0);
        }
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static OptionalLong Za(Map<String, String> map2) {
        String string;
        block8: {
            string = map2.entrySet().stream().filter(Zs6r::lambda$retryAfterSeconds$0).map(Map.Entry::getValue).findFirst().orElse(null);
            if (string == null) return OptionalLong.empty();
            try {
                if (!string.isBlank()) break block8;
                return OptionalLong.empty();
                catch (NumberFormatException numberFormatException) {
                    throw Zs6r.a(numberFormatException);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw Zs6r.a(numberFormatException);
            }
        }
        try {
            OptionalLong optionalLong;
            long l = Long.parseLong(string.strip());
            try {
                optionalLong = l > 0L ? OptionalLong.of(l) : OptionalLong.empty();
            }
            catch (NumberFormatException numberFormatException) {
                throw Zs6r.a(numberFormatException);
            }
            return optionalLong;
        }
        catch (NumberFormatException numberFormatException) {
            Zwte.ZQ(numberFormatException, Zkf.IGNORED);
            return OptionalLong.empty();
        }
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean Z_(int n, String string) {
        block12: {
            block13: {
                if (n != 409) return false;
                break block13;
                catch (RuntimeException runtimeException) {
                    throw Zs6r.a(runtimeException);
                }
            }
            if (string == null) return false;
            try {
                if (!string.isBlank()) break block12;
                return false;
                catch (RuntimeException runtimeException) {
                    throw Zs6r.a(runtimeException);
                }
            }
            catch (RuntimeException runtimeException) {
                throw Zs6r.a(runtimeException);
            }
        }
        try {
            Zi9 zi9 = Zza.ZR(string).ZE(Zs6r.a(-25058, 2599)).ZE(Zs6r.a(-25066, -8332));
            if (!zi9.Zs()) return false;
            try {
                block14: {
                    break block14;
                    catch (RuntimeException runtimeException) {
                        throw Zs6r.a(runtimeException);
                    }
                }
                if (!Zs6r.a(-25061, -9030).equals(zi9.ZR())) return false;
                return true;
            }
            catch (RuntimeException runtimeException) {
                throw Zs6r.a(runtimeException);
            }
        }
        catch (RuntimeException runtimeException) {
            Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
            return false;
        }
    }

    private static boolean lambda$retryAfterSeconds$0(Map.Entry entry) {
        return ((String)entry.getKey()).equalsIgnoreCase(Zs6r.a(-25063, -21415));
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[11];
                var3_1 = 0;
                var2_2 = "\u00da\u00c0\u00f8`\u0005\u00e7\u00cbq\u00bc\u0097\u0011x\u001a\u0083\u00f1\u00d6\u00a9 \u0002\u009c\u00d9kv\u00bc\u00bd\u001d\u00ba\u0019\u0007\u00ea\u0011\u00c4\u00fb\u00d3\u00ab\u00d4\u001d\u00ac\u0082\u00c64\u00e1\u00b3\b\u0010V\u0014\u00cd[\u00e5\u00af\u00fdG1\u00f7*\u00e9\u00dfq\u00a2\n\u00d6\u008c\u00d4\u00ec\u00a0\u0006\u00ddb&S\u0015\u00a1\u000b\u00f6N\u0084\u00e4\u00e4(\u008aK\u00b0\u0090\b\u001d\u00a5\u00fb\u00aa\u001f\u00ed\u00cb\u00c8'\u00c6<\u00b7\u0094-n}\u009a\u0088\u00fa\u0007\u00be\u00e8\u009cu\u0087\b\u00e0M\u00fc\u00cf\u0007j\u0014\u00c7\u00b8\u00d9\u000f\u00ea";
                var4_3 = "\u00da\u00c0\u00f8`\u0005\u00e7\u00cbq\u00bc\u0097\u0011x\u001a\u0083\u00f1\u00d6\u00a9 \u0002\u009c\u00d9kv\u00bc\u00bd\u001d\u00ba\u0019\u0007\u00ea\u0011\u00c4\u00fb\u00d3\u00ab\u00d4\u001d\u00ac\u0082\u00c64\u00e1\u00b3\b\u0010V\u0014\u00cd[\u00e5\u00af\u00fdG1\u00f7*\u00e9\u00dfq\u00a2\n\u00d6\u008c\u00d4\u00ec\u00a0\u0006\u00ddb&S\u0015\u00a1\u000b\u00f6N\u0084\u00e4\u00e4(\u008aK\u00b0\u0090\b\u001d\u00a5\u00fb\u00aa\u001f\u00ed\u00cb\u00c8'\u00c6<\u00b7\u0094-n}\u009a\u0088\u00fa\u0007\u00be\u00e8\u009cu\u0087\b\u00e0M\u00fc\u00cf\u0007j\u0014\u00c7\u00b8\u00d9\u000f\u00ea".length();
                var1_4 = 4;
                Zs6r.Zv(new String[5]);
                var0_5 = -1;
lbl8:
                // 2 sources

                while (true) {
                    v0 = 97;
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
                    var2_2 = "9\u001c\u00c4L\u0006\u0090\u00d96\u00c52s";
                    var4_3 = "9\u001c\u00c4L\u0006\u0090\u00d96\u00c52s".length();
                    var1_4 = 4;
                    var0_5 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v0 = 124;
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
                            v15 = 33;
                            break;
                        }
                        case 1: {
                            v15 = 125;
                            break;
                        }
                        case 2: {
                            v15 = 95;
                            break;
                        }
                        case 3: {
                            v15 = 116;
                            break;
                        }
                        case 4: {
                            v15 = 81;
                            break;
                        }
                        case 5: {
                            v15 = 102;
                            break;
                        }
                        default: {
                            v15 = 102;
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
        Zs6r.b = var5;
        Zs6r.c = new String[11];
        Zs6r.ZE = Duration.ofSeconds(60L);
    }

    public static void Zv(String[] stringArray) {
        ZN = stringArray;
    }

    public static String[] Zj() {
        return ZN;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFF9E1F) & 0xFFFF;
        if (c[n3] == null) {
            int n4;
            char[] cArray = b[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 239;
                case 1 -> 169;
                case 2 -> 197;
                case 3 -> 240;
                case 4 -> 163;
                case 5 -> 247;
                case 6 -> 230;
                case 7 -> 10;
                case 8 -> 3;
                case 9 -> 158;
                case 10 -> 138;
                case 11 -> 153;
                case 12 -> 110;
                case 13 -> 184;
                case 14 -> 20;
                case 15 -> 156;
                case 16 -> 94;
                case 17 -> 171;
                case 18 -> 130;
                case 19 -> 225;
                case 20 -> 249;
                case 21 -> 195;
                case 22 -> 149;
                case 23 -> 244;
                case 24 -> 136;
                case 25 -> 112;
                case 26 -> 233;
                case 27 -> 71;
                case 28 -> 4;
                case 29 -> 231;
                case 30 -> 223;
                case 31 -> 19;
                case 32 -> 147;
                case 33 -> 40;
                case 34 -> 123;
                case 35 -> 33;
                case 36 -> 76;
                case 37 -> 245;
                case 38 -> 97;
                case 39 -> 113;
                case 40 -> 41;
                case 41 -> 91;
                case 42 -> 199;
                case 43 -> 26;
                case 44 -> 215;
                case 45 -> 14;
                case 46 -> 222;
                case 47 -> 236;
                case 48 -> 114;
                case 49 -> 50;
                case 50 -> 214;
                case 51 -> 191;
                case 52 -> 70;
                case 53 -> 83;
                case 54 -> 217;
                case 55 -> 78;
                case 56 -> 241;
                case 57 -> 85;
                case 58 -> 134;
                case 59 -> 105;
                case 60 -> 18;
                case 61 -> 27;
                case 62 -> 9;
                case 63 -> 238;
                case 64 -> 99;
                case 65 -> 208;
                case 66 -> 23;
                case 67 -> 139;
                case 68 -> 127;
                case 69 -> 219;
                case 70 -> 175;
                case 71 -> 2;
                case 72 -> 31;
                case 73 -> 246;
                case 74 -> 21;
                case 75 -> 181;
                case 76 -> 140;
                case 77 -> 51;
                case 78 -> 251;
                case 79 -> 182;
                case 80 -> 205;
                case 81 -> 150;
                case 82 -> 131;
                case 83 -> 107;
                case 84 -> 82;
                case 85 -> 210;
                case 86 -> 121;
                case 87 -> 172;
                case 88 -> 192;
                case 89 -> 200;
                case 90 -> 86;
                case 91 -> 62;
                case 92 -> 196;
                case 93 -> 38;
                case 94 -> 154;
                case 95 -> 185;
                case 96 -> 87;
                case 97 -> 45;
                case 98 -> 165;
                case 99 -> 100;
                case 100 -> 109;
                case 101 -> 126;
                case 102 -> 73;
                case 103 -> 46;
                case 104 -> 143;
                case 105 -> 103;
                case 106 -> 188;
                case 107 -> 137;
                case 108 -> 80;
                case 109 -> 186;
                case 110 -> 252;
                case 111 -> 95;
                case 112 -> 104;
                case 113 -> 60;
                case 114 -> 243;
                case 115 -> 159;
                case 116 -> 122;
                case 117 -> 98;
                case 118 -> 84;
                case 119 -> 68;
                case 120 -> 16;
                case 121 -> 42;
                case 122 -> 36;
                case 123 -> 72;
                case 124 -> 227;
                case 125 -> 135;
                case 126 -> 179;
                case 127 -> 189;
                case 128 -> 29;
                case 129 -> 144;
                case 130 -> 204;
                case 131 -> 228;
                case 132 -> 183;
                case 133 -> 234;
                case 134 -> 221;
                case 135 -> 93;
                case 136 -> 250;
                case 137 -> 148;
                case 138 -> 162;
                case 139 -> 64;
                case 140 -> 212;
                case 141 -> 220;
                case 142 -> 232;
                case 143 -> 237;
                case 144 -> 124;
                case 145 -> 22;
                case 146 -> 30;
                case 147 -> 15;
                case 148 -> 96;
                case 149 -> 224;
                case 150 -> 37;
                case 151 -> 142;
                case 152 -> 213;
                case 153 -> 180;
                case 154 -> 24;
                case 155 -> 89;
                case 156 -> 6;
                case 157 -> 226;
                case 158 -> 168;
                case 159 -> 7;
                case 160 -> 25;
                case 161 -> 206;
                case 162 -> 194;
                case 163 -> 35;
                case 164 -> 152;
                case 165 -> 174;
                case 166 -> 53;
                case 167 -> 101;
                case 168 -> 17;
                case 169 -> 116;
                case 170 -> 56;
                case 171 -> 133;
                case 172 -> 203;
                case 173 -> 5;
                case 174 -> 248;
                case 175 -> 129;
                case 176 -> 65;
                case 177 -> 125;
                case 178 -> 164;
                case 179 -> 8;
                case 180 -> 216;
                case 181 -> 235;
                case 182 -> 117;
                case 183 -> 254;
                case 184 -> 167;
                case 185 -> 54;
                case 186 -> 202;
                case 187 -> 58;
                case 188 -> 43;
                case 189 -> 63;
                case 190 -> 90;
                case 191 -> 187;
                case 192 -> 0;
                case 193 -> 193;
                case 194 -> 173;
                case 195 -> 118;
                case 196 -> 66;
                case 197 -> 132;
                case 198 -> 32;
                case 199 -> 69;
                case 200 -> 47;
                case 201 -> 92;
                case 202 -> 141;
                case 203 -> 111;
                case 204 -> 151;
                case 205 -> 106;
                case 206 -> 176;
                case 207 -> 59;
                case 208 -> 77;
                case 209 -> 81;
                case 210 -> 145;
                case 211 -> 120;
                case 212 -> 146;
                case 213 -> 102;
                case 214 -> 209;
                case 215 -> 128;
                case 216 -> 12;
                case 217 -> 207;
                case 218 -> 161;
                case 219 -> 190;
                case 220 -> 74;
                case 221 -> 211;
                case 222 -> 79;
                case 223 -> 39;
                case 224 -> 57;
                case 225 -> 119;
                case 226 -> 242;
                case 227 -> 44;
                case 228 -> 218;
                case 229 -> 253;
                case 230 -> 160;
                case 231 -> 55;
                case 232 -> 178;
                case 233 -> 75;
                case 234 -> 52;
                case 235 -> 201;
                case 236 -> 11;
                case 237 -> 108;
                case 238 -> 88;
                case 239 -> 49;
                case 240 -> 1;
                case 241 -> 157;
                case 242 -> 255;
                case 243 -> 166;
                case 244 -> 115;
                case 245 -> 28;
                case 246 -> 34;
                case 247 -> 61;
                case 248 -> 177;
                case 249 -> 170;
                case 250 -> 198;
                case 251 -> 48;
                case 252 -> 13;
                case 253 -> 67;
                case 254 -> 229;
                default -> 155;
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
            Zs6r.c[n3] = new String(cArray).intern();
        }
        return c[n3];
    }
}

