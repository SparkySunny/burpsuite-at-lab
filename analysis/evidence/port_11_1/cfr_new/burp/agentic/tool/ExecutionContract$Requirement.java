/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

public final class ExecutionContract$Requirement
extends Enum<ExecutionContract$Requirement> {
    public static final /* enum */ ExecutionContract$Requirement NONE;
    public static final /* enum */ ExecutionContract$Requirement REQUIRED;
    private static final ExecutionContract$Requirement[] $VALUES;

    public static ExecutionContract$Requirement[] values() {
        return (ExecutionContract$Requirement[])$VALUES.clone();
    }

    public static ExecutionContract$Requirement valueOf(String string) {
        return Enum.valueOf(ExecutionContract$Requirement.class, string);
    }

    private static ExecutionContract$Requirement[] $values() {
        return new ExecutionContract$Requirement[]{NONE, REQUIRED};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block13: {
            var0 = new String[2];
            var4_1 = 0;
            var3_2 = "}\\ \u0018\baV?\by0\u0017w";
            var5_3 = "}\\ \u0018\baV?\by0\u0017w".length();
            var2_4 = 4;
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
            v4 = 112;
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
                            v11 = 67;
                            break;
                        }
                        case 1: {
                            v11 = 99;
                            break;
                        }
                        case 2: {
                            v11 = 30;
                            break;
                        }
                        case 3: {
                            v11 = 45;
                            break;
                        }
                        case 4: {
                            v11 = 64;
                            break;
                        }
                        case 5: {
                            v11 = 18;
                            break;
                        }
                        default: {
                            v11 = 34;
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
        ExecutionContract$Requirement.NONE = new ExecutionContract$Requirement();
        ExecutionContract$Requirement.REQUIRED = new ExecutionContract$Requirement();
        ExecutionContract$Requirement.$VALUES = ExecutionContract$Requirement.$values();
    }
}

