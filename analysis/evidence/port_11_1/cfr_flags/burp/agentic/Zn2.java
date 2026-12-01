/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zdv0;
import burp.Zj0e;
import burp.Zrqz;
import burp.Zu58;
import burp.agentic.Z_j;
import burp.agentic.Zau;
import burp.agentic.Zf;
import burp.agentic.Zh3;
import burp.agentic.Zhk;
import burp.agentic.Zhr;
import burp.agentic.Zhz;
import burp.agentic.Zl5;
import burp.agentic.Zni;
import burp.agentic.Znj;
import burp.agentic.Zqf;
import burp.agentic.Zvv;
import burp.agentic.Zwq;
import burp.agentic.Zyr;
import burp.agentic.tool.AiTool;
import burp.agentic.tool.BrowserResourcePolicy;
import burp.agentic.tool.ToolSessionResources;
import burp.ai.sdk.mcp.ActivationResult;
import burp.ai.sdk.mcp.transport.AccountScopedMcpSseHub;
import burp.ai.sdk.mcp.transport.AccountScopedMcpStatelessTransport;
import com.google.inject.Zm;
import com.google.inject.Zn;
import com.google.inject.name.Zx;
import io.modelcontextprotocol.json.jackson3.JacksonMcpJsonMapper;
import io.modelcontextprotocol.server.McpServer;
import io.modelcontextprotocol.server.McpStatelessAsyncServer;
import io.modelcontextprotocol.server.McpStatelessServerFeatures;
import io.modelcontextprotocol.spec.McpSchema;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.Supplier;
import net.portswigger.Zkf;
import net.portswigger.Zwte;
import reactor.core.publisher.Mono;
import tools.jackson.databind.json.JsonMapper;

@Zn
public class Zn2
implements Zyr {
    private final Zf Zr;
    private final Zh3 Zt;
    private final BrowserResourcePolicy ZO;
    private final Zhk ZP;
    private final Z_j ZC;
    private final AccountScopedMcpSseHub ZD;
    private final JacksonMcpJsonMapper ZL;
    private final Zhz Zj;
    private final Zdv0 Zu;
    private final Zu58 Zi;
    private final Zni ZY;
    private final Zvv ZX;
    private final Zj0e Zz;
    private final Supplier<String> Z_;
    private final Znj Ze;
    private final Set<ToolSessionResources> ZJ;
    private final Zhr ZW;
    private final Object ZU = new Object();
    private final AtomicBoolean ZE;
    private final AtomicBoolean ZF;
    private final AtomicBoolean ZQ = new AtomicBoolean();
    private final AtomicBoolean Zg;
    private final AtomicReference<McpStatelessAsyncServer> ZK = new AtomicReference();
    private final CountDownLatch ZI = new CountDownLatch(1);
    private Zl5 Zv = Zl5.IDLE;
    private Thread Za;
    private final AtomicInteger Zl = new AtomicInteger();
    private volatile Runnable Zd;
    private volatile Runnable Zm;
    private static final String[] a;
    private static final String[] b;

    @Zm
    Zn2(Zf zf, Zhk zhk, Z_j z_j, AccountScopedMcpSseHub accountScopedMcpSseHub, JsonMapper jsonMapper, Zhz zhz, Zdv0 zdv0, Zu58 zu58, Zni zni, Zvv zvv, Zj0e zj0e, @Zx(value="burpFullVersion") Supplier<String> supplier, Znj znj, Set<ToolSessionResources> set, Zwq zwq) {
        this(zf, Zh3.DESKTOP, zhk, z_j, accountScopedMcpSseHub, jsonMapper, zhz, zdv0, zu58, zni, zvv, zj0e, supplier, znj, set);
        this.ZJ.forEach(arg_0 -> Zn2.lambda$new$0(zwq, arg_0));
    }

    Zn2(Zf zf, Zh3 zh3, Zhk zhk, Z_j z_j, AccountScopedMcpSseHub accountScopedMcpSseHub, JsonMapper jsonMapper, Zhz zhz, Zdv0 zdv0, Zu58 zu58, Zni zni, Zvv zvv, Zj0e zj0e, Supplier<String> supplier, Znj znj, Set<ToolSessionResources> set) {
        this(zf, zh3, zhk, z_j, accountScopedMcpSseHub, jsonMapper, zhz, zdv0, zu58, zni, zvv, zj0e, supplier, znj, set, BrowserResourcePolicy.SINGLE_TAB);
    }

    Zn2(Zf zf, Zh3 zh3, Zhk zhk, Z_j z_j, AccountScopedMcpSseHub accountScopedMcpSseHub, JsonMapper jsonMapper, Zhz zhz, Zdv0 zdv0, Zu58 zu58, Zni zni, Zvv zvv, Zj0e zj0e, Supplier<String> supplier, Znj znj, Set<ToolSessionResources> set, BrowserResourcePolicy browserResourcePolicy) {
        this.ZO = Objects.requireNonNull(browserResourcePolicy);
        this.Zr = zf;
        this.Zt = zh3;
        this.ZP = zhk;
        String string = Zhz.ZjI();
        try {
            this.ZC = z_j;
            this.ZD = accountScopedMcpSseHub;
            this.ZL = new JacksonMcpJsonMapper(jsonMapper);
            this.Zj = zhz;
            this.Zu = zdv0;
            this.Zi = zu58;
            this.ZY = zni;
            this.ZX = zvv;
            this.Zz = zj0e;
            this.Z_ = supplier;
            this.Ze = znj;
            this.ZJ = Set.copyOf(set);
            this.ZW = new Zhr(accountScopedMcpSseHub, zj0e);
            this.ZE = new AtomicBoolean(false);
            this.ZF = new AtomicBoolean(false);
            this.Zg = new AtomicBoolean(false);
            if (Zrqz.Zkc() == null) {
                Zhz.Zh("jJQ76");
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Zn2.a(illegalStateException);
        }
    }

    @Override
    public synchronized void Zv() {
        try {
            if (!this.ZE.compareAndSet(false, true)) {
                throw new IllegalStateException(Zn2.a(-27241, 13295));
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Zn2.a(illegalStateException);
        }
        Zqf.Zx(Zn2.a(-27236, 19285));
        McpSchema.Implementation implementation = new McpSchema.Implementation(Zn2.a(-27233, 26721), this.Z_.get());
        AccountScopedMcpStatelessTransport accountScopedMcpStatelessTransport = this.ZA(implementation);
        this.ZK.set(McpServer.async(accountScopedMcpStatelessTransport).serverInfo(implementation).capabilities(McpSchema.ServerCapabilities.builder().tools(false).resources(false, false).build()).tools(this.Zb(this::lambda$start$0)).resources(this.ZC.ZG()).build());
        accountScopedMcpStatelessTransport.register();
        this.ZW.Zq();
        Zqf.Zx(Zn2.a(-27240, -28447));
        this.Zd = this.Zu.Zt(this::lambda$start$1);
        this.Zm = this.Zi.Zd(this::ZL);
    }

    private AccountScopedMcpStatelessTransport ZA(McpSchema.Implementation implementation) {
        Map<Object, Object> map2;
        Map<String, Object> map3;
        JacksonMcpJsonMapper jacksonMcpJsonMapper;
        AccountScopedMcpSseHub accountScopedMcpSseHub;
        AccountScopedMcpStatelessTransport accountScopedMcpStatelessTransport;
        AccountScopedMcpStatelessTransport accountScopedMcpStatelessTransport2;
        Map<String, Object> map4;
        try {
            map4 = this.Ze == null ? Map.of(Zn2.a(-27235, 4795), Map.of(), Zn2.a(-27248, -12017), Map.of()) : Map.of(Zn2.a(-27238, 4055), Map.of(), Zn2.a(-27239, -6699), Map.of(), Zn2.a(-27246, 31791), Map.of(Zn2.a(-27244, 28450), Map.of()));
        }
        catch (IllegalStateException illegalStateException) {
            throw Zn2.a(illegalStateException);
        }
        Map<String, Object> map5 = map4;
        try {
            AccountScopedMcpStatelessTransport accountScopedMcpStatelessTransport3;
            accountScopedMcpStatelessTransport2 = accountScopedMcpStatelessTransport3;
            accountScopedMcpStatelessTransport = accountScopedMcpStatelessTransport3;
            accountScopedMcpSseHub = this.ZD;
            jacksonMcpJsonMapper = this.ZL;
            map3 = map5;
            map2 = this.Ze == null ? Map.of() : this.Ze.Za();
        }
        catch (IllegalStateException illegalStateException) {
            throw Zn2.a(illegalStateException);
        }
        accountScopedMcpStatelessTransport2(accountScopedMcpSseHub, jacksonMcpJsonMapper, map3, map2, implementation, this::ZI);
        return accountScopedMcpStatelessTransport;
    }

    private <T> List<T> Zb(Function<AiTool<?, ?>, T> function) {
        ArrayList<T> arrayList = new ArrayList<T>();
        Iterator<AiTool<?, ?>> iterator2 = this.Zt.ZD(this.Zr).iterator();
        String string = Zhz.ZjI();
        while (iterator2.hasNext()) {
            AiTool<?, ?> aiTool = iterator2.next();
            try {
                arrayList.add(function.apply(aiTool));
            }
            catch (RuntimeException runtimeException) {
                Zqf.ZC(Zn2.a(-27242, -20247), aiTool.getClass().getName(), runtimeException);
                Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
            }
            if (string == null) continue;
        }
        return arrayList;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    boolean ZK() {
        Object object = this.ZU;
        synchronized (object) {
            boolean bl;
            block7: {
                block6: {
                    if (this.Zv == Zl5.CONNECTED) {
                        try {
                            if (this.Zg.get()) break block6;
                            bl = true;
                            break block7;
                        }
                        catch (IllegalStateException illegalStateException) {
                            throw Zn2.a(illegalStateException);
                        }
                    }
                }
                bl = false;
            }
            return bl;
        }
    }

    Mono<ActivationResult> Zx() {
        return this.ZW.ZV();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void ZL() {
        Object object = this.ZU;
        synchronized (object) {
            if (this.Zv != Zl5.IDLE) {
                Zqf.ZC(Zn2.a(-27245, 3559), new Object[]{this.Zv});
                return;
            }
            if (!this.Zi.Zk()) {
                Zqf.Zx(Zn2.a(-27237, 10339));
                return;
            }
            if (this.Zu.ZJ().isEmpty()) {
                Zqf.Zx(Zn2.a(-27234, -15293));
                return;
            }
            Zqf.Zx(Zn2.a(-27254, -22853));
            this.Zv = Zl5.CONNECTED;
            Thread.ofVirtual().start(this::lambda$connect$0);
            this.Za = Thread.ofVirtual().start(this::ZM);
            this.ZD.connect().doOnSuccess(this::lambda$connect$1).doOnError(this::lambda$connect$2).subscribe();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void Zi() {
        Thread thread2 = null;
        Object object = this.ZU;
        synchronized (object) {
            if (this.Zv == Zl5.CONNECTED) {
                this.Zv = Zl5.IDLE;
                thread2 = this.Za;
                this.Za = null;
            }
        }
        Zn2.ZV(thread2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void ZI(String string) {
        block10: {
            Thread thread2;
            Object object;
            IllegalStateException illegalStateException;
            IllegalStateException illegalStateException2;
            block11: {
                block9: {
                    try {
                        IllegalStateException illegalStateException3;
                        illegalStateException2 = illegalStateException3;
                        illegalStateException = illegalStateException3;
                        if (string != null && !string.isBlank()) break block9;
                    }
                    catch (IllegalStateException illegalStateException4) {
                        throw Zn2.a(illegalStateException4);
                    }
                    object = "";
                    break block11;
                }
                object = Zn2.a(-27247, -2461) + string + ")";
            }
            illegalStateException2(Zn2.a(-27243, 18848) + (String)object);
            Zwte.ZQ(illegalStateException, Zkf.COMMON_RUNTIME_FAILURE);
            boolean bl = this.Zg.compareAndSet(false, true);
            Object object2 = this.ZU;
            synchronized (object2) {
                thread2 = this.Za;
                this.Za = null;
            }
            try {
                try {
                    Zn2.ZV(thread2);
                    if (!this.ZP() || !bl) break block10;
                }
                catch (IllegalStateException illegalStateException5) {
                    throw Zn2.a(illegalStateException5);
                }
                this.ZY.ZK();
            }
            catch (IllegalStateException illegalStateException6) {
                throw Zn2.a(illegalStateException6);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean ZP() {
        Object object = this.ZU;
        synchronized (object) {
            if (this.ZF.get()) {
                return false;
            }
            this.Zz.Zv();
        }
        this.ZQ();
        return true;
    }

    @Override
    public boolean ZI() {
        boolean bl;
        block5: {
            block4: {
                try {
                    try {
                        if (this.Zj.ZjN() == null || this.Zj.ZjN().isBlank()) break block4;
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw Zn2.a(illegalStateException);
                    }
                    bl = true;
                    break block5;
                }
                catch (IllegalStateException illegalStateException) {
                    throw Zn2.a(illegalStateException);
                }
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void ZF() {
        Thread thread2;
        boolean bl;
        try {
            if (!this.ZF.compareAndSet(false, true)) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zn2.a(runtimeException);
        }
        Object object = this.ZU;
        synchronized (object) {
            bl = this.Zv == Zl5.CONNECTED;
            this.Zv = Zl5.CLOSED;
            thread2 = this.Za;
            this.Za = null;
        }
        this.ZI.countDown();
        this.ZQ();
        this.ZW.ZS();
        Zn2.Zn(thread2);
        Zn2.Zp(this.Zd);
        Zn2.Zp(this.Zm);
        object = this.ZK.getAndSet(null);
        if (object != null) {
            try {
                ((McpStatelessAsyncServer)object).closeGracefully().block(Duration.ofSeconds(5L));
            }
            catch (RuntimeException runtimeException) {
                Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
            }
        }
        if (bl) {
            try {
                this.ZD.closeGracefully().block(Duration.ofSeconds(5L));
            }
            catch (RuntimeException runtimeException) {
                Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
            }
        }
    }

    private void ZQ() {
        String string = Zhz.ZjI();
        try {
            if (!this.ZQ.compareAndSet(false, true)) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zn2.a(runtimeException);
        }
        for (ToolSessionResources toolSessionResources : this.ZJ) {
            try {
                toolSessionResources.closeOnConnectionEnd();
            }
            catch (RuntimeException runtimeException) {
                Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
            }
            if (string == null) continue;
        }
    }

    private static void ZV(Thread thread2) {
        try {
            if (thread2 == null) {
                return;
            }
        }
        catch (IllegalStateException illegalStateException) {
            throw Zn2.a(illegalStateException);
        }
        thread2.interrupt();
        Zn2.Zn(thread2);
    }

    private static void Zp(Runnable runnable) {
        try {
            if (runnable == null) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zn2.a(runtimeException);
        }
        try {
            runnable.run();
        }
        catch (RuntimeException runtimeException) {
            Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
        }
    }

    private static void Zn(Thread thread2) {
        try {
            if (thread2 == null) {
                return;
            }
        }
        catch (InterruptedException interruptedException) {
            throw Zn2.a(interruptedException);
        }
        try {
            thread2.join(Duration.ofSeconds(5L));
        }
        catch (InterruptedException interruptedException) {
            Zwte.ZQ(interruptedException, Zkf.COMMON_RUNTIME_FAILURE);
            Thread.currentThread().interrupt();
        }
    }

    /*
     * Exception decompiling
     */
    private void ZM() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 10[UNCONDITIONALDOLOOP]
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

    void Zc() {
        this.ZX.ZC();
        this.ZX.Zi();
    }

    int ZD() {
        return this.ZX.Zw();
    }

    void Zo() {
        this.ZX.Zc();
    }

    private static Exception ZT(Throwable throwable) {
        Exception exception;
        if (throwable instanceof Exception) {
            Exception exception2 = (Exception)throwable;
            exception = exception2;
        } else {
            exception = new RuntimeException(throwable);
        }
        return exception;
    }

    private void lambda$connect$2(Throwable throwable) {
        Zwte.ZQ(Zn2.ZT(throwable), Zkf.COMMON_RUNTIME_FAILURE);
        this.Zi();
    }

    private void lambda$connect$1(String string) {
        this.ZW.ZW();
    }

    private void lambda$connect$0() {
        Zau.Zp(this.ZL);
    }

    private void lambda$start$1(String string) {
        this.ZL();
    }

    private McpStatelessServerFeatures.AsyncToolSpecification lambda$start$0(AiTool aiTool) {
        return this.ZP.ZB(aiTool, this.Zt.Zq(), this.Zt, this.ZO);
    }

    private static void lambda$new$0(Zwq zwq, ToolSessionResources toolSessionResources) {
        toolSessionResources.setSessionResourceAuthority(zwq);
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
                var5 = new String[17];
                var3_1 = 0;
                var2_2 = "\u00c2'z\b\u00e7)\u001d\u00d8Do\u00e5\u00b2\u00d7\u00b4%\u00e7\u00c1\u0011{w\u00e5'\u00e5\u0006k\u00de\u00b4\u000e\u0081\u0017\u00de}Si\u009e\u00abX\u001a\u001b\u000fU\u00bb\u00d3\u00bfY\u00e5\u00e6:\u00b3ZuB\u00d9K\u00d5F\u0006\u00f1\u0094\u00c5\u00de\u0082t\u00b6M\u00a6\u00da>\u00e1W'\u00ea\u00d6\u00deH\u008e\u0089\u00d6& \u00ad4F\u00e7\u00c6hY\u00bc(\u008d(+r\u00daq\u0086\u007f\u00b3d\u0097\u001d\u00f0\u00c8\u008b!\u0097\t\t\u0018\u00d9\u00a7\nL\u0082\u0011p3\u00a5,S\u00f1\u0007a\u008b\u00ce\u00ae\u00a8\u00b0\u00f8UJ \u0080]\u00f2|@V\u00dd\u00ddmU2\"\u0080\u00b0\u0096\u00b9\u009a\u00c0\u00d9\u008f\u00d2KA\u00c5\u00ccsm\u00e5X\u00cdFF\u00f1G{h\u00126n-d\u00ed\u00c9;\u008c\u0094\u0007G\u0014Mb\u00cay\u0087\u00a7\u001c\u00ee\u0099\t\u0086X\u0010\u00f6\u00e0\u0001mE@\u00eb]\u00f7b\u00a7\u00ae#\u00cb\u00bd\u00bc\u00aaN\u00ed\u00e4\u0087\u00cd\u0005\u00c7\u0001\u00da\u00cc\u00f3\n\u00ad\u00d1\u00bf*:\u00b7\u00f6E\u00a8\u00ee&\u000bk\u0086\u0019\u00bd|\u00dcmD\u00dc\u00edv\u00fe\u009bU\u00ba\u00f3\u00b5\u00a9\u00a8\u00ec\u00c0\u008a\u00ce\u00bfF\u007f\u000e\u001bG\u00da\u00ba~\u0091\u009c4#\u00d8\t\u00e1\u00fe\u00c4{\u00a9\u00d7\u00f6b\u00fe\u0017\u00a8\u000b\u00e2'\u009e\u0098\u00d9\u00cd\u00e5&\u00d5ty\u00be\u008fg\u0080.\u00f4\u00ebp\u0096\u00f0*\u00acj\u0086\u00f0\u00ad\u0080\u00edR\u001e\u00b6Ta`\u0093\u009a\u008f\u0096\u00a2}\u00e7A\u007f\u00d6\u0086\u0094\u0016\u009f=UO\u0016\u00c5\u00d0e\u008f\u008d#P\u00de\u0004\u00cb\u00ac\u0017\u0086\u00e2\t\u00e4\f\u00a6\u00d0\u00b7\u0084\t\u00ad\u00fc\u00a0I\u00e1\u00bd\u00ae\u00e5\u00f0|\\\u0017I\u001e\u0005z}\u00a2r\u00b8\u00d2R\u00acs\u00f6\u00c1P\u00c1vc\u00f1\u007f/J\u0007e\u00df\u00b6k.Q\u00d4\u00c3T";
                var4_3 = "\u00c2'z\b\u00e7)\u001d\u00d8Do\u00e5\u00b2\u00d7\u00b4%\u00e7\u00c1\u0011{w\u00e5'\u00e5\u0006k\u00de\u00b4\u000e\u0081\u0017\u00de}Si\u009e\u00abX\u001a\u001b\u000fU\u00bb\u00d3\u00bfY\u00e5\u00e6:\u00b3ZuB\u00d9K\u00d5F\u0006\u00f1\u0094\u00c5\u00de\u0082t\u00b6M\u00a6\u00da>\u00e1W'\u00ea\u00d6\u00deH\u008e\u0089\u00d6& \u00ad4F\u00e7\u00c6hY\u00bc(\u008d(+r\u00daq\u0086\u007f\u00b3d\u0097\u001d\u00f0\u00c8\u008b!\u0097\t\t\u0018\u00d9\u00a7\nL\u0082\u0011p3\u00a5,S\u00f1\u0007a\u008b\u00ce\u00ae\u00a8\u00b0\u00f8UJ \u0080]\u00f2|@V\u00dd\u00ddmU2\"\u0080\u00b0\u0096\u00b9\u009a\u00c0\u00d9\u008f\u00d2KA\u00c5\u00ccsm\u00e5X\u00cdFF\u00f1G{h\u00126n-d\u00ed\u00c9;\u008c\u0094\u0007G\u0014Mb\u00cay\u0087\u00a7\u001c\u00ee\u0099\t\u0086X\u0010\u00f6\u00e0\u0001mE@\u00eb]\u00f7b\u00a7\u00ae#\u00cb\u00bd\u00bc\u00aaN\u00ed\u00e4\u0087\u00cd\u0005\u00c7\u0001\u00da\u00cc\u00f3\n\u00ad\u00d1\u00bf*:\u00b7\u00f6E\u00a8\u00ee&\u000bk\u0086\u0019\u00bd|\u00dcmD\u00dc\u00edv\u00fe\u009bU\u00ba\u00f3\u00b5\u00a9\u00a8\u00ec\u00c0\u008a\u00ce\u00bfF\u007f\u000e\u001bG\u00da\u00ba~\u0091\u009c4#\u00d8\t\u00e1\u00fe\u00c4{\u00a9\u00d7\u00f6b\u00fe\u0017\u00a8\u000b\u00e2'\u009e\u0098\u00d9\u00cd\u00e5&\u00d5ty\u00be\u008fg\u0080.\u00f4\u00ebp\u0096\u00f0*\u00acj\u0086\u00f0\u00ad\u0080\u00edR\u001e\u00b6Ta`\u0093\u009a\u008f\u0096\u00a2}\u00e7A\u007f\u00d6\u0086\u0094\u0016\u009f=UO\u0016\u00c5\u00d0e\u008f\u008d#P\u00de\u0004\u00cb\u00ac\u0017\u0086\u00e2\t\u00e4\f\u00a6\u00d0\u00b7\u0084\t\u00ad\u00fc\u00a0I\u00e1\u00bd\u00ae\u00e5\u00f0|\\\u0017I\u001e\u0005z}\u00a2r\u00b8\u00d2R\u00acs\u00f6\u00c1P\u00c1vc\u00f1\u007f/J\u0007e\u00df\u00b6k.Q\u00d4\u00c3T".length();
                var1_4 = 5;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 122;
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
                    var2_2 = "\u00c2\u001a\u00ae\u00d3\u00a94\u00077\u0016\u000fM\u008a\u00e1X\u00a5\u0082\u00fc\u00abBb\u009f\u009e4\u008c\u00fc\u00bdK\u00ea\u0013\u0010\u0087\u00d0\u001a6\u000f\t\u00ce\u008d5;H2\u0018]\u00dc\u00e8Pp_\u00bc\u00b9\u00cep-Q!\u001a\u00f2\u001d\u0095t\u0014?}y^\u0082s\u00f6x(\u00fcNZg\u00c5}t\u0001I\u00b1CQ";
                    var4_3 = "\u00c2\u001a\u00ae\u00d3\u00a94\u00077\u0016\u000fM\u008a\u00e1X\u00a5\u0082\u00fc\u00abBb\u009f\u009e4\u008c\u00fc\u00bdK\u00ea\u0013\u0010\u0087\u00d0\u001a6\u000f\t\u00ce\u008d5;H2\u0018]\u00dc\u00e8Pp_\u00bc\u00b9\u00cep-Q!\u001a\u00f2\u001d\u0095t\u0014?}y^\u0082s\u00f6x(\u00fcNZg\u00c5}t\u0001I\u00b1CQ".length();
                    var1_4 = 56;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 41;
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
                            v15 = 23;
                            break;
                        }
                        case 1: {
                            v15 = 33;
                            break;
                        }
                        case 2: {
                            v15 = 96;
                            break;
                        }
                        case 3: {
                            v15 = 19;
                            break;
                        }
                        case 4: {
                            v15 = 96;
                            break;
                        }
                        case 5: {
                            v15 = 31;
                            break;
                        }
                        default: {
                            v15 = 66;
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
        Zn2.a = var5;
        Zn2.b = new String[17];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFF959A) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 88;
                case 1 -> 155;
                case 2 -> 102;
                case 3 -> 142;
                case 4 -> 128;
                case 5 -> 47;
                case 6 -> 199;
                case 7 -> 240;
                case 8 -> 4;
                case 9 -> 249;
                case 10 -> 80;
                case 11 -> 214;
                case 12 -> 190;
                case 13 -> 219;
                case 14 -> 223;
                case 15 -> 170;
                case 16 -> 211;
                case 17 -> 81;
                case 18 -> 59;
                case 19 -> 76;
                case 20 -> 172;
                case 21 -> 189;
                case 22 -> 86;
                case 23 -> 114;
                case 24 -> 158;
                case 25 -> 96;
                case 26 -> 41;
                case 27 -> 108;
                case 28 -> 90;
                case 29 -> 21;
                case 30 -> 22;
                case 31 -> 247;
                case 32 -> 120;
                case 33 -> 121;
                case 34 -> 251;
                case 35 -> 238;
                case 36 -> 10;
                case 37 -> 8;
                case 38 -> 141;
                case 39 -> 205;
                case 40 -> 215;
                case 41 -> 164;
                case 42 -> 250;
                case 43 -> 28;
                case 44 -> 99;
                case 45 -> 159;
                case 46 -> 218;
                case 47 -> 69;
                case 48 -> 242;
                case 49 -> 185;
                case 50 -> 179;
                case 51 -> 115;
                case 52 -> 228;
                case 53 -> 210;
                case 54 -> 1;
                case 55 -> 174;
                case 56 -> 187;
                case 57 -> 107;
                case 58 -> 203;
                case 59 -> 52;
                case 60 -> 234;
                case 61 -> 222;
                case 62 -> 68;
                case 63 -> 50;
                case 64 -> 55;
                case 65 -> 236;
                case 66 -> 74;
                case 67 -> 34;
                case 68 -> 225;
                case 69 -> 150;
                case 70 -> 37;
                case 71 -> 93;
                case 72 -> 119;
                case 73 -> 151;
                case 74 -> 229;
                case 75 -> 153;
                case 76 -> 60;
                case 77 -> 56;
                case 78 -> 125;
                case 79 -> 9;
                case 80 -> 5;
                case 81 -> 18;
                case 82 -> 62;
                case 83 -> 166;
                case 84 -> 169;
                case 85 -> 70;
                case 86 -> 201;
                case 87 -> 30;
                case 88 -> 123;
                case 89 -> 39;
                case 90 -> 140;
                case 91 -> 40;
                case 92 -> 103;
                case 93 -> 241;
                case 94 -> 13;
                case 95 -> 24;
                case 96 -> 197;
                case 97 -> 198;
                case 98 -> 181;
                case 99 -> 100;
                case 100 -> 191;
                case 101 -> 77;
                case 102 -> 178;
                case 103 -> 196;
                case 104 -> 33;
                case 105 -> 105;
                case 106 -> 200;
                case 107 -> 0;
                case 108 -> 118;
                case 109 -> 233;
                case 110 -> 75;
                case 111 -> 23;
                case 112 -> 64;
                case 113 -> 248;
                case 114 -> 98;
                case 115 -> 139;
                case 116 -> 176;
                case 117 -> 161;
                case 118 -> 156;
                case 119 -> 144;
                case 120 -> 216;
                case 121 -> 89;
                case 122 -> 212;
                case 123 -> 162;
                case 124 -> 67;
                case 125 -> 230;
                case 126 -> 154;
                case 127 -> 45;
                case 128 -> 254;
                case 129 -> 134;
                case 130 -> 65;
                case 131 -> 148;
                case 132 -> 217;
                case 133 -> 130;
                case 134 -> 165;
                case 135 -> 83;
                case 136 -> 101;
                case 137 -> 94;
                case 138 -> 3;
                case 139 -> 207;
                case 140 -> 17;
                case 141 -> 246;
                case 142 -> 188;
                case 143 -> 177;
                case 144 -> 113;
                case 145 -> 106;
                case 146 -> 224;
                case 147 -> 147;
                case 148 -> 14;
                case 149 -> 71;
                case 150 -> 73;
                case 151 -> 122;
                case 152 -> 149;
                case 153 -> 57;
                case 154 -> 206;
                case 155 -> 112;
                case 156 -> 117;
                case 157 -> 29;
                case 158 -> 184;
                case 159 -> 31;
                case 160 -> 32;
                case 161 -> 19;
                case 162 -> 143;
                case 163 -> 20;
                case 164 -> 127;
                case 165 -> 135;
                case 166 -> 167;
                case 167 -> 48;
                case 168 -> 239;
                case 169 -> 61;
                case 170 -> 221;
                case 171 -> 58;
                case 172 -> 36;
                case 173 -> 95;
                case 174 -> 42;
                case 175 -> 252;
                case 176 -> 204;
                case 177 -> 171;
                case 178 -> 133;
                case 179 -> 63;
                case 180 -> 111;
                case 181 -> 173;
                case 182 -> 192;
                case 183 -> 231;
                case 184 -> 16;
                case 185 -> 43;
                case 186 -> 129;
                case 187 -> 38;
                case 188 -> 152;
                case 189 -> 253;
                case 190 -> 116;
                case 191 -> 160;
                case 192 -> 138;
                case 193 -> 92;
                case 194 -> 25;
                case 195 -> 124;
                case 196 -> 146;
                case 197 -> 126;
                case 198 -> 82;
                case 199 -> 35;
                case 200 -> 168;
                case 201 -> 72;
                case 202 -> 193;
                case 203 -> 232;
                case 204 -> 44;
                case 205 -> 104;
                case 206 -> 54;
                case 207 -> 208;
                case 208 -> 180;
                case 209 -> 110;
                case 210 -> 109;
                case 211 -> 183;
                case 212 -> 182;
                case 213 -> 79;
                case 214 -> 84;
                case 215 -> 53;
                case 216 -> 97;
                case 217 -> 15;
                case 218 -> 175;
                case 219 -> 12;
                case 220 -> 213;
                case 221 -> 11;
                case 222 -> 78;
                case 223 -> 243;
                case 224 -> 145;
                case 225 -> 245;
                case 226 -> 132;
                case 227 -> 49;
                case 228 -> 220;
                case 229 -> 209;
                case 230 -> 7;
                case 231 -> 131;
                case 232 -> 237;
                case 233 -> 136;
                case 234 -> 26;
                case 235 -> 87;
                case 236 -> 157;
                case 237 -> 194;
                case 238 -> 186;
                case 239 -> 51;
                case 240 -> 227;
                case 241 -> 66;
                case 242 -> 163;
                case 243 -> 91;
                case 244 -> 27;
                case 245 -> 6;
                case 246 -> 202;
                case 247 -> 255;
                case 248 -> 235;
                case 249 -> 85;
                case 250 -> 195;
                case 251 -> 244;
                case 252 -> 226;
                case 253 -> 46;
                case 254 -> 2;
                default -> 137;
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
            Zn2.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

