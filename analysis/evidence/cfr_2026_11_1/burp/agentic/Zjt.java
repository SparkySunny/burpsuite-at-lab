/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Z_uu;
import burp.Zdci;
import burp.Zgkh;
import burp.Zi9d;
import burp.Zjfn;
import burp.Zmhb;
import burp.Znk8;
import burp.Zrqz;
import burp.Zsfb;
import burp.Zsju;
import burp.Ztlj;
import burp.Zv1n;
import burp.agentic.Zbb;
import burp.agentic.Zcd;
import burp.agentic.Zdj;
import burp.agentic.Zel;
import burp.agentic.Zeu;
import burp.agentic.Zfj;
import burp.agentic.Zgr;
import burp.agentic.Zgw;
import burp.agentic.Zi;
import burp.agentic.Zjf;
import burp.agentic.Zjm;
import burp.agentic.Zlv;
import burp.agentic.Zmb;
import burp.agentic.Zmk;
import burp.agentic.Zno;
import burp.agentic.Znp;
import burp.agentic.Znx;
import burp.agentic.Zpy;
import burp.agentic.Zqn;
import burp.agentic.Zs3;
import burp.agentic.Zs5;
import burp.agentic.Zum;
import burp.agentic.Zup;
import burp.agentic.Zwg;
import burp.agentic.Zwu;
import burp.agentic.tool.AiTool;
import burp.agentic.tool.AiToolMetadata;
import burp.agentic.tool.McpBurpTool;
import burp.agentic.tool.Previewable;
import burp.agentic.tool.ToolInvocation;
import burp.agentic.tool.ToolResult;
import burp.agentic.tool.ToolResult$Success;
import burp.agentic.toolargs.ArtifactType;
import burp.agentic.toolargs.FuzzPayloadSetSpec;
import burp.agentic.toolargs.FuzzRequestArtifactArgs;
import burp.agentic.toolargs.HttpVersionSpec;
import burp.agentic.toolresults.FuzzRequestArtifactResult;
import com.google.inject.Zm;
import com.google.inject.Zn;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.portswigger.Zkf;
import net.portswigger.Zw9j;
import net.portswigger.Zwte;

@Zn
@AiToolMetadata(value=McpBurpTool.FUZZ_REQUEST)
public class Zjt
implements AiTool<FuzzRequestArtifactArgs, FuzzRequestArtifactResult>,
Previewable<FuzzRequestArtifactArgs> {
    private final Zmk ZA;
    private final Zum Zv;
    private final Zup ZS;
    private final Zgw Ze;
    private final Zsju ZN;
    private final Zel Zy;
    private final Zwg ZM;
    private static Zrqz[] Zb;
    private static final String[] a;
    private static final String[] b;

    @Zm
    public Zjt(Zmk zmk, Zum zum, Zup zup, Zgw zgw, @Zgkh Zsju zsju, Zel zel, Zwg zwg) {
        this.ZA = zmk;
        this.Zv = zum;
        this.ZS = zup;
        this.Ze = zgw;
        this.ZN = zsju;
        this.Zy = zel;
        this.ZM = zwg;
    }

    public Zs5 ZU(FuzzRequestArtifactArgs fuzzRequestArtifactArgs) {
        ArrayList<Znx> arrayList;
        String string;
        byte[] byArray;
        block20: {
            Zjfn zjfn;
            Zcd zcd = this.ZA.Zl(fuzzRequestArtifactArgs.spec(), Zjt.a(5177, 18070));
            Zrqz[] zrqzArray = Zjt.ZX();
            try {
                if (zcd.ZuM()) {
                    return Zs5.Zi(zcd.ZuU());
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjt.a(illegalArgumentException);
            }
            Zjfn zjfn2 = zcd.Zux();
            try {
                zjfn = fuzzRequestArtifactArgs.spec().httpVersion().orElse(HttpVersionSpec.AUTO) == HttpVersionSpec.HTTP_1 ? this.ZA.Zg(zjfn2, HttpVersionSpec.HTTP_1) : zjfn2;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjt.a(illegalArgumentException);
            }
            Zjfn zjfn3 = zjfn;
            byArray = zjfn3.Zg();
            string = fuzzRequestArtifactArgs.spec().httpVersion().orElse(HttpVersionSpec.AUTO).wireValue();
            Zgr zgr = Zeu.Zt(byArray, zjfn3.ZX(), zjfn3.Zv(), fuzzRequestArtifactArgs.positions());
            try {
                if (zgr.ZMX() != null) {
                    return Zs5.Zi(zgr.ZMX());
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjt.a(illegalArgumentException);
            }
            arrayList = new ArrayList<Znx>(zgr.ZMw().size());
            for (Zfj object2 : zgr.ZMw()) {
                arrayList.add(new Znx(object2.ZU0(), object2.ZUn(), object2.ZUl()));
                if (zrqzArray == null) continue;
            }
            try {
                try {
                    try {
                        try {
                            if (!fuzzRequestArtifactArgs.payloads().isEmpty() || !fuzzRequestArtifactArgs.payloadListId().isEmpty()) break block20;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw Zjt.a(illegalArgumentException);
                        }
                        if (!fuzzRequestArtifactArgs.payloadSets().isEmpty()) break block20;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjt.a(illegalArgumentException);
                    }
                    if (!fuzzRequestArtifactArgs.attackType().map(Zjt::lambda$buildPreview$0).orElse(true).booleanValue()) break block20;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjt.a(illegalArgumentException);
                }
                return Zs5.Zh(byArray, arrayList, null, fuzzRequestArtifactArgs.attackType().orElse(Zjt.a(5179, -7355)).toUpperCase(Locale.ROOT), null).Zj(string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjt.a(illegalArgumentException);
            }
        }
        Znp znp = this.ZX(fuzzRequestArtifactArgs, arrayList.size());
        try {
            if (znp.Z_m() != null) {
                return Zs5.Zi(znp.Z_m());
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        List<Zpy> list = znp.Z_X().stream().map(Zjt::lambda$buildPreview$1).toList();
        return Zs5.Zh(byArray, arrayList, this.Zx(fuzzRequestArtifactArgs), znp.Z_l().name(), list).Zj(string);
    }

    Zpy Zx(FuzzRequestArtifactArgs fuzzRequestArtifactArgs) {
        List<String> list = Zjt.Zd(fuzzRequestArtifactArgs);
        if (list != null) {
            Ztlj ztlj = Ztlj.Zw(list);
            return new Zpy(Zjt.a(5182, -15133), ztlj.Zd(), Zjt.Ze(ztlj));
        }
        String string = Zjt.Zw(fuzzRequestArtifactArgs);
        try {
            if (string == null) {
                return null;
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        Ztlj ztlj = this.Ze.ZE(string).orElse(null);
        try {
            if (ztlj == null) {
                return null;
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        String string2 = this.Ze.Zv().stream().filter(arg_0 -> Zjt.lambda$payloadListMeta$0(string, arg_0)).map(Zqn::ZsF).findFirst().orElse(string);
        return new Zpy(string2, ztlj.Zd(), Zjt.Ze(ztlj));
    }

    Zdj ZG(FuzzRequestArtifactArgs fuzzRequestArtifactArgs) {
        boolean bl;
        boolean bl2;
        List<String> list = Zjt.Zd(fuzzRequestArtifactArgs);
        String string = Zjt.Zw(fuzzRequestArtifactArgs);
        try {
            bl2 = list != null;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        boolean bl3 = bl2;
        try {
            bl = string != null;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        boolean bl4 = bl;
        try {
            if (bl3 == bl4) {
                return Zdj.Zg(Zjt.a(5180, -19071));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        try {
            if (bl3) {
                return Zdj.Zw(Ztlj.Zw(list));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        Ztlj ztlj = this.Ze.ZE(string).orElse(null);
        try {
            if (ztlj == null) {
                return Zdj.Zg(Zjt.a(5166, 6561) + string + Zjt.a(5169, 7044));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        try {
            if (ztlj.Zd() == 0L) {
                return Zdj.Zg(Zjt.a(5164, -2280) + string + Zjt.a(5153, -28119));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        return Zdj.Zw(ztlj);
    }

    private static List<String> Zd(FuzzRequestArtifactArgs fuzzRequestArtifactArgs) {
        return fuzzRequestArtifactArgs.payloads().filter(Zjt::lambda$inlinePayloads$0).orElse(null);
    }

    private static String Zw(FuzzRequestArtifactArgs fuzzRequestArtifactArgs) {
        return fuzzRequestArtifactArgs.payloadListId().filter(Zjt::lambda$storedListId$0).orElse(null);
    }

    Znp ZX(FuzzRequestArtifactArgs fuzzRequestArtifactArgs, int n) {
        List list;
        Znk8 znk8;
        Zrqz[] zrqzArray;
        block29: {
            block28: {
                block25: {
                    Znp znp;
                    block27: {
                        zrqzArray = Zjt.ZX();
                        try {
                            znk8 = Znk8.valueOf(fuzzRequestArtifactArgs.attackType().orElse(Zjt.a(5179, -7355)).trim().toUpperCase(Locale.ROOT).replace('-', '_'));
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            Zwte.ZQ(illegalArgumentException, Zkf.IGNORED);
                            return Znp.Zg(Zjt.a(5155, -25899));
                        }
                        list = fuzzRequestArtifactArgs.payloadSets().orElse(List.of());
                        try {
                            block26: {
                                try {
                                    try {
                                        if (!list.isEmpty()) break block25;
                                        if (znk8 == Znk8.PITCHFORK) break block26;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw Zjt.a(illegalArgumentException);
                                    }
                                    if (znk8 != Znk8.CLUSTER_BOMB) break block27;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw Zjt.a(illegalArgumentException);
                                }
                            }
                            return Znp.Zg(Zjt.a(5163, -11603) + String.valueOf((Object)znk8) + ".");
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw Zjt.a(illegalArgumentException);
                        }
                    }
                    Zdj zdj = this.ZG(fuzzRequestArtifactArgs);
                    try {
                        znp = zdj.Zx0() == null ? this.ZN(fuzzRequestArtifactArgs, znk8, List.of(zdj.Zxl())) : Znp.Zg(zdj.Zx0());
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjt.a(illegalArgumentException);
                    }
                    return znp;
                }
                try {
                    try {
                        if (!fuzzRequestArtifactArgs.payloadListId().isPresent() && !fuzzRequestArtifactArgs.payloads().isPresent()) break block28;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjt.a(illegalArgumentException);
                    }
                    return Znp.Zg(Zjt.a(5161, 7524));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjt.a(illegalArgumentException);
                }
            }
            try {
                try {
                    if (znk8 != Znk8.SNIPER && znk8 != Znk8.BATTERING_RAM) break block29;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjt.a(illegalArgumentException);
                }
                return Znp.Zg(Zjt.a(5157, -12506));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjt.a(illegalArgumentException);
            }
        }
        try {
            if (list.size() != n) {
                return Znp.Zg(Zjt.a(5178, 2762) + String.valueOf((Object)znk8) + ".");
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        ArrayList<Ztlj> arrayList = new ArrayList<Ztlj>(list.size());
        for (FuzzPayloadSetSpec fuzzPayloadSetSpec : list) {
            FuzzRequestArtifactArgs fuzzRequestArtifactArgs2 = new FuzzRequestArtifactArgs(fuzzRequestArtifactArgs.spec(), fuzzRequestArtifactArgs.positions(), fuzzPayloadSetSpec.payloadListId(), fuzzPayloadSetSpec.payloads(), fuzzRequestArtifactArgs.urlEncodeCharacters(), fuzzRequestArtifactArgs.updateHostHeaderToMatchTarget());
            Zdj zdj = this.ZG(fuzzRequestArtifactArgs2);
            try {
                if (zdj.Zx0() != null) {
                    return Znp.Zg(zdj.Zx0());
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjt.a(illegalArgumentException);
            }
            arrayList.add(zdj.Zxl());
            if (zrqzArray == null) continue;
        }
        return this.ZN(fuzzRequestArtifactArgs, znk8, List.copyOf(arrayList));
    }

    private Znp ZN(FuzzRequestArtifactArgs fuzzRequestArtifactArgs, Znk8 znk8, List<Ztlj> list) {
        Zjm zjm;
        List list2 = fuzzRequestArtifactArgs.payloadProcessing().filter(Zjt::lambda$withProcessing$0).orElse(null);
        try {
            if (list2 == null) {
                return new Znp(znk8, list, null);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        try {
            zjm = Zjm.ZR(list2);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            Zwte.ZQ(illegalArgumentException, Zkf.IGNORED);
            return Znp.Zg(illegalArgumentException.getMessage());
        }
        List<Ztlj> list3 = list.stream().map(arg_0 -> Zjt.lambda$withProcessing$1(zjm, arg_0)).toList();
        return new Znp(znk8, list3, null);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    static String Ze(Ztlj ztlj) {
        MessageDigest messageDigest;
        Zrqz[] zrqzArray = Zjt.ZX();
        try {
            messageDigest = MessageDigest.getInstance(Zjt.a(5176, 21035));
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            Zwte.ZQ(noSuchAlgorithmException, Zkf.UNEXPECTED);
            throw new IllegalStateException(Zjt.a(5183, 29055), noSuchAlgorithmException);
        }
        ByteBuffer byteBuffer = ByteBuffer.allocate(4);
        Zi9d zi9d = ztlj.Zt();
        try {
            while (zi9d.Zs()) {
                byte[] byArray = zi9d.ZM();
                messageDigest.update(byteBuffer.putInt(0, byArray.length).array());
                messageDigest.update(byArray);
                if (zrqzArray == null) continue;
            }
        }
        catch (Throwable throwable) {
            if (zi9d == null) throw throwable;
            try {
                zi9d.close();
                throw throwable;
            }
            catch (Throwable throwable2) {
                throwable.addSuppressed(throwable2);
            }
            throw throwable;
        }
        try {
            if (zi9d == null) return HexFormat.of().formatHex(messageDigest.digest());
            zi9d.close();
            return HexFormat.of().formatHex(messageDigest.digest());
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            throw Zjt.a(noSuchAlgorithmException);
        }
    }

    public ToolInvocation<FuzzRequestArtifactResult> Zf(FuzzRequestArtifactArgs fuzzRequestArtifactArgs) {
        Zjfn zjfn;
        Zs3 zs3 = this.ZA.ZL(fuzzRequestArtifactArgs.spec(), Zjt.a(5154, -12449));
        try {
            if (zs3.Zhz()) {
                return ToolInvocation.immediate(ToolResult.error(zs3.Zhh()));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        Zjfn zjfn2 = zs3.Zhn().ZP(this.ZN);
        try {
            zjfn = zs3.Zhu() == HttpVersionSpec.HTTP_1 ? this.ZA.Zg(zjfn2, HttpVersionSpec.HTTP_1) : zjfn2;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        Zjfn zjfn3 = zjfn;
        byte[] byArray = zjfn3.Zg();
        Zwu zwu = Zeu.ZA(byArray, zjfn3.ZX(), zjfn3.Zv(), fuzzRequestArtifactArgs.positions());
        try {
            if (zwu.ZFx() != null) {
                return ToolInvocation.immediate(ToolResult.error(zwu.ZFx()));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        List<int[]> list = zwu.ZFj();
        Znp znp = this.ZX(fuzzRequestArtifactArgs, list.size());
        try {
            if (znp.Z_m() != null) {
                return ToolInvocation.immediate(ToolResult.error(znp.Z_m()));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        byte[] byArray2 = fuzzRequestArtifactArgs.urlEncodeCharacters().map(Zw9j::ZK).orElse(null);
        Zv1n zv1n = this.ZS.ZO(Zmhb.Zq(zjfn3.Zb(), Zsfb.Zo(byArray)).ZS(znp.Z_l()).Zg(list).ZX(znp.Z_X()).Zr().Zp().Zk(byArray2).ZH().Zt(zs3.ZhF()).Zh(fuzzRequestArtifactArgs.updateHostHeaderToMatchTarget().orElse(false)).Zl().ZI().ZZ()).toCompletableFuture().join();
        return ToolInvocation.immediate(this.Zf(zv1n, zs3.Zhn().id(), zs3.ZhT()));
    }

    /*
     * Exception decompiling
     */
    private ToolResult<FuzzRequestArtifactResult> Zf(Zv1n var1_1, String var2_2, String var3_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 3[SWITCH]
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

    ToolResult<FuzzRequestArtifactResult> Zs(Z_uu z_uu, String string, String string2) {
        boolean bl;
        Optional<String> optional;
        int n;
        String string3;
        int n2;
        String string4;
        String string5;
        FuzzRequestArtifactResult fuzzRequestArtifactResult;
        FuzzRequestArtifactResult fuzzRequestArtifactResult2;
        List<String> list;
        Zrqz[] zrqzArray = Zjt.ZX();
        Zno zno = this.Z_(z_uu.ZO(), z_uu.ZL());
        this.Zv.Zb(zno);
        this.Zy.ZC(z_uu);
        Zrqz[] zrqzArray2 = zrqzArray;
        try {
            list = string2 == null ? List.of(string, zno.id()) : List.of(string2, string, zno.id());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        List<String> list2 = list;
        String string6 = this.ZM.Zt();
        try {
            FuzzRequestArtifactResult fuzzRequestArtifactResult3;
            fuzzRequestArtifactResult2 = fuzzRequestArtifactResult3;
            fuzzRequestArtifactResult = fuzzRequestArtifactResult3;
            string5 = string;
            string4 = zno.id();
            n2 = z_uu.ZO();
            string3 = String.valueOf(z_uu.ZX());
            n = z_uu.ZL();
            optional = Optional.ofNullable(string2);
            bl = !string6.isEmpty();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        fuzzRequestArtifactResult2(string5, string4, n2, string3, n, optional, bl);
        FuzzRequestArtifactResult fuzzRequestArtifactResult4 = fuzzRequestArtifactResult;
        String string7 = string6;
        int n3 = z_uu.ZL();
        String string8 = z_uu.ZX();
        int n4 = z_uu.ZO();
        String string9 = zno.id();
        String string10 = string;
        ToolResult$Success<FuzzRequestArtifactResult> toolResult$Success = new ToolResult$Success<FuzzRequestArtifactResult>(fuzzRequestArtifactResult4, list2, Zbb.Za(z_uu.ZO()), Zjt.a(5165, -15676) + string10 + Zjt.a(5160, 13422) + string9 + Zjt.a(5156, 6425) + n4 + Zjt.a(5159, 8695) + string8 + Zjt.a(5171, 22324) + n3 + Zjt.a(5181, -30396) + string7);
        if (Zrqz.Zkc() == null) {
            Zjt.Zd(new Zrqz[4]);
        }
        return toolResult$Success;
    }

    private Zno Z_(int n, int n2) {
        String string = this.Zv.Zx(ArtifactType.DATASET);
        return new Zno(string, Instant.now(), new Zjf(Zmb.FUZZ, Integer.toString(n)), Zi.Zt(), n2);
    }

    private static String Zf(Zdci zdci) {
        StringBuilder stringBuilder;
        block7: {
            block8: {
                stringBuilder = new StringBuilder();
                try {
                    if (!zdci.Zdl().isEmpty()) {
                        stringBuilder.append(Zjt.a(5152, -31904)).append(String.join((CharSequence)Zjt.a(5167, -25551), zdci.Zdl()));
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjt.a(illegalArgumentException);
                }
                try {
                    try {
                        if (zdci.ZdC().isEmpty()) break block7;
                        if (stringBuilder.isEmpty()) break block8;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjt.a(illegalArgumentException);
                    }
                    stringBuilder.append(Zjt.a(5170, 30963));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjt.a(illegalArgumentException);
                }
            }
            stringBuilder.append(Zjt.a(5168, -17665)).append(String.join((CharSequence)Zjt.a(5172, 7962), zdci.ZdC()));
        }
        return stringBuilder.toString();
    }

    private static Ztlj lambda$withProcessing$1(Zjm zjm, Ztlj ztlj) {
        return new Zlv(ztlj, zjm);
    }

    private static boolean lambda$withProcessing$0(List list) {
        boolean bl;
        try {
            bl = !list.isEmpty();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        return bl;
    }

    private static boolean lambda$storedListId$0(String string) {
        boolean bl;
        try {
            bl = !string.isBlank();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        return bl;
    }

    private static boolean lambda$inlinePayloads$0(List list) {
        boolean bl;
        try {
            bl = !list.isEmpty();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjt.a(illegalArgumentException);
        }
        return bl;
    }

    private static boolean lambda$payloadListMeta$0(String string, Zqn zqn) {
        return zqn.Zsj().equals(string);
    }

    private static Zpy lambda$buildPreview$1(Ztlj ztlj) {
        return new Zpy(Zjt.a(5173, -23354), ztlj.Zd(), Zjt.Ze(ztlj));
    }

    private static Boolean lambda$buildPreview$0(String string) {
        boolean bl;
        block5: {
            block4: {
                try {
                    try {
                        if (!string.equalsIgnoreCase(Zjt.a(5175, -25014)) && !string.equalsIgnoreCase(Zjt.a(5162, 21774))) break block4;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjt.a(illegalArgumentException);
                    }
                    bl = true;
                    break block5;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjt.a(illegalArgumentException);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static void Zd(Zrqz[] zrqzArray) {
        Zb = zrqzArray;
    }

    public static Zrqz[] ZX() {
        return Zb;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[31];
                var3_1 = 0;
                Zjt.Zd(null);
                var2_2 = "V,\u00ed\u00f4\u0007\u001c5\f\u001a\u0000\u00e8}\u0006\t\u00ef\u00a2\u00fe\u00af\u00c5)\u009f\u00e41\u0006\u0017\n\u00fcw\u00dfS\u00cc36\u001c?D)\u00d8\u0019`\u0087\u00b3\u007fh\u00b5\u0096\u00ac\u0004'-\u001e\u009ep\u00e8\u00a4\u00c9\u00d0\u000b\u0081c\u0084\u0254\u00a4x\u00fa\u009e\u00c8y\u001cy\u00d8\u009aXYy\u0095\u00860N\u009a\u008c\u0000\u0001\u00af\u0016\u00a3B\u00ff\u00b7ZI\u00e0b\u00f6>u\u00df\u008a\u0001\u00ec\u00c4\u00c4\u00bd\u00e7\u00e9\u0086\u00fd\u00da\u0015\u00003\u00ceF\u00b0\u00f1E,\u00b4:\u00a4Y\u00af\u00b0\u00ae\u0095\u0011\u00fchrL\u0012\u009f?\u0089\\rG<\u00a3.\u00f6F^%\u0007\u00ef^\u007f\u20c0;&0\u00b2B\u000e\u0082\u00b1\u00daD\u00f8=!\u00f2\u00ae\u00cf\u0005(\u00d0uB\u0092j\u00ec ^%w\u00a3\u0096\u00ec\u00a1\u00fc\u0097\u00cet\u00e8\u00c3\u000fc\"T\u00f9\u00c1\u007f\u001c\u0000\u00c9\u001bI%[\b\u00d5\u008d\u0085\u00c9!i\u00e9\u007f\u00c0\u008dh\u00fe1B\u0012\u00f9\u00d1\u0080\u00a1J\u00ad\u00bb\u00a5\u00d9\u00fa\b\u00c3{\u00cb\u00af\u00a1B\u00bfg|\u0085\u008a\u00f3\u00a5=\u0087\u00fb/\u0001\u00d3\u00d1\u00ec\u00d0\u00a9\r\u0004\u001a\u00cf\u00dcG\u00f4/\u00e3\u008b\u008a\u0084'\u00e2\u00de\u0097\u00fc\u000e=\u00c1}\u00fb\u0097\u00c5\u00cfN5\u00e7\u0014\u00850\u00cf\u0091+(T\u008e\u00ee@H\u00a2G\u0005\u00c3\u008ds*5\u00c6b\u0096\u00063\u00c0\u00b8m\u00c0\u00c8b\u009f-\u00b6\u00d4\u008a#\u00ed\u00ce\u008b`\u009e$\b\u00a9\u009a\u00d2\u00be.\n\u0081\t\u00ab}\u00c6G\u00c5\u009a\u000eE\u00b6Wu_\u0092\u00ee\u00c9\u0015\u00c1\\K \f\u00e4\u0019\u0016\u00dd\u00ec\u00fc\u0000\b\u000bX\u00e2\u0084\u0015\u00f5\u00a8\rHD\u0019/T\u008es\u00db\u0085\u00c9\u00aa\u00c5l\u00a8\u00cbI\u000e,O\u001e\u00b52\u0004Q\u00df\u009cR\u00e419\u0099\u008expz\u008a\u00aa\u00d3\u00f9\u00b9l\u00cf\u00d6Q\u0005,\u00e9\u0018\n9\u00a4\u00d0?\u007f\u0007wj\u0010cE\u00f1?5\u00be%X\u00edn\u00b7\u007f\u00b7b{\u0089\u001b\u000b\u00e9N\u0099\u00ae\u00f3r\u00c1DQ\u007f\u00e9Y\u00f3`=<\u00c8\u0016/Q\u00b4\u00a7\u00e4\u00b7f9~k9\u00f20\u00c9v]\u00ce\u0019\u0007\u00c6U\u0003\u00a6\u00fb-\u00cb\"\u00c2\u00c3\u00c2j\u00cae\u00e8o\t_\u00e8\u0019\u00ac\u00f5\u00a4\u0015\u00a5B\u00ea\u00d6\u00878\u00d0\u00a6hAJg\u0001\u00abe\u00810\u0007,\u00a3/\u001cp\u00e2Y,i\u0012u\u0000\u00ae|\u00a7\u009c>\u00be\u0001LJ\r\u0099\u0013\u0094\u00b3\u009d\u00fc\u00a0\u00e8\u00da\u0083b\u007f^id\u00bb\u00cd\u0006\u00d1\u00f2C\u0081\u00e4j\u0099\u000b\t\u00d7\u00f7u\u00ee\u00a4\u00bc\u00c7\u00878\u00a8\u00cdc5\u00d8\u00d7\u00a4S\u00df\u00ca\u009f\u00afqGWZ\u0092\u00c1}\u009c\u00c8S\u00c1\u00cb\u00af\u0082\u00e6t/<>co\u0011\u00a9\u0013\u00be\u00d3\u001f\u00bb\t\u0000\u00e1\u00ca\u00c5\u0087\u0016\u008es\u008b\u00e9\u001fxO\u00e7k{\u0088h\u001e\u0092\u00da\u0091\u00ce\u0092\u00bb\u00fbB\u00c3I\u00dbW\u008dr\u00c8\u00a1\u008d\u0097\u00af\u00e07\u0086\u00d7\u001a\u00e4u\u00d6\u0005\u00a2n{\u0091\u0012\u0015\u008c8\u00ac\u0092\f\u00ee\u00c5\u00f0-\u00c3\u0092~,\u00cfL\u00e1fo\u00b0~:r\u00bf^n\u00d5\u00b0\u00f9\u00ac}\u007f\u0084E,\u00ec\u00ab\u001d\u00c0&u\u0019\u0098v\u00few\u009fsA\u00cd\u00d8H\u00f8\u009f\u00c6\u001f\u00ba\u00c9\u0015\u00d3\u00f6\u00d6\u00f0X)\u009e\u00f2\u00fb1\u00f3Hn\u0081\u00fe\u00a2\u00ad8c\u00c4hn\u00b3\u00b7\u00cf1\u00cf{n\u00eb\u00c2\u00c1\"\u000eD\u00ba\u00f4-\u00b5D`aV\u00dc\u00cb\u00ad\u00f6\t\u00d4\u001d\u00c1\u0007\u00e1t\u00b2\u00b9F\u00c8\u00aa\u00b5\u009f\u0090\u0002\u00ed\u00d5\u00a3\u000fS\u00b3\u00f7>\u00d8\u00c5V>.\u00f5\u0013\u00f4\u00e0\u0011\u00a0\u00a3\u00bf\t\u00baB\u00ea\"R~\u00a4\u0010Wv\u001b_\u000f'\u00de;\u00c12\u000f\u00fa\u00a6\u00fc$ng[5\u00ab:\u00cb\"m<2\u00d6X\u00e5`\u0006N*\u009d\u00e6\u008c\u00ea\u00c7\u00e7g?\u00d48Ep\u009e\u00ea\r\u000b\u0014]\u009363\u00f7+yd\u0012\u00b5\u00c5\u00f2\u00abq\u00b2\u00fc\u0005d\u00fdr\u00e4\u00e5\u00f9\\\u00d8.D(\u008c\n=\u00f7\u00bb\r\u00f8z\u0003a7\u00e6\u000b-\u001b\u0089\u00f2\u00a6\u00f4\u00d1\u00c8a\u0080;\u0003\u009aT\u00a0\u000b\u00f2\u0098\u00ae\u00e26\u00ca\u001f\u00ca\u009e\u00efj\u0002\u00be\u00b9\u0006\u00d2z\u00d9L\u00c0\u0093\u001e\u0017\u00e4\u0001\u009du\u00fd/\u00db\u00ea\u00c2\u00cc\u00d4#\u00e1'\u00b0\u008d/\u00f7\u00bf^L\u0085.Y\u0084\u00a4\u0089_\u00f1A,\u00ea\u00e8\u00b0~E\u00f7w!\u0099\u0012\u00fb\u00cf\u0091nn\u00e0o\u0090Ye\u009e\u00c0\u008b\u00daF\u00da[qdH\u0019\u00d4\u0014\u009c\u00fc\u0093Ve}\u0011\u0097\u00fd-\u00c8\u0093\u00d1\u00e0\u00d8p\u00cd\u00bb\u00fa}!X\u001d\u00a6\u0083\u00a62\u0089#%V\f\u0085\u00de\u008f[\u0012\u00e6\u00e4\u0004*\u0018E\u00a0)p\u0094\u00cc\b\u00a8\u00cb\u000bO!T\u0013\u00d3\u00cd\u0000@\u00c7\u00c6\u00a8\u00e4n8r\u0088PK\u0091s\u00e4\u00dc1a\u001d\u009f\u0098Y\u00c7o\u00cav[z\r\u008a\u00d9\u00fc\u00d2\u00da\u00c4\u00c44]\u008d\u0082\u00be\u0017\u000b\u0091\u009d\u0088\u00df\u00f1E\u00bc\u0014\u00e2\u00a5\u00f5\u000e=*s\u00b4\u008d\u0000h\u0093o\u00c8\u00af\u00f3\u00de\u009c\u0002\u009f\u0000\u0019\u00a0\u0000D\"\u0017U\u00fcm\u00f9\u00bc\u0082\u00c9\u000b\u0094\u00afI\u008f\u00b4\u00c6\u00ac=g\u0001\u007f?\u000bo\u001a\u00b0\u00c4\u00a8\u00f6c\u0099>\u00c3\u00c3\b\u00ce/\u0095f&+\u00fd\u00a6K\u00a3Z\u0017VQ\b\u00f9F\u001bo\u008a\u00ac\u00de\u008cu\u0005\u0094\u00fa{\u0019\u00b9c\u0086\u0001=@\u00fbCR\u00af\u00b1\u00c0\u00f0\u00c5d\u001cS\u00eb2\u0007\u0002\u00fcB\u0080j\u0091\u00f6\u00c48+\u00eb\u00b5?\u0005\u00fbGh\u001e\u00dc\u00d5\u0017\u000e\u0082w\u00cc\u008b\u00e6\u00d3B\u00d3\u00e8G\u00a9\u00d8\u0001\u0004\u00e7}\u00db\u00de8;\u0094\u00e4\u0091g(:\u00a6\u00eb\n.\u0011\u0096G\u0015\u0091\u00ddB3}\u00a5\u00a8\u0087\u00b3M\u0019\u00e8\u00a2\u00de\u0014f\u00b5\u0095\u001d\u00c6\u00d7\u0091\u001f\u000f\u00ae[>|\u00b0=\u00c1\\\u00174\u00fa\r,<\u00cd\u00a1\u00b5";
                var4_3 = "V,\u00ed\u00f4\u0007\u001c5\f\u001a\u0000\u00e8}\u0006\t\u00ef\u00a2\u00fe\u00af\u00c5)\u009f\u00e41\u0006\u0017\n\u00fcw\u00dfS\u00cc36\u001c?D)\u00d8\u0019`\u0087\u00b3\u007fh\u00b5\u0096\u00ac\u0004'-\u001e\u009ep\u00e8\u00a4\u00c9\u00d0\u000b\u0081c\u0084\u0254\u00a4x\u00fa\u009e\u00c8y\u001cy\u00d8\u009aXYy\u0095\u00860N\u009a\u008c\u0000\u0001\u00af\u0016\u00a3B\u00ff\u00b7ZI\u00e0b\u00f6>u\u00df\u008a\u0001\u00ec\u00c4\u00c4\u00bd\u00e7\u00e9\u0086\u00fd\u00da\u0015\u00003\u00ceF\u00b0\u00f1E,\u00b4:\u00a4Y\u00af\u00b0\u00ae\u0095\u0011\u00fchrL\u0012\u009f?\u0089\\rG<\u00a3.\u00f6F^%\u0007\u00ef^\u007f\u20c0;&0\u00b2B\u000e\u0082\u00b1\u00daD\u00f8=!\u00f2\u00ae\u00cf\u0005(\u00d0uB\u0092j\u00ec ^%w\u00a3\u0096\u00ec\u00a1\u00fc\u0097\u00cet\u00e8\u00c3\u000fc\"T\u00f9\u00c1\u007f\u001c\u0000\u00c9\u001bI%[\b\u00d5\u008d\u0085\u00c9!i\u00e9\u007f\u00c0\u008dh\u00fe1B\u0012\u00f9\u00d1\u0080\u00a1J\u00ad\u00bb\u00a5\u00d9\u00fa\b\u00c3{\u00cb\u00af\u00a1B\u00bfg|\u0085\u008a\u00f3\u00a5=\u0087\u00fb/\u0001\u00d3\u00d1\u00ec\u00d0\u00a9\r\u0004\u001a\u00cf\u00dcG\u00f4/\u00e3\u008b\u008a\u0084'\u00e2\u00de\u0097\u00fc\u000e=\u00c1}\u00fb\u0097\u00c5\u00cfN5\u00e7\u0014\u00850\u00cf\u0091+(T\u008e\u00ee@H\u00a2G\u0005\u00c3\u008ds*5\u00c6b\u0096\u00063\u00c0\u00b8m\u00c0\u00c8b\u009f-\u00b6\u00d4\u008a#\u00ed\u00ce\u008b`\u009e$\b\u00a9\u009a\u00d2\u00be.\n\u0081\t\u00ab}\u00c6G\u00c5\u009a\u000eE\u00b6Wu_\u0092\u00ee\u00c9\u0015\u00c1\\K \f\u00e4\u0019\u0016\u00dd\u00ec\u00fc\u0000\b\u000bX\u00e2\u0084\u0015\u00f5\u00a8\rHD\u0019/T\u008es\u00db\u0085\u00c9\u00aa\u00c5l\u00a8\u00cbI\u000e,O\u001e\u00b52\u0004Q\u00df\u009cR\u00e419\u0099\u008expz\u008a\u00aa\u00d3\u00f9\u00b9l\u00cf\u00d6Q\u0005,\u00e9\u0018\n9\u00a4\u00d0?\u007f\u0007wj\u0010cE\u00f1?5\u00be%X\u00edn\u00b7\u007f\u00b7b{\u0089\u001b\u000b\u00e9N\u0099\u00ae\u00f3r\u00c1DQ\u007f\u00e9Y\u00f3`=<\u00c8\u0016/Q\u00b4\u00a7\u00e4\u00b7f9~k9\u00f20\u00c9v]\u00ce\u0019\u0007\u00c6U\u0003\u00a6\u00fb-\u00cb\"\u00c2\u00c3\u00c2j\u00cae\u00e8o\t_\u00e8\u0019\u00ac\u00f5\u00a4\u0015\u00a5B\u00ea\u00d6\u00878\u00d0\u00a6hAJg\u0001\u00abe\u00810\u0007,\u00a3/\u001cp\u00e2Y,i\u0012u\u0000\u00ae|\u00a7\u009c>\u00be\u0001LJ\r\u0099\u0013\u0094\u00b3\u009d\u00fc\u00a0\u00e8\u00da\u0083b\u007f^id\u00bb\u00cd\u0006\u00d1\u00f2C\u0081\u00e4j\u0099\u000b\t\u00d7\u00f7u\u00ee\u00a4\u00bc\u00c7\u00878\u00a8\u00cdc5\u00d8\u00d7\u00a4S\u00df\u00ca\u009f\u00afqGWZ\u0092\u00c1}\u009c\u00c8S\u00c1\u00cb\u00af\u0082\u00e6t/<>co\u0011\u00a9\u0013\u00be\u00d3\u001f\u00bb\t\u0000\u00e1\u00ca\u00c5\u0087\u0016\u008es\u008b\u00e9\u001fxO\u00e7k{\u0088h\u001e\u0092\u00da\u0091\u00ce\u0092\u00bb\u00fbB\u00c3I\u00dbW\u008dr\u00c8\u00a1\u008d\u0097\u00af\u00e07\u0086\u00d7\u001a\u00e4u\u00d6\u0005\u00a2n{\u0091\u0012\u0015\u008c8\u00ac\u0092\f\u00ee\u00c5\u00f0-\u00c3\u0092~,\u00cfL\u00e1fo\u00b0~:r\u00bf^n\u00d5\u00b0\u00f9\u00ac}\u007f\u0084E,\u00ec\u00ab\u001d\u00c0&u\u0019\u0098v\u00few\u009fsA\u00cd\u00d8H\u00f8\u009f\u00c6\u001f\u00ba\u00c9\u0015\u00d3\u00f6\u00d6\u00f0X)\u009e\u00f2\u00fb1\u00f3Hn\u0081\u00fe\u00a2\u00ad8c\u00c4hn\u00b3\u00b7\u00cf1\u00cf{n\u00eb\u00c2\u00c1\"\u000eD\u00ba\u00f4-\u00b5D`aV\u00dc\u00cb\u00ad\u00f6\t\u00d4\u001d\u00c1\u0007\u00e1t\u00b2\u00b9F\u00c8\u00aa\u00b5\u009f\u0090\u0002\u00ed\u00d5\u00a3\u000fS\u00b3\u00f7>\u00d8\u00c5V>.\u00f5\u0013\u00f4\u00e0\u0011\u00a0\u00a3\u00bf\t\u00baB\u00ea\"R~\u00a4\u0010Wv\u001b_\u000f'\u00de;\u00c12\u000f\u00fa\u00a6\u00fc$ng[5\u00ab:\u00cb\"m<2\u00d6X\u00e5`\u0006N*\u009d\u00e6\u008c\u00ea\u00c7\u00e7g?\u00d48Ep\u009e\u00ea\r\u000b\u0014]\u009363\u00f7+yd\u0012\u00b5\u00c5\u00f2\u00abq\u00b2\u00fc\u0005d\u00fdr\u00e4\u00e5\u00f9\\\u00d8.D(\u008c\n=\u00f7\u00bb\r\u00f8z\u0003a7\u00e6\u000b-\u001b\u0089\u00f2\u00a6\u00f4\u00d1\u00c8a\u0080;\u0003\u009aT\u00a0\u000b\u00f2\u0098\u00ae\u00e26\u00ca\u001f\u00ca\u009e\u00efj\u0002\u00be\u00b9\u0006\u00d2z\u00d9L\u00c0\u0093\u001e\u0017\u00e4\u0001\u009du\u00fd/\u00db\u00ea\u00c2\u00cc\u00d4#\u00e1'\u00b0\u008d/\u00f7\u00bf^L\u0085.Y\u0084\u00a4\u0089_\u00f1A,\u00ea\u00e8\u00b0~E\u00f7w!\u0099\u0012\u00fb\u00cf\u0091nn\u00e0o\u0090Ye\u009e\u00c0\u008b\u00daF\u00da[qdH\u0019\u00d4\u0014\u009c\u00fc\u0093Ve}\u0011\u0097\u00fd-\u00c8\u0093\u00d1\u00e0\u00d8p\u00cd\u00bb\u00fa}!X\u001d\u00a6\u0083\u00a62\u0089#%V\f\u0085\u00de\u008f[\u0012\u00e6\u00e4\u0004*\u0018E\u00a0)p\u0094\u00cc\b\u00a8\u00cb\u000bO!T\u0013\u00d3\u00cd\u0000@\u00c7\u00c6\u00a8\u00e4n8r\u0088PK\u0091s\u00e4\u00dc1a\u001d\u009f\u0098Y\u00c7o\u00cav[z\r\u008a\u00d9\u00fc\u00d2\u00da\u00c4\u00c44]\u008d\u0082\u00be\u0017\u000b\u0091\u009d\u0088\u00df\u00f1E\u00bc\u0014\u00e2\u00a5\u00f5\u000e=*s\u00b4\u008d\u0000h\u0093o\u00c8\u00af\u00f3\u00de\u009c\u0002\u009f\u0000\u0019\u00a0\u0000D\"\u0017U\u00fcm\u00f9\u00bc\u0082\u00c9\u000b\u0094\u00afI\u008f\u00b4\u00c6\u00ac=g\u0001\u007f?\u000bo\u001a\u00b0\u00c4\u00a8\u00f6c\u0099>\u00c3\u00c3\b\u00ce/\u0095f&+\u00fd\u00a6K\u00a3Z\u0017VQ\b\u00f9F\u001bo\u008a\u00ac\u00de\u008cu\u0005\u0094\u00fa{\u0019\u00b9c\u0086\u0001=@\u00fbCR\u00af\u00b1\u00c0\u00f0\u00c5d\u001cS\u00eb2\u0007\u0002\u00fcB\u0080j\u0091\u00f6\u00c48+\u00eb\u00b5?\u0005\u00fbGh\u001e\u00dc\u00d5\u0017\u000e\u0082w\u00cc\u008b\u00e6\u00d3B\u00d3\u00e8G\u00a9\u00d8\u0001\u0004\u00e7}\u00db\u00de8;\u0094\u00e4\u0091g(:\u00a6\u00eb\n.\u0011\u0096G\u0015\u0091\u00ddB3}\u00a5\u00a8\u0087\u00b3M\u0019\u00e8\u00a2\u00de\u0014f\u00b5\u0095\u001d\u00c6\u00d7\u0091\u001f\u000f\u00ae[>|\u00b0=\u00c1\\\u00174\u00fa\r,<\u00cd\u00a1\u00b5".length();
                var1_4 = 4;
                var0_5 = -1;
lbl8:
                // 2 sources

                while (true) {
                    v0 = 48;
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
                    var2_2 = "I\\\t\u0014x\u00b8x\u008c3\u0015\t\u00e9\"\u001a\u00ce\u00efK\u00f0\u0014\u0014";
                    var4_3 = "I\\\t\u0014x\u00b8x\u008c3\u0015\t\u00e9\"\u001a\u00ce\u00efK\u00f0\u0014\u0014".length();
                    var1_4 = 10;
                    var0_5 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v0 = 114;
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
                            v15 = 109;
                            break;
                        }
                        case 1: {
                            v15 = 116;
                            break;
                        }
                        case 2: {
                            v15 = 108;
                            break;
                        }
                        case 3: {
                            v15 = 104;
                            break;
                        }
                        case 4: {
                            v15 = 97;
                            break;
                        }
                        case 5: {
                            v15 = 45;
                            break;
                        }
                        default: {
                            v15 = 37;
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
        Zjt.a = var5;
        Zjt.b = new String[31];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x1439) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 94;
                case 1 -> 107;
                case 2 -> 217;
                case 3 -> 72;
                case 4 -> 53;
                case 5 -> 134;
                case 6 -> 60;
                case 7 -> 241;
                case 8 -> 135;
                case 9 -> 136;
                case 10 -> 92;
                case 11 -> 41;
                case 12 -> 97;
                case 13 -> 233;
                case 14 -> 85;
                case 15 -> 88;
                case 16 -> 157;
                case 17 -> 138;
                case 18 -> 52;
                case 19 -> 224;
                case 20 -> 98;
                case 21 -> 149;
                case 22 -> 200;
                case 23 -> 180;
                case 24 -> 226;
                case 25 -> 14;
                case 26 -> 151;
                case 27 -> 189;
                case 28 -> 245;
                case 29 -> 206;
                case 30 -> 195;
                case 31 -> 4;
                case 32 -> 80;
                case 33 -> 54;
                case 34 -> 46;
                case 35 -> 198;
                case 36 -> 169;
                case 37 -> 219;
                case 38 -> 9;
                case 39 -> 132;
                case 40 -> 51;
                case 41 -> 116;
                case 42 -> 165;
                case 43 -> 38;
                case 44 -> 254;
                case 45 -> 48;
                case 46 -> 127;
                case 47 -> 1;
                case 48 -> 33;
                case 49 -> 161;
                case 50 -> 20;
                case 51 -> 214;
                case 52 -> 188;
                case 53 -> 130;
                case 54 -> 93;
                case 55 -> 84;
                case 56 -> 158;
                case 57 -> 194;
                case 58 -> 105;
                case 59 -> 126;
                case 60 -> 87;
                case 61 -> 100;
                case 62 -> 176;
                case 63 -> 236;
                case 64 -> 154;
                case 65 -> 25;
                case 66 -> 99;
                case 67 -> 19;
                case 68 -> 118;
                case 69 -> 82;
                case 70 -> 112;
                case 71 -> 204;
                case 72 -> 167;
                case 73 -> 114;
                case 74 -> 71;
                case 75 -> 69;
                case 76 -> 111;
                case 77 -> 26;
                case 78 -> 67;
                case 79 -> 150;
                case 80 -> 202;
                case 81 -> 239;
                case 82 -> 59;
                case 83 -> 184;
                case 84 -> 30;
                case 85 -> 203;
                case 86 -> 159;
                case 87 -> 242;
                case 88 -> 34;
                case 89 -> 164;
                case 90 -> 77;
                case 91 -> 70;
                case 92 -> 58;
                case 93 -> 108;
                case 94 -> 39;
                case 95 -> 141;
                case 96 -> 232;
                case 97 -> 11;
                case 98 -> 247;
                case 99 -> 45;
                case 100 -> 44;
                case 101 -> 79;
                case 102 -> 17;
                case 103 -> 137;
                case 104 -> 31;
                case 105 -> 153;
                case 106 -> 47;
                case 107 -> 120;
                case 108 -> 183;
                case 109 -> 23;
                case 110 -> 255;
                case 111 -> 139;
                case 112 -> 216;
                case 113 -> 64;
                case 114 -> 235;
                case 115 -> 13;
                case 116 -> 187;
                case 117 -> 240;
                case 118 -> 192;
                case 119 -> 62;
                case 120 -> 251;
                case 121 -> 191;
                case 122 -> 208;
                case 123 -> 145;
                case 124 -> 166;
                case 125 -> 91;
                case 126 -> 0;
                case 127 -> 102;
                case 128 -> 250;
                case 129 -> 140;
                case 130 -> 178;
                case 131 -> 43;
                case 132 -> 104;
                case 133 -> 101;
                case 134 -> 171;
                case 135 -> 155;
                case 136 -> 179;
                case 137 -> 37;
                case 138 -> 36;
                case 139 -> 201;
                case 140 -> 148;
                case 141 -> 222;
                case 142 -> 55;
                case 143 -> 78;
                case 144 -> 142;
                case 145 -> 156;
                case 146 -> 186;
                case 147 -> 106;
                case 148 -> 207;
                case 149 -> 152;
                case 150 -> 211;
                case 151 -> 103;
                case 152 -> 212;
                case 153 -> 213;
                case 154 -> 63;
                case 155 -> 253;
                case 156 -> 190;
                case 157 -> 117;
                case 158 -> 230;
                case 159 -> 40;
                case 160 -> 244;
                case 161 -> 119;
                case 162 -> 143;
                case 163 -> 193;
                case 164 -> 115;
                case 165 -> 227;
                case 166 -> 147;
                case 167 -> 129;
                case 168 -> 74;
                case 169 -> 133;
                case 170 -> 28;
                case 171 -> 110;
                case 172 -> 96;
                case 173 -> 196;
                case 174 -> 65;
                case 175 -> 231;
                case 176 -> 225;
                case 177 -> 199;
                case 178 -> 86;
                case 179 -> 177;
                case 180 -> 83;
                case 181 -> 218;
                case 182 -> 3;
                case 183 -> 124;
                case 184 -> 21;
                case 185 -> 18;
                case 186 -> 131;
                case 187 -> 221;
                case 188 -> 173;
                case 189 -> 210;
                case 190 -> 249;
                case 191 -> 16;
                case 192 -> 185;
                case 193 -> 32;
                case 194 -> 56;
                case 195 -> 49;
                case 196 -> 170;
                case 197 -> 174;
                case 198 -> 246;
                case 199 -> 12;
                case 200 -> 160;
                case 201 -> 5;
                case 202 -> 75;
                case 203 -> 121;
                case 204 -> 6;
                case 205 -> 215;
                case 206 -> 125;
                case 207 -> 123;
                case 208 -> 73;
                case 209 -> 182;
                case 210 -> 234;
                case 211 -> 205;
                case 212 -> 15;
                case 213 -> 90;
                case 214 -> 228;
                case 215 -> 89;
                case 216 -> 122;
                case 217 -> 81;
                case 218 -> 229;
                case 219 -> 162;
                case 220 -> 248;
                case 221 -> 252;
                case 222 -> 2;
                case 223 -> 68;
                case 224 -> 168;
                case 225 -> 7;
                case 226 -> 61;
                case 227 -> 66;
                case 228 -> 24;
                case 229 -> 220;
                case 230 -> 128;
                case 231 -> 175;
                case 232 -> 243;
                case 233 -> 50;
                case 234 -> 146;
                case 235 -> 197;
                case 236 -> 27;
                case 237 -> 181;
                case 238 -> 163;
                case 239 -> 172;
                case 240 -> 237;
                case 241 -> 57;
                case 242 -> 223;
                case 243 -> 22;
                case 244 -> 113;
                case 245 -> 144;
                case 246 -> 29;
                case 247 -> 8;
                case 248 -> 209;
                case 249 -> 109;
                case 250 -> 10;
                case 251 -> 76;
                case 252 -> 35;
                case 253 -> 238;
                case 254 -> 42;
                default -> 95;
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
            Zjt.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

