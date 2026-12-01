/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zjrt;
import burp.Zrlf;
import burp.Zrqz;
import burp.agentic.Zb7;
import burp.agentic.Zbq;
import burp.agentic.Zl8;
import burp.agentic.Zpp;
import burp.agentic.Zqf;
import burp.agentic.Zqq;
import burp.agentic.Zvi;
import burp.agentic.Zw6;
import burp.agentic.Zxr;
import burp.ai.sdk.burpai.sse.SseLineBuffer;
import burp.ai.sdk.mcp.network.McpNetworkProvider;
import burp.ai.sdk.mcp.network.PostResponse;
import burp.ai.sdk.mcp.network.SseConnection;
import com.google.inject.Zm;
import com.google.inject.Zn;
import java.lang.invoke.LambdaMetafactory;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import net.portswigger.Zkf;
import net.portswigger.Zwte;
import org.slf4j.Zg;
import reactor.core.publisher.Mono;
import tools.jackson.databind.json.JsonMapper;

@Zn
public class Zzw
implements McpNetworkProvider {
    private static final org.slf4j.Zm Zl;
    private final Zxr Zj;
    private final Zvi Zw;
    private final JsonMapper ZM;
    private final long ZT;
    private final long Za;
    private final AtomicLong ZW;
    private final long Zu;
    private final LongSupplier ZJ;
    private final Zqq ZH;
    private final Zjrt Zz;
    private final AtomicBoolean Zn = new AtomicBoolean(false);
    private static final String[] a;
    private static final String[] b;

    @Zm
    Zzw(Zxr zxr, Zvi zvi, JsonMapper jsonMapper, Zjrt zjrt) {
        this(zxr, zvi, jsonMapper, 5000L, 60000L, 30000L, System::nanoTime, Thread::sleep, zjrt);
    }

    Zzw(Zxr zxr, Zvi zvi, JsonMapper jsonMapper, long l, long l2, long l3, LongSupplier longSupplier, Zqq zqq, Zjrt zjrt) {
        this.Zj = zxr;
        this.Zw = zvi;
        this.ZM = jsonMapper;
        this.ZT = l;
        this.Za = l2;
        this.ZW = new AtomicLong(l);
        this.Zu = l3;
        this.ZJ = longSupplier;
        this.ZH = zqq;
        this.Zz = zjrt;
        boolean bl = Zw6.ZZ();
        try {
            if (bl) {
                Zrqz.ZU(new int[3]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zzw.a(runtimeException);
        }
    }

    @Override
    public Mono<SseConnection> openSseStream(String string, Supplier<Map<String, String>> supplier, Consumer<String> consumer) {
        Mono<SseConnection> mono;
        block4: {
            boolean bl;
            block6: {
                block5: {
                    AtomicReference atomicReference = new AtomicReference();
                    AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    boolean bl2 = Zw6.ZZ();
                    CompletableFuture completableFuture = new CompletableFuture();
                    try {
                        try {
                            Thread.ofVirtual().start(() -> this.lambda$openSseStream$0(string, supplier, consumer, atomicReference, atomicBoolean, completableFuture));
                            mono = Mono.just(new Zb7(this, atomicBoolean, completableFuture, atomicReference));
                            if (Zrqz.Zkc() != null) break block4;
                            if (!bl2) break block5;
                        }
                        catch (RuntimeException runtimeException) {
                            throw Zzw.a(runtimeException);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zzw.a(runtimeException);
                    }
                }
                bl = true;
            }
            Zw6.Zn(bl);
        }
        return mono;
    }

    @Override
    public Mono<SseConnection> openCandidateSseStream(String string, Supplier<Map<String, String>> supplier, Consumer<String> consumer) {
        return this.openSseStream(string, supplier, consumer);
    }

    @Override
    public Mono<PostResponse> sendHandoverReadiness(String string, String string2, Map<String, String> map2) {
        return this.sendPost(string, string2, map2);
    }

    @Override
    public Mono<PostResponse> sendHandoverActivation(String string, String string2, Map<String, String> map2) {
        return this.sendPost(string, string2, map2);
    }

    /*
     * Unable to fully structure code
     */
    private void ZF(String var1_1, Supplier<Map<String, String>> var2_2, Consumer<String> var3_3, AtomicReference<Zl8> var4_4, AtomicBoolean var5_5, CompletableFuture<SseConnection.TerminationReason> var6_6) {
        var8_7 = this.ZT;
        var7_8 = Zw6.ZZ();
        var10_9 = this.ZT;
        while (!var5_5.get() && !this.Zn.get()) {
            block34: {
                block32: {
                    block31: {
                        block36: {
                            block29: {
                                block30: {
                                    var12_10 = new CountDownLatch(1);
                                    var13_11 = this.ZJ.getAsLong();
                                    var15_12 = this.ZL(var2_2);
                                    if (!var15_12.isEmpty()) break block29;
                                    try {
                                        block35: {
                                            if (this.Zb(var10_9)) break block30;
                                            break block35;
                                            catch (RuntimeException v0) {
                                                throw Zzw.a(v0);
                                            }
                                        }
                                        if (!var7_8) break;
                                    }
                                    catch (RuntimeException v1) {
                                        throw Zzw.a(v1);
                                    }
                                }
                                var10_9 = this.Zk(var10_9);
                                if (!var7_8) continue;
                            }
                            var10_9 = this.ZT;
                            var16_13 = var15_12.get().ZsK();
                            var17_14 = var15_12.get().ZsM();
                            Zqf.Zx(Zzw.a(-23674, -9917));
                            var18_15 = new AtomicReference<SseConnection.TerminationReason>(SseConnection.TerminationReason.EOF);
                            var19_16 = (Consumer<String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$reconnectLoop$0(java.util.concurrent.atomic.AtomicReference java.util.function.Consumer java.lang.String ), (Ljava/lang/String;)V)((Zzw)this, var18_15, var3_3);
                            try {
                                var20_17 = this.Zw.ZK(var1_1, var16_13, var19_16, new Zpp(this, var18_15, var17_14, var5_5, var6_6, var12_10));
                            }
                            catch (RuntimeException var21_19) {
                                try {
                                    Zqf.ZC(Zzw.a(-23649, 21815), new Object[]{var21_19.getClass().getSimpleName()});
                                    Zwte.ZQ(var21_19, Zkf.COMMON_RUNTIME_FAILURE);
                                    if (!this.Zb(var8_7) && !var7_8) break;
                                }
                                catch (RuntimeException v2) {
                                    throw Zzw.a(v2);
                                }
                                var8_7 = this.Zk(var8_7);
                                continue;
                            }
                            var4_4.set(var20_17);
                            if (var5_5.get()) ** GOTO lbl51
                            if (!this.Zn.get()) break block31;
                            break block36;
                            catch (RuntimeException v3) {
                                throw Zzw.a(v3);
                            }
                        }
                        try {
                            block37: {
                                if (!var4_4.compareAndSet(var20_17, null)) break;
                                break block37;
                                catch (RuntimeException v4) {
                                    throw Zzw.a(v4);
                                }
                            }
                            var20_17.ZW();
                            if (!var7_8) break;
                        }
                        catch (RuntimeException v5) {
                            throw Zzw.a(v5);
                        }
                    }
                    try {
                        var12_10.await();
                        if (!var5_5.get() && !this.Zn.get()) break block32;
                    }
                    catch (RuntimeException v6) {
                        throw Zzw.a(v6);
                    }
                    if (!var7_8) break;
                }
                try {
                    this.Zz.ZA();
                    if (var17_14 && !var7_8) break;
                }
                catch (RuntimeException v7) {
                    throw Zzw.a(v7);
                }
                if (!this.ZU(var13_11)) ** GOTO lbl86
                var8_7 = this.ZT;
                try {
                    if (!var7_8) ** GOTO lbl101
lbl86:
                    // 2 sources

                    if (this.Zb(var8_7)) break block34;
                }
                catch (RuntimeException v8) {
                    throw Zzw.a(v8);
                }
                if (!var7_8) break;
            }
            var8_7 = this.Zk(var8_7);
            ** GOTO lbl101
            {
                catch (InterruptedException var21_20) {
                    try {
                        Zwte.ZQ(var21_20, Zkf.COMMON_RUNTIME_FAILURE);
                        Thread.currentThread().interrupt();
                        if (!var7_8) break;
lbl101:
                        // 3 sources

                        if (!var7_8) continue;
                        break;
                    }
                    catch (RuntimeException v9) {
                        throw Zzw.a(v9);
                    }
                }
            }
        }
    }

    private void ZZ(boolean bl, AtomicBoolean atomicBoolean) {
        block6: {
            try {
                try {
                    try {
                        if (!bl || atomicBoolean.get()) break block6;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zzw.a(runtimeException);
                    }
                    if (this.Zn.get()) break block6;
                }
                catch (RuntimeException runtimeException) {
                    throw Zzw.a(runtimeException);
                }
                this.Zb(this.ZW.getAndUpdate(this::Zk));
            }
            catch (RuntimeException runtimeException) {
                throw Zzw.a(runtimeException);
            }
        }
    }

    private Optional<Zbq> ZL(Supplier<Map<String, String>> supplier) {
        try {
            Zqf.Zx(Zzw.a(-23679, -14919));
            Map<String, String> map2 = supplier.get();
            return Optional.of(new Zbq(Zw6.Zc(map2), Zzw.Zs(map2.get(Zzw.a(-23675, 13309)))));
        }
        catch (RuntimeException runtimeException) {
            Zqf.ZC(Zzw.a(-23654, -15750), runtimeException.getClass().getSimpleName());
            Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
            return Optional.empty();
        }
    }

    private static boolean Zs(String string) {
        boolean bl;
        block5: {
            block4: {
                try {
                    try {
                        if (string == null || !Arrays.stream(string.split(",")).map(String::trim).anyMatch(Zzw.a(-23677, -26504)::equals)) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zzw.a(runtimeException);
                    }
                    bl = true;
                    break block5;
                }
                catch (RuntimeException runtimeException) {
                    throw Zzw.a(runtimeException);
                }
            }
            bl = false;
        }
        return bl;
    }

    private boolean Zb(long l) {
        try {
            Zqf.ZC(Zzw.a(-23652, 11183), l);
            this.ZH.Zo(l);
            return true;
        }
        catch (InterruptedException interruptedException) {
            Zwte.ZQ(interruptedException, Zkf.COMMON_RUNTIME_FAILURE);
            Thread.currentThread().interrupt();
            return false;
        }
    }

    private long Zk(long l) {
        return Math.min(l * 2L, this.Za);
    }

    private boolean ZU(long l) {
        boolean bl;
        long l2 = (this.ZJ.getAsLong() - l) / 1000000L;
        try {
            bl = l2 >= this.Zu;
        }
        catch (RuntimeException runtimeException) {
            throw Zzw.a(runtimeException);
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    private void Zp(String var1_1, AtomicReference<SseConnection.TerminationReason> var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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

    @Override
    public Mono<PostResponse> sendPost(String string, String string2, Map<String, String> map2) {
        HashMap<String, String> hashMap = new HashMap<String, String>(map2);
        hashMap.put(Zzw.a(-23680, 5828), Zzw.a(-23669, 5952));
        byte[] byArray = string2.getBytes(StandardCharsets.UTF_8);
        return Mono.fromFuture(() -> this.lambda$sendPost$0(string, hashMap, byArray));
    }

    @Override
    public SseLineBuffer.Mode sseDeliveryMode() {
        return SseLineBuffer.Mode.PRE_SPLIT;
    }

    @Override
    public boolean isClosed() {
        return this.Zn.get();
    }

    @Override
    public Mono<Void> close() {
        this.Zn.set(true);
        return Mono.empty();
    }

    private PostResponse ZR(String string, Map<String, String> map2, byte[] byArray) {
        try {
            if (Zl.Ze()) {
                Zl.Zv(Zzw.a(-23666, 14896), string, byArray.length, this.Zs(byArray, Zzw.a(-23650, -282)), this.Zs(byArray, Zzw.a(-23667, -24092)));
            }
        }
        catch (Exception exception) {
            throw Zzw.a(exception);
        }
        try {
            byte[] byArray2;
            Zrlf zrlf = this.Zj.ZM(string, Zw6.Zc(map2), byArray);
            if (zrlf == null) {
                Zl.ZF(Zzw.a(-23672, -24208), string);
                return new PostResponse(0, Zzw.a(-23676, -31094), Map.of());
            }
            try {
                byArray2 = zrlf.Zh() != null ? zrlf.Zh().Zf7() : new byte[]{};
            }
            catch (Exception exception) {
                throw Zzw.a(exception);
            }
            byte[] byArray3 = byArray2;
            String string2 = new String(byArray3, StandardCharsets.UTF_8);
            Zl.ZO(Zzw.a(-23678, 8435), string, zrlf.Zb());
            return new PostResponse(zrlf.Zb(), string2, Zzw.ZT(zrlf.ZK()));
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
            Zl.ZP(Zzw.a(-23653, 26319), string, exception.getClass().getName(), exception.getMessage());
            return new PostResponse(0, Zzw.a(-23668, -10074) + exception.getMessage(), Map.of());
        }
    }

    private String Zs(byte[] byArray, String string) {
        try {
            return this.ZM.readTree(byArray).path(string).asString(null);
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.IGNORED);
            return null;
        }
    }

    private static Map<String, String> ZT(List<String> list) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        Iterator<String> iterator2 = list.iterator();
        boolean bl = Zw6.ZU();
        while (iterator2.hasNext()) {
            String string = iterator2.next();
            int n = string.indexOf(58);
            if (n > 0) {
                String string2 = string.substring(0, n).trim();
                String string3 = string.substring(n + 1).trim();
                hashMap.putIfAbsent(string2, string3);
            }
            if (bl) continue;
        }
        return hashMap;
    }

    private CompletableFuture lambda$sendPost$0(String string, Map map2, byte[] byArray) {
        return CompletableFuture.supplyAsync(() -> this.lambda$sendPost$1(string, map2, byArray), Zzw::lambda$sendPost$2);
    }

    private static void lambda$sendPost$2(Runnable runnable) {
        Thread.ofVirtual().start(runnable);
    }

    private PostResponse lambda$sendPost$1(String string, Map map2, byte[] byArray) {
        return this.ZR(string, map2, byArray);
    }

    private void lambda$reconnectLoop$0(AtomicReference atomicReference, Consumer consumer, String string) {
        this.Zp(string, atomicReference);
        consumer.accept(string);
    }

    private void lambda$openSseStream$0(String string, Supplier supplier, Consumer consumer, AtomicReference atomicReference, AtomicBoolean atomicBoolean, CompletableFuture completableFuture) {
        this.ZF(string, supplier, consumer, atomicReference, atomicBoolean, completableFuture);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[22];
                var3_1 = 0;
                var2_2 = "\u00da\u00916b]\u0086l\u0010\u00a8v\u000f,\u00ed\u0081\t/a\u0015\u00b5U\u00cf\u0099_\r\u0084\u0080z\u0094\u0086\u0004&\u00a5f\u009c\u00f6\u00c7\u0005\u0015@s\u00d03\u00cfn\u009f\u00d7\u00d6\u00fa\u0081l\u00b3\u00c7\u00ca\b$;\u0011\u0099\u00ac\u0010s[\u0010\u007f\u00d1_\u00dd@\u00b2{Y\u00cf\u00b7aF\u00ac\u0083T\u0084\u0006[\u00a3\u0006\u008e\u00c4q\u0006\u0095\u00116\u00c3u\u00aa\u0010\u00c5\u00e2\\\u0015\r\u0081JyQc[P\u0003}\u001a\u00e0 \u00b0\u00c0{H\u00f4\u00c3Y\u00b8\u000ew\u00d1\u00809J^\u00f6\u00e2\u00c4\u0082\u0080\u00ec2PYvSg\u00f2icn\u00d0\u0011\u00a1x\u008c\u00b8\u00c6v\u00ab\u009a\u00dc\u00a0lE\u00ab\u0006\u00d5\u001b\u001a\u0016+\u00e1\u007fw\u00de\u00826\u00e1<\u0082h\u00ca\u00a5\u00e0\u00fa9\u0018,\u00fd\u00bb,\u00e1\b1\u00e6v\u00d2|\u00d6\u008c\u00cb\u0014b\u00002\u00ab\u0096\u009b\u00a53\u0098N\u008ee\u00cb#\u0014\u00f4=z\u00172\u0012\u0087\u00cb7\u00e9\u00c3\u009a\u00af\u0088\u0092\u00e4\u0015)A\u00c6\u008f\u00c9\u00b7U$y\u000bB1\u00d3\u00ec\u00bd]\u0092\u00cfB\n\u001b#J\u00cd<|\u00e5\u00e6z\u00b8\u00c4\u00cfY\u008f\u00be\u009e\u00b5\u0093\u00e1\u0011$e,y\u0016\u00ebH\u00c5\u00be\u00ef\u00b6\u008e\u0082x\u00a3\u00fb.7\u0000\u00fd\u00f0\u00f8\u00a2D\u0011\f\u00a9\f\u00fdL#$3\u00b1\u0015\u008a0y\u00f3\u008d$e\u0004J\u0097p_\u00e4\u008b\u0083+\u00ed\u0093\u00a8\u00b7.\u00bd`\u00f5\u0013T\u00cdTC\u0093\u008e\u0085\u00e5T,}\u001d\u00f0\u009f\u0097\u00a7z\u0002C)\u001fQ\u00f2G\u000ep\u0017\u00bc\u00c95\u00b0\u0092\u0018\u00aei\u008a\u00a2\u00c9f\u0014\u00e7\u00b7\u00d6\u008f\u00c0\u008b\u00a8U(Pa\u0084 \u0081}\u0085O\u00a2\u001d\u00a2\u00b2\u00ebIA\f\u0082F\u0015\u0088b\u00d4\u008dT\u00e0\u00e5\u0084\bb\u00da\u0089\u0013T\u00ff#\u00f3\u0018\u0019\u0010\u00c7K~J$\u0000\u009cL\u00e2\u00c5+\u00ac\u00feoI\u000f\u00caPf\u00f2\u009b\u00a6";
                var4_3 = "\u00da\u00916b]\u0086l\u0010\u00a8v\u000f,\u00ed\u0081\t/a\u0015\u00b5U\u00cf\u0099_\r\u0084\u0080z\u0094\u0086\u0004&\u00a5f\u009c\u00f6\u00c7\u0005\u0015@s\u00d03\u00cfn\u009f\u00d7\u00d6\u00fa\u0081l\u00b3\u00c7\u00ca\b$;\u0011\u0099\u00ac\u0010s[\u0010\u007f\u00d1_\u00dd@\u00b2{Y\u00cf\u00b7aF\u00ac\u0083T\u0084\u0006[\u00a3\u0006\u008e\u00c4q\u0006\u0095\u00116\u00c3u\u00aa\u0010\u00c5\u00e2\\\u0015\r\u0081JyQc[P\u0003}\u001a\u00e0 \u00b0\u00c0{H\u00f4\u00c3Y\u00b8\u000ew\u00d1\u00809J^\u00f6\u00e2\u00c4\u0082\u0080\u00ec2PYvSg\u00f2icn\u00d0\u0011\u00a1x\u008c\u00b8\u00c6v\u00ab\u009a\u00dc\u00a0lE\u00ab\u0006\u00d5\u001b\u001a\u0016+\u00e1\u007fw\u00de\u00826\u00e1<\u0082h\u00ca\u00a5\u00e0\u00fa9\u0018,\u00fd\u00bb,\u00e1\b1\u00e6v\u00d2|\u00d6\u008c\u00cb\u0014b\u00002\u00ab\u0096\u009b\u00a53\u0098N\u008ee\u00cb#\u0014\u00f4=z\u00172\u0012\u0087\u00cb7\u00e9\u00c3\u009a\u00af\u0088\u0092\u00e4\u0015)A\u00c6\u008f\u00c9\u00b7U$y\u000bB1\u00d3\u00ec\u00bd]\u0092\u00cfB\n\u001b#J\u00cd<|\u00e5\u00e6z\u00b8\u00c4\u00cfY\u008f\u00be\u009e\u00b5\u0093\u00e1\u0011$e,y\u0016\u00ebH\u00c5\u00be\u00ef\u00b6\u008e\u0082x\u00a3\u00fb.7\u0000\u00fd\u00f0\u00f8\u00a2D\u0011\f\u00a9\f\u00fdL#$3\u00b1\u0015\u008a0y\u00f3\u008d$e\u0004J\u0097p_\u00e4\u008b\u0083+\u00ed\u0093\u00a8\u00b7.\u00bd`\u00f5\u0013T\u00cdTC\u0093\u008e\u0085\u00e5T,}\u001d\u00f0\u009f\u0097\u00a7z\u0002C)\u001fQ\u00f2G\u000ep\u0017\u00bc\u00c95\u00b0\u0092\u0018\u00aei\u008a\u00a2\u00c9f\u0014\u00e7\u00b7\u00d6\u008f\u00c0\u008b\u00a8U(Pa\u0084 \u0081}\u0085O\u00a2\u001d\u00a2\u00b2\u00ebIA\f\u0082F\u0015\u0088b\u00d4\u008dT\u00e0\u00e5\u0084\bb\u00da\u0089\u0013T\u00ff#\u00f3\u0018\u0019\u0010\u00c7K~J$\u0000\u009cL\u00e2\u00c5+\u00ac\u00feoI\u000f\u00caPf\u00f2\u009b\u00a6".length();
                var1_4 = 53;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 117;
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
                    var2_2 = "\u00e8\u00e1\u00da\u00c6i\u00a45\u0015\u00b5\u0090C\u0084Kn\u0018\u0017&\b\u00b3\u00a2\u001e\u00e0\u001dK\u00c7xQ\u00ae\u00f7\u0080\u00ac\u00c0+\u00e0\u00c9\u00dc\u00f8/e\u00cdkC\\\b\u00e6kS\u00a6\u00de,\u00f1\u00c0#}\u00dfV\u0096v\u00b7\u00cc\u0087\u00de\u00b6\u00bcw\u00e1\t\u0017E\u0086\u00b9d\u008b\u00f3\u00d3\u00b2\u00ca\u00de\u00e8\u00c3\u00ff\u00c6:\u009b\u009b";
                    var4_3 = "\u00e8\u00e1\u00da\u00c6i\u00a45\u0015\u00b5\u0090C\u0084Kn\u0018\u0017&\b\u00b3\u00a2\u001e\u00e0\u001dK\u00c7xQ\u00ae\u00f7\u0080\u00ac\u00c0+\u00e0\u00c9\u00dc\u00f8/e\u00cdkC\\\b\u00e6kS\u00a6\u00de,\u00f1\u00c0#}\u00dfV\u0096v\u00b7\u00cc\u0087\u00de\u00b6\u00bcw\u00e1\t\u0017E\u0086\u00b9d\u008b\u00f3\u00d3\u00b2\u00ca\u00de\u00e8\u00c3\u00ff\u00c6:\u009b\u009b".length();
                    var1_4 = 37;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 19;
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
                            v15 = 77;
                            break;
                        }
                        case 2: {
                            v15 = 66;
                            break;
                        }
                        case 3: {
                            v15 = 41;
                            break;
                        }
                        case 4: {
                            v15 = 2;
                            break;
                        }
                        case 5: {
                            v15 = 95;
                            break;
                        }
                        default: {
                            v15 = 85;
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
        Zzw.a = var5;
        Zzw.b = new String[22];
        Zzw.Zl = Zg.Zi(Zzw.class);
    }

    private static Exception a(Exception exception) {
        return exception;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFFA38E) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 165;
                case 1 -> 232;
                case 2 -> 171;
                case 3 -> 144;
                case 4 -> 147;
                case 5 -> 156;
                case 6 -> 93;
                case 7 -> 44;
                case 8 -> 76;
                case 9 -> 1;
                case 10 -> 100;
                case 11 -> 220;
                case 12 -> 224;
                case 13 -> 170;
                case 14 -> 176;
                case 15 -> 128;
                case 16 -> 65;
                case 17 -> 196;
                case 18 -> 119;
                case 19 -> 23;
                case 20 -> 112;
                case 21 -> 47;
                case 22 -> 240;
                case 23 -> 15;
                case 24 -> 68;
                case 25 -> 106;
                case 26 -> 52;
                case 27 -> 8;
                case 28 -> 248;
                case 29 -> 141;
                case 30 -> 92;
                case 31 -> 180;
                case 32 -> 86;
                case 33 -> 79;
                case 34 -> 200;
                case 35 -> 70;
                case 36 -> 60;
                case 37 -> 84;
                case 38 -> 204;
                case 39 -> 127;
                case 40 -> 235;
                case 41 -> 77;
                case 42 -> 113;
                case 43 -> 87;
                case 44 -> 163;
                case 45 -> 66;
                case 46 -> 40;
                case 47 -> 45;
                case 48 -> 255;
                case 49 -> 151;
                case 50 -> 152;
                case 51 -> 209;
                case 52 -> 137;
                case 53 -> 162;
                case 54 -> 211;
                case 55 -> 46;
                case 56 -> 53;
                case 57 -> 124;
                case 58 -> 225;
                case 59 -> 161;
                case 60 -> 91;
                case 61 -> 88;
                case 62 -> 72;
                case 63 -> 104;
                case 64 -> 57;
                case 65 -> 111;
                case 66 -> 214;
                case 67 -> 56;
                case 68 -> 173;
                case 69 -> 253;
                case 70 -> 186;
                case 71 -> 226;
                case 72 -> 89;
                case 73 -> 9;
                case 74 -> 71;
                case 75 -> 7;
                case 76 -> 169;
                case 77 -> 118;
                case 78 -> 179;
                case 79 -> 135;
                case 80 -> 177;
                case 81 -> 250;
                case 82 -> 164;
                case 83 -> 51;
                case 84 -> 216;
                case 85 -> 252;
                case 86 -> 206;
                case 87 -> 182;
                case 88 -> 63;
                case 89 -> 133;
                case 90 -> 228;
                case 91 -> 157;
                case 92 -> 48;
                case 93 -> 116;
                case 94 -> 194;
                case 95 -> 136;
                case 96 -> 234;
                case 97 -> 18;
                case 98 -> 39;
                case 99 -> 208;
                case 100 -> 26;
                case 101 -> 146;
                case 102 -> 140;
                case 103 -> 212;
                case 104 -> 178;
                case 105 -> 223;
                case 106 -> 101;
                case 107 -> 75;
                case 108 -> 3;
                case 109 -> 254;
                case 110 -> 58;
                case 111 -> 247;
                case 112 -> 175;
                case 113 -> 122;
                case 114 -> 192;
                case 115 -> 203;
                case 116 -> 150;
                case 117 -> 34;
                case 118 -> 25;
                case 119 -> 236;
                case 120 -> 24;
                case 121 -> 217;
                case 122 -> 160;
                case 123 -> 55;
                case 124 -> 227;
                case 125 -> 98;
                case 126 -> 69;
                case 127 -> 148;
                case 128 -> 205;
                case 129 -> 142;
                case 130 -> 36;
                case 131 -> 4;
                case 132 -> 125;
                case 133 -> 187;
                case 134 -> 174;
                case 135 -> 50;
                case 136 -> 159;
                case 137 -> 27;
                case 138 -> 251;
                case 139 -> 22;
                case 140 -> 17;
                case 141 -> 215;
                case 142 -> 145;
                case 143 -> 115;
                case 144 -> 210;
                case 145 -> 238;
                case 146 -> 103;
                case 147 -> 96;
                case 148 -> 249;
                case 149 -> 183;
                case 150 -> 193;
                case 151 -> 110;
                case 152 -> 114;
                case 153 -> 30;
                case 154 -> 41;
                case 155 -> 201;
                case 156 -> 121;
                case 157 -> 243;
                case 158 -> 237;
                case 159 -> 5;
                case 160 -> 107;
                case 161 -> 82;
                case 162 -> 123;
                case 163 -> 153;
                case 164 -> 2;
                case 165 -> 0;
                case 166 -> 67;
                case 167 -> 62;
                case 168 -> 120;
                case 169 -> 31;
                case 170 -> 139;
                case 171 -> 20;
                case 172 -> 81;
                case 173 -> 80;
                case 174 -> 126;
                case 175 -> 241;
                case 176 -> 132;
                case 177 -> 172;
                case 178 -> 109;
                case 179 -> 38;
                case 180 -> 134;
                case 181 -> 21;
                case 182 -> 74;
                case 183 -> 49;
                case 184 -> 73;
                case 185 -> 90;
                case 186 -> 28;
                case 187 -> 129;
                case 188 -> 105;
                case 189 -> 13;
                case 190 -> 229;
                case 191 -> 6;
                case 192 -> 219;
                case 193 -> 94;
                case 194 -> 117;
                case 195 -> 213;
                case 196 -> 19;
                case 197 -> 246;
                case 198 -> 207;
                case 199 -> 230;
                case 200 -> 190;
                case 201 -> 29;
                case 202 -> 54;
                case 203 -> 95;
                case 204 -> 59;
                case 205 -> 168;
                case 206 -> 167;
                case 207 -> 166;
                case 208 -> 12;
                case 209 -> 158;
                case 210 -> 143;
                case 211 -> 108;
                case 212 -> 42;
                case 213 -> 245;
                case 214 -> 43;
                case 215 -> 16;
                case 216 -> 78;
                case 217 -> 233;
                case 218 -> 189;
                case 219 -> 197;
                case 220 -> 149;
                case 221 -> 184;
                case 222 -> 61;
                case 223 -> 83;
                case 224 -> 33;
                case 225 -> 242;
                case 226 -> 14;
                case 227 -> 10;
                case 228 -> 181;
                case 229 -> 244;
                case 230 -> 99;
                case 231 -> 239;
                case 232 -> 231;
                case 233 -> 102;
                case 234 -> 155;
                case 235 -> 222;
                case 236 -> 218;
                case 237 -> 188;
                case 238 -> 37;
                case 239 -> 195;
                case 240 -> 85;
                case 241 -> 35;
                case 242 -> 199;
                case 243 -> 202;
                case 244 -> 221;
                case 245 -> 185;
                case 246 -> 11;
                case 247 -> 130;
                case 248 -> 138;
                case 249 -> 198;
                case 250 -> 131;
                case 251 -> 64;
                case 252 -> 191;
                case 253 -> 97;
                case 254 -> 32;
                default -> 154;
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
            Zzw.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

