/*
 * Decompiled with CFR 0.152.
 */
package burp;

import burp.Ziy5;
import burp.Znz7;
import burp.Zo_4;
import burp.Ztkw;
import burp.Ztz0;
import burp.Zvz7;

public class Ztbk {
    public static final boolean Zg = false;
    public static final boolean Zz = false;
    public static final boolean Zy = false;
    public static final boolean Za = true;
    public static final Zo_4 Zk;
    public static final boolean ZH = false;
    public static final boolean Z_ = false;
    public static final boolean Zd = false;
    public static final boolean ZN = false;
    public static final boolean ZB = false;
    public static final boolean ZO = false;
    public static final boolean ZI = false;
    public static final boolean Ze = false;
    public static final String ZC;
    public static final String Zu;
    public static final short ZE = 231;
    public static final short ZZ = 231;
    public static final short Zs = 3;
    public static final Znz7 ZA;
    public static final Zvz7 Zn;
    public static final Ziy5 Zv;
    public static final Ztkw ZR;
    public static final Ztz0 ZM;

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var0 = new String[2];
            var4_1 = 0;
            var3_2 = "ni@3m\bBEhW\t\u001e,\u0000ucj\u0006\u0002-";
            var5_3 = "ni@3m\bBEhW\t\u001e,\u0000ucj\u0006\u0002-".length();
            var2_4 = 10;
            var1_5 = -1;
lbl7:
            // 2 sources

            while (true) {
                continue;
                break;
            }
lbl9:
            // 1 sources

            while (true) {
                var0[var4_1++] = new String(v0).intern();
                if ((var1_5 += var2_4) < var5_3) {
                    var2_4 = var3_2.charAt(var1_5);
                    ** continue;
                }
                break block13;
                break;
            }
            v1 = ++var1_5;
            v2 = var3_2.substring(v1, v1 + var2_4).toCharArray();
            v3 = v2.length;
            var6_6 = 0;
            v4 = 48;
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
                            v11 = 28;
                            break;
                        }
                        case 1: {
                            v11 = 44;
                            break;
                        }
                        case 2: {
                            v11 = 2;
                            break;
                        }
                        case 3: {
                            v11 = 115;
                            break;
                        }
                        case 4: {
                            v11 = 125;
                            break;
                        }
                        case 5: {
                            v11 = 107;
                            break;
                        }
                        default: {
                            v11 = 7;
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
        Ztbk.ZC = var0[1];
        Ztbk.Zu = var0[0];
        Ztbk.Zk = Zo_4.DEBUG;
        Ztbk.ZA = Znz7.PRODUCTION;
        Ztbk.Zn = Zvz7.PRODUCTION;
        Ztbk.Zv = Ziy5.PROD;
        Ztbk.ZR = Ztkw.PROD;
        Ztbk.ZM = Ztz0.PROD;
    }
}

