/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Ztbk;
import burp.agentic.Zf;
import burp.agentic.Zgf;
import burp.agentic.Zlt;
import burp.agentic.Zom;
import burp.agentic.Zoz;
import burp.agentic.Zyr;
import com.google.inject.Zm;
import com.google.inject.Zw;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Map;
import net.portswigger.Zkf;
import net.portswigger.Zwte;
import tools.jackson.databind.json.JsonMapper;

public final class Zha
implements Zyr {
    private final Zw<Zf> Zr;
    private final Zom Zl;
    private final Zgf Zo;
    private final JsonMapper ZR;
    private Zoz ZH;
    private final Zw<Zlt> ZQ;
    private static final String[] a;
    private static final String[] b;

    @Zm
    public Zha(Zw<Zf> zw, Zom zom, Zgf zgf, JsonMapper jsonMapper, Zw<Zlt> zw2) {
        this.ZQ = zw2;
        this.Zr = zw;
        this.Zl = zom;
        this.Zo = zgf;
        this.ZR = jsonMapper;
    }

    @Override
    public boolean ZI() {
        return (Ztbk.Zz || Ztbk.Zg) && !System.getenv().getOrDefault(Zha.a(11045, -27333), "").isBlank() && !System.getenv().getOrDefault(Zha.a(11055, 5845), "").isBlank();
    }

    @Override
    public void Zv() throws Exception {
        try {
            if (!this.ZI()) {
                return;
            }
        }
        catch (Exception exception) {
            throw Zha.a(exception);
        }
        Path path = Path.of(System.getenv(Zha.a(11044, 28714)), new String[0]);
        this.ZH = new Zoz(this.Zr.get(), this.Zl, this.Zo, this.ZR, System.getenv(Zha.a(11043, -13170)), this.ZQ.get()::Zr);
        try {
            Path path2 = Files.createTempFile(path, Zha.a(11054, -21172), Zha.a(11042, -3568), new FileAttribute[0]);
            Files.write(path2, this.ZR.writeValueAsBytes(Map.of(Zha.a(11041, -11801), 1, Zha.a(11040, 12457), this.ZH.ZF().toString())), new OpenOption[0]);
            Files.setPosixFilePermissions(path2, PosixFilePermissions.fromString(Zha.a(11046, 32026)));
            Files.move(path2, path.resolve(Zha.a(11047, -18851)), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            this.ZF();
            throw exception;
        }
    }

    @Override
    public void ZF() {
        if (this.ZH != null) {
            this.ZH.close();
            this.ZH = null;
        }
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[10];
                var3_1 = 0;
                var2_2 = "+\u00d6\u00ff\u00cd\u00d3\u00cc\u00ffq\u0012\u00c0)\u008d\u00b6\u00e6(\u00c3y\u00f7e\u001e\u009d$\t\u00a2I\u0083!\u00e8\u00f9\u00c1\u000e\u00fe\u0016\\\u00c2\u0015K\u00c6\u0002\u0097\u00f6`\\\u001ey\u00cfD\u008d\u0093\u00fd\u00e2\u0003\u008d\u00e4\u00bb\u0016H\u00c2\u0097K\u0096\u0002\u009d\u00f6!\\6y\u00caD-\u0093\u00e9\u00e2\u0081\u008d\u00b4\u00bb\u0016\u00e1c\u00a2\u007f0\u0084I&\u00bbFe:\u00a0,`\u009e@C\u00b4\u00b6\u001e9\u0005V\u00af\u0094\u0001\u00dc\u000e\u00a5\u00dc\u0007M\u00d5y\\\u00809\u001c!\u00eb..\u0003uX\u00df";
                var4_3 = "+\u00d6\u00ff\u00cd\u00d3\u00cc\u00ffq\u0012\u00c0)\u008d\u00b6\u00e6(\u00c3y\u00f7e\u001e\u009d$\t\u00a2I\u0083!\u00e8\u00f9\u00c1\u000e\u00fe\u0016\\\u00c2\u0015K\u00c6\u0002\u0097\u00f6`\\\u001ey\u00cfD\u008d\u0093\u00fd\u00e2\u0003\u008d\u00e4\u00bb\u0016H\u00c2\u0097K\u0096\u0002\u009d\u00f6!\\6y\u00caD-\u0093\u00e9\u00e2\u0081\u008d\u00b4\u00bb\u0016\u00e1c\u00a2\u007f0\u0084I&\u00bbFe:\u00a0,`\u009e@C\u00b4\u00b6\u001e9\u0005V\u00af\u0094\u0001\u00dc\u000e\u00a5\u00dc\u0007M\u00d5y\\\u00809\u001c!\u00eb..\u0003uX\u00df".length();
                var1_4 = 22;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 100;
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
                    var2_2 = "\u00c7\u00c2\n'I\u00e3\n\u00a6\u00bf:\u0089\u00d9Q<2\u00f0f\u00e2\u001c\u00eeg^\u0007\u0087(\u00c5\u00a9g\t.";
                    var4_3 = "\u00c7\u00c2\n'I\u00e3\n\u00a6\u00bf:\u0089\u00d9Q<2\u00f0f\u00e2\u001c\u00eeg^\u0007\u0087(\u00c5\u00a9g\t.".length();
                    var1_4 = 22;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 4;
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
                            v15 = 27;
                            break;
                        }
                        case 1: {
                            v15 = 72;
                            break;
                        }
                        case 2: {
                            v15 = 77;
                            break;
                        }
                        case 3: {
                            v15 = 93;
                            break;
                        }
                        case 4: {
                            v15 = 124;
                            break;
                        }
                        case 5: {
                            v15 = 59;
                            break;
                        }
                        default: {
                            v15 = 30;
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
        Zha.a = var5;
        Zha.b = new String[10];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x2B27) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 190;
                case 1 -> 243;
                case 2 -> 86;
                case 3 -> 109;
                case 4 -> 108;
                case 5 -> 192;
                case 6 -> 125;
                case 7 -> 17;
                case 8 -> 44;
                case 9 -> 48;
                case 10 -> 42;
                case 11 -> 14;
                case 12 -> 151;
                case 13 -> 65;
                case 14 -> 2;
                case 15 -> 175;
                case 16 -> 43;
                case 17 -> 37;
                case 18 -> 179;
                case 19 -> 215;
                case 20 -> 10;
                case 21 -> 206;
                case 22 -> 165;
                case 23 -> 201;
                case 24 -> 113;
                case 25 -> 184;
                case 26 -> 222;
                case 27 -> 167;
                case 28 -> 67;
                case 29 -> 251;
                case 30 -> 105;
                case 31 -> 240;
                case 32 -> 80;
                case 33 -> 208;
                case 34 -> 182;
                case 35 -> 218;
                case 36 -> 194;
                case 37 -> 152;
                case 38 -> 79;
                case 39 -> 229;
                case 40 -> 88;
                case 41 -> 9;
                case 42 -> 180;
                case 43 -> 111;
                case 44 -> 134;
                case 45 -> 26;
                case 46 -> 46;
                case 47 -> 99;
                case 48 -> 204;
                case 49 -> 96;
                case 50 -> 66;
                case 51 -> 244;
                case 52 -> 85;
                case 53 -> 139;
                case 54 -> 118;
                case 55 -> 181;
                case 56 -> 100;
                case 57 -> 168;
                case 58 -> 32;
                case 59 -> 101;
                case 60 -> 45;
                case 61 -> 189;
                case 62 -> 227;
                case 63 -> 123;
                case 64 -> 247;
                case 65 -> 164;
                case 66 -> 235;
                case 67 -> 145;
                case 68 -> 31;
                case 69 -> 248;
                case 70 -> 127;
                case 71 -> 28;
                case 72 -> 23;
                case 73 -> 193;
                case 74 -> 163;
                case 75 -> 78;
                case 76 -> 36;
                case 77 -> 157;
                case 78 -> 81;
                case 79 -> 241;
                case 80 -> 35;
                case 81 -> 1;
                case 82 -> 160;
                case 83 -> 69;
                case 84 -> 39;
                case 85 -> 188;
                case 86 -> 95;
                case 87 -> 129;
                case 88 -> 63;
                case 89 -> 162;
                case 90 -> 40;
                case 91 -> 72;
                case 92 -> 94;
                case 93 -> 106;
                case 94 -> 89;
                case 95 -> 38;
                case 96 -> 147;
                case 97 -> 214;
                case 98 -> 12;
                case 99 -> 195;
                case 100 -> 232;
                case 101 -> 116;
                case 102 -> 213;
                case 103 -> 211;
                case 104 -> 233;
                case 105 -> 130;
                case 106 -> 98;
                case 107 -> 187;
                case 108 -> 230;
                case 109 -> 216;
                case 110 -> 56;
                case 111 -> 71;
                case 112 -> 13;
                case 113 -> 250;
                case 114 -> 161;
                case 115 -> 75;
                case 116 -> 97;
                case 117 -> 120;
                case 118 -> 183;
                case 119 -> 186;
                case 120 -> 34;
                case 121 -> 131;
                case 122 -> 254;
                case 123 -> 156;
                case 124 -> 146;
                case 125 -> 198;
                case 126 -> 93;
                case 127 -> 27;
                case 128 -> 19;
                case 129 -> 112;
                case 130 -> 237;
                case 131 -> 245;
                case 132 -> 104;
                case 133 -> 64;
                case 134 -> 57;
                case 135 -> 137;
                case 136 -> 29;
                case 137 -> 177;
                case 138 -> 119;
                case 139 -> 68;
                case 140 -> 15;
                case 141 -> 20;
                case 142 -> 255;
                case 143 -> 253;
                case 144 -> 18;
                case 145 -> 117;
                case 146 -> 223;
                case 147 -> 103;
                case 148 -> 30;
                case 149 -> 61;
                case 150 -> 141;
                case 151 -> 169;
                case 152 -> 150;
                case 153 -> 92;
                case 154 -> 199;
                case 155 -> 122;
                case 156 -> 212;
                case 157 -> 133;
                case 158 -> 178;
                case 159 -> 114;
                case 160 -> 76;
                case 161 -> 0;
                case 162 -> 238;
                case 163 -> 83;
                case 164 -> 49;
                case 165 -> 221;
                case 166 -> 158;
                case 167 -> 172;
                case 168 -> 132;
                case 169 -> 11;
                case 170 -> 33;
                case 171 -> 205;
                case 172 -> 121;
                case 173 -> 197;
                case 174 -> 8;
                case 175 -> 185;
                case 176 -> 191;
                case 177 -> 128;
                case 178 -> 55;
                case 179 -> 239;
                case 180 -> 210;
                case 181 -> 144;
                case 182 -> 25;
                case 183 -> 228;
                case 184 -> 21;
                case 185 -> 70;
                case 186 -> 176;
                case 187 -> 142;
                case 188 -> 200;
                case 189 -> 207;
                case 190 -> 148;
                case 191 -> 242;
                case 192 -> 126;
                case 193 -> 41;
                case 194 -> 149;
                case 195 -> 77;
                case 196 -> 6;
                case 197 -> 203;
                case 198 -> 4;
                case 199 -> 153;
                case 200 -> 219;
                case 201 -> 202;
                case 202 -> 84;
                case 203 -> 58;
                case 204 -> 54;
                case 205 -> 74;
                case 206 -> 246;
                case 207 -> 90;
                case 208 -> 22;
                case 209 -> 136;
                case 210 -> 47;
                case 211 -> 159;
                case 212 -> 135;
                case 213 -> 252;
                case 214 -> 173;
                case 215 -> 52;
                case 216 -> 59;
                case 217 -> 154;
                case 218 -> 62;
                case 219 -> 87;
                case 220 -> 24;
                case 221 -> 107;
                case 222 -> 234;
                case 223 -> 110;
                case 224 -> 143;
                case 225 -> 82;
                case 226 -> 3;
                case 227 -> 155;
                case 228 -> 217;
                case 229 -> 171;
                case 230 -> 60;
                case 231 -> 140;
                case 232 -> 236;
                case 233 -> 170;
                case 234 -> 231;
                case 235 -> 16;
                case 236 -> 124;
                case 237 -> 209;
                case 238 -> 220;
                case 239 -> 174;
                case 240 -> 224;
                case 241 -> 5;
                case 242 -> 138;
                case 243 -> 50;
                case 244 -> 7;
                case 245 -> 91;
                case 246 -> 102;
                case 247 -> 225;
                case 248 -> 115;
                case 249 -> 249;
                case 250 -> 226;
                case 251 -> 196;
                case 252 -> 166;
                case 253 -> 53;
                case 254 -> 73;
                default -> 51;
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
            Zha.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

