/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zcpg;
import burp.Zcqa;
import burp.agentic.Zde;
import burp.agentic.Zdi;
import burp.agentic.Zdk;
import burp.agentic.Zdl;
import burp.agentic.Zdq;
import burp.agentic.Zdr;
import burp.agentic.Zdz;
import burp.agentic.Zu2;
import burp.agentic.tool.BurpProduct;
import com.google.inject.Zt;
import com.google.inject.Zz;
import com.google.inject.multibindings.Zi;

final class Zd9
extends Zz {
    private final Zcqa ZM;

    Zd9(Zcqa zcqa) {
        this.ZM = zcqa;
    }

    @Override
    protected void configure() {
        this.ZC(new Zdl());
        this.ZC(new Zde());
        this.ZC(new Zdq());
        this.ZC(new Zdz());
        this.ZC(this.ZI());
        this.ZC(new Zdk());
        this.Zb(BurpProduct.class).ZD(this.ZF());
        Zi.Zr(this.Za(), Zcpg.class).Zv().Zi(Zu2.class);
    }

    private BurpProduct ZF() {
        return this.ZM == Zcqa.EXECUTION_MODE_ENTERPRISE_AGENT ? BurpProduct.DAST : BurpProduct.PRO;
    }

    private Zt ZI() {
        return this.ZM == Zcqa.EXECUTION_MODE_ENTERPRISE_AGENT ? new Zdr() : new Zdi();
    }
}

