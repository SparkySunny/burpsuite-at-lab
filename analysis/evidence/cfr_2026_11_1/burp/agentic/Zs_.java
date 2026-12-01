/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zogn;
import burp.agentic.Zbv;
import burp.agentic.Zhz;
import burp.agentic.Zp9;
import burp.agentic.Zzw;
import burp.ai.sdk.mcp.HandoverTelemetrySink;
import burp.ai.sdk.mcp.transport.AccountScopedMcpSseHub;
import io.modelcontextprotocol.json.jackson3.JacksonMcpJsonMapper;
import tools.jackson.databind.json.JsonMapper;

public class Zs_ {
    private final Zzw ZE;
    private final JsonMapper ZD;
    private final Zogn ZF;
    private final Zp9 ZI;

    public Zs_(Zzw zzw, JsonMapper jsonMapper, Zogn zogn, Zp9 zp9) {
        this.ZE = zzw;
        this.ZD = jsonMapper;
        this.ZF = zogn;
        this.ZI = zp9;
    }

    public AccountScopedMcpSseHub ZZ(Zhz zhz) {
        Zbv zbv = new Zbv(this.ZE, zhz, this.ZD, this.ZI);
        AccountScopedMcpSseHub accountScopedMcpSseHub = this.ZP(zhz, zbv);
        zbv.Zg(accountScopedMcpSseHub::mcpConnectionId);
        return accountScopedMcpSseHub;
    }

    public AccountScopedMcpSseHub Zs(Zhz zhz) {
        return this.ZP(zhz, HandoverTelemetrySink.noop());
    }

    private AccountScopedMcpSseHub ZP(Zhz zhz, HandoverTelemetrySink handoverTelemetrySink) {
        return AccountScopedMcpSseHub.builder().networkProvider(this.ZE).jsonMapper(new JacksonMcpJsonMapper(this.ZD)).sseUrl(zhz.ZjN()).postUrl(zhz.Zjg()).claimUrlTemplate(zhz.Zjt()).headerSupplier(zhz.Zj2()).telemetrySink(this.ZI.Zw(handoverTelemetrySink)).engagementIdSupplier(this.ZF).build();
    }
}

