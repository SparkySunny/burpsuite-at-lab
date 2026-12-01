/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zc29;
import burp.Zch;
import burp.Zgd2;
import burp.Zgdi;
import burp.Zgkh;
import burp.Zjfn;
import burp.Zsiq;
import burp.Zsju;
import burp.Zssz;
import burp.Zudx;
import burp.Zvp9;
import burp.agentic.Z_v;
import burp.agentic.Zay;
import burp.agentic.Zcd;
import burp.agentic.Zdn;
import burp.agentic.Zf3;
import burp.agentic.Zf7;
import burp.agentic.Zg3;
import burp.agentic.Zgb;
import burp.agentic.Zgs;
import burp.agentic.Zhc;
import burp.agentic.Zie;
import burp.agentic.Zky;
import burp.agentic.Zoa;
import burp.agentic.Zor;
import burp.agentic.Zs3;
import burp.agentic.Zum;
import burp.agentic.Zux;
import burp.agentic.Zwa;
import burp.agentic.Zwp;
import burp.agentic.Zxn;
import burp.agentic.Zxt;
import burp.agentic.tool.PreviewProjection;
import burp.agentic.toolargs.ArtifactType;
import burp.agentic.toolargs.EditOperation;
import burp.agentic.toolargs.HttpVersionSpec;
import burp.agentic.toolargs.RequestSpec;
import com.google.inject.Zm;
import com.google.inject.Zn;
import java.net.URL;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import net.portswigger.Zkf;
import net.portswigger.Zwte;

/*
 * Uses jvm11+ dynamic constants - pseudocode provided - see https://www.benf.org/other/cfr/dynamic-constants.html
 */
@Zn
public class Zmk {
    private final Zum Zk;
    private final Zgb Zg;
    private final Zxt ZI;
    private final Zch ZC;
    private final Zudx Zz;
    private final Zgd2 ZE;
    private final Zsju Zl;
    private final Zgdi Ze;
    private static int ZJ;
    private static final String[] a;
    private static final String[] b;

    @Zm
    public Zmk(Zum zum, Zgb zgb, Zxt zxt, @Zvp9 Zch zch, @Zgkh Zgd2 zgd2, @Zgkh Zsju zsju, Zgdi zgdi) {
        this.Zk = zum;
        this.Zg = zgb;
        this.ZI = zxt;
        this.ZC = zch;
        this.Zz = new Zudx(zch, zgd2);
        this.ZE = zgd2;
        this.Zl = zsju;
        this.Ze = zgdi;
    }

    public static String ZI(RequestSpec requestSpec) {
        int n;
        int n2;
        int n3;
        int n4;
        try {
            n4 = requestSpec.url().isPresent() ? 1 : 0;
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        try {
            n3 = requestSpec.host().isPresent() ? 1 : 0;
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        try {
            n2 = n4 + n3;
            n = requestSpec.requestId().isPresent() ? 1 : 0;
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        int n5 = n2 + n;
        try {
            if (n5 != 1) {
                return Zmk.a(-22719, 15085);
            }
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        return null;
    }

    private static boolean Zr(RequestSpec requestSpec) {
        boolean bl;
        block5: {
            block4: {
                try {
                    try {
                        if (!requestSpec.edits().isPresent() || requestSpec.edits().get().isEmpty()) break block4;
                    }
                    catch (MatchException matchException) {
                        throw Zmk.a(matchException);
                    }
                    bl = true;
                    break block5;
                }
                catch (MatchException matchException) {
                    throw Zmk.a(matchException);
                }
            }
            bl = false;
        }
        return bl;
    }

    public Zs3 ZL(RequestSpec requestSpec, String string) {
        Zs3 zs3;
        Zs3 zs32;
        block13: {
            block11: {
                block12: {
                    String string2 = Zmk.ZI(requestSpec);
                    try {
                        if (string2 != null) {
                            return Zs3.Zu(string2);
                        }
                    }
                    catch (MatchException matchException) {
                        throw Zmk.a(matchException);
                    }
                    try {
                        try {
                            if (!requestSpec.requestId().isPresent()) break block11;
                            if (!Zmk.Zr(requestSpec)) break block12;
                        }
                        catch (MatchException matchException) {
                            throw Zmk.a(matchException);
                        }
                        zs32 = this.Zq(requestSpec, string);
                        break block13;
                    }
                    catch (MatchException matchException) {
                        throw Zmk.a(matchException);
                    }
                }
                zs32 = this.ZJ(requestSpec.requestId().get(), string);
                break block13;
            }
            try {
                zs32 = Zmk.Zr(requestSpec) ? this.ZB(requestSpec, string) : this.ZM(requestSpec, string);
            }
            catch (MatchException matchException) {
                throw Zmk.a(matchException);
            }
        }
        Zs3 zs33 = zs32;
        try {
            zs3 = zs33.Zhz() ? zs33 : zs33.ZW(requestSpec.httpVersion().orElse(HttpVersionSpec.AUTO));
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        return zs3;
    }

    /*
     * Exception decompiling
     */
    public Zjfn Zg(Zjfn var1_1, HttpVersionSpec var2_2) {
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

    /*
     * Exception decompiling
     */
    private Zs3 ZJ(String var1_1, String var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Can't turn ConstantPoolEntry into Literal - got DynamicInfo value=11,736
         *     at org.benf.cfr.reader.bytecode.analysis.parse.literal.TypedLiteral.getConstantPoolEntry(TypedLiteral.java:340)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.getBootstrapArg(Op02WithProcessedDataAndRefs.java:538)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.getVarArgs(Op02WithProcessedDataAndRefs.java:671)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.buildInvokeBootstrapArgs(Op02WithProcessedDataAndRefs.java:630)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.buildInvokeDynamic(Op02WithProcessedDataAndRefs.java:411)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.buildInvokeDynamic(Op02WithProcessedDataAndRefs.java:392)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.createStatement(Op02WithProcessedDataAndRefs.java:1215)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.access$100(Op02WithProcessedDataAndRefs.java:57)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs$11.call(Op02WithProcessedDataAndRefs.java:2080)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs$11.call(Op02WithProcessedDataAndRefs.java:2077)
         *     at org.benf.cfr.reader.util.graph.AbstractGraphVisitorFI.process(AbstractGraphVisitorFI.java:60)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.convertToOp03List(Op02WithProcessedDataAndRefs.java:2089)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:469)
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

    private Zs3 Zq(RequestSpec requestSpec, String string) {
        String string2 = requestSpec.requestId().get();
        Zwa zwa = this.Zk.ZQ(string2, Zwa.class).orElse(null);
        try {
            if (zwa == null) {
                return Zs3.Zu(Zie.Zi(string2));
            }
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        return this.Ze(() -> this.lambda$resolveEdited$0(zwa), () -> Zmk.lambda$resolveEdited$1(zwa), requestSpec.edits().get(), string);
    }

    private Zs3 ZB(RequestSpec requestSpec, String string) {
        Zgs zgs = this.Zt(requestSpec, string, true);
        try {
            if (zgs.ZA()) {
                return Zs3.Zu(zgs.ZAU());
            }
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        Zjfn zjfn = zgs.ZAm();
        return this.Ze(() -> Zmk.lambda$resolveNewEdited$0(zjfn), () -> this.lambda$resolveNewEdited$1(zjfn), requestSpec.edits().get(), string);
    }

    private Zs3 Ze(Supplier<Zjfn> supplier, Supplier<Zwa> supplier2, List<EditOperation> list, String string) {
        try {
            List<Zoa> list2 = Zmk.Zj(list);
            Zjfn zjfn = this.ZI.Zs(supplier.get(), list2);
            Optional<String> optional = this.Zz.ZX(zjfn);
            if (optional.isPresent()) {
                return Zs3.Zu(Zmk.Zb(string, optional.get()));
            }
            Zwa zwa = supplier2.get();
            Zwa zwa2 = this.Zg.ZY(zjfn);
            Zhc zhc = Z_v.ZZ(this.Zk, ArtifactType.REQUEST, zwa.id(), zwa2.id(), Zf3.Zu(zwa, zwa2, List.of(), this.Zl).Zn());
            return Zs3.ZZ(zwa2, zhc.id());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            Zwte.ZQ(illegalArgumentException, Zkf.COMMON_RUNTIME_FAILURE);
            return Zs3.Zu(illegalArgumentException.getMessage());
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            return Zs3.Zu(Zmk.a(-22717, 22573) + exception.getMessage());
        }
    }

    private Zs3 ZM(RequestSpec requestSpec, String string) {
        Zgs zgs = this.Zt(requestSpec, string, true);
        try {
            if (zgs.ZA()) {
                return Zs3.Zu(zgs.ZAU());
            }
        }
        catch (Exception exception) {
            throw Zmk.a(exception);
        }
        try {
            return Zs3.ZZ(this.Zg.ZY(zgs.ZAm()), null);
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            return Zs3.Zu(Zmk.a(-22711, 24237) + exception.getMessage());
        }
    }

    private Zgs Zt(RequestSpec requestSpec, String string, boolean bl) {
        Object object;
        try {
            object = requestSpec.url().isPresent() ? requestSpec.url().get() : Zmk.a(-22707, 17207) + requestSpec.host().get() + "/";
        }
        catch (Exception exception) {
            throw Zmk.a(exception);
        }
        String string2 = object;
        try {
            Zsiq zsiq;
            block6: {
                zsiq = new Zsiq(new URL(string2), this.ZE);
                try {
                    if (!bl || this.ZC.Zw(zsiq)) break block6;
                }
                catch (Exception exception) {
                    throw Zmk.a(exception);
                }
                return Zgs.Zs(Zmk.Zb(string, zsiq.ZnP()));
            }
            Zssz zssz = this.Ze.ZS().Zt(zsiq).Zj(Zc29.HTTP_V11).Zk();
            Zjfn zjfn = this.Zl.Zt(zsiq.ZnB(), zssz.Zf7());
            return Zgs.Zr(zjfn);
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            return Zgs.Zs(Zmk.a(-22705, -13558) + exception.getMessage());
        }
    }

    public PreviewProjection Zg(RequestSpec requestSpec, String string) {
        return this.Zj(requestSpec, string, false);
    }

    public PreviewProjection Zj(RequestSpec requestSpec, String string, boolean bl) {
        Zf7 zf7;
        String string2;
        block9: {
            Zwp zwp;
            String string3 = Zmk.ZI(requestSpec);
            try {
                if (string3 != null) {
                    return Zf7.Za(string3);
                }
            }
            catch (MatchException matchException) {
                throw Zmk.a(matchException);
            }
            string2 = Zmk.ZU(requestSpec, bl).wireValue();
            try {
                if (!requestSpec.requestId().isPresent() || !Zmk.Zr(requestSpec)) break block9;
            }
            catch (MatchException matchException) {
                throw Zmk.a(matchException);
            }
            Zwp zwp2 = this.Zp(requestSpec, string, bl);
            try {
                zwp = zwp2.ZAh() == null ? zwp2.ZA(string2) : zwp2;
            }
            catch (MatchException matchException) {
                throw Zmk.a(matchException);
            }
            return zwp;
        }
        Zf7 zf72 = this.ZA(requestSpec, string, bl);
        try {
            zf7 = zf72.ZVj() == null ? zf72.ZA(string2) : zf72;
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        return zf7;
    }

    private Zf7 ZA(RequestSpec requestSpec, String string, boolean bl) {
        Zf7 zf7;
        Zcd zcd = this.Zl(requestSpec, string);
        try {
            zf7 = zcd.ZuM() ? Zf7.Za(zcd.ZuU()) : Zf7.ZI(this.Zc(zcd.Zux(), requestSpec, bl).Zg());
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        return zf7;
    }

    private Zwp Zp(RequestSpec requestSpec, String string, boolean bl) {
        Zor zor = this.ZK(requestSpec, string);
        try {
            if (zor.ZE()) {
                return Zwp.ZP(zor.ZEf());
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zmk.a(illegalArgumentException);
        }
        Zwa zwa = zor.ZEK();
        try {
            Zay zay;
            List<Zoa> list = Zmk.Zj(requestSpec.edits().get());
            Zjfn zjfn = zwa.ZP(this.Zl);
            Zjfn zjfn2 = this.ZI.Zs(zjfn, list);
            byte[] byArray = this.Zc(zjfn2, requestSpec, bl).Zg();
            String string2 = Zxn.Zh(this.Zc(zjfn, requestSpec, bl).Zg());
            String string3 = Zxn.Zh(byArray);
            try {
                zay = string2.equals(string3) ? Zay.SAME : Zay.CHANGED;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zmk.a(illegalArgumentException);
            }
            Zay zay2 = zay;
            return Zwp.ZD(List.of(new Zky(Zmk.a(-22720, 30263), zay2, Zux.Zb(string2, string3))), byArray);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            Zwte.ZQ(illegalArgumentException, Zkf.COMMON_RUNTIME_FAILURE);
            return Zwp.ZP(illegalArgumentException.getMessage());
        }
    }

    private static HttpVersionSpec ZU(RequestSpec requestSpec, boolean bl) {
        HttpVersionSpec httpVersionSpec;
        try {
            httpVersionSpec = bl ? requestSpec.httpVersion().orElse(HttpVersionSpec.AUTO) : HttpVersionSpec.AUTO;
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        return httpVersionSpec;
    }

    /*
     * Exception decompiling
     */
    private Zjfn Zc(Zjfn var1_1, RequestSpec var2_2, boolean var3_3) {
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

    private Zjfn Zf(Zjfn zjfn) {
        return this.Zg(zjfn, HttpVersionSpec.HTTP_2).ZO();
    }

    private Zor ZK(RequestSpec requestSpec, String string) {
        Zor zor;
        if (requestSpec.requestId().isPresent()) {
            Zor zor2;
            Zwa zwa = this.Zk.ZQ(requestSpec.requestId().get(), Zwa.class).orElse(null);
            try {
                zor2 = zwa == null ? Zor.ZY(Zie.Zi(requestSpec.requestId().get())) : Zor.Zj(zwa);
            }
            catch (MatchException matchException) {
                throw Zmk.a(matchException);
            }
            return zor2;
        }
        Zgs zgs = this.Zt(requestSpec, string, false);
        try {
            zor = zgs.ZA() ? Zor.ZY(zgs.ZAU()) : Zor.Zj(Zmk.ZP(zgs.ZAm()));
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        return zor;
    }

    public Zcd Zl(RequestSpec requestSpec, String string) {
        Zcd zcd;
        String string2 = Zmk.ZI(requestSpec);
        try {
            if (string2 != null) {
                return Zcd.ZK(string2);
            }
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        if (requestSpec.requestId().isPresent()) {
            Zcd zcd2;
            String string3 = requestSpec.requestId().get();
            Zwa zwa = this.Zk.ZQ(string3, Zwa.class).orElse(null);
            try {
                if (zwa == null) {
                    return Zcd.ZK(Zie.Zi(string3));
                }
            }
            catch (MatchException matchException) {
                throw Zmk.a(matchException);
            }
            try {
                zcd2 = Zmk.Zr(requestSpec) ? this.Za(zwa.ZP(this.Zl), requestSpec.edits().get()) : Zcd.Zr(zwa.ZP(this.Zl));
            }
            catch (MatchException matchException) {
                throw Zmk.a(matchException);
            }
            return zcd2;
        }
        Zgs zgs = this.Zt(requestSpec, string, false);
        try {
            if (zgs.ZA()) {
                return Zcd.ZK(zgs.ZAU());
            }
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        try {
            zcd = Zmk.Zr(requestSpec) ? this.Za(zgs.ZAm(), requestSpec.edits().get()) : Zcd.Zr(zgs.ZAm());
        }
        catch (MatchException matchException) {
            throw Zmk.a(matchException);
        }
        return zcd;
    }

    private Zcd Za(Zjfn zjfn, List<EditOperation> list) {
        try {
            Zjfn zjfn2 = this.ZI.Zs(zjfn, Zmk.Zj(list));
            return Zcd.Zr(zjfn2);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            Zwte.ZQ(illegalArgumentException, Zkf.COMMON_RUNTIME_FAILURE);
            return Zcd.ZK(illegalArgumentException.getMessage());
        }
    }

    private static Zwa ZP(Zjfn zjfn) {
        return new Zwa(Zmk.a(-22708, 22499), Instant.now(), zjfn.Zb(), zjfn.Zg(), List.of(), "");
    }

    private static String Zb(String string, String string2) {
        return Zmk.a(-22709, 20874) + string + Zmk.a(-22718, -2823) + string2 + Zmk.a(-22712, 21602);
    }

    private static List<Zoa> Zj(List<EditOperation> list) {
        return IntStream.range(0, list.size()).mapToObj(arg_0 -> Zmk.lambda$parseEdits$0(list, arg_0)).toList();
    }

    private static Zoa Zk(EditOperation editOperation, int n) {
        block4: {
            block5: {
                try {
                    try {
                        if (editOperation.op() != EditOperation.Op.SET_FORM_FIELDS) break block4;
                        if (!editOperation.fields().isEmpty()) break block5;
                    }
                    catch (MatchException matchException) {
                        throw Zmk.a(matchException);
                    }
                    throw new IllegalArgumentException(Zmk.a(-22710, -8108) + n + Zmk.a(-22706, -28359));
                }
                catch (MatchException matchException) {
                    throw Zmk.a(matchException);
                }
            }
            return new Zg3(editOperation.fields().get(), editOperation.append().orElse(false));
        }
        return new Zdn(editOperation.op(), editOperation.name().orElse(null), editOperation.value().orElse(null), editOperation.offset().orElse(null));
    }

    private static Zoa lambda$parseEdits$0(List list, int n) {
        return Zmk.Zk((EditOperation)list.get(n), n);
    }

    private Zwa lambda$resolveNewEdited$1(Zjfn zjfn) {
        return this.Zg.ZY(zjfn);
    }

    private static Zjfn lambda$resolveNewEdited$0(Zjfn zjfn) {
        return zjfn;
    }

    private static Zwa lambda$resolveEdited$1(Zwa zwa) {
        return zwa;
    }

    private Zjfn lambda$resolveEdited$0(Zwa zwa) {
        return zwa.ZP(this.Zl);
    }

    public static void ZT(int n) {
        ZJ = n;
    }

    public static int ZQ() {
        return ZJ;
    }

    public static int Zz() {
        int n = Zmk.ZQ();
        if (n == 0) {
            return 96;
        }
        return 0;
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[12];
                var3_1 = 0;
                var2_2 = "\u0015?B\u00ab\u00fd\u00f1\u00a8\u0006*\u0018@\u00f0F\u00ec\u001a\u009e\u0087\u0091\u00bej\u0001\u0011\u00e1\u00f2C\u00d0G#\u0000\u0084\u00b3\u00ef\u00a2\u00c5J\u00b1.\u0005\u00dd\u00e8\u0018:\u00fc\u009e\u0002&\u0004*y\u0087\u00f1\u00fd\u0011\u00ef\u00c6\u00d4^\u00a4\u009f,\u00f8\u00a9M6\u008f(\u000b\u0092\u0090r\u0004\u000f\u00c6\u00ce\u0088B8Y\u000f\u0098\u00ea\"xBjb\u00a3\u00f9\u00fc+XGw\u0013.VNH\u00dc\u00a1\u001a`\u00c9Nw\u00918n\u00c6\u001d\u00a7-\u00db\u009c\u0093s\u00c1\u0011\u00ec\u001a\u0083J\u0017z\u00fa\u0007\u00fc\"\u00a5e\u00c7\u00cd\u00c0\u0083;\u00b1'Kdsy\u0006\u00bds\u00bf\u0093FN<\u00d9\u00a0\u00a8\u00d2MF\u00f5\u00eeh\u00b7J\"\u0088\b\u00ec\u00b3)\u0093\u00d5e=\u00a3\u0007\u009cE-\u008d|?\t\u0017\u0006\u00b9\u0082y\b\u00f9]\u00fe{\u00a0\u00e39\u0012\u0080\u0018J\u0095fk\u0003\u00ef\u00fd[\u0017q!\u00a3=\u00be\u00cc\u00ce\u0093&\u00a4\u00e0:\u00eda\u00aa\u00d3 R\u000ff\u00b3\u00d5\u0004";
                var4_3 = "\u0015?B\u00ab\u00fd\u00f1\u00a8\u0006*\u0018@\u00f0F\u00ec\u001a\u009e\u0087\u0091\u00bej\u0001\u0011\u00e1\u00f2C\u00d0G#\u0000\u0084\u00b3\u00ef\u00a2\u00c5J\u00b1.\u0005\u00dd\u00e8\u0018:\u00fc\u009e\u0002&\u0004*y\u0087\u00f1\u00fd\u0011\u00ef\u00c6\u00d4^\u00a4\u009f,\u00f8\u00a9M6\u008f(\u000b\u0092\u0090r\u0004\u000f\u00c6\u00ce\u0088B8Y\u000f\u0098\u00ea\"xBjb\u00a3\u00f9\u00fc+XGw\u0013.VNH\u00dc\u00a1\u001a`\u00c9Nw\u00918n\u00c6\u001d\u00a7-\u00db\u009c\u0093s\u00c1\u0011\u00ec\u001a\u0083J\u0017z\u00fa\u0007\u00fc\"\u00a5e\u00c7\u00cd\u00c0\u0083;\u00b1'Kdsy\u0006\u00bds\u00bf\u0093FN<\u00d9\u00a0\u00a8\u00d2MF\u00f5\u00eeh\u00b7J\"\u0088\b\u00ec\u00b3)\u0093\u00d5e=\u00a3\u0007\u009cE-\u008d|?\t\u0017\u0006\u00b9\u0082y\b\u00f9]\u00fe{\u00a0\u00e39\u0012\u0080\u0018J\u0095fk\u0003\u00ef\u00fd[\u0017q!\u00a3=\u00be\u00cc\u00ce\u0093&\u00a4\u00e0:\u00eda\u00aa\u00d3 R\u000ff\u00b3\u00d5\u0004".length();
                var1_4 = 7;
                var0_5 = -1;
                Zmk.ZT(117);
lbl8:
                // 2 sources

                while (true) {
                    v0 = 113;
                    v1 = ++var0_5;
                    v2 = var2_2.substring(v1, v1 + var1_4);
                    v3 = -1;
                    break block19;
                    break;
                }
lbl14:
                // 1 sources

                while (true) {
                    var5[var3_1++] = v4.intern();
                    if ((var0_5 += var1_4) < var4_3) {
                        var1_4 = var2_2.charAt(var0_5);
                        ** continue;
                    }
                    var2_2 = "\u0083<o\u00ca\u009b_sA\u00fa\u00f1\u00e1\u00f2\u00ff\u009f6\u0081\u0003\u00de?\u007f\u00a5\u00cf\u000f\u009c\u0089\u0006\u0092\u0015\u009bA\u00a1<\u00c7\u00d8\u00d3\u00cd\u0095\u00b9;\u001c\u0087Q((\u00ab\u00c4{\u00f3UC\u0016\u00b1p\u00a5J\u00bb\u0007\u0088\u0017\u00cf\u0007\u008c-\u00af";
                    var4_3 = "\u0083<o\u00ca\u009b_sA\u00fa\u00f1\u00e1\u00f2\u00ff\u009f6\u0081\u0003\u00de?\u007f\u00a5\u00cf\u000f\u009c\u0089\u0006\u0092\u0015\u009bA\u00a1<\u00c7\u00d8\u00d3\u00cd\u0095\u00b9;\u001c\u0087Q((\u00ab\u00c4{\u00f3UC\u0016\u00b1p\u00a5J\u00bb\u0007\u0088\u0017\u00cf\u0007\u008c-\u00af".length();
                    var1_4 = 56;
                    var0_5 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v0 = 65;
                        v5 = ++var0_5;
                        v2 = var2_2.substring(v5, v5 + var1_4);
                        v3 = 0;
                        break block19;
                        break;
                    }
                    break;
                }
lbl29:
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
            if (v7 > 1) ** GOTO lbl86
            do {
                v11 = v8;
                v9 = v9;
                v12 = v9;
                v13 = v8;
                v14 = var6_6;
                while (true) {
                    switch (var6_6 % 7) {
                        case 0: {
                            v15 = 71;
                            break;
                        }
                        case 1: {
                            v15 = 8;
                            break;
                        }
                        case 2: {
                            v15 = 18;
                            break;
                        }
                        case 3: {
                            v15 = 49;
                            break;
                        }
                        case 4: {
                            v15 = 100;
                            break;
                        }
                        case 5: {
                            v15 = 42;
                            break;
                        }
                        default: {
                            v15 = 102;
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
lbl86:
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
lbl96:
                // 1 sources

                ** continue;
            }
        }
        Zmk.a = var5;
        Zmk.b = new String[12];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFFA74B) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 202;
                case 1 -> 166;
                case 2 -> 90;
                case 3 -> 98;
                case 4 -> 244;
                case 5 -> 118;
                case 6 -> 251;
                case 7 -> 247;
                case 8 -> 103;
                case 9 -> 196;
                case 10 -> 26;
                case 11 -> 152;
                case 12 -> 230;
                case 13 -> 44;
                case 14 -> 126;
                case 15 -> 233;
                case 16 -> 80;
                case 17 -> 179;
                case 18 -> 208;
                case 19 -> 197;
                case 20 -> 209;
                case 21 -> 43;
                case 22 -> 217;
                case 23 -> 240;
                case 24 -> 225;
                case 25 -> 204;
                case 26 -> 97;
                case 27 -> 101;
                case 28 -> 219;
                case 29 -> 74;
                case 30 -> 40;
                case 31 -> 94;
                case 32 -> 215;
                case 33 -> 151;
                case 34 -> 206;
                case 35 -> 42;
                case 36 -> 104;
                case 37 -> 3;
                case 38 -> 19;
                case 39 -> 134;
                case 40 -> 253;
                case 41 -> 95;
                case 42 -> 75;
                case 43 -> 234;
                case 44 -> 237;
                case 45 -> 255;
                case 46 -> 155;
                case 47 -> 87;
                case 48 -> 183;
                case 49 -> 72;
                case 50 -> 96;
                case 51 -> 64;
                case 52 -> 57;
                case 53 -> 71;
                case 54 -> 47;
                case 55 -> 131;
                case 56 -> 221;
                case 57 -> 106;
                case 58 -> 56;
                case 59 -> 175;
                case 60 -> 207;
                case 61 -> 173;
                case 62 -> 132;
                case 63 -> 238;
                case 64 -> 50;
                case 65 -> 231;
                case 66 -> 65;
                case 67 -> 78;
                case 68 -> 170;
                case 69 -> 4;
                case 70 -> 236;
                case 71 -> 124;
                case 72 -> 171;
                case 73 -> 176;
                case 74 -> 52;
                case 75 -> 213;
                case 76 -> 11;
                case 77 -> 89;
                case 78 -> 150;
                case 79 -> 227;
                case 80 -> 16;
                case 81 -> 159;
                case 82 -> 248;
                case 83 -> 216;
                case 84 -> 235;
                case 85 -> 105;
                case 86 -> 250;
                case 87 -> 119;
                case 88 -> 15;
                case 89 -> 100;
                case 90 -> 109;
                case 91 -> 14;
                case 92 -> 114;
                case 93 -> 2;
                case 94 -> 6;
                case 95 -> 36;
                case 96 -> 254;
                case 97 -> 115;
                case 98 -> 154;
                case 99 -> 46;
                case 100 -> 0;
                case 101 -> 229;
                case 102 -> 149;
                case 103 -> 82;
                case 104 -> 161;
                case 105 -> 205;
                case 106 -> 125;
                case 107 -> 60;
                case 108 -> 21;
                case 109 -> 12;
                case 110 -> 135;
                case 111 -> 73;
                case 112 -> 51;
                case 113 -> 121;
                case 114 -> 69;
                case 115 -> 10;
                case 116 -> 113;
                case 117 -> 158;
                case 118 -> 23;
                case 119 -> 48;
                case 120 -> 58;
                case 121 -> 129;
                case 122 -> 211;
                case 123 -> 185;
                case 124 -> 66;
                case 125 -> 201;
                case 126 -> 70;
                case 127 -> 77;
                case 128 -> 163;
                case 129 -> 53;
                case 130 -> 99;
                case 131 -> 195;
                case 132 -> 7;
                case 133 -> 45;
                case 134 -> 167;
                case 135 -> 138;
                case 136 -> 232;
                case 137 -> 223;
                case 138 -> 220;
                case 139 -> 239;
                case 140 -> 165;
                case 141 -> 79;
                case 142 -> 59;
                case 143 -> 241;
                case 144 -> 33;
                case 145 -> 143;
                case 146 -> 108;
                case 147 -> 107;
                case 148 -> 92;
                case 149 -> 193;
                case 150 -> 178;
                case 151 -> 88;
                case 152 -> 110;
                case 153 -> 112;
                case 154 -> 38;
                case 155 -> 39;
                case 156 -> 18;
                case 157 -> 29;
                case 158 -> 245;
                case 159 -> 157;
                case 160 -> 25;
                case 161 -> 153;
                case 162 -> 76;
                case 163 -> 28;
                case 164 -> 54;
                case 165 -> 55;
                case 166 -> 5;
                case 167 -> 186;
                case 168 -> 191;
                case 169 -> 32;
                case 170 -> 9;
                case 171 -> 184;
                case 172 -> 200;
                case 173 -> 228;
                case 174 -> 190;
                case 175 -> 147;
                case 176 -> 117;
                case 177 -> 199;
                case 178 -> 35;
                case 179 -> 81;
                case 180 -> 86;
                case 181 -> 194;
                case 182 -> 31;
                case 183 -> 192;
                case 184 -> 83;
                case 185 -> 91;
                case 186 -> 123;
                case 187 -> 84;
                case 188 -> 177;
                case 189 -> 22;
                case 190 -> 226;
                case 191 -> 127;
                case 192 -> 102;
                case 193 -> 168;
                case 194 -> 128;
                case 195 -> 17;
                case 196 -> 61;
                case 197 -> 212;
                case 198 -> 160;
                case 199 -> 164;
                case 200 -> 189;
                case 201 -> 1;
                case 202 -> 162;
                case 203 -> 224;
                case 204 -> 214;
                case 205 -> 203;
                case 206 -> 67;
                case 207 -> 218;
                case 208 -> 242;
                case 209 -> 20;
                case 210 -> 136;
                case 211 -> 27;
                case 212 -> 139;
                case 213 -> 210;
                case 214 -> 37;
                case 215 -> 111;
                case 216 -> 148;
                case 217 -> 93;
                case 218 -> 133;
                case 219 -> 120;
                case 220 -> 187;
                case 221 -> 24;
                case 222 -> 252;
                case 223 -> 141;
                case 224 -> 180;
                case 225 -> 116;
                case 226 -> 222;
                case 227 -> 137;
                case 228 -> 146;
                case 229 -> 13;
                case 230 -> 130;
                case 231 -> 181;
                case 232 -> 174;
                case 233 -> 169;
                case 234 -> 182;
                case 235 -> 122;
                case 236 -> 34;
                case 237 -> 198;
                case 238 -> 41;
                case 239 -> 142;
                case 240 -> 63;
                case 241 -> 62;
                case 242 -> 188;
                case 243 -> 85;
                case 244 -> 68;
                case 245 -> 172;
                case 246 -> 140;
                case 247 -> 246;
                case 248 -> 249;
                case 249 -> 8;
                case 250 -> 156;
                case 251 -> 144;
                case 252 -> 145;
                case 253 -> 30;
                case 254 -> 243;
                default -> 49;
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
            Zmk.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

