/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zdl0;
import burp.agentic.Zwa;
import burp.agentic.toolargs.HttpVersionSpec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class Zs3
extends Record {
    private final Zwa zhn;
    private final String zhT;
    private final HttpVersionSpec zhu;
    private final String zhh;

    public Zs3(Zwa zwa, String string, HttpVersionSpec httpVersionSpec, String string2) {
        this.zhn = zwa;
        this.zhT = string;
        this.zhu = httpVersionSpec;
        this.zhh = string2;
    }

    static Zs3 ZZ(Zwa zwa, String string) {
        return new Zs3(zwa, string, HttpVersionSpec.AUTO, null);
    }

    static Zs3 Zu(String string) {
        return new Zs3(null, null, HttpVersionSpec.AUTO, string);
    }

    Zs3 ZW(HttpVersionSpec httpVersionSpec) {
        return new Zs3(this.zhn, this.zhT, httpVersionSpec, this.zhh);
    }

    /*
     * Exception decompiling
     */
    public Zdl0 ZhF() {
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

    public boolean Zhz() {
        boolean bl;
        try {
            bl = this.zhh != null;
        }
        catch (MatchException matchException) {
            throw Zs3.a(matchException);
        }
        return bl;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Zs3.class, "zhn;zhT;zhu;zhh", "zhn", "zhT", "zhu", "zhh"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Zs3.class, "zhn;zhT;zhu;zhh", "zhn", "zhT", "zhu", "zhh"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Zs3.class, "zhn;zhT;zhu;zhh", "zhn", "zhT", "zhu", "zhh"}, this, object);
    }

    public Zwa Zhn() {
        return this.zhn;
    }

    public String ZhT() {
        return this.zhT;
    }

    public HttpVersionSpec Zhu() {
        return this.zhu;
    }

    public String Zhh() {
        return this.zhh;
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }
}

