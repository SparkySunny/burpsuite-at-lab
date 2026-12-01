/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Z_zv;
import burp.Zcaq;
import burp.Zcd0;
import burp.Zgkh;
import burp.Zgwr;
import burp.Zi3o;
import burp.Zjfn;
import burp.Zmf0;
import burp.Zmzb;
import burp.Zrtg;
import burp.Zsju;
import burp.Zudq;
import burp.Zvgb;
import burp.Zvtj;
import burp.agentic.Zed;
import burp.agentic.Zi5;
import burp.agentic.Zio;
import burp.agentic.Zmk;
import burp.agentic.Zsc;
import burp.agentic.Zswx;
import burp.agentic.Zwg;
import burp.agentic.Zx3;
import burp.agentic.tool.AiToolMetadata;
import burp.agentic.tool.ContextualTool;
import burp.agentic.tool.McpBurpTool;
import burp.agentic.tool.PreviewProjection;
import burp.agentic.tool.Previewable;
import burp.agentic.tool.RunInterrupt;
import burp.agentic.tool.ToolInvocation;
import burp.agentic.toolargs.AuditPositionSpec;
import burp.agentic.toolargs.AuditRequestArtifactArgs;
import burp.agentic.toolargs.AuditTarget;
import burp.agentic.toolargs.ScanExecutionMeta;
import burp.agentic.toolresults.AuditRequestArtifactResult;
import com.google.inject.Zm;
import com.google.inject.Zn;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.portswigger.Zkf;
import net.portswigger.Zwte;

@Zn
@AiToolMetadata(value=McpBurpTool.AUDIT_REQUESTS)
public class Zswt
implements ContextualTool<AuditRequestArtifactArgs, AuditRequestArtifactResult, ScanExecutionMeta>,
Previewable<AuditRequestArtifactArgs> {
    private static final Map<AuditPositionSpec.AuditPartLocation, Zsc> Zp;
    private final Zmk Zq;
    private final Zvgb ZN;
    private final Zcaq Zz;
    private final Zgwr Ze;
    private final Zsju ZM;
    private final Zwg Zg;
    private static final String[] a;
    private static final String[] b;

    @Zm
    public Zswt(Zmk zmk, Zvgb zvgb, Zcaq zcaq, Zgwr zgwr, @Zgkh Zsju zsju, Zwg zwg) {
        this.Zq = zmk;
        this.ZN = zvgb;
        this.Zz = zcaq;
        this.Ze = zgwr;
        this.ZM = zsju;
        this.Zg = zwg;
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public PreviewProjection Zq(AuditRequestArtifactArgs auditRequestArtifactArgs) {
        PreviewProjection previewProjection;
        Map<String, Object> map2;
        block8: {
            if (auditRequestArtifactArgs.targets() == null) return PreviewProjection.of(List.of());
            try {
                if (!auditRequestArtifactArgs.targets().isEmpty()) break block8;
                return PreviewProjection.of(List.of());
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zswt.a(illegalArgumentException);
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zswt.a(illegalArgumentException);
            }
        }
        try {
            map2 = this.ZX(auditRequestArtifactArgs);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            Zwte.ZQ(illegalArgumentException, Zkf.COMMON_RUNTIME_FAILURE);
            return PreviewProjection.of(PreviewProjection.map(Zswt.a(892, -29413), illegalArgumentException.getMessage()));
        }
        List<PreviewProjection> list = auditRequestArtifactArgs.targets().stream().map(arg_0 -> this.lambda$buildPreview$0(map2, arg_0)).toList();
        try {
            previewProjection = list.size() == 1 ? list.getFirst() : PreviewProjection.of(list);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zswt.a(illegalArgumentException);
        }
        return previewProjection;
    }

    /*
     * Exception decompiling
     */
    private Map<String, Object> ZX(AuditRequestArtifactArgs var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    private static PreviewProjection ZC(PreviewProjection previewProjection, Map<String, Object> map2) {
        LinkedHashMap<String, Map<String, Object>> linkedHashMap = new LinkedHashMap<String, Map<String, Object>>((Map)previewProjection.toJsonValue());
        linkedHashMap.put(Zswt.a(878, -29064), map2);
        return PreviewProjection.of(linkedHashMap);
    }

    public ToolInvocation<AuditRequestArtifactResult> Zm(AuditRequestArtifactArgs auditRequestArtifactArgs) {
        return this.ZS(auditRequestArtifactArgs, new ScanExecutionMeta(null), RunInterrupt.NONE);
    }

    /*
     * Exception decompiling
     */
    public ToolInvocation<AuditRequestArtifactResult> ZS(AuditRequestArtifactArgs var1_1, ScanExecutionMeta var2_2, RunInterrupt var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [10[TRYBLOCK]], but top level block is 13[SWITCH]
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

    /*
     * Exception decompiling
     */
    private Zed Zf(AuditRequestArtifactArgs var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 3[SWITCH]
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

    private String ZA() {
        String string;
        Zmzb zmzb = new Zcd0().ZC(Zmf0.AUDITING).Zl();
        List<String> list = this.Zz.ZS(zmzb).stream().map(Zvtj::Zf).toList();
        try {
            string = list.isEmpty() ? Zswt.a(865, -23052) : String.join((CharSequence)Zswt.a(869, 8111), list);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zswt.a(illegalArgumentException);
        }
        return string;
    }

    private Zio ZO(String string, Zjfn zjfn, List<AuditPositionSpec> list) {
        ArrayList<Zrtg> arrayList = new ArrayList<Zrtg>();
        int[] nArray = Zx3.Zy();
        for (int i = 0; i < list.size(); ++i) {
            boolean bl;
            String string2;
            Set<Z_zv> set;
            Zrtg zrtg;
            Zrtg zrtg2;
            ArrayList<Zrtg> arrayList2;
            Optional<String> optional;
            Zsc zsc;
            block13: {
                String string3;
                String string4;
                String string5;
                int n;
                String string6;
                block15: {
                    List<String> list2;
                    block14: {
                        String string7;
                        AuditPositionSpec.AuditPartLocation auditPartLocation;
                        block12: {
                            AuditPositionSpec auditPositionSpec = list.get(i);
                            auditPartLocation = auditPositionSpec.location();
                            string7 = auditPositionSpec.name();
                            try {
                                try {
                                    if (string7 == null || string7.isBlank()) {
                                    }
                                    break block12;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw Zswt.a(illegalArgumentException);
                                }
                                return Zio.ZL(string + Zswt.a(880, -9149) + i + Zswt.a(890, -14238) + auditPartLocation.name().toLowerCase() + Zswt.a(873, 6600));
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw Zswt.a(illegalArgumentException);
                            }
                        }
                        zsc = Zp.get((Object)auditPartLocation);
                        list2 = Zi5.ZR(zjfn, zsc.ZM3());
                        optional = Zi5.ZJ(zjfn, zsc.ZM3(), string7);
                        try {
                            try {
                                if (!optional.isEmpty()) break block13;
                                string6 = string;
                                n = i;
                                string5 = auditPartLocation.name().toLowerCase();
                                string4 = string7;
                                if (!list2.isEmpty()) break block14;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw Zswt.a(illegalArgumentException);
                            }
                            string3 = Zswt.a(882, -23332);
                            break block15;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw Zswt.a(illegalArgumentException);
                        }
                    }
                    string3 = String.join((CharSequence)Zswt.a(864, -28853), list2);
                }
                String string8 = string3;
                String string9 = string4;
                String string10 = string5;
                int n2 = n;
                return Zio.ZL(string6 + Zswt.a(870, -16993) + n2 + Zswt.a(876, -28599) + string10 + Zswt.a(879, -2842) + string9 + Zswt.a(889, -17383) + string8);
            }
            try {
                Zrtg zrtg3;
                arrayList2 = arrayList;
                zrtg2 = zrtg3;
                zrtg = zrtg3;
                set = zsc.ZMf();
                string2 = optional.get();
                bl = zsc.ZM3() == Zswx.HEADER;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zswt.a(illegalArgumentException);
            }
            zrtg2(set, string2, bl);
            arrayList2.add(zrtg);
            if (nArray != null) continue;
        }
        return Zio.Zd(new Zudq(arrayList));
    }

    private String ZA(int n, int n2) {
        Object object;
        try {
            object = n2 == 1 ? Zswt.a(875, 10648) : Zswt.a(893, -10161) + n2 + Zswt.a(881, -10147);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zswt.a(illegalArgumentException);
        }
        String string = object;
        int n3 = n;
        String string2 = string;
        int n4 = n;
        return Zswt.a(871, -1488) + n4 + "\n" + string2 + Zswt.a(867, 26526) + n3 + Zswt.a(895, 14562);
    }

    private static boolean lambda$resolveScanInputs$0(Zi3o zi3o) {
        return zi3o.Zx().contains((Object)Zmf0.AUDITING);
    }

    private static boolean lambda$call$0(String string) {
        boolean bl;
        try {
            bl = !string.isBlank();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zswt.a(illegalArgumentException);
        }
        return bl;
    }

    private PreviewProjection lambda$buildPreview$0(Map map2, AuditTarget auditTarget) {
        return Zswt.ZC(this.Zq.Zg(auditTarget.spec(), Zswt.a(885, 29149)), map2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[29];
                var3_1 = 0;
                var2_2 = "\u001fD\u00836(\u00a3\u0090\u00f3\u009d\u00b6<6\u00f7\u00bf\u0096\u001f2\u00a5\u0086\u001d\t\u001e\u008dE\u00cd\u0018\u00c9Cr\u0006\u00eb-\u00dcr\u00aa9%\u007f\u00c0\u007fT\u008a/\u0082c\u00cf\u0091M\u008b\u00aa\u00a1\u00d2\u00d3\u00d7\u00e73\u00b0\u0088\u00179i\u00dc=.\u00ddK\u0081\u0005\u00b7T\u00da\u00cb#\b\u00e8H\u00b4\u00d0+\u00b6\u00e3\u00d1\fX\u00b3V\u00e4C\u001e\u0015(\u00de\u001e\u0080\u009a\u0006\t\u00c7\u00d6\u0018u\u00d3\b\u00a0\u0086p\u00ed\u00c2J\u008d \r\u00d0\u00bcG\u0005\u0004(4\u00b7\u00fa\u00ac\u001e\u00e4\u00ba\u0006W8\u008992\u00fe\u0002\u0092\u0084!I'Xkg\u0007\u0089\u00d8\u0018\u00b3\u00a7\u00ff\u00d8\u0086\u00f06WA\u00ea2\u008d_\u00f2Q\u00ea\u00b2o\u0007\u009ce;y\u00be\u0002\u00e19\u0002\u00fd\u0007\u0017\u00ed\u00bf{%\u00aar\u0080t\u009buq\u001a\u0001\u00f7\u00bf\"M\u00e6d=,\u007f\u009f\b)`\u008d\u00d9\u0017\u0007\u000e?\naf\u0000\u00d4\u008d\u00e4\u0018\u00102\u00db\u000e>\u00b4\u0005\u00cf\u0016\u00a2/\u00d3\u0000\u00d8\u00d2\u00b4\u00d2C\u000e\u00fad\u009d\u00d5\u0005\u00e1M\u00bbL\u00d5[\u0015\u00e3w\u0003\u00f0\u0016\u00e9\u0003\u0016\u00ad5\t\u0081Z\u001c\n\u00fbv\u00d6*\u00b8\u0005\u00abT\u00ef*W\u00e7\u00eec\u00b6\u00b6\u00b1\u001f[\u0017\u0003@\u00e1\u00a6\u00cd\"O\u00b3\u0012\u00f7\u00f5A5\r\u00c5\u00cdmqX\u0004@+\u0085\\\u00f4\u0090\u009fn\f\u00bbE\u00fb\u0083\u00eb?\u00c3\u008d\u00e9\u00b2\u008e\u00c12\u00b5Aj\u00beU1\u00f7\u00ad\u00fc\u00e4\u00c1\u0098i\u00dc\u00a1%\u00db\u00ae\fO;\u0086\r\u00fc\u00a9s\u0086\u0000\u00d8k\u00c1\n\u00fa6\u00da\u00a3\u00cd(\u009c\u00d0\u00eeC\u00f4\u00d2i\u009d?[\u00a8_u\u00ab\u00f0ZX\u00c5`'\u00b2\u00ed)[\u0092\u00e7\u00ecJ\u00d6W\"iKa\u0012\u009f&\u00a7\u001a\u00cf\u00c8A\u0087\u0097c\u00d7!\u0097+\u001d\u00dfU\r\u000e\u001c\u007f\u00a3\u0091\u0098\u00b8\u00ab c\u00dd\u00e5\u00cc'\u00ac\u0080\u0096\u00cd\u00e5\u0019Q;\u00a9\u00dc\u009dS\u009e\u00af\u00e3v\u00b79\u00cdc\u00b7E\u00a8\n\u00b6\u00a5\u00ca\u00d3\u0004\u000f\u0088\u001a\u0015\u0012m\u00ce\u00136h\u00b1\u0097\u008c\u009d\u00fb\u009fw\u001fJ\u008d\u00a7\u00d1Zsu\u00ceD\u0086\u00a1\u00cagG=b\u00bdd\t\u00faB!}#\u00b9\u00ff\u00ab\u0004\u00ae\b\u0001\u00ac\u0089L\u008c%\u0017\u00a3\t\u00a3*\u0014\u00fb\u00da\u0016\u00cf\u00d9W\n\u00e6f\u00f0\u00d4\u0093\u00e4\u00db\u0010J\u00db\u0011\u00ae\u00bcw\u0085A\u0082\u00f0<\u0013\u00c2t\u00f9\u0013+`L\u00e2";
                var4_3 = "\u001fD\u00836(\u00a3\u0090\u00f3\u009d\u00b6<6\u00f7\u00bf\u0096\u001f2\u00a5\u0086\u001d\t\u001e\u008dE\u00cd\u0018\u00c9Cr\u0006\u00eb-\u00dcr\u00aa9%\u007f\u00c0\u007fT\u008a/\u0082c\u00cf\u0091M\u008b\u00aa\u00a1\u00d2\u00d3\u00d7\u00e73\u00b0\u0088\u00179i\u00dc=.\u00ddK\u0081\u0005\u00b7T\u00da\u00cb#\b\u00e8H\u00b4\u00d0+\u00b6\u00e3\u00d1\fX\u00b3V\u00e4C\u001e\u0015(\u00de\u001e\u0080\u009a\u0006\t\u00c7\u00d6\u0018u\u00d3\b\u00a0\u0086p\u00ed\u00c2J\u008d \r\u00d0\u00bcG\u0005\u0004(4\u00b7\u00fa\u00ac\u001e\u00e4\u00ba\u0006W8\u008992\u00fe\u0002\u0092\u0084!I'Xkg\u0007\u0089\u00d8\u0018\u00b3\u00a7\u00ff\u00d8\u0086\u00f06WA\u00ea2\u008d_\u00f2Q\u00ea\u00b2o\u0007\u009ce;y\u00be\u0002\u00e19\u0002\u00fd\u0007\u0017\u00ed\u00bf{%\u00aar\u0080t\u009buq\u001a\u0001\u00f7\u00bf\"M\u00e6d=,\u007f\u009f\b)`\u008d\u00d9\u0017\u0007\u000e?\naf\u0000\u00d4\u008d\u00e4\u0018\u00102\u00db\u000e>\u00b4\u0005\u00cf\u0016\u00a2/\u00d3\u0000\u00d8\u00d2\u00b4\u00d2C\u000e\u00fad\u009d\u00d5\u0005\u00e1M\u00bbL\u00d5[\u0015\u00e3w\u0003\u00f0\u0016\u00e9\u0003\u0016\u00ad5\t\u0081Z\u001c\n\u00fbv\u00d6*\u00b8\u0005\u00abT\u00ef*W\u00e7\u00eec\u00b6\u00b6\u00b1\u001f[\u0017\u0003@\u00e1\u00a6\u00cd\"O\u00b3\u0012\u00f7\u00f5A5\r\u00c5\u00cdmqX\u0004@+\u0085\\\u00f4\u0090\u009fn\f\u00bbE\u00fb\u0083\u00eb?\u00c3\u008d\u00e9\u00b2\u008e\u00c12\u00b5Aj\u00beU1\u00f7\u00ad\u00fc\u00e4\u00c1\u0098i\u00dc\u00a1%\u00db\u00ae\fO;\u0086\r\u00fc\u00a9s\u0086\u0000\u00d8k\u00c1\n\u00fa6\u00da\u00a3\u00cd(\u009c\u00d0\u00eeC\u00f4\u00d2i\u009d?[\u00a8_u\u00ab\u00f0ZX\u00c5`'\u00b2\u00ed)[\u0092\u00e7\u00ecJ\u00d6W\"iKa\u0012\u009f&\u00a7\u001a\u00cf\u00c8A\u0087\u0097c\u00d7!\u0097+\u001d\u00dfU\r\u000e\u001c\u007f\u00a3\u0091\u0098\u00b8\u00ab c\u00dd\u00e5\u00cc'\u00ac\u0080\u0096\u00cd\u00e5\u0019Q;\u00a9\u00dc\u009dS\u009e\u00af\u00e3v\u00b79\u00cdc\u00b7E\u00a8\n\u00b6\u00a5\u00ca\u00d3\u0004\u000f\u0088\u001a\u0015\u0012m\u00ce\u00136h\u00b1\u0097\u008c\u009d\u00fb\u009fw\u001fJ\u008d\u00a7\u00d1Zsu\u00ceD\u0086\u00a1\u00cagG=b\u00bdd\t\u00faB!}#\u00b9\u00ff\u00ab\u0004\u00ae\b\u0001\u00ac\u0089L\u008c%\u0017\u00a3\t\u00a3*\u0014\u00fb\u00da\u0016\u00cf\u00d9W\n\u00e6f\u00f0\u00d4\u0093\u00e4\u00db\u0010J\u00db\u0011\u00ae\u00bcw\u0085A\u0082\u00f0<\u0013\u00c2t\u00f9\u0013+`L\u00e2".length();
                var1_4 = 16;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 44;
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
                    var2_2 = "\u00b1\u00d9\u0003S5\u00e5\fZX@\u00cf\u00d7-\u00d1\u0018\u0010N\u000f\u00c6";
                    var4_3 = "\u00b1\u00d9\u0003S5\u00e5\fZX@\u00cf\u00d7-\u00d1\u0018\u0010N\u000f\u00c6".length();
                    var1_4 = 6;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 85;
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
                            v15 = 12;
                            break;
                        }
                        case 1: {
                            v15 = 106;
                            break;
                        }
                        case 2: {
                            v15 = 9;
                            break;
                        }
                        case 3: {
                            v15 = 23;
                            break;
                        }
                        case 4: {
                            v15 = 108;
                            break;
                        }
                        case 5: {
                            v15 = 24;
                            break;
                        }
                        default: {
                            v15 = 24;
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
        Zswt.a = var5;
        Zswt.b = new String[29];
        Zswt.Zp = Map.of(AuditPositionSpec.AuditPartLocation.QUERY_PARAM, new Zsc(Zswx.QUERY_PARAM, Set.of(Z_zv.URL_PARAM)), AuditPositionSpec.AuditPartLocation.BODY_PARAM, new Zsc(Zswx.BODY_PARAM, Set.of(Z_zv.BODY_PARAM_URL_ENCODED)), AuditPositionSpec.AuditPartLocation.COOKIE, new Zsc(Zswx.COOKIE, Set.of(Z_zv.COOKIE)), AuditPositionSpec.AuditPartLocation.JSON_PARAM, new Zsc(Zswx.JSON_PARAM, Set.of(Z_zv.JSON_PARAM, Z_zv.JSON_RPC_PARAM)), AuditPositionSpec.AuditPartLocation.XML_PARAM, new Zsc(Zswx.XML_PARAM, Set.of(Z_zv.XML_PARAM, Z_zv.XML_ATTR)), AuditPositionSpec.AuditPartLocation.HEADER, new Zsc(Zswx.HEADER, Set.of(Z_zv.HEADER)));
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x369) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 206;
                case 1 -> 229;
                case 2 -> 33;
                case 3 -> 109;
                case 4 -> 15;
                case 5 -> 20;
                case 6 -> 82;
                case 7 -> 24;
                case 8 -> 34;
                case 9 -> 179;
                case 10 -> 252;
                case 11 -> 59;
                case 12 -> 157;
                case 13 -> 138;
                case 14 -> 234;
                case 15 -> 53;
                case 16 -> 250;
                case 17 -> 191;
                case 18 -> 150;
                case 19 -> 118;
                case 20 -> 242;
                case 21 -> 155;
                case 22 -> 8;
                case 23 -> 221;
                case 24 -> 64;
                case 25 -> 41;
                case 26 -> 176;
                case 27 -> 243;
                case 28 -> 139;
                case 29 -> 178;
                case 30 -> 224;
                case 31 -> 47;
                case 32 -> 144;
                case 33 -> 6;
                case 34 -> 171;
                case 35 -> 71;
                case 36 -> 115;
                case 37 -> 49;
                case 38 -> 184;
                case 39 -> 208;
                case 40 -> 174;
                case 41 -> 213;
                case 42 -> 166;
                case 43 -> 248;
                case 44 -> 108;
                case 45 -> 29;
                case 46 -> 181;
                case 47 -> 204;
                case 48 -> 239;
                case 49 -> 89;
                case 50 -> 86;
                case 51 -> 72;
                case 52 -> 54;
                case 53 -> 88;
                case 54 -> 247;
                case 55 -> 12;
                case 56 -> 52;
                case 57 -> 126;
                case 58 -> 3;
                case 59 -> 130;
                case 60 -> 168;
                case 61 -> 197;
                case 62 -> 135;
                case 63 -> 169;
                case 64 -> 63;
                case 65 -> 110;
                case 66 -> 5;
                case 67 -> 193;
                case 68 -> 105;
                case 69 -> 249;
                case 70 -> 94;
                case 71 -> 95;
                case 72 -> 220;
                case 73 -> 4;
                case 74 -> 188;
                case 75 -> 238;
                case 76 -> 66;
                case 77 -> 114;
                case 78 -> 214;
                case 79 -> 147;
                case 80 -> 1;
                case 81 -> 40;
                case 82 -> 90;
                case 83 -> 62;
                case 84 -> 236;
                case 85 -> 159;
                case 86 -> 56;
                case 87 -> 200;
                case 88 -> 255;
                case 89 -> 7;
                case 90 -> 10;
                case 91 -> 42;
                case 92 -> 98;
                case 93 -> 215;
                case 94 -> 104;
                case 95 -> 65;
                case 96 -> 16;
                case 97 -> 27;
                case 98 -> 210;
                case 99 -> 35;
                case 100 -> 163;
                case 101 -> 156;
                case 102 -> 31;
                case 103 -> 211;
                case 104 -> 23;
                case 105 -> 85;
                case 106 -> 231;
                case 107 -> 78;
                case 108 -> 97;
                case 109 -> 81;
                case 110 -> 48;
                case 111 -> 74;
                case 112 -> 21;
                case 113 -> 22;
                case 114 -> 36;
                case 115 -> 137;
                case 116 -> 246;
                case 117 -> 125;
                case 118 -> 112;
                case 119 -> 149;
                case 120 -> 75;
                case 121 -> 37;
                case 122 -> 183;
                case 123 -> 146;
                case 124 -> 84;
                case 125 -> 0;
                case 126 -> 120;
                case 127 -> 87;
                case 128 -> 70;
                case 129 -> 61;
                case 130 -> 216;
                case 131 -> 186;
                case 132 -> 170;
                case 133 -> 205;
                case 134 -> 237;
                case 135 -> 182;
                case 136 -> 58;
                case 137 -> 235;
                case 138 -> 175;
                case 139 -> 45;
                case 140 -> 67;
                case 141 -> 233;
                case 142 -> 121;
                case 143 -> 39;
                case 144 -> 83;
                case 145 -> 254;
                case 146 -> 38;
                case 147 -> 96;
                case 148 -> 199;
                case 149 -> 222;
                case 150 -> 189;
                case 151 -> 194;
                case 152 -> 230;
                case 153 -> 124;
                case 154 -> 161;
                case 155 -> 51;
                case 156 -> 241;
                case 157 -> 202;
                case 158 -> 148;
                case 159 -> 92;
                case 160 -> 133;
                case 161 -> 111;
                case 162 -> 50;
                case 163 -> 240;
                case 164 -> 187;
                case 165 -> 143;
                case 166 -> 167;
                case 167 -> 203;
                case 168 -> 198;
                case 169 -> 122;
                case 170 -> 13;
                case 171 -> 17;
                case 172 -> 140;
                case 173 -> 217;
                case 174 -> 195;
                case 175 -> 228;
                case 176 -> 73;
                case 177 -> 11;
                case 178 -> 173;
                case 179 -> 102;
                case 180 -> 158;
                case 181 -> 177;
                case 182 -> 123;
                case 183 -> 136;
                case 184 -> 101;
                case 185 -> 185;
                case 186 -> 107;
                case 187 -> 60;
                case 188 -> 196;
                case 189 -> 32;
                case 190 -> 91;
                case 191 -> 19;
                case 192 -> 164;
                case 193 -> 162;
                case 194 -> 113;
                case 195 -> 165;
                case 196 -> 253;
                case 197 -> 119;
                case 198 -> 141;
                case 199 -> 153;
                case 200 -> 30;
                case 201 -> 26;
                case 202 -> 160;
                case 203 -> 129;
                case 204 -> 223;
                case 205 -> 77;
                case 206 -> 244;
                case 207 -> 154;
                case 208 -> 128;
                case 209 -> 180;
                case 210 -> 68;
                case 211 -> 232;
                case 212 -> 116;
                case 213 -> 69;
                case 214 -> 151;
                case 215 -> 14;
                case 216 -> 46;
                case 217 -> 117;
                case 218 -> 18;
                case 219 -> 93;
                case 220 -> 172;
                case 221 -> 190;
                case 222 -> 131;
                case 223 -> 43;
                case 224 -> 103;
                case 225 -> 106;
                case 226 -> 152;
                case 227 -> 55;
                case 228 -> 132;
                case 229 -> 207;
                case 230 -> 134;
                case 231 -> 192;
                case 232 -> 28;
                case 233 -> 226;
                case 234 -> 219;
                case 235 -> 209;
                case 236 -> 127;
                case 237 -> 251;
                case 238 -> 2;
                case 239 -> 25;
                case 240 -> 245;
                case 241 -> 100;
                case 242 -> 79;
                case 243 -> 145;
                case 244 -> 9;
                case 245 -> 44;
                case 246 -> 212;
                case 247 -> 99;
                case 248 -> 80;
                case 249 -> 201;
                case 250 -> 227;
                case 251 -> 218;
                case 252 -> 225;
                case 253 -> 57;
                case 254 -> 142;
                default -> 76;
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
            Zswt.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

