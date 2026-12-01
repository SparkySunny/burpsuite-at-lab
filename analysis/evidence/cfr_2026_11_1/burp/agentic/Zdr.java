/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zivq;
import burp.Ztku;
import burp.Zxy;
import burp.agentic.Zam;
import burp.agentic.Zig;
import burp.agentic.Zp0;
import burp.agentic.Zswj;
import burp.agentic.Zyr;
import com.google.inject.Zd;
import com.google.inject.Zn;
import com.google.inject.Zz;
import com.google.inject.name.Zx;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

class Zdr
extends Zz {
    private static final String a;

    Zdr() {
    }

    @Override
    protected void configure() {
        this.Zb(Zam.class);
        this.Zb(Zp0.class);
    }

    @Zd
    @Zn
    Zig ZQ(Ztku ztku) {
        return new Zswj(Zxy.ZT(Zswj.ZF), () -> Zdr.lambda$gatewayPublicKeys$0(ztku));
    }

    @Zd
    @Zx(value="agenticAiTaskCallbackContextRequired")
    boolean ZK() {
        return true;
    }

    @Zd
    @Zx(value="agenticAiTurnNonceEnforced")
    boolean ZZ() {
        return false;
    }

    @Zd
    @Zx(value="toolboxConnectionReconciler")
    ScheduledExecutorService ZU() {
        return Executors.newSingleThreadScheduledExecutor(Thread.ofVirtual().name(a).factory());
    }

    @Zd
    @Zn
    List<Zyr> ZY(Zp0 zp0) {
        return List.of(zp0);
    }

    private static Optional lambda$gatewayPublicKeys$0(Ztku ztku) {
        return ztku.Zk().map(Zivq::Zie);
    }

    /*
     * Handled impossible loop by duplicating code
     * Enabled aggressive block sorting
     */
    static {
        char[] cArray;
        block12: {
            int n;
            char[] cArray2;
            int n2;
            int n3;
            block11: {
                char[] cArray3 = "{\n\u001dny5\u001e\"\u0006\u001dlu?\u0005{\f\u001dl6(\u0003l\n\u001car6\u0003}".toCharArray();
                int n4 = cArray3.length;
                n3 = 0;
                n2 = 50;
                cArray2 = cArray3;
                n = n4;
                if (n4 <= 1) break block11;
                cArray = cArray2;
                n = n;
                if (n <= n3) break block12;
            }
            do {
                int n5 = n2;
                cArray2 = cArray2;
                char[] cArray4 = cArray2;
                int n6 = n2;
                int n7 = n3;
                while (true) {
                    cArray4[n7] = (char)(cArray4[n7] ^ (n6 ^ (switch (n3 % 7) {
                        case 0 -> 61;
                        case 1 -> 87;
                        case 2 -> 64;
                        case 3 -> 48;
                        case 4 -> 41;
                        case 5 -> 104;
                        default -> 84;
                    })));
                    ++n3;
                    n2 = n5;
                    if (n5 != 0) break;
                    n5 = n2;
                    cArray2 = cArray2;
                    n7 = n2;
                    cArray4 = cArray2;
                    n6 = n2;
                }
                cArray = cArray2;
                n = n;
            } while (n > n3);
        }
        a = new String(cArray).intern();
    }
}

