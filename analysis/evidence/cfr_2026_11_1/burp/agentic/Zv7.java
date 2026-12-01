/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zgkh;
import burp.Zjfn;
import burp.Zsju;
import burp.agentic.Ziz;
import burp.agentic.Zmk;
import burp.agentic.Zr2;
import burp.agentic.Zs3;
import burp.agentic.Zsw0;
import burp.agentic.Zw4;
import burp.agentic.tool.AiTool;
import burp.agentic.tool.AiToolMetadata;
import burp.agentic.tool.McpBurpTool;
import burp.agentic.tool.PreviewProjection;
import burp.agentic.tool.Previewable;
import burp.agentic.tool.ToolInvocation;
import burp.agentic.tool.ToolResult;
import burp.agentic.toolargs.CheckReflectionArgs;
import burp.agentic.toolresults.CheckReflectionResult;
import com.google.inject.Zm;
import com.google.inject.Zn;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import net.portswigger.Zkf;
import net.portswigger.Zwte;

@Zn
@AiToolMetadata(value=McpBurpTool.CHECK_REFLECTION)
public class Zv7
implements AiTool<CheckReflectionArgs, CheckReflectionResult>,
Previewable<CheckReflectionArgs> {
    private final Zmk Zd;
    private final Zsju Zy;
    private final Ziz Zp;
    private static final String[] a;
    private static final String[] b;

    @Zm
    public Zv7(Zmk zmk, @Zgkh Zsju zsju, Ziz ziz) {
        this.Zd = zmk;
        this.Zy = zsju;
        this.Zp = ziz;
    }

    public ToolInvocation<CheckReflectionResult> ZU(CheckReflectionArgs checkReflectionArgs) {
        Zs3 zs3 = this.Zd.ZL(checkReflectionArgs.spec(), Zv7.a(7746, 6365));
        if (zs3.Zhz()) {
            return ToolInvocation.immediate(ToolResult.error(zs3.Zhh()));
        }
        Zjfn zjfn = zs3.Zhn().ZP(this.Zy);
        return ToolInvocation.async(CompletableFuture.supplyAsync(() -> this.lambda$call$0(zjfn, checkReflectionArgs, zs3)));
    }

    public PreviewProjection ZB(CheckReflectionArgs checkReflectionArgs) {
        return this.Zd.Zj(checkReflectionArgs.spec(), Zv7.a(7758, -19385), true);
    }

    private static CheckReflectionResult ZQ(Zsw0 zsw0) {
        return new CheckReflectionResult(zsw0.ZHD(), zsw0.ZHB(), zsw0.ZHI(), zsw0.ZHF(), zsw0.ZHE(), zsw0.ZHV(), zsw0.ZHs(), zsw0.ZHH().stream().map(Zv7::lambda$fields$0).toList());
    }

    private static String Zz(Zsw0 zsw0) {
        int n = zsw0.ZHs();
        String string = zsw0.ZHE();
        String string2 = zsw0.ZHF();
        int n2 = zsw0.ZHV();
        String string3 = zsw0.ZHB();
        String string4 = zsw0.ZHD();
        StringBuilder stringBuilder = new StringBuilder(Zv7.a(7744, 15141) + string4 + Zv7.a(7749, -10076) + string3 + Zv7.a(7753, -31587) + n2 + Zv7.a(7745, 14513) + string2 + Zv7.a(7747, 14507) + string + Zv7.a(7757, 27490) + n);
        if (zsw0.ZHH().isEmpty()) {
            return stringBuilder.append(Zv7.a(7756, -29939)).toString();
        }
        zsw0.ZHH().stream().limit(10L).forEach(arg_0 -> Zv7.lambda$describe$0(stringBuilder, arg_0));
        if (zsw0.ZHs() > 10) {
            stringBuilder.append(Zv7.a(7751, 21435)).append(zsw0.ZHs() - 10).append(Zv7.a(7748, 5714));
        }
        return stringBuilder.toString();
    }

    private static void lambda$describe$0(StringBuilder stringBuilder, Zr2 zr2) {
        stringBuilder.append(Zv7.a(7759, -16661)).append(zr2.ZBH());
    }

    private static CheckReflectionResult.Reflection lambda$fields$0(Zr2 zr2) {
        return new CheckReflectionResult.Reflection(zr2.ZBP(), zr2.ZBy(), zr2.ZB0(), zr2.ZB2(), zr2.ZB5().stream().map(Zv7::lambda$fields$1).toList(), zr2.ZBw(), Optional.of(zr2.ZBe()).filter(Zv7::lambda$fields$2));
    }

    private static boolean lambda$fields$2(String string) {
        return !string.isEmpty();
    }

    private static CheckReflectionResult.Transform lambda$fields$1(Zw4 zw4) {
        return new CheckReflectionResult.Transform(String.valueOf(zw4.ZRt()), zw4.ZRA());
    }

    private ToolResult lambda$call$0(Zjfn zjfn, CheckReflectionArgs checkReflectionArgs, Zs3 zs3) {
        try {
            Zsw0 zsw0 = this.Zp.ZW(zjfn, checkReflectionArgs.parameter(), checkReflectionArgs.canary().orElse(null), zs3.ZhF(), new AtomicBoolean());
            return ToolResult.success(Zv7.ZQ(zsw0), List.of(zsw0.ZHD(), zsw0.ZHB())).withText(Zv7.Zz(zsw0));
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            return ToolResult.error(Zv7.a(7750, -17221) + exception.getMessage());
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[13];
                var3_1 = 0;
                var2_2 = "\u00d7\u00b39\u00f0\u0081\u0089B\u008e\u00ae\u0011\u00bc\u00ed\u000bCk\u0098\u00a4hl\u00f4H\u009b\u00feS\u009f9dW.h\u00c4\u00eb\u00c6\u00e4\u0001\u00fcT2R\u00150\u0085\u00f3\u00d1\u00b3J\u001b\u00bc\u00f0\u001f|\u00c1\u0096C\u00b9A\u00a1\u00aa\u00fe\u00d0_\u00ba#\\%%\u00bc\u008fn\u00b1\u00c8\u00ccj\u0011*.\u009a\u00c7\u00ecr\u00b3\u00036\u001b/\u0019\u00c9\u009d\u00c5\u00dfh\u009c\u00d2\u00bb\u00ef\u00df\u0096${\u008c'\u0013I\u00cbs_-\u0084\u0000\u00e1\u0001\u000b2\u0089\u0081\u00f4\u0003**\u00bf\u00c9\u00fd\u0004\u000b>a\bY$f[\u00c0\u00d8J\u00ab\b\u00e9]\u00fa\u0003lT\u00db\u00c5\u0010,\u000em\u000e\u0010\u000b\u0014n\u00f8\u00ea\u0019\u00c0{\u001c\u00b4\u0089\u0006\u0004!O\u00fc\u00c1\u00bdN\u0011\u00ab\u0083\u0007*\u00afb\u00da@\b\u00f5\u0002io\u00ef\u00a9\u00f9\u00b7\u00f7\u00b1\u00053\u00e2\u0003u\u00d4\u000e\u00b5\u00a9\u00b9\u00d8\u00b4`\u00a4\"E!\u0091\u00acb\u00c9\\gZ\u00a8\u00bf\u00a1Y\u001c\u009ekh\u00f2\u00b0\u00ef5\u00b7+\\6.3\u009a\u00f36\u00b7b\u001f\u00ff#\u00e8\u000e5\u00c4\u00d2\u009a\u00b4\u00fa\u0003\u0084\u0094y";
                var4_3 = "\u00d7\u00b39\u00f0\u0081\u0089B\u008e\u00ae\u0011\u00bc\u00ed\u000bCk\u0098\u00a4hl\u00f4H\u009b\u00feS\u009f9dW.h\u00c4\u00eb\u00c6\u00e4\u0001\u00fcT2R\u00150\u0085\u00f3\u00d1\u00b3J\u001b\u00bc\u00f0\u001f|\u00c1\u0096C\u00b9A\u00a1\u00aa\u00fe\u00d0_\u00ba#\\%%\u00bc\u008fn\u00b1\u00c8\u00ccj\u0011*.\u009a\u00c7\u00ecr\u00b3\u00036\u001b/\u0019\u00c9\u009d\u00c5\u00dfh\u009c\u00d2\u00bb\u00ef\u00df\u0096${\u008c'\u0013I\u00cbs_-\u0084\u0000\u00e1\u0001\u000b2\u0089\u0081\u00f4\u0003**\u00bf\u00c9\u00fd\u0004\u000b>a\bY$f[\u00c0\u00d8J\u00ab\b\u00e9]\u00fa\u0003lT\u00db\u00c5\u0010,\u000em\u000e\u0010\u000b\u0014n\u00f8\u00ea\u0019\u00c0{\u001c\u00b4\u0089\u0006\u0004!O\u00fc\u00c1\u00bdN\u0011\u00ab\u0083\u0007*\u00afb\u00da@\b\u00f5\u0002io\u00ef\u00a9\u00f9\u00b7\u00f7\u00b1\u00053\u00e2\u0003u\u00d4\u000e\u00b5\u00a9\u00b9\u00d8\u00b4`\u00a4\"E!\u0091\u00acb\u00c9\\gZ\u00a8\u00bf\u00a1Y\u001c\u009ekh\u00f2\u00b0\u00ef5\u00b7+\\6.3\u009a\u00f36\u00b7b\u001f\u00ff#\u00e8\u000e5\u00c4\u00d2\u009a\u00b4\u00fa\u0003\u0084\u0094y".length();
                var1_4 = 13;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 117;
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
                    var2_2 = "\u008fu\u00ce\u00b6\u00b3\u00cb\u00b7\u00a1[\u00c4\u00ba\u00d2\u00d8\u0089\u0017\u00ec\b\u00f9\u00a3:\u0016\u0001\u00c8\u001cf";
                    var4_3 = "\u008fu\u00ce\u00b6\u00b3\u00cb\u00b7\u00a1[\u00c4\u00ba\u00d2\u00d8\u0089\u0017\u00ec\b\u00f9\u00a3:\u0016\u0001\u00c8\u001cf".length();
                    var1_4 = 16;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 41;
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
                            v15 = 50;
                            break;
                        }
                        case 1: {
                            v15 = 80;
                            break;
                        }
                        case 2: {
                            v15 = 31;
                            break;
                        }
                        case 3: {
                            v15 = 24;
                            break;
                        }
                        case 4: {
                            v15 = 39;
                            break;
                        }
                        case 5: {
                            v15 = 61;
                            break;
                        }
                        default: {
                            v15 = 93;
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
        Zv7.a = var5;
        Zv7.b = new String[13];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x1E45) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 10;
                case 1 -> 193;
                case 2 -> 234;
                case 3 -> 168;
                case 4 -> 24;
                case 5 -> 167;
                case 6 -> 201;
                case 7 -> 218;
                case 8 -> 194;
                case 9 -> 226;
                case 10 -> 189;
                case 11 -> 0;
                case 12 -> 188;
                case 13 -> 78;
                case 14 -> 139;
                case 15 -> 169;
                case 16 -> 35;
                case 17 -> 43;
                case 18 -> 158;
                case 19 -> 15;
                case 20 -> 111;
                case 21 -> 142;
                case 22 -> 232;
                case 23 -> 128;
                case 24 -> 155;
                case 25 -> 8;
                case 26 -> 107;
                case 27 -> 185;
                case 28 -> 222;
                case 29 -> 205;
                case 30 -> 102;
                case 31 -> 154;
                case 32 -> 46;
                case 33 -> 108;
                case 34 -> 25;
                case 35 -> 220;
                case 36 -> 112;
                case 37 -> 57;
                case 38 -> 6;
                case 39 -> 172;
                case 40 -> 247;
                case 41 -> 163;
                case 42 -> 4;
                case 43 -> 238;
                case 44 -> 70;
                case 45 -> 105;
                case 46 -> 90;
                case 47 -> 7;
                case 48 -> 109;
                case 49 -> 147;
                case 50 -> 150;
                case 51 -> 21;
                case 52 -> 233;
                case 53 -> 55;
                case 54 -> 30;
                case 55 -> 135;
                case 56 -> 86;
                case 57 -> 22;
                case 58 -> 85;
                case 59 -> 16;
                case 60 -> 190;
                case 61 -> 171;
                case 62 -> 138;
                case 63 -> 209;
                case 64 -> 61;
                case 65 -> 81;
                case 66 -> 9;
                case 67 -> 255;
                case 68 -> 95;
                case 69 -> 239;
                case 70 -> 11;
                case 71 -> 217;
                case 72 -> 192;
                case 73 -> 126;
                case 74 -> 153;
                case 75 -> 144;
                case 76 -> 230;
                case 77 -> 124;
                case 78 -> 254;
                case 79 -> 203;
                case 80 -> 5;
                case 81 -> 116;
                case 82 -> 165;
                case 83 -> 65;
                case 84 -> 104;
                case 85 -> 178;
                case 86 -> 177;
                case 87 -> 161;
                case 88 -> 152;
                case 89 -> 117;
                case 90 -> 170;
                case 91 -> 249;
                case 92 -> 42;
                case 93 -> 59;
                case 94 -> 208;
                case 95 -> 229;
                case 96 -> 196;
                case 97 -> 19;
                case 98 -> 162;
                case 99 -> 39;
                case 100 -> 77;
                case 101 -> 47;
                case 102 -> 118;
                case 103 -> 174;
                case 104 -> 31;
                case 105 -> 98;
                case 106 -> 103;
                case 107 -> 213;
                case 108 -> 12;
                case 109 -> 187;
                case 110 -> 99;
                case 111 -> 123;
                case 112 -> 75;
                case 113 -> 64;
                case 114 -> 50;
                case 115 -> 28;
                case 116 -> 231;
                case 117 -> 92;
                case 118 -> 54;
                case 119 -> 40;
                case 120 -> 159;
                case 121 -> 26;
                case 122 -> 58;
                case 123 -> 216;
                case 124 -> 227;
                case 125 -> 137;
                case 126 -> 52;
                case 127 -> 214;
                case 128 -> 134;
                case 129 -> 212;
                case 130 -> 151;
                case 131 -> 236;
                case 132 -> 68;
                case 133 -> 36;
                case 134 -> 237;
                case 135 -> 211;
                case 136 -> 202;
                case 137 -> 146;
                case 138 -> 38;
                case 139 -> 101;
                case 140 -> 132;
                case 141 -> 130;
                case 142 -> 223;
                case 143 -> 88;
                case 144 -> 244;
                case 145 -> 18;
                case 146 -> 122;
                case 147 -> 131;
                case 148 -> 80;
                case 149 -> 17;
                case 150 -> 114;
                case 151 -> 120;
                case 152 -> 13;
                case 153 -> 133;
                case 154 -> 76;
                case 155 -> 243;
                case 156 -> 180;
                case 157 -> 240;
                case 158 -> 48;
                case 159 -> 2;
                case 160 -> 44;
                case 161 -> 82;
                case 162 -> 89;
                case 163 -> 96;
                case 164 -> 221;
                case 165 -> 53;
                case 166 -> 143;
                case 167 -> 87;
                case 168 -> 210;
                case 169 -> 215;
                case 170 -> 62;
                case 171 -> 94;
                case 172 -> 241;
                case 173 -> 242;
                case 174 -> 29;
                case 175 -> 197;
                case 176 -> 252;
                case 177 -> 125;
                case 178 -> 235;
                case 179 -> 207;
                case 180 -> 195;
                case 181 -> 106;
                case 182 -> 67;
                case 183 -> 83;
                case 184 -> 199;
                case 185 -> 182;
                case 186 -> 121;
                case 187 -> 100;
                case 188 -> 157;
                case 189 -> 110;
                case 190 -> 32;
                case 191 -> 164;
                case 192 -> 91;
                case 193 -> 41;
                case 194 -> 115;
                case 195 -> 34;
                case 196 -> 149;
                case 197 -> 33;
                case 198 -> 79;
                case 199 -> 63;
                case 200 -> 198;
                case 201 -> 119;
                case 202 -> 140;
                case 203 -> 179;
                case 204 -> 3;
                case 205 -> 224;
                case 206 -> 23;
                case 207 -> 204;
                case 208 -> 27;
                case 209 -> 181;
                case 210 -> 136;
                case 211 -> 84;
                case 212 -> 246;
                case 213 -> 251;
                case 214 -> 191;
                case 215 -> 228;
                case 216 -> 51;
                case 217 -> 66;
                case 218 -> 56;
                case 219 -> 173;
                case 220 -> 74;
                case 221 -> 1;
                case 222 -> 49;
                case 223 -> 45;
                case 224 -> 148;
                case 225 -> 250;
                case 226 -> 219;
                case 227 -> 225;
                case 228 -> 156;
                case 229 -> 72;
                case 230 -> 245;
                case 231 -> 71;
                case 232 -> 186;
                case 233 -> 141;
                case 234 -> 248;
                case 235 -> 160;
                case 236 -> 73;
                case 237 -> 127;
                case 238 -> 183;
                case 239 -> 69;
                case 240 -> 37;
                case 241 -> 60;
                case 242 -> 184;
                case 243 -> 253;
                case 244 -> 113;
                case 245 -> 145;
                case 246 -> 20;
                case 247 -> 200;
                case 248 -> 97;
                case 249 -> 14;
                case 250 -> 175;
                case 251 -> 176;
                case 252 -> 206;
                case 253 -> 129;
                case 254 -> 166;
                default -> 93;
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
            Zv7.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

