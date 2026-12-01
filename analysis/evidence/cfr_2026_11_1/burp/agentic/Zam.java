/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zdv0;
import burp.Zivq;
import burp.Zj0e;
import burp.Zn3o;
import burp.Zrr0;
import burp.Zs83;
import burp.Ztbk;
import burp.Ztku;
import burp.Zu58;
import burp.Zve6;
import burp.agentic.Z_j;
import burp.agentic.Zf;
import burp.agentic.Zh3;
import burp.agentic.Zhk;
import burp.agentic.Zhz;
import burp.agentic.Zm4;
import burp.agentic.Zn2;
import burp.agentic.Zni;
import burp.agentic.Znj;
import burp.agentic.Zo0;
import burp.agentic.Zs4;
import burp.agentic.Zs6r;
import burp.agentic.Zs_;
import burp.agentic.Zvv;
import burp.agentic.Zw2;
import burp.agentic.Zzw;
import burp.agentic.tool.BrowserResourcePolicy;
import com.google.inject.Zm;
import com.google.inject.name.Zx;
import java.util.Set;
import java.util.function.Supplier;
import net.portswigger.opentelemetry.utils.OpenTelemetryReporter;
import tools.jackson.databind.json.JsonMapper;

public class Zam {
    private static final Zni ZQ = Zam::lambda$static$0;
    private final Zf ZI;
    private final Zhk ZV;
    private final Z_j Zt;
    private final JsonMapper Zk;
    private final Zdv0 ZU;
    private final Zu58 ZM;
    private final Zj0e Ze;
    private final Zs_ ZE;
    private final Zve6 Zu;
    private final Zn3o Zz;
    private final Zzw Zs;
    private final Zs4 Za;
    private final Zo0 ZX;
    private final Zs83 Zi;
    private final OpenTelemetryReporter ZY;
    private final Zrr0 Zp;
    private final Ztku ZJ;
    private final Supplier<String> Zh;
    private final Znj Zx;

    @Zm
    Zam(Zf zf, Zhk zhk, Z_j z_j, JsonMapper jsonMapper, Zdv0 zdv0, Zu58 zu58, Zj0e zj0e, Zs_ zs_, Zve6 zve6, @Zx(value="burpAi") Zn3o zn3o, Zzw zzw, Zs4 zs4, Zo0 zo0, Zs83 zs83, OpenTelemetryReporter openTelemetryReporter, Zrr0 zrr0, Ztku ztku, @Zx(value="burpFullVersion") Supplier<String> supplier, Znj znj) {
        this.ZI = zf;
        this.ZV = zhk;
        this.Zt = z_j;
        this.Zk = jsonMapper;
        this.ZU = zdv0;
        this.ZM = zu58;
        this.Ze = zj0e;
        this.ZE = zs_;
        this.Zu = zve6;
        this.Zz = zn3o;
        this.Zs = zzw;
        this.Za = zs4;
        this.ZX = zo0;
        this.Zi = zs83;
        this.ZY = openTelemetryReporter;
        this.Zp = zrr0;
        this.ZJ = ztku;
        this.Zh = supplier;
        this.Zx = znj;
    }

    Zn2 Zo(Zivq zivq) {
        Zhz zhz = Zhz.Zb(zivq.Zie(), zivq.ZiO(), new Zm4(this.Zu, () -> this.lambda$create$0(zivq), this.Zz));
        return new Zn2(this.ZI, Zh3.ENTERPRISE_AGENT, this.ZV, this.Zt, this.ZE.Zs(zhz), this.Zk, zhz, this.ZU, this.ZM, ZQ, this.Ze(zivq), this.Ze, this.Zh, this.ZA(), Set.of(), BrowserResourcePolicy.MULTI_TAB);
    }

    private Znj ZA() {
        boolean bl = Ztbk.Zz || Ztbk.Zg;
        return bl ? this.Zx : null;
    }

    private Zivq Zz(Zivq zivq) {
        return this.ZJ.Zk().filter(zivq::ZY).orElse(zivq);
    }

    private Zvv Ze(Zivq zivq) {
        return new Zvv(this.Zh(zivq), this.Za, this.ZX, 20, System::currentTimeMillis, new Zw2(this.ZY));
    }

    Zs6r Zh(Zivq zivq) {
        return new Zs6r(this.Zs, zivq::Zi5, new Zm4(this.Zu, () -> this.lambda$completionTransport$0(zivq), this.Zz), this.Zi::ZH, this.Zp);
    }

    private String lambda$completionTransport$0(Zivq zivq) {
        return this.Zz(zivq).ZiY();
    }

    private String lambda$create$0(Zivq zivq) {
        return this.Zz(zivq).ZiM();
    }

    private static void lambda$static$0() {
    }
}

