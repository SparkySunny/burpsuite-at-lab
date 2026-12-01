/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

public final class BurpProduct
extends Enum<BurpProduct> {
    public static final /* enum */ BurpProduct PRO;
    public static final /* enum */ BurpProduct DAST;
    private static final /* synthetic */ BurpProduct[] $VALUES;
    private static String[] Zx;

    public static BurpProduct[] values() {
        return (BurpProduct[])$VALUES.clone();
    }

    public static BurpProduct valueOf(String string) {
        return Enum.valueOf(BurpProduct.class, string);
    }

    private static /* synthetic */ BurpProduct[] $values() {
        return new BurpProduct[]{PRO, DAST};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var0 = new String[2];
            var4_1 = 0;
            var3_2 = "\u00020o\u0004\u0016#s\u001e";
            var5_3 = "\u00020o\u0004\u0016#s\u001e".length();
            var2_4 = 3;
            var1_5 = -1;
            BurpProduct.ZU(new String[5]);
lbl8:
            // 2 sources

            while (true) {
                continue;
                break;
            }
lbl10:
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
            v4 = 21;
            v5 = v2;
            v6 = v3;
            if (v3 > 1) ** GOTO lbl68
            do {
                v7 = v4;
                v5 = v5;
                v8 = v5;
                v9 = v4;
                v10 = var6_6;
                while (true) {
                    switch (var6_6 % 7) {
                        case 0: {
                            v11 = 71;
                            break;
                        }
                        case 1: {
                            v11 = 119;
                            break;
                        }
                        case 2: {
                            v11 = 53;
                            break;
                        }
                        case 3: {
                            v11 = 95;
                            break;
                        }
                        case 4: {
                            v11 = 105;
                            break;
                        }
                        case 5: {
                            v11 = 124;
                            break;
                        }
                        default: {
                            v11 = 117;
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
lbl68:
                // 2 sources

                v0 = v5;
                v6 = v6;
            } while (v6 > var6_6);
            ** while (true)
        }
        BurpProduct.PRO = new BurpProduct();
        BurpProduct.DAST = new BurpProduct();
        BurpProduct.$VALUES = BurpProduct.$values();
    }

    public static void ZU(String[] stringArray) {
        Zx = stringArray;
    }

    public static String[] Zs() {
        return Zx;
    }
}

