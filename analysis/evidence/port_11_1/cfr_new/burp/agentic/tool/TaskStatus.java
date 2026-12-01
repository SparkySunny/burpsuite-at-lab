/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

import burp.agentic.tool.BurpProduct;

public final class TaskStatus
extends Enum<TaskStatus> {
    public static final /* enum */ TaskStatus WORKING;
    public static final /* enum */ TaskStatus COMPLETED;
    public static final /* enum */ TaskStatus FAILED;
    public static final /* enum */ TaskStatus CANCELLED;
    private final String wireValue;
    private static final TaskStatus[] $VALUES;
    private static final String[] a;
    private static final String[] b;

    public static TaskStatus[] values() {
        return (TaskStatus[])$VALUES.clone();
    }

    public static TaskStatus valueOf(String string) {
        return Enum.valueOf(TaskStatus.class, string);
    }

    private TaskStatus(String string2) {
        this.wireValue = string2;
    }

    public String wireValue() {
        return this.wireValue;
    }

    public boolean isTerminal() {
        boolean bl;
        try {
            bl = this != WORKING;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw TaskStatus.a(illegalArgumentException);
        }
        return bl;
    }

    public static TaskStatus fromWire(String string) {
        TaskStatus[] taskStatusArray = TaskStatus.values();
        int n = taskStatusArray.length;
        String[] stringArray = BurpProduct.Zs();
        for (int i = 0; i < n; ++i) {
            TaskStatus taskStatus = taskStatusArray[i];
            try {
                if (!taskStatus.wireValue.equals(string)) continue;
                return taskStatus;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw TaskStatus.a(illegalArgumentException);
            }
        }
        throw new IllegalArgumentException(TaskStatus.a(27913, 10798) + string);
    }

    private static TaskStatus[] $values() {
        return new TaskStatus[]{WORKING, COMPLETED, FAILED, CANCELLED};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[9];
                var3_1 = 0;
                var2_2 = "\u00ff\u00ce\u00dcK\u00cbM\u00a2\u00b5,\t\u00d0\u001c:\u00cd}\u00e5D\u0088\u00eb\tY\u00af\fc\u00d5Le\u0091\u00d0\u00061\u00cb\u00a0<\u00cd9\u0007\u00d2?\u00f0n\u00b7\u009a\u009b\u0006e\u00df.\u00ba\u0018\u00ed\u0015\u00f0\u00f7\u00cbS\u00ec\u0081?9\u00d6#3\u00bed\u00ecl\u0007B\u00b8=\u00c9\u00d4";
                var4_3 = "\u00ff\u00ce\u00dcK\u00cbM\u00a2\u00b5,\t\u00d0\u001c:\u00cd}\u00e5D\u0088\u00eb\tY\u00af\fc\u00d5Le\u0091\u00d0\u00061\u00cb\u00a0<\u00cd9\u0007\u00d2?\u00f0n\u00b7\u009a\u009b\u0006e\u00df.\u00ba\u0018\u00ed\u0015\u00f0\u00f7\u00cbS\u00ec\u0081?9\u00d6#3\u00bed\u00ecl\u0007B\u00b8=\u00c9\u00d4".length();
                var1_4 = 9;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 31;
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
                    var2_2 = "9\u0096j\u00f1\u001a\u000f\u00c5\u00b8\u00b6\u0007\u0085\u00ffw\u001b*YE";
                    var4_3 = "9\u0096j\u00f1\u001a\u000f\u00c5\u00b8\u00b6\u0007\u0085\u00ffw\u001b*YE".length();
                    var1_4 = 9;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 94;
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
                            v15 = 108;
                            break;
                        }
                        case 1: {
                            v15 = 84;
                            break;
                        }
                        case 2: {
                            v15 = 48;
                            break;
                        }
                        case 3: {
                            v15 = 22;
                            break;
                        }
                        case 4: {
                            v15 = 6;
                            break;
                        }
                        case 5: {
                            v15 = 1;
                            break;
                        }
                        default: {
                            v15 = 114;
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
        TaskStatus.a = var5;
        TaskStatus.b = new String[9];
        TaskStatus.WORKING = new TaskStatus(TaskStatus.a(27915, -18317));
        TaskStatus.COMPLETED = new TaskStatus(TaskStatus.a(27919, 25962));
        TaskStatus.FAILED = new TaskStatus(TaskStatus.a(27914, 26594));
        TaskStatus.CANCELLED = new TaskStatus(TaskStatus.a(27918, -27104));
        TaskStatus.$VALUES = TaskStatus.$values();
    }

    private static IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
        return illegalArgumentException;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x6D0F) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 142;
                case 1 -> 49;
                case 2 -> 92;
                case 3 -> 39;
                case 4 -> 135;
                case 5 -> 215;
                case 6 -> 15;
                case 7 -> 219;
                case 8 -> 104;
                case 9 -> 12;
                case 10 -> 230;
                case 11 -> 133;
                case 12 -> 10;
                case 13 -> 115;
                case 14 -> 229;
                case 15 -> 121;
                case 16 -> 235;
                case 17 -> 129;
                case 18 -> 61;
                case 19 -> 119;
                case 20 -> 126;
                case 21 -> 161;
                case 22 -> 114;
                case 23 -> 200;
                case 24 -> 198;
                case 25 -> 242;
                case 26 -> 17;
                case 27 -> 74;
                case 28 -> 122;
                case 29 -> 243;
                case 30 -> 105;
                case 31 -> 16;
                case 32 -> 40;
                case 33 -> 28;
                case 34 -> 13;
                case 35 -> 221;
                case 36 -> 124;
                case 37 -> 194;
                case 38 -> 131;
                case 39 -> 91;
                case 40 -> 156;
                case 41 -> 228;
                case 42 -> 251;
                case 43 -> 226;
                case 44 -> 106;
                case 45 -> 203;
                case 46 -> 67;
                case 47 -> 23;
                case 48 -> 193;
                case 49 -> 72;
                case 50 -> 232;
                case 51 -> 63;
                case 52 -> 84;
                case 53 -> 0;
                case 54 -> 90;
                case 55 -> 176;
                case 56 -> 1;
                case 57 -> 45;
                case 58 -> 189;
                case 59 -> 136;
                case 60 -> 7;
                case 61 -> 237;
                case 62 -> 178;
                case 63 -> 130;
                case 64 -> 89;
                case 65 -> 22;
                case 66 -> 172;
                case 67 -> 166;
                case 68 -> 125;
                case 69 -> 245;
                case 70 -> 68;
                case 71 -> 103;
                case 72 -> 159;
                case 73 -> 244;
                case 74 -> 113;
                case 75 -> 231;
                case 76 -> 252;
                case 77 -> 217;
                case 78 -> 51;
                case 79 -> 147;
                case 80 -> 196;
                case 81 -> 101;
                case 82 -> 238;
                case 83 -> 8;
                case 84 -> 225;
                case 85 -> 246;
                case 86 -> 110;
                case 87 -> 160;
                case 88 -> 76;
                case 89 -> 118;
                case 90 -> 218;
                case 91 -> 99;
                case 92 -> 46;
                case 93 -> 31;
                case 94 -> 145;
                case 95 -> 120;
                case 96 -> 141;
                case 97 -> 56;
                case 98 -> 77;
                case 99 -> 36;
                case 100 -> 205;
                case 101 -> 54;
                case 102 -> 247;
                case 103 -> 210;
                case 104 -> 134;
                case 105 -> 78;
                case 106 -> 26;
                case 107 -> 169;
                case 108 -> 201;
                case 109 -> 93;
                case 110 -> 154;
                case 111 -> 73;
                case 112 -> 213;
                case 113 -> 179;
                case 114 -> 187;
                case 115 -> 202;
                case 116 -> 162;
                case 117 -> 206;
                case 118 -> 53;
                case 119 -> 9;
                case 120 -> 11;
                case 121 -> 14;
                case 122 -> 38;
                case 123 -> 248;
                case 124 -> 75;
                case 125 -> 208;
                case 126 -> 71;
                case 127 -> 128;
                case 128 -> 132;
                case 129 -> 81;
                case 130 -> 37;
                case 131 -> 88;
                case 132 -> 241;
                case 133 -> 65;
                case 134 -> 57;
                case 135 -> 98;
                case 136 -> 224;
                case 137 -> 59;
                case 138 -> 18;
                case 139 -> 47;
                case 140 -> 123;
                case 141 -> 204;
                case 142 -> 87;
                case 143 -> 139;
                case 144 -> 64;
                case 145 -> 144;
                case 146 -> 112;
                case 147 -> 240;
                case 148 -> 95;
                case 149 -> 27;
                case 150 -> 151;
                case 151 -> 35;
                case 152 -> 177;
                case 153 -> 79;
                case 154 -> 52;
                case 155 -> 150;
                case 156 -> 168;
                case 157 -> 216;
                case 158 -> 102;
                case 159 -> 94;
                case 160 -> 107;
                case 161 -> 157;
                case 162 -> 25;
                case 163 -> 96;
                case 164 -> 2;
                case 165 -> 97;
                case 166 -> 108;
                case 167 -> 43;
                case 168 -> 223;
                case 169 -> 182;
                case 170 -> 190;
                case 171 -> 83;
                case 172 -> 30;
                case 173 -> 58;
                case 174 -> 207;
                case 175 -> 188;
                case 176 -> 152;
                case 177 -> 86;
                case 178 -> 250;
                case 179 -> 32;
                case 180 -> 239;
                case 181 -> 6;
                case 182 -> 185;
                case 183 -> 117;
                case 184 -> 170;
                case 185 -> 214;
                case 186 -> 153;
                case 187 -> 20;
                case 188 -> 253;
                case 189 -> 4;
                case 190 -> 69;
                case 191 -> 255;
                case 192 -> 181;
                case 193 -> 195;
                case 194 -> 62;
                case 195 -> 60;
                case 196 -> 80;
                case 197 -> 24;
                case 198 -> 149;
                case 199 -> 82;
                case 200 -> 175;
                case 201 -> 158;
                case 202 -> 164;
                case 203 -> 199;
                case 204 -> 19;
                case 205 -> 3;
                case 206 -> 165;
                case 207 -> 249;
                case 208 -> 100;
                case 209 -> 186;
                case 210 -> 48;
                case 211 -> 33;
                case 212 -> 183;
                case 213 -> 191;
                case 214 -> 137;
                case 215 -> 34;
                case 216 -> 44;
                case 217 -> 66;
                case 218 -> 174;
                case 219 -> 127;
                case 220 -> 184;
                case 221 -> 143;
                case 222 -> 148;
                case 223 -> 236;
                case 224 -> 171;
                case 225 -> 233;
                case 226 -> 55;
                case 227 -> 163;
                case 228 -> 209;
                case 229 -> 50;
                case 230 -> 21;
                case 231 -> 85;
                case 232 -> 173;
                case 233 -> 220;
                case 234 -> 211;
                case 235 -> 197;
                case 236 -> 192;
                case 237 -> 116;
                case 238 -> 70;
                case 239 -> 29;
                case 240 -> 42;
                case 241 -> 146;
                case 242 -> 41;
                case 243 -> 212;
                case 244 -> 140;
                case 245 -> 155;
                case 246 -> 109;
                case 247 -> 222;
                case 248 -> 111;
                case 249 -> 234;
                case 250 -> 180;
                case 251 -> 167;
                case 252 -> 5;
                case 253 -> 254;
                case 254 -> 138;
                default -> 227;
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
            TaskStatus.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

