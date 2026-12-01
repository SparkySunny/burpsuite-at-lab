/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zc6z;
import burp.Zd4k;
import burp.Zgkh;
import burp.Zjez;
import burp.Zjfn;
import burp.Zmth;
import burp.Zot3;
import burp.Zoxl;
import burp.Zrlf;
import burp.Zsfb;
import burp.Zsiq;
import burp.Zst9;
import burp.Ztao;
import burp.Zvhj;
import burp.Zxy;
import burp.Zy_f;
import burp.Zy_k;
import burp.Zy_y;
import burp.agentic.Zw6;
import com.google.inject.Zm;
import com.google.inject.Zn;
import java.net.MalformedURLException;
import java.net.URI;

@Zn
class Zxr {
    private final Zmth ZJ;
    private final Zst9 Zd;
    private final Zot3 Zt;
    private static final String[] a;
    private static final String[] b;

    @Zm
    Zxr(Zmth zmth, @Zgkh Zst9 zst9, Zot3 zot3) {
        this.ZJ = zmth;
        this.Zd = zst9;
        this.Zt = zot3;
    }

    Zrlf ZM(String string, Zw6 zw6, byte[] byArray) throws Ztao, MalformedURLException {
        Zrlf zrlf;
        Zy_k zy_k;
        Zjfn zjfn;
        block5: {
            block4: {
                zjfn = this.ZU(string, zw6, byArray);
                try {
                    if (!Zxy.Zg.contains(zjfn.Zb().ZLO())) break block4;
                    zy_k = new Zy_f(this.ZJ::Zl);
                    break block5;
                }
                catch (Ztao ztao) {
                    throw Zxr.a(ztao);
                }
            }
            zy_k = new Zy_y();
        }
        Zy_k zy_k2 = zy_k;
        Zd4k zd4k = this.ZJ.ZE(zjfn, zy_k2);
        try {
            zrlf = zd4k == null ? null : zd4k.ZX();
        }
        catch (Ztao ztao) {
            throw Zxr.a(ztao);
        }
        return zrlf;
    }

    private Zjfn ZU(String string, Zw6 zw6, byte[] byArray) throws Ztao, MalformedURLException {
        Zvhj zvhj;
        Zsiq zsiq;
        block7: {
            zsiq = new Zsiq(URI.create(string).toURL(), this.Zd.ZC());
            zvhj = this.Zd.Zu().ZS().ZD(Zjez.POST).Zt(zsiq).ZC(zw6.Zi()).Zz(Zxr.a(10267, -9266));
            String string2 = Zc6z.ZP((String)this.Zt.get());
            try {
                if (string2 != null) {
                    zvhj.Zi(new Zoxl(Zxr.a(10266, 70), string2));
                }
            }
            catch (Ztao ztao) {
                throw Zxr.a(ztao);
            }
            try {
                try {
                    if (byArray == null || byArray.length <= 0) break block7;
                }
                catch (Ztao ztao) {
                    throw Zxr.a(ztao);
                }
                zvhj.ZD(Zsfb.Zo(byArray));
            }
            catch (Ztao ztao) {
                throw Zxr.a(ztao);
            }
        }
        byte[] byArray2 = zvhj.Zk().Zf7();
        return this.Zd.ZR().Zt(zsiq.ZnB(), byArray2);
    }

    private static Ztao a(Ztao ztao) {
        return ztao;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var5 = new String[2];
            var3_1 = 0;
            var2_2 = "$\u0010\u009a\u00fa\u0010\u0007A\u0094\u001f\u00d2\u00ad\u0087\u008e";
            var4_3 = "$\u0010\u009a\u00fa\u0010\u0007A\u0094\u001f\u00d2\u00ad\u0087\u008e".length();
            var1_4 = 5;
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
            v4 = 123;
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
                            v11 = 107;
                            break;
                        }
                        case 1: {
                            v11 = 99;
                            break;
                        }
                        case 2: {
                            v11 = 7;
                            break;
                        }
                        case 3: {
                            v11 = 18;
                            break;
                        }
                        case 4: {
                            v11 = 80;
                            break;
                        }
                        case 5: {
                            v11 = 103;
                            break;
                        }
                        default: {
                            v11 = 13;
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
        Zxr.a = var5;
        Zxr.b = new String[2];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x281B) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 150;
                case 1 -> 180;
                case 2 -> 47;
                case 3 -> 28;
                case 4 -> 54;
                case 5 -> 59;
                case 6 -> 18;
                case 7 -> 235;
                case 8 -> 227;
                case 9 -> 53;
                case 10 -> 78;
                case 11 -> 152;
                case 12 -> 185;
                case 13 -> 146;
                case 14 -> 111;
                case 15 -> 221;
                case 16 -> 89;
                case 17 -> 110;
                case 18 -> 66;
                case 19 -> 115;
                case 20 -> 239;
                case 21 -> 22;
                case 22 -> 11;
                case 23 -> 120;
                case 24 -> 24;
                case 25 -> 195;
                case 26 -> 163;
                case 27 -> 202;
                case 28 -> 101;
                case 29 -> 206;
                case 30 -> 230;
                case 31 -> 112;
                case 32 -> 97;
                case 33 -> 105;
                case 34 -> 90;
                case 35 -> 216;
                case 36 -> 95;
                case 37 -> 187;
                case 38 -> 20;
                case 39 -> 131;
                case 40 -> 205;
                case 41 -> 161;
                case 42 -> 126;
                case 43 -> 181;
                case 44 -> 153;
                case 45 -> 63;
                case 46 -> 178;
                case 47 -> 58;
                case 48 -> 122;
                case 49 -> 80;
                case 50 -> 237;
                case 51 -> 145;
                case 52 -> 119;
                case 53 -> 32;
                case 54 -> 193;
                case 55 -> 209;
                case 56 -> 244;
                case 57 -> 186;
                case 58 -> 61;
                case 59 -> 94;
                case 60 -> 199;
                case 61 -> 188;
                case 62 -> 92;
                case 63 -> 138;
                case 64 -> 121;
                case 65 -> 10;
                case 66 -> 204;
                case 67 -> 17;
                case 68 -> 43;
                case 69 -> 3;
                case 70 -> 103;
                case 71 -> 211;
                case 72 -> 222;
                case 73 -> 240;
                case 74 -> 33;
                case 75 -> 87;
                case 76 -> 190;
                case 77 -> 34;
                case 78 -> 207;
                case 79 -> 148;
                case 80 -> 223;
                case 81 -> 19;
                case 82 -> 60;
                case 83 -> 88;
                case 84 -> 71;
                case 85 -> 189;
                case 86 -> 144;
                case 87 -> 155;
                case 88 -> 38;
                case 89 -> 12;
                case 90 -> 96;
                case 91 -> 158;
                case 92 -> 42;
                case 93 -> 72;
                case 94 -> 36;
                case 95 -> 64;
                case 96 -> 74;
                case 97 -> 179;
                case 98 -> 171;
                case 99 -> 49;
                case 100 -> 51;
                case 101 -> 168;
                case 102 -> 225;
                case 103 -> 82;
                case 104 -> 55;
                case 105 -> 128;
                case 106 -> 27;
                case 107 -> 217;
                case 108 -> 172;
                case 109 -> 182;
                case 110 -> 160;
                case 111 -> 135;
                case 112 -> 133;
                case 113 -> 57;
                case 114 -> 149;
                case 115 -> 25;
                case 116 -> 62;
                case 117 -> 99;
                case 118 -> 50;
                case 119 -> 127;
                case 120 -> 184;
                case 121 -> 254;
                case 122 -> 76;
                case 123 -> 212;
                case 124 -> 1;
                case 125 -> 69;
                case 126 -> 21;
                case 127 -> 165;
                case 128 -> 243;
                case 129 -> 213;
                case 130 -> 102;
                case 131 -> 46;
                case 132 -> 40;
                case 133 -> 247;
                case 134 -> 79;
                case 135 -> 228;
                case 136 -> 159;
                case 137 -> 192;
                case 138 -> 44;
                case 139 -> 77;
                case 140 -> 232;
                case 141 -> 15;
                case 142 -> 91;
                case 143 -> 104;
                case 144 -> 8;
                case 145 -> 16;
                case 146 -> 143;
                case 147 -> 81;
                case 148 -> 84;
                case 149 -> 252;
                case 150 -> 203;
                case 151 -> 234;
                case 152 -> 107;
                case 153 -> 2;
                case 154 -> 183;
                case 155 -> 31;
                case 156 -> 75;
                case 157 -> 147;
                case 158 -> 114;
                case 159 -> 4;
                case 160 -> 65;
                case 161 -> 45;
                case 162 -> 23;
                case 163 -> 30;
                case 164 -> 231;
                case 165 -> 198;
                case 166 -> 35;
                case 167 -> 251;
                case 168 -> 151;
                case 169 -> 118;
                case 170 -> 142;
                case 171 -> 250;
                case 172 -> 253;
                case 173 -> 224;
                case 174 -> 200;
                case 175 -> 14;
                case 176 -> 98;
                case 177 -> 7;
                case 178 -> 0;
                case 179 -> 100;
                case 180 -> 220;
                case 181 -> 248;
                case 182 -> 242;
                case 183 -> 86;
                case 184 -> 154;
                case 185 -> 238;
                case 186 -> 164;
                case 187 -> 191;
                case 188 -> 6;
                case 189 -> 169;
                case 190 -> 67;
                case 191 -> 241;
                case 192 -> 229;
                case 193 -> 48;
                case 194 -> 52;
                case 195 -> 26;
                case 196 -> 173;
                case 197 -> 83;
                case 198 -> 233;
                case 199 -> 5;
                case 200 -> 108;
                case 201 -> 39;
                case 202 -> 41;
                case 203 -> 236;
                case 204 -> 129;
                case 205 -> 116;
                case 206 -> 93;
                case 207 -> 125;
                case 208 -> 174;
                case 209 -> 132;
                case 210 -> 219;
                case 211 -> 113;
                case 212 -> 141;
                case 213 -> 139;
                case 214 -> 210;
                case 215 -> 215;
                case 216 -> 140;
                case 217 -> 194;
                case 218 -> 134;
                case 219 -> 13;
                case 220 -> 9;
                case 221 -> 166;
                case 222 -> 177;
                case 223 -> 73;
                case 224 -> 167;
                case 225 -> 196;
                case 226 -> 117;
                case 227 -> 56;
                case 228 -> 197;
                case 229 -> 136;
                case 230 -> 124;
                case 231 -> 214;
                case 232 -> 29;
                case 233 -> 37;
                case 234 -> 70;
                case 235 -> 123;
                case 236 -> 85;
                case 237 -> 255;
                case 238 -> 137;
                case 239 -> 156;
                case 240 -> 109;
                case 241 -> 175;
                case 242 -> 201;
                case 243 -> 176;
                case 244 -> 130;
                case 245 -> 208;
                case 246 -> 249;
                case 247 -> 170;
                case 248 -> 226;
                case 249 -> 218;
                case 250 -> 246;
                case 251 -> 245;
                case 252 -> 157;
                case 253 -> 68;
                case 254 -> 162;
                default -> 106;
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
            Zxr.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

