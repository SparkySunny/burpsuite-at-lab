/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.agentic.Zhz;
import burp.ai.sdk.mcp.HandoverLifecycleEvent;
import burp.ai.sdk.mcp.HandoverTelemetrySink;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import net.portswigger.Zkf;
import net.portswigger.Zwte;

public final class Zp9 {
    private final int Zr;
    private final Deque<HandoverLifecycleEvent> ZL = new ArrayDeque<HandoverLifecycleEvent>();
    private boolean ZZ;
    private static final String[] a;
    private static final String[] b;

    public Zp9() {
        this(64);
    }

    public Zp9(int n) {
        if (n < 1) {
            throw new IllegalArgumentException(Zp9.a(28484, -12932));
        }
        this.Zr = n;
    }

    public synchronized void Ze(HandoverLifecycleEvent handoverLifecycleEvent) {
        this.ZL.addLast(Objects.requireNonNull(handoverLifecycleEvent, Zp9.a(28487, -28619)));
        this.ZA();
    }

    public synchronized void ZJ(HandoverLifecycleEvent handoverLifecycleEvent) {
        try {
            if (!this.ZZ) {
                this.ZZ = true;
                this.Ze(handoverLifecycleEvent);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zp9.a(illegalArgumentException);
        }
    }

    public HandoverTelemetrySink Zw(HandoverTelemetrySink handoverTelemetrySink) {
        Objects.requireNonNull(handoverTelemetrySink, Zp9.a(28486, -22095));
        return arg_0 -> this.lambda$forwardingSink$0(handoverTelemetrySink, arg_0);
    }

    private HandoverLifecycleEvent ZN(HandoverLifecycleEvent handoverLifecycleEvent) {
        return new HandoverLifecycleEvent(HandoverLifecycleEvent.Phase.FALLBACK, HandoverLifecycleEvent.Outcome.FAILED, HandoverLifecycleEvent.Reason.UNKNOWN, handoverLifecycleEvent.elapsed(), null);
    }

    private void ZA() {
        String string = Zhz.ZjI();
        while (this.ZL.size() > this.Zr) {
            this.ZL.removeFirst();
            if (string == null) continue;
        }
    }

    private void lambda$forwardingSink$0(HandoverTelemetrySink handoverTelemetrySink, HandoverLifecycleEvent handoverLifecycleEvent) {
        this.Ze(handoverLifecycleEvent);
        try {
            handoverTelemetrySink.accept(handoverLifecycleEvent);
        }
        catch (RuntimeException runtimeException) {
            Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
            this.ZJ(this.ZN(handoverLifecycleEvent));
            throw runtimeException;
        }
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var5 = new String[3];
            var3_1 = 0;
            var2_2 = "\u00a6\u0099.3\u00d4\u0091\u001f+\u0005x\u00a8\u00ddo\u0091\u0019\u0091\u00e43\u001c\u00ec\u00f8\u009c\u00136';\u00c0\u0097_[\u00d5\u001b\u00af\u00bf\u00a7f\u00ac\u009eg^";
            var4_3 = "\u00a6\u0099.3\u00d4\u0091\u001f+\u0005x\u00a8\u00ddo\u0091\u0019\u0091\u00e43\u001c\u00ec\u00f8\u009c\u00136';\u00c0\u0097_[\u00d5\u001b\u00af\u00bf\u00a7f\u00ac\u009eg^".length();
            var1_4 = 8;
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
            v4 = 51;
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
                            v11 = 97;
                            break;
                        }
                        case 1: {
                            v11 = 71;
                            break;
                        }
                        case 2: {
                            v11 = 7;
                            break;
                        }
                        case 3: {
                            v11 = 17;
                            break;
                        }
                        case 4: {
                            v11 = 34;
                            break;
                        }
                        case 5: {
                            v11 = 40;
                            break;
                        }
                        default: {
                            v11 = 107;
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
        Zp9.a = var5;
        Zp9.b = new String[3];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x6F46) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 70;
                case 1 -> 111;
                case 2 -> 9;
                case 3 -> 3;
                case 4 -> 67;
                case 5 -> 217;
                case 6 -> 56;
                case 7 -> 94;
                case 8 -> 208;
                case 9 -> 61;
                case 10 -> 112;
                case 11 -> 142;
                case 12 -> 165;
                case 13 -> 1;
                case 14 -> 211;
                case 15 -> 188;
                case 16 -> 246;
                case 17 -> 143;
                case 18 -> 113;
                case 19 -> 228;
                case 20 -> 198;
                case 21 -> 205;
                case 22 -> 214;
                case 23 -> 31;
                case 24 -> 102;
                case 25 -> 28;
                case 26 -> 238;
                case 27 -> 183;
                case 28 -> 234;
                case 29 -> 227;
                case 30 -> 15;
                case 31 -> 235;
                case 32 -> 6;
                case 33 -> 23;
                case 34 -> 39;
                case 35 -> 168;
                case 36 -> 69;
                case 37 -> 232;
                case 38 -> 146;
                case 39 -> 245;
                case 40 -> 242;
                case 41 -> 10;
                case 42 -> 230;
                case 43 -> 103;
                case 44 -> 239;
                case 45 -> 4;
                case 46 -> 224;
                case 47 -> 20;
                case 48 -> 145;
                case 49 -> 175;
                case 50 -> 110;
                case 51 -> 77;
                case 52 -> 82;
                case 53 -> 251;
                case 54 -> 106;
                case 55 -> 17;
                case 56 -> 92;
                case 57 -> 144;
                case 58 -> 254;
                case 59 -> 16;
                case 60 -> 46;
                case 61 -> 131;
                case 62 -> 212;
                case 63 -> 218;
                case 64 -> 47;
                case 65 -> 71;
                case 66 -> 54;
                case 67 -> 180;
                case 68 -> 184;
                case 69 -> 25;
                case 70 -> 176;
                case 71 -> 139;
                case 72 -> 233;
                case 73 -> 19;
                case 74 -> 90;
                case 75 -> 219;
                case 76 -> 182;
                case 77 -> 255;
                case 78 -> 130;
                case 79 -> 199;
                case 80 -> 222;
                case 81 -> 215;
                case 82 -> 32;
                case 83 -> 96;
                case 84 -> 44;
                case 85 -> 83;
                case 86 -> 81;
                case 87 -> 249;
                case 88 -> 35;
                case 89 -> 124;
                case 90 -> 189;
                case 91 -> 36;
                case 92 -> 166;
                case 93 -> 80;
                case 94 -> 172;
                case 95 -> 195;
                case 96 -> 105;
                case 97 -> 26;
                case 98 -> 236;
                case 99 -> 154;
                case 100 -> 190;
                case 101 -> 169;
                case 102 -> 114;
                case 103 -> 42;
                case 104 -> 55;
                case 105 -> 126;
                case 106 -> 213;
                case 107 -> 79;
                case 108 -> 107;
                case 109 -> 51;
                case 110 -> 88;
                case 111 -> 252;
                case 112 -> 223;
                case 113 -> 34;
                case 114 -> 202;
                case 115 -> 206;
                case 116 -> 58;
                case 117 -> 207;
                case 118 -> 60;
                case 119 -> 178;
                case 120 -> 225;
                case 121 -> 22;
                case 122 -> 164;
                case 123 -> 108;
                case 124 -> 68;
                case 125 -> 14;
                case 126 -> 18;
                case 127 -> 72;
                case 128 -> 13;
                case 129 -> 75;
                case 130 -> 138;
                case 131 -> 116;
                case 132 -> 64;
                case 133 -> 45;
                case 134 -> 156;
                case 135 -> 89;
                case 136 -> 196;
                case 137 -> 163;
                case 138 -> 149;
                case 139 -> 93;
                case 140 -> 226;
                case 141 -> 133;
                case 142 -> 194;
                case 143 -> 243;
                case 144 -> 240;
                case 145 -> 247;
                case 146 -> 153;
                case 147 -> 118;
                case 148 -> 210;
                case 149 -> 37;
                case 150 -> 8;
                case 151 -> 134;
                case 152 -> 147;
                case 153 -> 203;
                case 154 -> 186;
                case 155 -> 128;
                case 156 -> 123;
                case 157 -> 162;
                case 158 -> 117;
                case 159 -> 97;
                case 160 -> 200;
                case 161 -> 151;
                case 162 -> 115;
                case 163 -> 86;
                case 164 -> 157;
                case 165 -> 177;
                case 166 -> 11;
                case 167 -> 155;
                case 168 -> 24;
                case 169 -> 136;
                case 170 -> 57;
                case 171 -> 30;
                case 172 -> 244;
                case 173 -> 84;
                case 174 -> 161;
                case 175 -> 191;
                case 176 -> 48;
                case 177 -> 38;
                case 178 -> 101;
                case 179 -> 253;
                case 180 -> 135;
                case 181 -> 122;
                case 182 -> 73;
                case 183 -> 241;
                case 184 -> 187;
                case 185 -> 140;
                case 186 -> 100;
                case 187 -> 76;
                case 188 -> 150;
                case 189 -> 173;
                case 190 -> 167;
                case 191 -> 74;
                case 192 -> 209;
                case 193 -> 158;
                case 194 -> 137;
                case 195 -> 220;
                case 196 -> 129;
                case 197 -> 125;
                case 198 -> 49;
                case 199 -> 221;
                case 200 -> 12;
                case 201 -> 98;
                case 202 -> 231;
                case 203 -> 179;
                case 204 -> 159;
                case 205 -> 127;
                case 206 -> 197;
                case 207 -> 192;
                case 208 -> 41;
                case 209 -> 21;
                case 210 -> 62;
                case 211 -> 148;
                case 212 -> 53;
                case 213 -> 27;
                case 214 -> 174;
                case 215 -> 78;
                case 216 -> 104;
                case 217 -> 152;
                case 218 -> 120;
                case 219 -> 43;
                case 220 -> 7;
                case 221 -> 91;
                case 222 -> 2;
                case 223 -> 201;
                case 224 -> 171;
                case 225 -> 193;
                case 226 -> 5;
                case 227 -> 0;
                case 228 -> 40;
                case 229 -> 29;
                case 230 -> 237;
                case 231 -> 66;
                case 232 -> 248;
                case 233 -> 216;
                case 234 -> 52;
                case 235 -> 63;
                case 236 -> 121;
                case 237 -> 160;
                case 238 -> 99;
                case 239 -> 85;
                case 240 -> 65;
                case 241 -> 170;
                case 242 -> 119;
                case 243 -> 87;
                case 244 -> 33;
                case 245 -> 95;
                case 246 -> 141;
                case 247 -> 204;
                case 248 -> 250;
                case 249 -> 109;
                case 250 -> 185;
                case 251 -> 50;
                case 252 -> 181;
                case 253 -> 59;
                case 254 -> 229;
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
            Zp9.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

