/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

public final class ExecutionContract$Lifecycle
extends Enum<ExecutionContract$Lifecycle> {
    public static final /* enum */ ExecutionContract$Lifecycle LAUNCH;
    public static final /* enum */ ExecutionContract$Lifecycle RESUME;
    private static final ExecutionContract$Lifecycle[] $VALUES;

    public static ExecutionContract$Lifecycle[] values() {
        return (ExecutionContract$Lifecycle[])$VALUES.clone();
    }

    public static ExecutionContract$Lifecycle valueOf(String string) {
        return Enum.valueOf(ExecutionContract$Lifecycle.class, string);
    }

    private static ExecutionContract$Lifecycle[] $values() {
        return new ExecutionContract$Lifecycle[]{LAUNCH, RESUME};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var0 = new String[2];
            var4_1 = 0;
            var3_2 = "V\u007fI-Ac\u0006H{O6On";
            var5_3 = "V\u007fI-Ac\u0006H{O6On".length();
            var2_4 = 6;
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
            v4 = 40;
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
                            v11 = 44;
                            break;
                        }
                        case 1: {
                            v11 = 18;
                            break;
                        }
                        case 2: {
                            v11 = 50;
                            break;
                        }
                        case 3: {
                            v11 = 80;
                            break;
                        }
                        case 4: {
                            v11 = 36;
                            break;
                        }
                        case 5: {
                            v11 = 14;
                            break;
                        }
                        default: {
                            v11 = 116;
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
        ExecutionContract$Lifecycle.LAUNCH = new ExecutionContract$Lifecycle();
        ExecutionContract$Lifecycle.RESUME = new ExecutionContract$Lifecycle();
        ExecutionContract$Lifecycle.$VALUES = ExecutionContract$Lifecycle.$values();
    }
}

