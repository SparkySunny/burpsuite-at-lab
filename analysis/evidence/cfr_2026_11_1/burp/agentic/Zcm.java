/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Z_mq;
import burp.Zgd2;
import burp.Zgkh;
import burp.Zjfn;
import burp.Zrlf;
import burp.Zrqz;
import burp.Zsju;
import burp.Zte2;
import burp.Zzz;
import burp.agentic.Z_3;
import burp.agentic.Zaq;
import burp.agentic.Zdw;
import burp.agentic.Zf6;
import burp.agentic.Zg_;
import burp.agentic.Zgb;
import burp.agentic.Zia;
import burp.agentic.Zjr;
import burp.agentic.Zmk;
import burp.agentic.Zp6;
import burp.agentic.Zpj;
import burp.agentic.Zs3;
import burp.agentic.Zu3;
import burp.agentic.Zum;
import burp.agentic.Zwa;
import burp.agentic.tool.AiTool;
import burp.agentic.tool.AiToolMetadata;
import burp.agentic.tool.McpBurpTool;
import burp.agentic.tool.PreviewProjection;
import burp.agentic.tool.Previewable;
import burp.agentic.tool.ToolInvocation;
import burp.agentic.tool.ToolResult;
import burp.agentic.toolargs.HttpVersionSpec;
import burp.agentic.toolargs.SendRequestArtifactArgs;
import burp.agentic.toolresults.SendRequestArtifactResult;
import com.google.inject.Zm;
import com.google.inject.Zn;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.UnaryOperator;
import java.util.regex.PatternSyntaxException;
import net.portswigger.Zkf;
import net.portswigger.Zwte;

@Zn
@AiToolMetadata(value=McpBurpTool.SEND_REQUEST)
public class Zcm
implements AiTool<SendRequestArtifactArgs, SendRequestArtifactResult>,
Previewable<SendRequestArtifactArgs> {
    private final Zmk Zj;
    private final Zum ZD;
    private final Zjr ZQ;
    private final Zgb Zu;
    private final Zgd2 ZC;
    private final Zsju ZS;
    private final Zdw ZL;
    private static final String[] a;
    private static final String[] b;

    @Zm
    public Zcm(Zmk zmk, Zum zum, Zjr zjr, Zgb zgb, @Zgkh Zgd2 zgd2, @Zgkh Zsju zsju, Zdw zdw) {
        this.Zj = zmk;
        this.ZD = zum;
        this.ZQ = zjr;
        this.Zu = zgb;
        this.ZC = zgd2;
        this.ZS = zsju;
        this.ZL = zdw;
    }

    public ToolInvocation<SendRequestArtifactResult> Za(SendRequestArtifactArgs sendRequestArtifactArgs) {
        Zs3 zs3 = this.Zj.ZL(sendRequestArtifactArgs.spec(), Zcm.a(5365, 16683));
        try {
            if (zs3.Zhz()) {
                return ToolInvocation.immediate(ToolResult.error(zs3.Zhh()));
            }
        }
        catch (MatchException matchException) {
            throw Zcm.a(matchException);
        }
        Zwa zwa = zs3.Zhn();
        String string = zs3.ZhT();
        HttpVersionSpec httpVersionSpec = zs3.Zhu();
        Z_3 z_3 = new Z_3(sendRequestArtifactArgs.followRedirects().orElse(false), zs3.ZhF());
        List<String> list = Zg_.Zt(sendRequestArtifactArgs.patterns());
        boolean bl = sendRequestArtifactArgs.caseInsensitive().orElse(false);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Zaq zaq = new Zaq();
        zaq.Zp(() -> Zcm.lambda$call$0(atomicBoolean));
        Thread.ofVirtual().start(() -> this.lambda$call$1(zaq, zwa, string, httpVersionSpec, z_3, list, bl, atomicBoolean));
        return ToolInvocation.async(zaq);
    }

    public PreviewProjection ZP(SendRequestArtifactArgs sendRequestArtifactArgs) {
        return this.Zj.Zj(sendRequestArtifactArgs.spec(), Zcm.a(5369, 25992), true);
    }

    private ToolResult<SendRequestArtifactResult> Zt(Zwa zwa, String string, HttpVersionSpec httpVersionSpec, Z_3 z_3, List<String> list, boolean bl, AtomicBoolean atomicBoolean) throws Exception {
        Zjfn zjfn = this.Zj.Zg(zwa.ZP(this.ZS), httpVersionSpec);
        Zf6 zf6 = this.ZQ.Zg(zjfn, z_3, atomicBoolean);
        Zrlf zrlf = zf6.ZYq();
        Zte2 zte2 = Zzz.Zf(zjfn.ZQ(), zrlf.Zw(), Z_mq.HTML_HEAD_ANALYSIS, this.ZC);
        Zia zia = this.Zu.ZW(zrlf, zte2, zwa.id(), zf6.ZYI(), zf6.ZYB());
        UnaryOperator unaryOperator = arg_0 -> Zcm.lambda$doSend$0(httpVersionSpec, zjfn, zia, arg_0);
        Zwa zwa2 = this.ZD.ZL(zwa.id(), Zwa.class, unaryOperator).orElseGet(() -> Zcm.lambda$doSend$1(unaryOperator, zwa));
        String string2 = this.ZC(zia, list, bl);
        return Zcm.Zk(zwa2, zia, string, Zcm.ZL(zrlf), string2);
    }

    /*
     * Exception decompiling
     */
    private static String ZL(Zrlf var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 2[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private String ZC(Zia zia, List<String> list, boolean bl) {
        String string;
        byte[] byArray = Zcm.ZC(zia);
        try {
            string = list.isEmpty() ? this.Zf(zia.id(), byArray) : this.Ze(zia.id(), byArray, list, bl);
        }
        catch (MatchException matchException) {
            throw Zcm.a(matchException);
        }
        return string;
    }

    private String Ze(String string, byte[] byArray, List<String> list, boolean bl) {
        Zg_ zg_;
        try {
            zg_ = Zg_.Zu(byArray, list, bl);
        }
        catch (PatternSyntaxException patternSyntaxException) {
            Zwte.ZQ(patternSyntaxException, Zkf.IGNORED);
            return Zcm.a(5367, 21264) + patternSyntaxException.getMessage() + Zcm.a(5370, 15053) + this.Zf(string, byArray);
        }
        try {
            if (!zg_.Zi(byArray)) {
                return zg_.ZI(string, 0) + "\n" + this.Zf(string, byArray);
            }
        }
        catch (PatternSyntaxException patternSyntaxException) {
            throw Zcm.a(patternSyntaxException);
        }
        Zpj zpj = zg_.ZG(string, byArray, 0, 2048);
        return zg_.ZI(string, zpj.Zs0()) + "\n" + this.ZL.ZP(zpj.Zsm());
    }

    private String Zf(String string, byte[] byArray) {
        return this.ZL.ZP(Zp6.ZL(string, byArray, false, 2048));
    }

    static ToolResult<SendRequestArtifactResult> Zk(Zwa zwa, Zia zia, String string, String string2, String string3) {
        ToolResult<SendRequestArtifactResult> toolResult;
        int n;
        Optional<String> optional;
        String string4;
        String string5;
        SendRequestArtifactResult sendRequestArtifactResult;
        SendRequestArtifactResult sendRequestArtifactResult2;
        List<String> list;
        int n2;
        String string6;
        block12: {
            block11: {
                String string7 = zia.summary();
                String string8 = zia.id();
                String string9 = zwa.id();
                string6 = Zcm.a(5374, 10717) + string9 + Zcm.a(5366, 18385) + string8 + Zcm.a(5373, -21719) + string7;
                n2 = Zmk.ZQ();
                try {
                    if (string2 == null || string2.isBlank()) break block11;
                }
                catch (MatchException matchException) {
                    throw Zcm.a(matchException);
                }
                string6 = string6 + Zcm.a(5371, 24845) + string2;
            }
            try {
                if (string3 == null || string3.isBlank()) break block12;
            }
            catch (MatchException matchException) {
                throw Zcm.a(matchException);
            }
            string6 = string6 + Zcm.a(5368, -30342) + string3;
        }
        try {
            list = string == null ? List.of(zwa.id(), zia.id()) : List.of(string, zwa.id(), zia.id());
        }
        catch (MatchException matchException) {
            throw Zcm.a(matchException);
        }
        List<String> list2 = list;
        try {
            SendRequestArtifactResult sendRequestArtifactResult3;
            sendRequestArtifactResult2 = sendRequestArtifactResult3;
            sendRequestArtifactResult = sendRequestArtifactResult3;
            string5 = zwa.id();
            string4 = zia.id();
            optional = Optional.ofNullable(string);
            n = zia.ZG5() == null ? 0 : zia.ZGG();
        }
        catch (MatchException matchException) {
            throw Zcm.a(matchException);
        }
        sendRequestArtifactResult2(string5, string4, optional, n, zia.ZG5() == null ? "" : zia.ZGT(), Optional.ofNullable(string2).filter(Zcm::lambda$sendResult$0), zia.summary(), Zu3.Zh(Zcm.ZC(zia), 2048));
        SendRequestArtifactResult sendRequestArtifactResult4 = sendRequestArtifactResult;
        try {
            toolResult = ToolResult.success(sendRequestArtifactResult4, list2).withText(string6);
            if (n2 == 0) {
                Zrqz.ZU(new int[5]);
            }
        }
        catch (MatchException matchException) {
            throw Zcm.a(matchException);
        }
        return toolResult;
    }

    private static byte[] ZC(Zia zia) {
        byte[] byArray;
        block5: {
            block4: {
                try {
                    try {
                        if (zia.ZG5() == null || zia.ZG5().Zw() == null) break block4;
                    }
                    catch (MatchException matchException) {
                        throw Zcm.a(matchException);
                    }
                    byArray = zia.ZG5().Zw().Zf7();
                    break block5;
                }
                catch (MatchException matchException) {
                    throw Zcm.a(matchException);
                }
            }
            byArray = new byte[]{};
        }
        return byArray;
    }

    private static boolean lambda$sendResult$0(String string) {
        boolean bl;
        try {
            bl = !string.isBlank();
        }
        catch (MatchException matchException) {
            throw Zcm.a(matchException);
        }
        return bl;
    }

    private static Zwa lambda$doSend$1(UnaryOperator unaryOperator, Zwa zwa) {
        return (Zwa)unaryOperator.apply(zwa);
    }

    private static Zwa lambda$doSend$0(HttpVersionSpec httpVersionSpec, Zjfn zjfn, Zia zia, Zwa zwa) {
        Zwa zwa2;
        try {
            zwa2 = httpVersionSpec == HttpVersionSpec.HTTP_1 ? zwa.Zp(zjfn.Zg()) : zwa;
        }
        catch (MatchException matchException) {
            throw Zcm.a(matchException);
        }
        return zwa2.Zb(zia.id());
    }

    private void lambda$call$1(Zaq zaq, Zwa zwa, String string, HttpVersionSpec httpVersionSpec, Z_3 z_3, List list, boolean bl, AtomicBoolean atomicBoolean) {
        try {
            zaq.complete(this.Zt(zwa, string, httpVersionSpec, z_3, list, bl, atomicBoolean));
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            zaq.complete(ToolResult.error(Zcm.a(5364, 10430) + exception.getMessage()));
        }
    }

    private static void lambda$call$0(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[12];
                var3_1 = 0;
                var2_2 = "\u0084a\u00caY\u001cvb\u00ab\u009f\u00b2C\u0006\u00f1H<N\tT\b\u0018\u00a4\u0001\u00d3\u00ae\u00e4m\u009d\n\u0085\r}9\u00a0d\u00e9\u0019I5\u0002\u001f\u00a9\u000f\u0094\u00eaD\u00c4\u00e6\u00e7%\u00d35\u00a7\u00d5\u00de=\u00ad?\u0002tC\fO\u00b8\u008dsM\u0001\u00b4Jjd,N\u000e\u00d3C\u00b6\u00e0\u00e6P\u00f2=\u00efvv\u0011\u00eb\u0007\u0012\u001c&\u00d7?G\u00c6\u0090z6\u00c0Jm\u0085n\u001f*\u00f2\u000f";
                var4_3 = "\u0084a\u00caY\u001cvb\u00ab\u009f\u00b2C\u0006\u00f1H<N\tT\b\u0018\u00a4\u0001\u00d3\u00ae\u00e4m\u009d\n\u0085\r}9\u00a0d\u00e9\u0019I5\u0002\u001f\u00a9\u000f\u0094\u00eaD\u00c4\u00e6\u00e7%\u00d35\u00a7\u00d5\u00de=\u00ad?\u0002tC\fO\u00b8\u008dsM\u0001\u00b4Jjd,N\u000e\u00d3C\u00b6\u00e0\u00e6P\u00f2=\u00efvv\u0011\u00eb\u0007\u0012\u001c&\u00d7?G\u00c6\u0090z6\u00c0Jm\u0085n\u001f*\u00f2\u000f".length();
                var1_4 = 11;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 43;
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
                    var2_2 = "\u00dc\u0086\u009c\u00f3(B[\u00ebM\f\u00a2J.\f\u00e4\u00da\u00bfxL'\u00d3\u00c9\u00c1S\u001e\u00ef";
                    var4_3 = "\u00dc\u0086\u009c\u00f3(B[\u00ebM\f\u00a2J.\f\u00e4\u00da\u00bfxL'\u00d3\u00c9\u00c1S\u001e\u00ef".length();
                    var1_4 = 13;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 8;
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
                            v15 = 2;
                            break;
                        }
                        case 1: {
                            v15 = 4;
                            break;
                        }
                        case 2: {
                            v15 = 25;
                            break;
                        }
                        case 3: {
                            v15 = 7;
                            break;
                        }
                        case 4: {
                            v15 = 18;
                            break;
                        }
                        case 5: {
                            v15 = 91;
                            break;
                        }
                        default: {
                            v15 = 80;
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
        Zcm.a = var5;
        Zcm.b = new String[12];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x14FE) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 86;
                case 1 -> 44;
                case 2 -> 97;
                case 3 -> 199;
                case 4 -> 197;
                case 5 -> 91;
                case 6 -> 150;
                case 7 -> 187;
                case 8 -> 181;
                case 9 -> 3;
                case 10 -> 10;
                case 11 -> 30;
                case 12 -> 137;
                case 13 -> 17;
                case 14 -> 79;
                case 15 -> 171;
                case 16 -> 170;
                case 17 -> 162;
                case 18 -> 206;
                case 19 -> 2;
                case 20 -> 163;
                case 21 -> 122;
                case 22 -> 60;
                case 23 -> 67;
                case 24 -> 61;
                case 25 -> 41;
                case 26 -> 34;
                case 27 -> 140;
                case 28 -> 89;
                case 29 -> 213;
                case 30 -> 65;
                case 31 -> 215;
                case 32 -> 154;
                case 33 -> 116;
                case 34 -> 51;
                case 35 -> 144;
                case 36 -> 120;
                case 37 -> 227;
                case 38 -> 167;
                case 39 -> 241;
                case 40 -> 157;
                case 41 -> 203;
                case 42 -> 147;
                case 43 -> 25;
                case 44 -> 117;
                case 45 -> 244;
                case 46 -> 139;
                case 47 -> 149;
                case 48 -> 249;
                case 49 -> 248;
                case 50 -> 88;
                case 51 -> 8;
                case 52 -> 21;
                case 53 -> 243;
                case 54 -> 174;
                case 55 -> 185;
                case 56 -> 182;
                case 57 -> 205;
                case 58 -> 99;
                case 59 -> 23;
                case 60 -> 53;
                case 61 -> 188;
                case 62 -> 93;
                case 63 -> 38;
                case 64 -> 128;
                case 65 -> 252;
                case 66 -> 68;
                case 67 -> 214;
                case 68 -> 33;
                case 69 -> 85;
                case 70 -> 175;
                case 71 -> 36;
                case 72 -> 50;
                case 73 -> 55;
                case 74 -> 16;
                case 75 -> 186;
                case 76 -> 80;
                case 77 -> 253;
                case 78 -> 184;
                case 79 -> 222;
                case 80 -> 237;
                case 81 -> 126;
                case 82 -> 231;
                case 83 -> 0;
                case 84 -> 37;
                case 85 -> 191;
                case 86 -> 202;
                case 87 -> 13;
                case 88 -> 230;
                case 89 -> 138;
                case 90 -> 209;
                case 91 -> 164;
                case 92 -> 190;
                case 93 -> 35;
                case 94 -> 32;
                case 95 -> 208;
                case 96 -> 228;
                case 97 -> 161;
                case 98 -> 216;
                case 99 -> 168;
                case 100 -> 239;
                case 101 -> 45;
                case 102 -> 115;
                case 103 -> 102;
                case 104 -> 176;
                case 105 -> 179;
                case 106 -> 246;
                case 107 -> 166;
                case 108 -> 7;
                case 109 -> 5;
                case 110 -> 71;
                case 111 -> 210;
                case 112 -> 66;
                case 113 -> 101;
                case 114 -> 193;
                case 115 -> 87;
                case 116 -> 14;
                case 117 -> 127;
                case 118 -> 236;
                case 119 -> 229;
                case 120 -> 4;
                case 121 -> 207;
                case 122 -> 118;
                case 123 -> 134;
                case 124 -> 196;
                case 125 -> 98;
                case 126 -> 69;
                case 127 -> 136;
                case 128 -> 15;
                case 129 -> 108;
                case 130 -> 83;
                case 131 -> 42;
                case 132 -> 22;
                case 133 -> 47;
                case 134 -> 233;
                case 135 -> 27;
                case 136 -> 1;
                case 137 -> 121;
                case 138 -> 31;
                case 139 -> 90;
                case 140 -> 95;
                case 141 -> 211;
                case 142 -> 132;
                case 143 -> 242;
                case 144 -> 152;
                case 145 -> 160;
                case 146 -> 223;
                case 147 -> 26;
                case 148 -> 141;
                case 149 -> 84;
                case 150 -> 189;
                case 151 -> 29;
                case 152 -> 221;
                case 153 -> 46;
                case 154 -> 192;
                case 155 -> 133;
                case 156 -> 173;
                case 157 -> 64;
                case 158 -> 247;
                case 159 -> 131;
                case 160 -> 78;
                case 161 -> 49;
                case 162 -> 92;
                case 163 -> 156;
                case 164 -> 153;
                case 165 -> 62;
                case 166 -> 183;
                case 167 -> 58;
                case 168 -> 250;
                case 169 -> 12;
                case 170 -> 146;
                case 171 -> 201;
                case 172 -> 169;
                case 173 -> 254;
                case 174 -> 226;
                case 175 -> 148;
                case 176 -> 24;
                case 177 -> 180;
                case 178 -> 81;
                case 179 -> 104;
                case 180 -> 172;
                case 181 -> 155;
                case 182 -> 111;
                case 183 -> 105;
                case 184 -> 130;
                case 185 -> 151;
                case 186 -> 19;
                case 187 -> 204;
                case 188 -> 9;
                case 189 -> 124;
                case 190 -> 70;
                case 191 -> 56;
                case 192 -> 59;
                case 193 -> 103;
                case 194 -> 218;
                case 195 -> 75;
                case 196 -> 235;
                case 197 -> 220;
                case 198 -> 107;
                case 199 -> 178;
                case 200 -> 20;
                case 201 -> 255;
                case 202 -> 240;
                case 203 -> 11;
                case 204 -> 159;
                case 205 -> 74;
                case 206 -> 119;
                case 207 -> 200;
                case 208 -> 158;
                case 209 -> 232;
                case 210 -> 77;
                case 211 -> 135;
                case 212 -> 72;
                case 213 -> 125;
                case 214 -> 57;
                case 215 -> 110;
                case 216 -> 217;
                case 217 -> 73;
                case 218 -> 52;
                case 219 -> 143;
                case 220 -> 28;
                case 221 -> 63;
                case 222 -> 96;
                case 223 -> 114;
                case 224 -> 48;
                case 225 -> 94;
                case 226 -> 123;
                case 227 -> 212;
                case 228 -> 129;
                case 229 -> 165;
                case 230 -> 109;
                case 231 -> 113;
                case 232 -> 238;
                case 233 -> 82;
                case 234 -> 224;
                case 235 -> 219;
                case 236 -> 198;
                case 237 -> 245;
                case 238 -> 142;
                case 239 -> 225;
                case 240 -> 6;
                case 241 -> 112;
                case 242 -> 43;
                case 243 -> 100;
                case 244 -> 106;
                case 245 -> 40;
                case 246 -> 195;
                case 247 -> 234;
                case 248 -> 76;
                case 249 -> 18;
                case 250 -> 251;
                case 251 -> 39;
                case 252 -> 194;
                case 253 -> 145;
                case 254 -> 177;
                default -> 54;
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
            Zcm.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

