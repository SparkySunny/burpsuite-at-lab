/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

public final class WithholdingReason
extends Enum<WithholdingReason> {
    public static final /* enum */ WithholdingReason UNSUPPORTED_BY_RUNTIME;
    public static final /* enum */ WithholdingReason PRODUCT_POLICY;
    public static final /* enum */ WithholdingReason UNSAFE_UNATTENDED;
    public static final /* enum */ WithholdingReason UNBOUNDED_TARGET_IMPACT;
    public static final /* enum */ WithholdingReason NOT_YET_BENCHMARKED;
    private static final /* synthetic */ WithholdingReason[] $VALUES;

    public static WithholdingReason[] values() {
        return (WithholdingReason[])$VALUES.clone();
    }

    public static WithholdingReason valueOf(String string) {
        return Enum.valueOf(WithholdingReason.class, string);
    }

    private static /* synthetic */ WithholdingReason[] $values() {
        return new WithholdingReason[]{UNSUPPORTED_BY_RUNTIME, PRODUCT_POLICY, UNSAFE_UNATTENDED, UNBOUNDED_TARGET_IMPACT, NOT_YET_BENCHMARKED};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var0 = new String[5];
                var4_1 = 0;
                var3_2 = "?0\u000fzI5\u0007?0\u001do[5\u0016.;\u0018\u0013$1\bdV5\f5<\u0019uL8\u0015+,\u0017~K\u0016?0\u000fn_ \u00178*\u0019\u007fP2\u00015,\tu[9\u0015/";
                var5_3 = "?0\u000fzI5\u0007?0\u001do[5\u0016.;\u0018\u0013$1\bdV5\f5<\u0019uL8\u0015+,\u0017~K\u0016?0\u000fn_ \u00178*\u0019\u007fP2\u00015,\tu[9\u0015/".length();
                var2_4 = 17;
                var1_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 36;
                    v1 = ++var1_5;
                    v2 = var3_2.substring(v1, v1 + var2_4);
                    v3 = -1;
                    break block19;
                    break;
                }
lbl13:
                // 1 sources

                while (true) {
                    var0[var4_1++] = v4.intern();
                    if ((var1_5 += var2_4) < var5_3) {
                        var2_4 = var3_2.charAt(var1_5);
                        ** continue;
                    }
                    var3_2 = "K]b\u000e+B}D_b\u00067Bp\u0017NAo\u0005+Om^Kr\u001e?Sn^[r\u00033QhX[";
                    var5_3 = "K]b\u000e+B}D_b\u00067Bp\u0017NAo\u0005+Om^Kr\u001e?Sn^[r\u00033QhX[".length();
                    var2_4 = 14;
                    var1_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 85;
                        v5 = ++var1_5;
                        v2 = var3_2.substring(v5, v5 + var2_4);
                        v3 = 0;
                        break block19;
                        break;
                    }
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var0[var4_1++] = v4.intern();
                    if ((var1_5 += var2_4) < var5_3) {
                        var2_4 = var3_2.charAt(var1_5);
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
                            v15 = 78;
                            break;
                        }
                        case 1: {
                            v15 = 90;
                            break;
                        }
                        case 2: {
                            v15 = 120;
                            break;
                        }
                        case 3: {
                            v15 = 31;
                            break;
                        }
                        case 4: {
                            v15 = 43;
                            break;
                        }
                        case 5: {
                            v15 = 84;
                            break;
                        }
                        default: {
                            v15 = 124;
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
        WithholdingReason.UNSUPPORTED_BY_RUNTIME = new WithholdingReason();
        WithholdingReason.PRODUCT_POLICY = new WithholdingReason();
        WithholdingReason.UNSAFE_UNATTENDED = new WithholdingReason();
        WithholdingReason.UNBOUNDED_TARGET_IMPACT = new WithholdingReason();
        WithholdingReason.NOT_YET_BENCHMARKED = new WithholdingReason();
        WithholdingReason.$VALUES = WithholdingReason.$values();
    }
}

