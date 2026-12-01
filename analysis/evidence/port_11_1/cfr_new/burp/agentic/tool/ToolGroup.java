/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

import java.util.Arrays;
import java.util.List;

public final class ToolGroup
extends Enum<ToolGroup> {
    public static final /* enum */ ToolGroup SCOPE_AND_SETUP;
    public static final /* enum */ ToolGroup APPLICATION_EXPLORATION;
    public static final /* enum */ ToolGroup ATTACK_SURFACE_PRIORITIZATION;
    public static final /* enum */ ToolGroup VULNERABILITY_TESTING;
    public static final /* enum */ ToolGroup FINDING_VALIDATION;
    public static final /* enum */ ToolGroup ADVANCED_CUSTOM_SCRIPTS;
    public static final /* enum */ ToolGroup LEARNING;
    public static final /* enum */ ToolGroup INTERNAL;
    private final String label;
    private final String description;
    private static final ToolGroup[] $VALUES;

    public static ToolGroup[] values() {
        return (ToolGroup[])$VALUES.clone();
    }

    public static ToolGroup valueOf(String string) {
        return Enum.valueOf(ToolGroup.class, string);
    }

    private ToolGroup(String string2, String string3) {
        this.label = string2;
        this.description = string3;
    }

    public String label() {
        return this.label;
    }

    public String description() {
        return this.description;
    }

    public boolean isDiscoverable() {
        return this != INTERNAL;
    }

    public static List<ToolGroup> discoverable() {
        return Arrays.stream(ToolGroup.values()).filter(ToolGroup::isDiscoverable).toList();
    }

    private static ToolGroup[] $values() {
        return new ToolGroup[]{SCOPE_AND_SETUP, APPLICATION_EXPLORATION, ATTACK_SURFACE_PRIORITIZATION, VULNERABILITY_TESTING, FINDING_VALIDATION, ADVANCED_CUSTOM_SCRIPTS, LEARNING, INTERNAL};
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var0 = new String[24];
                var4_1 = 0;
                var3_2 = "}\u001b\u0017i\u001e5\nh\u0002\bk\b3\u0013l\u0007\bw\u0016\"\u0002s\u0005\u0017};7I>\u0015*H\"(Kw\u00133L'(W6\u0002\"S%\u0017}\u000f\u0011d\u00195\u000ex\u0014\u0004p\u0004\"\u0004q\u0014\u0014f\u0005?\u001bh\u0018\u0015j>+K2\u0004*^\"+L#\u000fkH.4Q>\u0018,\u000fo\b\bu\u0012)\nr\u000f\u0018v\u0012\"\u001elKn>)\u0005$\u00159U;3V{V\"R87@4\u0002kH#\"\u0005\u001a\u0019%H$>Dw7\u001buggD9\u0012kQ*)D0\u0013k]>3J:\u0017?Y/gG\"\u001a \u001c$7@%\u0017?U$)Vy\bp.&W9\u001f%[gh>5Kw\u0019)O.5S2\u0012k];7I>\u0015*H\"(Kw\u0014.T*1L8\u00039\u001c\")Q8V.J\"#@9\u0015.\u0011)&V2\u0012kH.4Q>\u0018,\u001c#>U8\u0002#Y8\"Vw\u0017%Xk7W>\u00199U?._2V*H?&F<V;]?/Vy\bu%3@%\u0018*P\u001d}?3D4\u001dfO>5C6\u0015.\u001c;5L8\u0004\"H\"=D#\u001f$R\u00acp.&W9V*R/gU%\u0017(H\"4@w\u0001.^k4@4\u00039U?>\u0005 \u001f?Tk\u0017J%\u0002\u0018K\" B2\u0004lOk\u0010@5V\u0018Y(2W>\u00022\u001c\n$D3\u0013&EqgC>\u0018/\u001c;5D4\u0002\"_.gI6\u00148\u001c*)Aw\u001a.]9)L9\u0011kL*3M$V*Hk3M2V>O.5\u0002$V'Y=\"I{V-S'+J V?T..Ww\u00069S,5@$\u0005g\u001c*)Aw\u001a*I%$Mw\u0017kP*%\u000bsn.$J%\u0012kH#\"\u00052\u0018,],\"H2\u0018?\u0010k4@#V?T.gD\"\u0002#S9._2\u0012k^$2K3\u00179EggL3\u0013%H\"!\\w\u0017;L'.F6\u0002\"S%4\tw\u0017%Xk7W2\u0006*N.gW2\u00038])+@w\u0005(]%gF8\u0018-U,2W6\u0002\"S%irx\"4F8\u0000.Nk\"K3\u0006$U%3V{V\nl\u00024\tw\u001f%L>3V{V9S'\"V{V<S9,C;\u0019<OggD9\u0012k_*7Q\"\u0004.Xk3W6\u0010-U(gG2\u0010$N.gC8\u0004&U% \u0005!\u0003'R.5D5\u001f'U?>\u00054\u0019%_'2V>\u0019%Oe\u0015j\u001e\u000bk\u0012$\n~\u0002\u000bl\u0003/\u0014h\u000e\u0014q\u001e8\f\bp\u000e\u0006w\u0019?\u0005{\u001d}\u001f\u0013d\u0014=\u0014o\u001e\u0015c\u00165\u000ec\u001b\u0015l\u0018$\u0002h\u0002\u001dd\u0003?\u0004rv}(3L!\u0013'Ek3@$\u0002kH#\"\u00052\u0000\"X.)F2[)]8\"Aw\u001e2L$3M2\u0005.Ok0L#\u001ek_$)Q%\u0019'P.#\u0005$\u0015*R8k\u0005'\u00172P$&A$Zk_>4Q8\u001bk_#\"F<\u0005g\u001c*)Aw\u0019>Hf(Cz\u0014*R/gA2\u0002._?.J9X\u008fx.$L3\u0013k]k$D9\u0012\"X*3@p\u0005kJ.5A>\u0015?\u001c*)Aw\u001f&L*$Qw\u00109S&gD!\u0017\"P*%I2V.J\"#@9\u0015.\u0010k7W2\u0005.N=\"\u0005%\u0013;N$#P4\u001f)P.g@!\u001f/Y%$@{V*R/gA8\u0015>Q.)Qw\u0010\"R/.K0\u0005g\u001c9\"H2\u0012\"]?.J9V*R/gL$\u0005>Y8i5~>5Uw7\u0002\u001c;+P:\u0014\"R,gQ?\u0017?\u001c\"4\u00059\u0019?\u001c*gP$\u00139\u001c(&U6\u0014\"P\"3\\w\u00119S>7\u000b\u0012z\u0002\ta\u001e8\fc\u001d\u0006i\u001e2\nh\u0002\bk\u0017}/1D9\u0015.Xk\u0004P$\u0002$Qk\u0014F%\u001f;H8\u0012z\")A>\u0018,\u001c=&I>\u0012*H\"(K";
                var5_3 = "}\u001b\u0017i\u001e5\nh\u0002\bk\b3\u0013l\u0007\bw\u0016\"\u0002s\u0005\u0017};7I>\u0015*H\"(Kw\u00133L'(W6\u0002\"S%\u0017}\u000f\u0011d\u00195\u000ex\u0014\u0004p\u0004\"\u0004q\u0014\u0014f\u0005?\u001bh\u0018\u0015j>+K2\u0004*^\"+L#\u000fkH.4Q>\u0018,\u000fo\b\bu\u0012)\nr\u000f\u0018v\u0012\"\u001elKn>)\u0005$\u00159U;3V{V\"R87@4\u0002kH#\"\u0005\u001a\u0019%H$>Dw7\u001buggD9\u0012kQ*)D0\u0013k]>3J:\u0017?Y/gG\"\u001a \u001c$7@%\u0017?U$)Vy\bp.&W9\u001f%[gh>5Kw\u0019)O.5S2\u0012k];7I>\u0015*H\"(Kw\u0014.T*1L8\u00039\u001c\")Q8V.J\"#@9\u0015.\u0011)&V2\u0012kH.4Q>\u0018,\u001c#>U8\u0002#Y8\"Vw\u0017%Xk7W>\u00199U?._2V*H?&F<V;]?/Vy\bu%3@%\u0018*P\u001d}?3D4\u001dfO>5C6\u0015.\u001c;5L8\u0004\"H\"=D#\u001f$R\u00acp.&W9V*R/gU%\u0017(H\"4@w\u0001.^k4@4\u00039U?>\u0005 \u001f?Tk\u0017J%\u0002\u0018K\" B2\u0004lOk\u0010@5V\u0018Y(2W>\u00022\u001c\n$D3\u0013&EqgC>\u0018/\u001c;5D4\u0002\"_.gI6\u00148\u001c*)Aw\u001a.]9)L9\u0011kL*3M$V*Hk3M2V>O.5\u0002$V'Y=\"I{V-S'+J V?T..Ww\u00069S,5@$\u0005g\u001c*)Aw\u001a*I%$Mw\u0017kP*%\u000bsn.$J%\u0012kH#\"\u00052\u0018,],\"H2\u0018?\u0010k4@#V?T.gD\"\u0002#S9._2\u0012k^$2K3\u00179EggL3\u0013%H\"!\\w\u0017;L'.F6\u0002\"S%4\tw\u0017%Xk7W2\u0006*N.gW2\u00038])+@w\u0005(]%gF8\u0018-U,2W6\u0002\"S%irx\"4F8\u0000.Nk\"K3\u0006$U%3V{V\nl\u00024\tw\u001f%L>3V{V9S'\"V{V<S9,C;\u0019<OggD9\u0012k_*7Q\"\u0004.Xk3W6\u0010-U(gG2\u0010$N.gC8\u0004&U% \u0005!\u0003'R.5D5\u001f'U?>\u00054\u0019%_'2V>\u0019%Oe\u0015j\u001e\u000bk\u0012$\n~\u0002\u000bl\u0003/\u0014h\u000e\u0014q\u001e8\f\bp\u000e\u0006w\u0019?\u0005{\u001d}\u001f\u0013d\u0014=\u0014o\u001e\u0015c\u00165\u000ec\u001b\u0015l\u0018$\u0002h\u0002\u001dd\u0003?\u0004rv}(3L!\u0013'Ek3@$\u0002kH#\"\u00052\u0000\"X.)F2[)]8\"Aw\u001e2L$3M2\u0005.Ok0L#\u001ek_$)Q%\u0019'P.#\u0005$\u0015*R8k\u0005'\u00172P$&A$Zk_>4Q8\u001bk_#\"F<\u0005g\u001c*)Aw\u0019>Hf(Cz\u0014*R/gA2\u0002._?.J9X\u008fx.$L3\u0013k]k$D9\u0012\"X*3@p\u0005kJ.5A>\u0015?\u001c*)Aw\u001f&L*$Qw\u00109S&gD!\u0017\"P*%I2V.J\"#@9\u0015.\u0010k7W2\u0005.N=\"\u0005%\u0013;N$#P4\u001f)P.g@!\u001f/Y%$@{V*R/gA8\u0015>Q.)Qw\u0010\"R/.K0\u0005g\u001c9\"H2\u0012\"]?.J9V*R/gL$\u0005>Y8i5~>5Uw7\u0002\u001c;+P:\u0014\"R,gQ?\u0017?\u001c\"4\u00059\u0019?\u001c*gP$\u00139\u001c(&U6\u0014\"P\"3\\w\u00119S>7\u000b\u0012z\u0002\ta\u001e8\fc\u001d\u0006i\u001e2\nh\u0002\bk\u0017}/1D9\u0015.Xk\u0004P$\u0002$Qk\u0014F%\u001f;H8\u0012z\")A>\u0018,\u001c=&I>\u0012*H\"(K".length();
                var2_4 = 23;
                var1_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 114;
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
                    var3_2 = "}::G D8@=uD \u0010,^\bg\u0017\u0001r\u0017*\u0018b";
                    var5_3 = "}::G D8@=uD \u0010,^\bg\u0017\u0001r\u0017*\u0018b".length();
                    var2_4 = 15;
                    var1_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 96;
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
                            v15 = 57;
                            break;
                        }
                        case 2: {
                            v15 = 53;
                            break;
                        }
                        case 3: {
                            v15 = 87;
                            break;
                        }
                        case 4: {
                            v15 = 37;
                            break;
                        }
                        case 5: {
                            v15 = 4;
                            break;
                        }
                        default: {
                            v15 = 57;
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
        ToolGroup.SCOPE_AND_SETUP = new ToolGroup(var0[22], var0[11]);
        ToolGroup.APPLICATION_EXPLORATION = new ToolGroup(var0[1], var0[12]);
        ToolGroup.ATTACK_SURFACE_PRIORITIZATION = new ToolGroup(var0[9], var0[7]);
        ToolGroup.VULNERABILITY_TESTING = new ToolGroup(var0[3], var0[16]);
        ToolGroup.FINDING_VALIDATION = new ToolGroup(var0[21], var0[17]);
        ToolGroup.ADVANCED_CUSTOM_SCRIPTS = new ToolGroup(var0[20], var0[5]);
        ToolGroup.LEARNING = new ToolGroup(var0[6], var0[10]);
        ToolGroup.INTERNAL = new ToolGroup(var0[8], var0[18]);
        ToolGroup.$VALUES = ToolGroup.$values();
    }
}

