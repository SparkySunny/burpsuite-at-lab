/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zrqz;
import burp.Zs83;
import burp.agentic.Z_r;
import burp.agentic.Zcg;
import burp.agentic.Zfd;
import burp.agentic.Zff;
import burp.agentic.Zgf;
import burp.agentic.Zh2;
import burp.agentic.Zhv;
import burp.agentic.Zil;
import burp.agentic.Znr;
import burp.agentic.Zoe;
import burp.agentic.Zof;
import burp.agentic.Zom;
import burp.agentic.Zpk;
import burp.agentic.Zuk;
import burp.agentic.Zv5;
import burp.agentic.Zx1;
import burp.agentic.tool.AiTool;
import burp.agentic.tool.BrowserResourcePolicy;
import burp.agentic.tool.BrowserSessionTool;
import burp.agentic.tool.BurpProduct;
import burp.agentic.tool.ContextualTool;
import burp.agentic.tool.MetaBinding;
import burp.agentic.tool.RunInterrupt;
import burp.agentic.tool.SessionBoundTool;
import burp.agentic.tool.ToolDescriptor;
import burp.agentic.tool.ToolInvocation;
import burp.ai.sdk.mcp.transport.McpRequestContext;
import com.google.inject.Zm;
import com.google.inject.Zn;
import com.google.inject.name.Zx;
import io.modelcontextprotocol.common.McpTransportContext;
import io.modelcontextprotocol.server.McpStatelessServerFeatures;
import io.modelcontextprotocol.spec.McpSchema;
import java.util.Optional;
import java.util.function.Function;
import net.portswigger.Zkf;
import net.portswigger.Zwte;
import org.slf4j.Zg;
import reactor.core.publisher.Mono;
import reactor.util.context.ContextView;

@Zn
public class Zhk {
    private static final org.slf4j.Zm ZF;
    private final Zom ZS;
    private final Zx1 Zi;
    private final Zgf Zb;
    private final Zs83 ZY;
    private final boolean Zy;
    private final boolean ZX;
    private final Z_r ZO;
    private final Zoe Zw;
    private final Zcg Zs;
    private final Zff ZA;
    private final Zfd Zn;
    private final Zh2 Zk;
    private final Zpk Zj;
    private static final String[] a;
    private static final String[] b;

    @Zm
    public Zhk(Zom zom, Zx1 zx1, Zgf zgf, Zs83 zs83, @Zx(value="agenticAiTurnNonceEnforced") boolean bl, @Zx(value="agenticAiTaskCallbackContextRequired") boolean bl2, Z_r z_r, Zoe zoe, Zcg zcg, Zff zff, Zfd zfd, Zh2 zh2, Zpk zpk) {
        this.ZS = zom;
        this.Zi = zx1;
        Zrqz[] zrqzArray = Zff.ZT();
        try {
            this.Zb = zgf;
            this.ZY = zs83;
            this.Zy = bl;
            this.ZX = bl2;
            this.ZO = z_r;
            this.Zw = zoe;
            this.Zs = zcg;
            this.ZA = zff;
            this.Zn = zfd;
            this.Zk = zh2;
            this.Zj = zpk;
            if (zrqzArray == null) {
                Zrqz.ZU(new int[4]);
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zhk.a(runtimeException);
        }
    }

    public McpStatelessServerFeatures.AsyncToolSpecification ZB(AiTool<?, ?> aiTool, BurpProduct burpProduct, Znr znr, BrowserResourcePolicy browserResourcePolicy) {
        return this.ZZ(aiTool, burpProduct, znr, browserResourcePolicy);
    }

    private <A extends Record, R extends Record> McpStatelessServerFeatures.AsyncToolSpecification ZZ(AiTool<?, ?> aiTool, BurpProduct burpProduct, Znr znr, BrowserResourcePolicy browserResourcePolicy) {
        AiTool<?, ?> aiTool2 = aiTool;
        ToolDescriptor<?> toolDescriptor = Zv5.ZX(aiTool2, burpProduct);
        return this.ZJ(toolDescriptor, aiTool2, burpProduct, znr, browserResourcePolicy);
    }

    private <A extends Record, R extends Record> McpStatelessServerFeatures.AsyncToolSpecification ZJ(ToolDescriptor<A> toolDescriptor, AiTool<A, R> aiTool, BurpProduct burpProduct, Znr znr, BrowserResourcePolicy browserResourcePolicy) {
        return this.ZO.ZE(toolDescriptor, burpProduct, browserResourcePolicy, (arg_0, arg_1) -> this.lambda$toMcp$0(aiTool, toolDescriptor, burpProduct, znr, browserResourcePolicy, arg_0, arg_1));
    }

    private Function<McpSchema.ProgressNotification, Mono<Void>> ZQ(McpTransportContext mcpTransportContext) {
        return (Function)mcpTransportContext.get(Zhk.a(-10169, -18118));
    }

    private <A extends Record, R extends Record> Mono<McpSchema.CallToolResult> ZR(AiTool<A, R> aiTool, ToolDescriptor<A> toolDescriptor, BurpProduct burpProduct, Znr znr, BrowserResourcePolicy browserResourcePolicy, Function<McpSchema.ProgressNotification, Mono<Void>> function, McpSchema.CallToolRequest callToolRequest) {
        return Mono.deferContextual(arg_0 -> this.lambda$invoke$0(toolDescriptor, callToolRequest, browserResourcePolicy, burpProduct, znr, aiTool, function, arg_0));
    }

    private boolean Zc(ToolDescriptor<?> toolDescriptor, Optional<String> optional, McpSchema.CallToolRequest callToolRequest) {
        boolean bl;
        block10: {
            block8: {
                try {
                    block9: {
                        try {
                            try {
                                try {
                                    if (!this.ZX || !optional.isEmpty()) break block8;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw Zhk.a(runtimeException);
                                }
                                if (Zhk.ZO(toolDescriptor)) break block9;
                            }
                            catch (RuntimeException runtimeException) {
                                throw Zhk.a(runtimeException);
                            }
                            if (!Zuk.ZL(callToolRequest)) break block8;
                        }
                        catch (RuntimeException runtimeException) {
                            throw Zhk.a(runtimeException);
                        }
                    }
                    bl = true;
                    break block10;
                }
                catch (RuntimeException runtimeException) {
                    throw Zhk.a(runtimeException);
                }
            }
            bl = false;
        }
        return bl;
    }

    private static boolean ZO(ToolDescriptor<?> toolDescriptor) {
        boolean bl;
        block5: {
            block4: {
                try {
                    try {
                        if (!toolDescriptor.longRunning() && !toolDescriptor.hasSyncWindow()) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zhk.a(runtimeException);
                    }
                    bl = true;
                    break block5;
                }
                catch (RuntimeException runtimeException) {
                    throw Zhk.a(runtimeException);
                }
            }
            bl = false;
        }
        return bl;
    }

    private <A extends Record, R extends Record> Mono<McpSchema.CallToolResult> Zg(AiTool<A, R> aiTool, ToolDescriptor<A> toolDescriptor, Optional<String> optional, McpSchema.CallToolRequest callToolRequest, A a, Function<McpSchema.ProgressNotification, Mono<Void>> function) {
        try {
            ZF.Zv(Zhk.a(-10175, -17948), toolDescriptor.name(), toolDescriptor.longRunning(), toolDescriptor.hasSyncWindow());
            if (toolDescriptor.longRunning()) {
                return this.ZA.ZO(aiTool, toolDescriptor, optional, callToolRequest, a, function);
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zhk.a(runtimeException);
        }
        AiTool<A, R> aiTool2 = this.Zj.Zg(toolDescriptor.name(), aiTool);
        try {
            if (toolDescriptor.hasSyncWindow()) {
                return this.Zn.ZC(aiTool2, toolDescriptor, optional, callToolRequest, a, function);
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zhk.a(runtimeException);
        }
        return this.Zk.Zv(aiTool2, a, toolDescriptor, callToolRequest, function, optional);
    }

    private <A extends Record, R extends Record, M> Optional<AiTool<A, R>> ZS(ContextualTool<A, R, M> contextualTool, String string, McpSchema.CallToolRequest callToolRequest) {
        M m;
        MetaBinding metaBinding = Zv5.ZW(contextualTool).orElseThrow();
        try {
            m = this.ZT(callToolRequest, metaBinding);
        }
        catch (RuntimeException runtimeException) {
            Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
            ZF.Zy(Zhk.a(-10172, -27672), string, runtimeException.getClass().getName());
            return Optional.empty();
        }
        RunInterrupt runInterrupt = this.Zs.Za(Zof.Zh(callToolRequest));
        return Optional.of(arg_0 -> Zhk.lambda$bindContext$0(contextualTool, m, runInterrupt, arg_0));
    }

    private <M> M ZT(McpSchema.CallToolRequest callToolRequest, MetaBinding metaBinding) {
        return (M)this.Zw.ZM(callToolRequest.meta(), metaBinding.namespace(), metaBinding.type());
    }

    private boolean Zr(Optional<String> optional, McpSchema.CallToolRequest callToolRequest) {
        boolean bl;
        block5: {
            block4: {
                try {
                    try {
                        if (!optional.isPresent() || !this.ZY.Zb(optional.get(), Zof.ZH(callToolRequest))) break block4;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zhk.a(runtimeException);
                    }
                    bl = true;
                    break block5;
                }
                catch (RuntimeException runtimeException) {
                    throw Zhk.a(runtimeException);
                }
            }
            bl = false;
        }
        return bl;
    }

    private static McpSchema.CallToolResult Zi() {
        return Zhv.Zj(Zhk.a(-10170, -5327));
    }

    private static ToolInvocation lambda$bindContext$0(ContextualTool contextualTool, Object object, RunInterrupt runInterrupt, Record record) {
        return contextualTool.call(record, object, runInterrupt);
    }

    /*
     * Loose catch block
     */
    private Mono lambda$invoke$0(ToolDescriptor toolDescriptor, McpSchema.CallToolRequest callToolRequest, BrowserResourcePolicy browserResourcePolicy, BurpProduct burpProduct, Znr znr, AiTool aiTool, Function function, ContextView contextView) {
        Record record;
        Optional<String> optional;
        Optional<String> optional2;
        block24: {
            boolean bl;
            Object[] objectArray;
            String string;
            org.slf4j.Zm zm;
            block26: {
                block25: {
                    block27: {
                        optional2 = McpRequestContext.sessionId(contextView);
                        ZF.Zv(Zhk.a(-10164, 5363), toolDescriptor.name(), optional2.orElse(null), Zof.Zh(callToolRequest));
                        if (!this.Zy) break block24;
                        if (this.Zr(optional2, callToolRequest)) break block24;
                        break block27;
                        catch (RuntimeException runtimeException) {
                            throw Zhk.a(runtimeException);
                        }
                    }
                    try {
                        block28: {
                            zm = ZF;
                            string = Zhk.a(-10162, 21502);
                            Object[] objectArray2 = new Object[3];
                            objectArray2[0] = toolDescriptor.name();
                            objectArray2[1] = optional2.isPresent();
                            Object[] objectArray3 = objectArray2;
                            objectArray = objectArray2;
                            int n = 2;
                            if (Zof.ZH(callToolRequest) == null) break block25;
                            break block28;
                            catch (RuntimeException runtimeException) {
                                throw Zhk.a(runtimeException);
                            }
                        }
                        bl = true;
                        break block26;
                    }
                    catch (RuntimeException runtimeException) {
                        throw Zhk.a(runtimeException);
                    }
                }
                bl = false;
            }
            objectArray3[n] = bl;
            zm.ZP(string, objectArray);
            return Mono.just(Zhk.Zi());
        }
        try {
            optional = this.ZX ? Zuk.ZS(callToolRequest) : optional2;
        }
        catch (RuntimeException runtimeException) {
            throw Zhk.a(runtimeException);
        }
        Optional<String> optional3 = optional;
        try {
            if (this.Zc(toolDescriptor, optional3, callToolRequest)) {
                ZF.ZF(Zhk.a(-10173, 27810), toolDescriptor.name());
                return Mono.just(Zhv.Zj(Zhk.a(-10163, -20409)));
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zhk.a(runtimeException);
        }
        try {
            record = (Record)this.ZS.Zy(callToolRequest.arguments(), toolDescriptor.argsType(), browserResourcePolicy);
        }
        catch (RuntimeException runtimeException) {
            Zwte.ZQ(runtimeException, Zkf.COMMON_RUNTIME_FAILURE);
            ZF.Zy(Zhk.a(-10174, 5498), toolDescriptor.name(), runtimeException.getClass().getName());
            return Mono.just(Zhv.Zj(Zil.Zj(toolDescriptor, runtimeException, this.Zb.Za(burpProduct).Zd(browserResourcePolicy))));
        }
        Optional<String> optional4 = this.Zi.Zz(record);
        try {
            if (optional4.isPresent()) {
                ZF.ZF(Zhk.a(-10176, 15343), toolDescriptor.name());
                return Mono.just(Zhv.Zj(optional4.get()));
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zhk.a(runtimeException);
        }
        Optional<String> optional5 = znr.Zl(record);
        try {
            if (optional5.isPresent()) {
                ZF.ZF(Zhk.a(-10161, 17721), toolDescriptor.name());
                return Mono.just(Zhv.Zj(optional5.get()));
            }
        }
        catch (RuntimeException runtimeException) {
            throw Zhk.a(runtimeException);
        }
        if (aiTool instanceof ContextualTool) {
            ContextualTool contextualTool = (ContextualTool)aiTool;
            return this.ZS(contextualTool, toolDescriptor.name(), callToolRequest).map(arg_0 -> this.lambda$invoke$1(toolDescriptor, optional3, callToolRequest, record, function, arg_0)).orElseGet(() -> Zhk.lambda$invoke$2(toolDescriptor));
        }
        if (aiTool instanceof SessionBoundTool) {
            SessionBoundTool sessionBoundTool = (SessionBoundTool)aiTool;
            try {
                if (optional3.isEmpty()) {
                    return Mono.just(Zhv.Zj(Zhk.a(-10171, -2462)));
                }
            }
            catch (RuntimeException runtimeException) {
                throw Zhk.a(runtimeException);
            }
            AiTool aiTool2 = arg_0 -> Zhk.lambda$invoke$3(sessionBoundTool, optional3, browserResourcePolicy, arg_0);
            return this.Zg(aiTool2, toolDescriptor, optional3, callToolRequest, record, function);
        }
        return this.Zg(aiTool, toolDescriptor, optional3, callToolRequest, record, function);
    }

    private static ToolInvocation lambda$invoke$3(SessionBoundTool sessionBoundTool, Optional optional, BrowserResourcePolicy browserResourcePolicy, Record record) {
        ToolInvocation toolInvocation;
        if (sessionBoundTool instanceof BrowserSessionTool) {
            BrowserSessionTool browserSessionTool = (BrowserSessionTool)sessionBoundTool;
            toolInvocation = browserSessionTool.call(record, (String)optional.get(), browserResourcePolicy);
        } else {
            toolInvocation = sessionBoundTool.call(record, (String)optional.get());
        }
        return toolInvocation;
    }

    private static Mono lambda$invoke$2(ToolDescriptor toolDescriptor) {
        return Mono.just(Zhv.Zj(Zhk.a(-10167, 25795).formatted(toolDescriptor.name())));
    }

    private Mono lambda$invoke$1(ToolDescriptor toolDescriptor, Optional optional, McpSchema.CallToolRequest callToolRequest, Record record, Function function, AiTool aiTool) {
        return this.Zg(aiTool, toolDescriptor, optional, callToolRequest, record, function);
    }

    private Mono lambda$toMcp$0(AiTool aiTool, ToolDescriptor toolDescriptor, BurpProduct burpProduct, Znr znr, BrowserResourcePolicy browserResourcePolicy, McpTransportContext mcpTransportContext, McpSchema.CallToolRequest callToolRequest) {
        return this.ZR(aiTool, toolDescriptor, burpProduct, znr, browserResourcePolicy, this.ZQ(mcpTransportContext), callToolRequest);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[13];
                var3_1 = 0;
                var2_2 = "\u0016\u001f\u00af\u001b\u00b4\u00c9\u00c3%\u001d=S.\u00dcX0\u00fb\u00cb\u00ef8\u0016J]\u0018\u00ffpB\u00dc\u00c0\u00a2\u0002\u0002P\u00f2S\u00ef\u008d\u00fc\u00d4\u00e86\u00b8\u0089\u00b5\u0007u4r\u00e3\u00deM\u00e5q\u00cfC5\u00ce\u00d9\u00aa\u0089r>aW\u00be k\u00af\u00ae\u00bbr\u00c3\u001b(\u00a4\u00a7\u007f#\u001d}{\u00dc\u0002J\u00fe\u0094\u00fb\u00b6\u00c5\u00ff\u00c4\u00a4\u001f\u0093\u00e5\u00be\u0080a\u00d3\u0013\u0011\u00cdZ(\u0006\u0081E\u009aN\u00c7\u00d2\u00e6P+\u00d2\u00fb\u0090\n\u00b8s4\b\u0015-\u00d6Y}\u00e5}\u00a2=\u00f9\t@\u00e9\u001c\u00f7\u0006/\u00d5H\u00ee\u00c5a\u00c32C\u00f1\u00d2\u00e3\u00e1M\u0091\u00f0M\u00b8\u00bc\u001b3\u009a|\u00ff%\u0012\u001f=\u0019Y\u00b6\u00e3o\u00faH\u00136\u0090\u00f9\u0007\u00a5DC\u00d31\u00b5\u00f3\u00d7\u00fe\u00ab\")\u00b39x\u00bf\u00d1!e\u00ca\u00fc8\u00b6?\u00dd\u00aayp\u00ac\u00ddOb?\t\u0001\u00beS\u008bV\u008c\u00d7\u0016\u2022\u00fc\u00b2D\u00ab\u008b\u00a1}3\u0004\u00b4.\u00ae(\u00e3>\bc\u0091]\fs\u00f2\u0003\u0092\u00c6-\u00ab\u0017R\u00f2o3!\u00c4#]~n\u00e2\u00bc\u00d9\u00eabD\u00c5\u0098<H\u009b\n\u0001\u00d1r\u00b5\u0094\u00e8W\u0000t\u00c3\u0080\u00d2\u00c6\u00aaE_\u00db\u00e4\u009fi\u00c6\u008ezj\u00ca\u00bf-.\u00c4\u00cc\b\u00a8?\u00cd\u0094\u00d4^<\u00b4\u00f4$\u00b9\u0094\u001c\u00e4\u0093JJ\u0010\u008f\u00b8\u00f1\u00a8\u000b\u001a\u00a3U0,\u00f9\u00d0o\u00ddOP>\u00f8\u00de\u00c7\u00a8\u0095\u00c4\fEG\u00b2\u0080\u00c6!\u00e6\u00fc\u00af\u00f29\u00f8Xl\u00b9\u00aa'z\u009a\u00c9\u009a\u0014\u00cc\u00f2?s\u0098\u00f7\u00a6%2\u008f\u0001\u00ea\u00b3N\u00ddl\u00fa\u00cc.\u00e8\u00a0=\u0015t\u00d1#gD=\u007f\u00ba\u00e8\u00ee\u00e9\u0018y\u00d5\u000b\u00ac\u0099Q\u0084Iw\u00db\u0081\u00d4\u00ce\u00b6\u00a5\u00b24+\u00c8\u00f5(\u0080\u00ddc\u00d6\u00a0|k\u00fc\u00df\u00b8\u00f8/\u0011\u0090\u0099\u00fe\u0098\u001c]$\u001f\u00d1\u00b3\u00fd\u00d4TMx\u00b0\u00d7e\u0097}Lr\u00adj\u000fd\u009d\u00d74\u00fd\u0080s,\u00d8FM.\u00b8L\u000b\u00a4\u00979\u0013\u00bb\u00eaV\u00d8\u00f9h\u0096\u00c16I\u00b7L\u00d6\u0088\tb\u0088\u000b\u00e6\u00f7\u0012#Q*I\u00f5L\u00d9\u00b1\u00bdY\u00ed\u008a\u0099\u0006yaj\u00f4\u00f64\u00ce\u00fe\u0099\u008ab\u008f\u0016H\u0004\u0090\u0087\u008f&\u00fd*\u00a2*\u00b9\u00f7;DH\u00f2\u0091\u001f\u009c\u00ee\u00929/Jux\u0090\u00d7a\u0097\u00e0Tc\u00f9\u00de\u0018\u00d0'\f\u0012B6\u00cc\u00b6?\u00fb\u0096\u00fa\u00af\u0006\u00ecI\u008d\u00b2\u00e0\u00ab@\u0082\u0014^s\u001c\u00a0\u00f6p\u0084\u008c\u00e1\u0014A\u00a5+\u009d`!\u0099\u00eaF91\u00b1\u00c1\u00a6\t\u00ea\u00f9.R\t\u00ec^\u00eey\u00fa?p\u0095\u0098\u00e6=P\u00ba\u008d\u00f9\u00d6!~\u0094f\u00b5\u000e2\u007fh\u008a\u0013n\u00ac^\u00ac^\u00bbAR\u0099\u009e\u009c\u00da\u0092";
                var4_3 = "\u0016\u001f\u00af\u001b\u00b4\u00c9\u00c3%\u001d=S.\u00dcX0\u00fb\u00cb\u00ef8\u0016J]\u0018\u00ffpB\u00dc\u00c0\u00a2\u0002\u0002P\u00f2S\u00ef\u008d\u00fc\u00d4\u00e86\u00b8\u0089\u00b5\u0007u4r\u00e3\u00deM\u00e5q\u00cfC5\u00ce\u00d9\u00aa\u0089r>aW\u00be k\u00af\u00ae\u00bbr\u00c3\u001b(\u00a4\u00a7\u007f#\u001d}{\u00dc\u0002J\u00fe\u0094\u00fb\u00b6\u00c5\u00ff\u00c4\u00a4\u001f\u0093\u00e5\u00be\u0080a\u00d3\u0013\u0011\u00cdZ(\u0006\u0081E\u009aN\u00c7\u00d2\u00e6P+\u00d2\u00fb\u0090\n\u00b8s4\b\u0015-\u00d6Y}\u00e5}\u00a2=\u00f9\t@\u00e9\u001c\u00f7\u0006/\u00d5H\u00ee\u00c5a\u00c32C\u00f1\u00d2\u00e3\u00e1M\u0091\u00f0M\u00b8\u00bc\u001b3\u009a|\u00ff%\u0012\u001f=\u0019Y\u00b6\u00e3o\u00faH\u00136\u0090\u00f9\u0007\u00a5DC\u00d31\u00b5\u00f3\u00d7\u00fe\u00ab\")\u00b39x\u00bf\u00d1!e\u00ca\u00fc8\u00b6?\u00dd\u00aayp\u00ac\u00ddOb?\t\u0001\u00beS\u008bV\u008c\u00d7\u0016\u2022\u00fc\u00b2D\u00ab\u008b\u00a1}3\u0004\u00b4.\u00ae(\u00e3>\bc\u0091]\fs\u00f2\u0003\u0092\u00c6-\u00ab\u0017R\u00f2o3!\u00c4#]~n\u00e2\u00bc\u00d9\u00eabD\u00c5\u0098<H\u009b\n\u0001\u00d1r\u00b5\u0094\u00e8W\u0000t\u00c3\u0080\u00d2\u00c6\u00aaE_\u00db\u00e4\u009fi\u00c6\u008ezj\u00ca\u00bf-.\u00c4\u00cc\b\u00a8?\u00cd\u0094\u00d4^<\u00b4\u00f4$\u00b9\u0094\u001c\u00e4\u0093JJ\u0010\u008f\u00b8\u00f1\u00a8\u000b\u001a\u00a3U0,\u00f9\u00d0o\u00ddOP>\u00f8\u00de\u00c7\u00a8\u0095\u00c4\fEG\u00b2\u0080\u00c6!\u00e6\u00fc\u00af\u00f29\u00f8Xl\u00b9\u00aa'z\u009a\u00c9\u009a\u0014\u00cc\u00f2?s\u0098\u00f7\u00a6%2\u008f\u0001\u00ea\u00b3N\u00ddl\u00fa\u00cc.\u00e8\u00a0=\u0015t\u00d1#gD=\u007f\u00ba\u00e8\u00ee\u00e9\u0018y\u00d5\u000b\u00ac\u0099Q\u0084Iw\u00db\u0081\u00d4\u00ce\u00b6\u00a5\u00b24+\u00c8\u00f5(\u0080\u00ddc\u00d6\u00a0|k\u00fc\u00df\u00b8\u00f8/\u0011\u0090\u0099\u00fe\u0098\u001c]$\u001f\u00d1\u00b3\u00fd\u00d4TMx\u00b0\u00d7e\u0097}Lr\u00adj\u000fd\u009d\u00d74\u00fd\u0080s,\u00d8FM.\u00b8L\u000b\u00a4\u00979\u0013\u00bb\u00eaV\u00d8\u00f9h\u0096\u00c16I\u00b7L\u00d6\u0088\tb\u0088\u000b\u00e6\u00f7\u0012#Q*I\u00f5L\u00d9\u00b1\u00bdY\u00ed\u008a\u0099\u0006yaj\u00f4\u00f64\u00ce\u00fe\u0099\u008ab\u008f\u0016H\u0004\u0090\u0087\u008f&\u00fd*\u00a2*\u00b9\u00f7;DH\u00f2\u0091\u001f\u009c\u00ee\u00929/Jux\u0090\u00d7a\u0097\u00e0Tc\u00f9\u00de\u0018\u00d0'\f\u0012B6\u00cc\u00b6?\u00fb\u0096\u00fa\u00af\u0006\u00ecI\u008d\u00b2\u00e0\u00ab@\u0082\u0014^s\u001c\u00a0\u00f6p\u0084\u008c\u00e1\u0014A\u00a5+\u009d`!\u0099\u00eaF91\u00b1\u00c1\u00a6\t\u00ea\u00f9.R\t\u00ec^\u00eey\u00fa?p\u0095\u0098\u00e6=P\u00ba\u008d\u00f9\u00d6!~\u0094f\u00b5\u000e2\u007fh\u008a\u0013n\u00ac^\u00ac^\u00bbAR\u0099\u009e\u009c\u00da\u0092".length();
                var1_4 = 45;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 30;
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
                    var2_2 = ">\u00cf\u0019\u0086SFW\u00ebh\u0095<\u008f{\u00981r\u0016\u0086E\u00b3yH\u00c7p\u00c7\u009d\u00c4\u00ddz<n$1\u00c2\u00df\u00ach`r\u00efY\u00cc\u00c3\u00c2:\u00b2\u00f0\u0017\u00fd\u00baq\u0082\u00c0\u00e9\u00f14\u00b2\u00c8\u0086\u0019\u00fc\u00d4\u00fc\u0090\u008f\u00e2\u00baM&r\u00b4\u00f0}\u008d\u00c5\u00d0[\u001a\u00aa\u00ef~\u0018-\u00e4\u00c4\u00cfO\u00136X\u001b\u009cP\u00ef\u00bcwn\u00c3d\u00ef\u00afX\u001f~\u0091)Y\u0097\u00fd\u00e4)\u00a1\u0006\u00b6l\u00a3c\u000f";
                    var4_3 = ">\u00cf\u0019\u0086SFW\u00ebh\u0095<\u008f{\u00981r\u0016\u0086E\u00b3yH\u00c7p\u00c7\u009d\u00c4\u00ddz<n$1\u00c2\u00df\u00ach`r\u00efY\u00cc\u00c3\u00c2:\u00b2\u00f0\u0017\u00fd\u00baq\u0082\u00c0\u00e9\u00f14\u00b2\u00c8\u0086\u0019\u00fc\u00d4\u00fc\u0090\u008f\u00e2\u00baM&r\u00b4\u00f0}\u008d\u00c5\u00d0[\u001a\u00aa\u00ef~\u0018-\u00e4\u00c4\u00cfO\u00136X\u001b\u009cP\u00ef\u00bcwn\u00c3d\u00ef\u00afX\u001f~\u0091)Y\u0097\u00fd\u00e4)\u00a1\u0006\u00b6l\u00a3c\u000f".length();
                    var1_4 = 90;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 53;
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
                            v15 = 54;
                            break;
                        }
                        case 1: {
                            v15 = 124;
                            break;
                        }
                        case 2: {
                            v15 = 63;
                            break;
                        }
                        case 3: {
                            v15 = 104;
                            break;
                        }
                        case 4: {
                            v15 = 42;
                            break;
                        }
                        case 5: {
                            v15 = 67;
                            break;
                        }
                        default: {
                            v15 = 126;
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
        Zhk.a = var5;
        Zhk.b = new String[13];
        Zhk.ZF = Zg.Zi(Zhk.class);
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0xFFFFD845) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 174;
                case 1 -> 113;
                case 2 -> 36;
                case 3 -> 44;
                case 4 -> 61;
                case 5 -> 85;
                case 6 -> 245;
                case 7 -> 169;
                case 8 -> 53;
                case 9 -> 143;
                case 10 -> 67;
                case 11 -> 200;
                case 12 -> 157;
                case 13 -> 144;
                case 14 -> 117;
                case 15 -> 46;
                case 16 -> 84;
                case 17 -> 8;
                case 18 -> 148;
                case 19 -> 248;
                case 20 -> 228;
                case 21 -> 25;
                case 22 -> 92;
                case 23 -> 27;
                case 24 -> 137;
                case 25 -> 175;
                case 26 -> 6;
                case 27 -> 196;
                case 28 -> 233;
                case 29 -> 129;
                case 30 -> 190;
                case 31 -> 76;
                case 32 -> 119;
                case 33 -> 83;
                case 34 -> 40;
                case 35 -> 205;
                case 36 -> 239;
                case 37 -> 79;
                case 38 -> 180;
                case 39 -> 97;
                case 40 -> 192;
                case 41 -> 74;
                case 42 -> 71;
                case 43 -> 213;
                case 44 -> 14;
                case 45 -> 159;
                case 46 -> 82;
                case 47 -> 35;
                case 48 -> 208;
                case 49 -> 70;
                case 50 -> 220;
                case 51 -> 225;
                case 52 -> 77;
                case 53 -> 93;
                case 54 -> 181;
                case 55 -> 112;
                case 56 -> 204;
                case 57 -> 223;
                case 58 -> 105;
                case 59 -> 206;
                case 60 -> 240;
                case 61 -> 142;
                case 62 -> 227;
                case 63 -> 140;
                case 64 -> 234;
                case 65 -> 75;
                case 66 -> 155;
                case 67 -> 5;
                case 68 -> 62;
                case 69 -> 118;
                case 70 -> 158;
                case 71 -> 0;
                case 72 -> 243;
                case 73 -> 147;
                case 74 -> 197;
                case 75 -> 127;
                case 76 -> 236;
                case 77 -> 15;
                case 78 -> 160;
                case 79 -> 183;
                case 80 -> 151;
                case 81 -> 90;
                case 82 -> 194;
                case 83 -> 128;
                case 84 -> 216;
                case 85 -> 87;
                case 86 -> 94;
                case 87 -> 193;
                case 88 -> 4;
                case 89 -> 178;
                case 90 -> 209;
                case 91 -> 226;
                case 92 -> 69;
                case 93 -> 241;
                case 94 -> 13;
                case 95 -> 3;
                case 96 -> 65;
                case 97 -> 41;
                case 98 -> 247;
                case 99 -> 80;
                case 100 -> 251;
                case 101 -> 145;
                case 102 -> 57;
                case 103 -> 86;
                case 104 -> 171;
                case 105 -> 212;
                case 106 -> 33;
                case 107 -> 252;
                case 108 -> 232;
                case 109 -> 81;
                case 110 -> 11;
                case 111 -> 182;
                case 112 -> 244;
                case 113 -> 125;
                case 114 -> 38;
                case 115 -> 146;
                case 116 -> 163;
                case 117 -> 167;
                case 118 -> 55;
                case 119 -> 124;
                case 120 -> 95;
                case 121 -> 59;
                case 122 -> 48;
                case 123 -> 217;
                case 124 -> 201;
                case 125 -> 162;
                case 126 -> 31;
                case 127 -> 103;
                case 128 -> 110;
                case 129 -> 99;
                case 130 -> 7;
                case 131 -> 49;
                case 132 -> 43;
                case 133 -> 68;
                case 134 -> 104;
                case 135 -> 133;
                case 136 -> 249;
                case 137 -> 130;
                case 138 -> 172;
                case 139 -> 195;
                case 140 -> 219;
                case 141 -> 73;
                case 142 -> 199;
                case 143 -> 34;
                case 144 -> 30;
                case 145 -> 102;
                case 146 -> 88;
                case 147 -> 24;
                case 148 -> 141;
                case 149 -> 136;
                case 150 -> 100;
                case 151 -> 173;
                case 152 -> 58;
                case 153 -> 101;
                case 154 -> 203;
                case 155 -> 238;
                case 156 -> 114;
                case 157 -> 37;
                case 158 -> 21;
                case 159 -> 237;
                case 160 -> 224;
                case 161 -> 52;
                case 162 -> 210;
                case 163 -> 230;
                case 164 -> 17;
                case 165 -> 109;
                case 166 -> 229;
                case 167 -> 202;
                case 168 -> 231;
                case 169 -> 198;
                case 170 -> 2;
                case 171 -> 139;
                case 172 -> 18;
                case 173 -> 218;
                case 174 -> 91;
                case 175 -> 134;
                case 176 -> 185;
                case 177 -> 131;
                case 178 -> 56;
                case 179 -> 122;
                case 180 -> 132;
                case 181 -> 153;
                case 182 -> 107;
                case 183 -> 207;
                case 184 -> 138;
                case 185 -> 9;
                case 186 -> 187;
                case 187 -> 250;
                case 188 -> 211;
                case 189 -> 42;
                case 190 -> 135;
                case 191 -> 12;
                case 192 -> 189;
                case 193 -> 222;
                case 194 -> 50;
                case 195 -> 191;
                case 196 -> 45;
                case 197 -> 165;
                case 198 -> 214;
                case 199 -> 176;
                case 200 -> 108;
                case 201 -> 255;
                case 202 -> 47;
                case 203 -> 179;
                case 204 -> 149;
                case 205 -> 164;
                case 206 -> 32;
                case 207 -> 115;
                case 208 -> 253;
                case 209 -> 51;
                case 210 -> 186;
                case 211 -> 106;
                case 212 -> 89;
                case 213 -> 54;
                case 214 -> 235;
                case 215 -> 66;
                case 216 -> 242;
                case 217 -> 111;
                case 218 -> 154;
                case 219 -> 1;
                case 220 -> 60;
                case 221 -> 22;
                case 222 -> 184;
                case 223 -> 156;
                case 224 -> 120;
                case 225 -> 10;
                case 226 -> 166;
                case 227 -> 26;
                case 228 -> 28;
                case 229 -> 246;
                case 230 -> 121;
                case 231 -> 39;
                case 232 -> 29;
                case 233 -> 221;
                case 234 -> 254;
                case 235 -> 16;
                case 236 -> 78;
                case 237 -> 168;
                case 238 -> 188;
                case 239 -> 116;
                case 240 -> 123;
                case 241 -> 150;
                case 242 -> 19;
                case 243 -> 152;
                case 244 -> 177;
                case 245 -> 215;
                case 246 -> 126;
                case 247 -> 72;
                case 248 -> 96;
                case 249 -> 20;
                case 250 -> 63;
                case 251 -> 23;
                case 252 -> 98;
                case 253 -> 170;
                case 254 -> 64;
                default -> 161;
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
            Zhk.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

