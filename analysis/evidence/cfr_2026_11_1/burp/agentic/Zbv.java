/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.agentic.Zhz;
import burp.agentic.Zp9;
import burp.ai.sdk.mcp.HandoverLifecycleEvent;
import burp.ai.sdk.mcp.HandoverTelemetrySink;
import burp.ai.sdk.mcp.network.McpNetworkProvider;
import java.time.Duration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import net.portswigger.Zkf;
import net.portswigger.Zwte;
import tools.jackson.databind.json.JsonMapper;

public final class Zbv
implements HandoverTelemetrySink {
    private final McpNetworkProvider Zv;
    private final Zhz ZP;
    private final JsonMapper ZN;
    private final Zp9 Zi;
    private final AtomicReference<Supplier<String>> ZE = new AtomicReference();
    private static final String[] a;
    private static final String[] b;

    public Zbv(McpNetworkProvider mcpNetworkProvider, Zhz zhz, JsonMapper jsonMapper, Zp9 zp9) {
        this.Zv = Objects.requireNonNull(mcpNetworkProvider, Zbv.a(7810, -11860));
        this.ZP = Objects.requireNonNull(zhz, Zbv.a(7821, 22180));
        this.ZN = Objects.requireNonNull(jsonMapper, Zbv.a(7819, 13945));
        this.Zi = Objects.requireNonNull(zp9, Zbv.a(7822, 6992));
    }

    public void Zg(Supplier<String> supplier) {
        this.ZE.set(Objects.requireNonNull(supplier, Zbv.a(7812, 22086)));
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void accept(HandoverLifecycleEvent var1_1) {
        block17: {
            try {
                block19: {
                    block18: {
                        block22: {
                            block21: {
                                block16: {
                                    try {
                                        v0 = this.ZE.get() == null ? null : this.ZE.get().get();
                                    }
                                    catch (RuntimeException v1) {
                                        throw Zbv.a(v1);
                                    }
                                    var2_2 = v0;
                                    if (var2_2 == null) ** GOTO lbl14
                                    try {
                                        block20: {
                                            if (!var2_2.isBlank()) break block16;
                                            break block20;
                                            catch (RuntimeException v2) {
                                                throw Zbv.a(v2);
                                            }
                                        }
                                        throw new IllegalStateException(Zbv.a(7811, -8681));
                                    }
                                    catch (RuntimeException v3) {
                                        throw Zbv.a(v3);
                                    }
                                }
                                var3_4 = new HashMap<String, String>(this.ZP.Zj2().get());
                                var4_5 = this.Zv.sendPost(this.Zc(var2_2), this.ZN.writeValueAsString(Zbv.ZE(var1_1)), var3_4).block(Duration.ofSeconds(5L));
                                if (var4_5 == null) ** GOTO lbl34
                                if (var4_5.statusCode() < 200) ** GOTO lbl34
                                break block21;
                                catch (RuntimeException v4) {
                                    throw Zbv.a(v4);
                                }
                            }
                            if (var4_5.statusCode() < 300) break block17;
                            break block22;
                            catch (RuntimeException v5) {
                                throw Zbv.a(v5);
                            }
                        }
                        try {
                            block23: {
                                v6 = v7;
                                v8 = v7;
                                if (var4_5 != null) break block18;
                                break block23;
                                catch (RuntimeException v9) {
                                    throw Zbv.a(v9);
                                }
                            }
                            v10 = Zbv.a(7808, -6728);
                            break block19;
                        }
                        catch (RuntimeException v11) {
                            throw Zbv.a(v11);
                        }
                    }
                    v10 = var4_5.statusCode();
                }
                v6(Zbv.a(7809, 31776) + String.valueOf(v10));
                throw v8;
            }
            catch (RuntimeException var2_3) {
                Zwte.ZQ(var2_3, Zkf.COMMON_RUNTIME_FAILURE);
                this.Zi.ZJ(new HandoverLifecycleEvent(HandoverLifecycleEvent.Phase.FALLBACK, HandoverLifecycleEvent.Outcome.FAILED, HandoverLifecycleEvent.Reason.UNKNOWN, var1_1.elapsed(), null));
                throw var2_3;
            }
        }
    }

    private String Zc(String string) {
        return this.ZP.ZjN() + Zbv.a(7818, 12028) + string + Zbv.a(7823, -24567);
    }

    private static Map<String, Object> ZE(HandoverLifecycleEvent handoverLifecycleEvent) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        try {
            hashMap.put(Zbv.a(7814, -23194), handoverLifecycleEvent.phase().name().toLowerCase(Locale.ROOT));
            hashMap.put(Zbv.a(7816, 24827), handoverLifecycleEvent.outcome().name().toLowerCase(Locale.ROOT));
            hashMap.put(Zbv.a(7815, -24182), handoverLifecycleEvent.reason().name().toLowerCase(Locale.ROOT));
            hashMap.put(Zbv.a(7820, -6247), Math.min(300000L, handoverLifecycleEvent.elapsed().toMillis()));
            if (handoverLifecycleEvent.correlationId() != null) {
                hashMap.put(Zbv.a(7813, 6897), handoverLifecycleEvent.correlationId());
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Zbv.a(illegalStateException);
        }
        return hashMap;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[15];
                var3_1 = 0;
                var2_2 = ")5\u00ca\u00e5c\u0006\u00f1\u00bf \u00d8\u00a19\bP\b$?\u0011\u00a1\u009d\u0087\u000e\u0019p\u001dk}l<\u009d\u00e8e\u00a2\u00f6\u00cf5\u0007\br\u0095e\u00a0\u0016\u00c62!\u00a8\u00d3\u008b\u00cfe\u00c9\u0000\u00be\u00dd\u00a5\u00f6\f\u00adEhG\u0014\u00c3g\u00f8\u00eaH \u00d9\u0095\u0007\u00fa.\u0097e \u00123\u00f5\u00c2m\u00b1s\u00d0\u00d3\u00e7?\n\u00c2A\u00f5\u00dbO\u00be\u000b\u00ba\u00a6\u0097\u00b14(\u0004\u00f2\u00db\u00ec(\"}\u00d1X\u00a4\u00ba\u0088\u00eb\u00b5\u00ffE\u0006\u0015\u00fbXG\u0001=\u0019\u00ac\u00de\u001a\u00e5\u008b\u00e3\u00c0\u00ba\u001f\u00c0\"\u00eem\u00d6\u00d9C\u000b\u00df\u00d71L\u0082<\u00bb\u00f4HD\u00ab\u00115AF:n\u00dfF\u0012\u00b9knFb_\u001f\u001dp\n\t\u001c\u00ca\u0087\u00e0\u00ba^D\u0005\f\u0006\u00be\"\u00f55\u00f3:\r\u0098H\u00f5\u00fd\u00d5(A=\u0005q\u001fX>";
                var4_3 = ")5\u00ca\u00e5c\u0006\u00f1\u00bf \u00d8\u00a19\bP\b$?\u0011\u00a1\u009d\u0087\u000e\u0019p\u001dk}l<\u009d\u00e8e\u00a2\u00f6\u00cf5\u0007\br\u0095e\u00a0\u0016\u00c62!\u00a8\u00d3\u008b\u00cfe\u00c9\u0000\u00be\u00dd\u00a5\u00f6\f\u00adEhG\u0014\u00c3g\u00f8\u00eaH \u00d9\u0095\u0007\u00fa.\u0097e \u00123\u00f5\u00c2m\u00b1s\u00d0\u00d3\u00e7?\n\u00c2A\u00f5\u00dbO\u00be\u000b\u00ba\u00a6\u0097\u00b14(\u0004\u00f2\u00db\u00ec(\"}\u00d1X\u00a4\u00ba\u0088\u00eb\u00b5\u00ffE\u0006\u0015\u00fbXG\u0001=\u0019\u00ac\u00de\u001a\u00e5\u008b\u00e3\u00c0\u00ba\u001f\u00c0\"\u00eem\u00d6\u00d9C\u000b\u00df\u00d71L\u0082<\u00bb\u00f4HD\u00ab\u00115AF:n\u00dfF\u0012\u00b9knFb_\u001f\u001dp\n\t\u001c\u00ca\u0087\u00e0\u00ba^D\u0005\f\u0006\u00be\"\u00f55\u00f3:\r\u0098H\u00f5\u00fd\u00d5(A=\u0005q\u001fX>".length();
                var1_4 = 5;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 57;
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
                    var2_2 = "./\u00b4\u00cf\u0088&\u0007)\u0098\u0012\u00bc\u00d2&\u0004";
                    var4_3 = "./\u00b4\u00cf\u0088&\u0007)\u0098\u0012\u00bc\u00d2&\u0004".length();
                    var1_4 = 6;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 86;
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
                            v15 = 82;
                            break;
                        }
                        case 1: {
                            v15 = 28;
                            break;
                        }
                        case 2: {
                            v15 = 23;
                            break;
                        }
                        case 3: {
                            v15 = 8;
                            break;
                        }
                        case 4: {
                            v15 = 123;
                            break;
                        }
                        case 5: {
                            v15 = 78;
                            break;
                        }
                        default: {
                            v15 = 74;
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
        Zbv.a = var5;
        Zbv.b = new String[15];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x1E86) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 26;
                case 1 -> 105;
                case 2 -> 5;
                case 3 -> 251;
                case 4 -> 156;
                case 5 -> 117;
                case 6 -> 12;
                case 7 -> 150;
                case 8 -> 144;
                case 9 -> 79;
                case 10 -> 86;
                case 11 -> 202;
                case 12 -> 179;
                case 13 -> 6;
                case 14 -> 250;
                case 15 -> 181;
                case 16 -> 82;
                case 17 -> 218;
                case 18 -> 83;
                case 19 -> 241;
                case 20 -> 125;
                case 21 -> 111;
                case 22 -> 197;
                case 23 -> 7;
                case 24 -> 40;
                case 25 -> 48;
                case 26 -> 11;
                case 27 -> 107;
                case 28 -> 80;
                case 29 -> 235;
                case 30 -> 47;
                case 31 -> 119;
                case 32 -> 153;
                case 33 -> 187;
                case 34 -> 21;
                case 35 -> 190;
                case 36 -> 96;
                case 37 -> 222;
                case 38 -> 175;
                case 39 -> 90;
                case 40 -> 143;
                case 41 -> 230;
                case 42 -> 50;
                case 43 -> 114;
                case 44 -> 39;
                case 45 -> 185;
                case 46 -> 98;
                case 47 -> 46;
                case 48 -> 74;
                case 49 -> 58;
                case 50 -> 116;
                case 51 -> 61;
                case 52 -> 206;
                case 53 -> 89;
                case 54 -> 173;
                case 55 -> 97;
                case 56 -> 154;
                case 57 -> 95;
                case 58 -> 229;
                case 59 -> 254;
                case 60 -> 87;
                case 61 -> 112;
                case 62 -> 33;
                case 63 -> 170;
                case 64 -> 242;
                case 65 -> 160;
                case 66 -> 63;
                case 67 -> 141;
                case 68 -> 81;
                case 69 -> 28;
                case 70 -> 133;
                case 71 -> 234;
                case 72 -> 220;
                case 73 -> 215;
                case 74 -> 16;
                case 75 -> 13;
                case 76 -> 126;
                case 77 -> 192;
                case 78 -> 0;
                case 79 -> 31;
                case 80 -> 204;
                case 81 -> 172;
                case 82 -> 18;
                case 83 -> 137;
                case 84 -> 35;
                case 85 -> 30;
                case 86 -> 207;
                case 87 -> 59;
                case 88 -> 176;
                case 89 -> 158;
                case 90 -> 67;
                case 91 -> 130;
                case 92 -> 41;
                case 93 -> 85;
                case 94 -> 152;
                case 95 -> 223;
                case 96 -> 131;
                case 97 -> 3;
                case 98 -> 146;
                case 99 -> 159;
                case 100 -> 180;
                case 101 -> 245;
                case 102 -> 22;
                case 103 -> 27;
                case 104 -> 77;
                case 105 -> 9;
                case 106 -> 113;
                case 107 -> 169;
                case 108 -> 122;
                case 109 -> 1;
                case 110 -> 184;
                case 111 -> 232;
                case 112 -> 174;
                case 113 -> 164;
                case 114 -> 224;
                case 115 -> 231;
                case 116 -> 60;
                case 117 -> 34;
                case 118 -> 103;
                case 119 -> 62;
                case 120 -> 182;
                case 121 -> 165;
                case 122 -> 253;
                case 123 -> 56;
                case 124 -> 177;
                case 125 -> 24;
                case 126 -> 54;
                case 127 -> 100;
                case 128 -> 226;
                case 129 -> 71;
                case 130 -> 64;
                case 131 -> 43;
                case 132 -> 191;
                case 133 -> 53;
                case 134 -> 157;
                case 135 -> 221;
                case 136 -> 233;
                case 137 -> 149;
                case 138 -> 55;
                case 139 -> 73;
                case 140 -> 219;
                case 141 -> 124;
                case 142 -> 161;
                case 143 -> 42;
                case 144 -> 155;
                case 145 -> 167;
                case 146 -> 163;
                case 147 -> 227;
                case 148 -> 23;
                case 149 -> 108;
                case 150 -> 239;
                case 151 -> 101;
                case 152 -> 75;
                case 153 -> 142;
                case 154 -> 162;
                case 155 -> 37;
                case 156 -> 236;
                case 157 -> 166;
                case 158 -> 246;
                case 159 -> 252;
                case 160 -> 196;
                case 161 -> 216;
                case 162 -> 29;
                case 163 -> 134;
                case 164 -> 15;
                case 165 -> 57;
                case 166 -> 205;
                case 167 -> 115;
                case 168 -> 17;
                case 169 -> 217;
                case 170 -> 121;
                case 171 -> 66;
                case 172 -> 183;
                case 173 -> 8;
                case 174 -> 65;
                case 175 -> 45;
                case 176 -> 25;
                case 177 -> 132;
                case 178 -> 10;
                case 179 -> 203;
                case 180 -> 128;
                case 181 -> 198;
                case 182 -> 123;
                case 183 -> 84;
                case 184 -> 72;
                case 185 -> 225;
                case 186 -> 145;
                case 187 -> 38;
                case 188 -> 135;
                case 189 -> 76;
                case 190 -> 212;
                case 191 -> 94;
                case 192 -> 214;
                case 193 -> 228;
                case 194 -> 147;
                case 195 -> 78;
                case 196 -> 127;
                case 197 -> 195;
                case 198 -> 44;
                case 199 -> 200;
                case 200 -> 168;
                case 201 -> 68;
                case 202 -> 240;
                case 203 -> 209;
                case 204 -> 104;
                case 205 -> 136;
                case 206 -> 19;
                case 207 -> 193;
                case 208 -> 120;
                case 209 -> 249;
                case 210 -> 36;
                case 211 -> 248;
                case 212 -> 14;
                case 213 -> 238;
                case 214 -> 4;
                case 215 -> 178;
                case 216 -> 129;
                case 217 -> 208;
                case 218 -> 151;
                case 219 -> 199;
                case 220 -> 247;
                case 221 -> 2;
                case 222 -> 148;
                case 223 -> 188;
                case 224 -> 244;
                case 225 -> 92;
                case 226 -> 118;
                case 227 -> 211;
                case 228 -> 139;
                case 229 -> 49;
                case 230 -> 201;
                case 231 -> 186;
                case 232 -> 20;
                case 233 -> 213;
                case 234 -> 140;
                case 235 -> 99;
                case 236 -> 237;
                case 237 -> 69;
                case 238 -> 51;
                case 239 -> 243;
                case 240 -> 189;
                case 241 -> 171;
                case 242 -> 70;
                case 243 -> 32;
                case 244 -> 91;
                case 245 -> 109;
                case 246 -> 138;
                case 247 -> 102;
                case 248 -> 106;
                case 249 -> 110;
                case 250 -> 52;
                case 251 -> 194;
                case 252 -> 88;
                case 253 -> 93;
                case 254 -> 210;
                default -> 255;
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
            Zbv.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

