/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Z_vw;
import burp.Zdh_;
import burp.Zgev;
import burp.Zogn;
import burp.Zopz;
import burp.Zrqz;
import burp.Zrtp;
import burp.Zs83;
import burp.agentic.Z_r;
import burp.agentic.Zbf;
import burp.agentic.Zcg;
import burp.agentic.Ze_;
import burp.agentic.Zeo;
import burp.agentic.Zfd;
import burp.agentic.Zff;
import burp.agentic.Zgf;
import burp.agentic.Zh2;
import burp.agentic.Zhk;
import burp.agentic.Zjn;
import burp.agentic.Zku;
import burp.agentic.Zl2;
import burp.agentic.Znj;
import burp.agentic.Zoe;
import burp.agentic.Zom;
import burp.agentic.Zp9;
import burp.agentic.Zqf;
import burp.agentic.Zs_;
import burp.agentic.Zx1;
import burp.agentic.Zzw;
import com.google.inject.Zn;
import com.google.inject.Zz;
import com.google.inject.multibindings.Zd;
import java.util.concurrent.Executors;
import net.portswigger.Zdc;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;
import tools.jackson.databind.json.JsonMapper;

public class Zdz
extends Zz {
    private static final String[] a;
    private static final String[] d;

    @Override
    protected void configure() {
        this.Zb(Zgf.class).Zi();
        this.Zb(Zx1.class).Zi();
        this.Zb(Zcg.class).Zi();
        this.Zb(Z_r.class);
        this.Zb(Zjn.class);
        int n = Zqf.ZT();
        this.Zb(Zh2.class);
        this.Zb(Zff.class);
        this.Zb(Zfd.class);
        this.Zb(Zhk.class);
        Zd<Zgev> zd = Zd.ZF(this.Za(), Zgev.class);
        zd.Zk().Zi(Zl2.class);
        int n2 = n;
        this.Zb(Zs83.class).Zi();
        this.Zb(Zp9.class).Zi();
        Zd.ZF(this.Za(), Zrtp.class).Zk().Zi(Znj.class);
        if (n2 == 0) {
            Zrqz.ZU(new int[5]);
        }
    }

    @com.google.inject.Zd
    @Zn
    Znj ZI(Zdc zdc, Zopz zopz, Z_vw z_vw, Zdh_ zdh_) {
        Zbf zbf = new Zbf(zopz);
        Ze_ ze_ = new Ze_(zopz, z_vw, (String)zdh_.get());
        return new Znj(zdc.Ze().toPath().resolve(Zdz.b(-2003, 30497)), zbf::ZS, zbf::Zp, ze_::ZN, ze_::Zs);
    }

    @com.google.inject.Zd
    @Zn
    Scheduler ZW() {
        return Schedulers.fromExecutorService(Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name(Zdz.b(-2002, -18696), 0L).factory()), Zdz.b(-2001, -27716));
    }

    @com.google.inject.Zd
    @Zn
    Zeo Z_() {
        return Zku::new;
    }

    @com.google.inject.Zd
    @Zn
    Zoe ZT() {
        return Zoe.Ze();
    }

    @com.google.inject.Zd
    @Zn
    Zom Zc() {
        return Zom.Zt();
    }

    @com.google.inject.Zd
    @Zn
    JsonMapper ZP() {
        return new JsonMapper();
    }

    @com.google.inject.Zd
    @Zn
    Zs_ ZG(Zzw zzw, JsonMapper jsonMapper, Zogn zogn, Zp9 zp9) {
        return new Zs_(zzw, jsonMapper, zogn, zp9);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var5 = new String[3];
            var3_1 = 0;
            var2_2 = "\u0082\\\u00dc\u00a2\u00d0\u00e3{{8\u00d1\u00e5\u0018\u00cd;\u00c2t\u0011\u00efb\u0011<u\u00ec\u0018o&a\u00edg\n\u008dF\u00e6v>\u00ec\u00b6\u00a5\u00ad\u00a7\u00fc\u0095\u00df^\u008b\u009c\u001aK\u0006\u001bP+k\f\u00af";
            var4_3 = "\u0082\\\u00dc\u00a2\u00d0\u00e3{{8\u00d1\u00e5\u0018\u00cd;\u00c2t\u0011\u00efb\u0011<u\u00ec\u0018o&a\u00edg\n\u008dF\u00e6v>\u00ec\u00b6\u00a5\u00ad\u00a7\u00fc\u0095\u00df^\u008b\u009c\u001aK\u0006\u001bP+k\f\u00af".length();
            var1_4 = 23;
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
            v4 = 73;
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
                            v11 = 43;
                            break;
                        }
                        case 1: {
                            v11 = 18;
                            break;
                        }
                        case 2: {
                            v11 = 57;
                            break;
                        }
                        case 3: {
                            v11 = 41;
                            break;
                        }
                        case 4: {
                            v11 = 6;
                            break;
                        }
                        case 5: {
                            v11 = 21;
                            break;
                        }
                        default: {
                            v11 = 84;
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
        Zdz.a = var5;
        Zdz.d = new String[3];
    }

    private static String b(int n, int n2) {
        int n3 = (n ^ 0xFFFFF82F) & 0xFFFF;
        if (d[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 38;
                case 1 -> 200;
                case 2 -> 209;
                case 3 -> 129;
                case 4 -> 3;
                case 5 -> 63;
                case 6 -> 134;
                case 7 -> 24;
                case 8 -> 54;
                case 9 -> 27;
                case 10 -> 157;
                case 11 -> 235;
                case 12 -> 251;
                case 13 -> 152;
                case 14 -> 181;
                case 15 -> 82;
                case 16 -> 143;
                case 17 -> 159;
                case 18 -> 222;
                case 19 -> 16;
                case 20 -> 123;
                case 21 -> 18;
                case 22 -> 95;
                case 23 -> 208;
                case 24 -> 177;
                case 25 -> 225;
                case 26 -> 246;
                case 27 -> 204;
                case 28 -> 206;
                case 29 -> 65;
                case 30 -> 142;
                case 31 -> 154;
                case 32 -> 254;
                case 33 -> 191;
                case 34 -> 128;
                case 35 -> 100;
                case 36 -> 199;
                case 37 -> 107;
                case 38 -> 103;
                case 39 -> 163;
                case 40 -> 52;
                case 41 -> 99;
                case 42 -> 118;
                case 43 -> 214;
                case 44 -> 178;
                case 45 -> 155;
                case 46 -> 72;
                case 47 -> 21;
                case 48 -> 238;
                case 49 -> 230;
                case 50 -> 44;
                case 51 -> 187;
                case 52 -> 125;
                case 53 -> 135;
                case 54 -> 136;
                case 55 -> 126;
                case 56 -> 51;
                case 57 -> 144;
                case 58 -> 97;
                case 59 -> 30;
                case 60 -> 36;
                case 61 -> 86;
                case 62 -> 37;
                case 63 -> 0;
                case 64 -> 104;
                case 65 -> 90;
                case 66 -> 105;
                case 67 -> 116;
                case 68 -> 75;
                case 69 -> 247;
                case 70 -> 92;
                case 71 -> 133;
                case 72 -> 113;
                case 73 -> 253;
                case 74 -> 149;
                case 75 -> 198;
                case 76 -> 1;
                case 77 -> 50;
                case 78 -> 12;
                case 79 -> 110;
                case 80 -> 189;
                case 81 -> 236;
                case 82 -> 212;
                case 83 -> 201;
                case 84 -> 15;
                case 85 -> 73;
                case 86 -> 111;
                case 87 -> 192;
                case 88 -> 150;
                case 89 -> 138;
                case 90 -> 2;
                case 91 -> 190;
                case 92 -> 182;
                case 93 -> 80;
                case 94 -> 193;
                case 95 -> 211;
                case 96 -> 94;
                case 97 -> 197;
                case 98 -> 130;
                case 99 -> 34;
                case 100 -> 195;
                case 101 -> 67;
                case 102 -> 19;
                case 103 -> 102;
                case 104 -> 57;
                case 105 -> 162;
                case 106 -> 29;
                case 107 -> 240;
                case 108 -> 55;
                case 109 -> 219;
                case 110 -> 213;
                case 111 -> 229;
                case 112 -> 124;
                case 113 -> 218;
                case 114 -> 234;
                case 115 -> 242;
                case 116 -> 196;
                case 117 -> 161;
                case 118 -> 145;
                case 119 -> 167;
                case 120 -> 175;
                case 121 -> 23;
                case 122 -> 58;
                case 123 -> 188;
                case 124 -> 228;
                case 125 -> 89;
                case 126 -> 11;
                case 127 -> 243;
                case 128 -> 5;
                case 129 -> 59;
                case 130 -> 186;
                case 131 -> 153;
                case 132 -> 88;
                case 133 -> 147;
                case 134 -> 78;
                case 135 -> 106;
                case 136 -> 117;
                case 137 -> 164;
                case 138 -> 217;
                case 139 -> 223;
                case 140 -> 35;
                case 141 -> 179;
                case 142 -> 131;
                case 143 -> 49;
                case 144 -> 140;
                case 145 -> 56;
                case 146 -> 69;
                case 147 -> 9;
                case 148 -> 239;
                case 149 -> 32;
                case 150 -> 172;
                case 151 -> 166;
                case 152 -> 120;
                case 153 -> 26;
                case 154 -> 46;
                case 155 -> 252;
                case 156 -> 42;
                case 157 -> 220;
                case 158 -> 43;
                case 159 -> 68;
                case 160 -> 151;
                case 161 -> 146;
                case 162 -> 53;
                case 163 -> 64;
                case 164 -> 171;
                case 165 -> 14;
                case 166 -> 87;
                case 167 -> 17;
                case 168 -> 61;
                case 169 -> 109;
                case 170 -> 244;
                case 171 -> 232;
                case 172 -> 216;
                case 173 -> 79;
                case 174 -> 170;
                case 175 -> 205;
                case 176 -> 156;
                case 177 -> 165;
                case 178 -> 245;
                case 179 -> 137;
                case 180 -> 215;
                case 181 -> 127;
                case 182 -> 83;
                case 183 -> 74;
                case 184 -> 39;
                case 185 -> 227;
                case 186 -> 173;
                case 187 -> 84;
                case 188 -> 4;
                case 189 -> 62;
                case 190 -> 10;
                case 191 -> 20;
                case 192 -> 85;
                case 193 -> 231;
                case 194 -> 241;
                case 195 -> 7;
                case 196 -> 168;
                case 197 -> 60;
                case 198 -> 112;
                case 199 -> 221;
                case 200 -> 66;
                case 201 -> 13;
                case 202 -> 70;
                case 203 -> 203;
                case 204 -> 158;
                case 205 -> 122;
                case 206 -> 77;
                case 207 -> 101;
                case 208 -> 226;
                case 209 -> 81;
                case 210 -> 180;
                case 211 -> 93;
                case 212 -> 184;
                case 213 -> 141;
                case 214 -> 45;
                case 215 -> 160;
                case 216 -> 202;
                case 217 -> 121;
                case 218 -> 249;
                case 219 -> 31;
                case 220 -> 176;
                case 221 -> 169;
                case 222 -> 8;
                case 223 -> 185;
                case 224 -> 47;
                case 225 -> 40;
                case 226 -> 71;
                case 227 -> 139;
                case 228 -> 250;
                case 229 -> 41;
                case 230 -> 248;
                case 231 -> 233;
                case 232 -> 33;
                case 233 -> 194;
                case 234 -> 6;
                case 235 -> 237;
                case 236 -> 48;
                case 237 -> 22;
                case 238 -> 114;
                case 239 -> 255;
                case 240 -> 224;
                case 241 -> 132;
                case 242 -> 28;
                case 243 -> 148;
                case 244 -> 207;
                case 245 -> 210;
                case 246 -> 98;
                case 247 -> 174;
                case 248 -> 108;
                case 249 -> 91;
                case 250 -> 115;
                case 251 -> 96;
                case 252 -> 76;
                case 253 -> 119;
                case 254 -> 183;
                default -> 25;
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
            Zdz.d[n3] = new String(cArray).intern();
        }
        return d[n3];
    }
}

