/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zrqz;
import burp.agentic.Z_7;
import burp.agentic.Zao;
import burp.agentic.Zb;
import burp.agentic.Zjk;
import burp.agentic.Zma;
import burp.agentic.Zo0;
import burp.agentic.Zo3;
import burp.agentic.Zr3;
import burp.agentic.Zs4;
import burp.agentic.Zuw;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

public final class Zvv {
    private final ReentrantLock ZO;
    private final Zr3 Zq;
    private final int ZF;
    private final LongSupplier Zi;
    private final Zs4 Zu;
    private final Zma ZK;
    private final Zao Zj;
    private final Z_7 ZN;

    public Zvv(Zr3 zr3, Zs4 zs4, Zo0 zo0, int n, LongSupplier longSupplier, Zo3 zo3) {
        int n2 = Zb.ZNg();
        this.ZO = new ReentrantLock();
        int n3 = n2;
        this.Zq = zr3;
        this.Zu = zs4;
        this.ZF = n;
        this.Zi = longSupplier;
        this.ZK = new Zma(zs4);
        this.Zj = new Zao(zr3, zs4, n, zo3, this.ZK);
        this.ZN = new Z_7(zr3, zs4, zo0, this.ZK);
        if (n3 != 0) {
            Zrqz.ZU(new int[4]);
        }
    }

    public void ZC() {
        this.Zs(this::lambda$drainPending$0);
    }

    public void Zi() {
        this.Zs(this::lambda$drainPendingEvents$0);
    }

    public int Zw() {
        return this.ZQ(this::lambda$pendingCount$0);
    }

    public void Zc() {
        this.Zs(this::lambda$giveUpPending$0);
    }

    private void Zs(Runnable runnable) {
        this.ZQ(() -> Zvv.lambda$runWithDrainLock$0(runnable));
    }

    private <T> T ZQ(Supplier<T> supplier) {
        this.ZO.lock();
        try {
            T t = supplier.get();
            return t;
        }
        finally {
            this.ZO.unlock();
        }
    }

    private void ZI(Zuw zuw) {
        if (zuw.Zbi() || zuw.ZbS() || zuw.Zb_() > this.Zi.getAsLong()) {
            return;
        }
        if (zuw.Zbk() >= this.ZF) {
            zuw.ZP(true);
            return;
        }
        zuw.Zl(zuw.Zbk() + 1);
        if (!zuw.Zbr() && !this.Za(zuw)) {
            return;
        }
        this.ZO(zuw);
    }

    private boolean Za(Zuw zuw) {
        Zb zb = this.Zq.ZQ(zuw.Zbu(), this.ZK.ZP(zuw.ZbI(), zuw.Zbu()));
        if (zb.ZN()) {
            zuw.ZZ(true);
            return true;
        }
        if (zb.ZNT()) {
            zuw.ZP(true);
        }
        return false;
    }

    private void ZO(Zuw zuw) {
        block5: {
            Zb zb;
            block7: {
                int n;
                block6: {
                    block4: {
                        zb = this.Zq.Zz(zuw.Zbu(), zuw.ZbI(), this.ZK.ZR(zuw));
                        n = Zb.ZNg();
                        if (!zb.ZN()) break block4;
                        zuw.ZE(true);
                        zuw.Zv(0L);
                        if (n == 0) break block5;
                    }
                    if (!zb.ZNT()) break block6;
                    zuw.ZP(true);
                    if (n == 0) break block5;
                }
                if (!zb.ZNo()) break block7;
                zuw.ZP(true);
                zuw.ZE(false);
                if (n == 0) break block5;
            }
            if (zb.ZNn().isPresent()) {
                zuw.Zv(Zvv.Zt(this.Zi.getAsLong(), zb.ZNn().getAsLong()));
            }
        }
    }

    private static long Zt(long l, long l2) {
        long l3 = l2 > 9223372036854775L ? Long.MAX_VALUE : l2 * 1000L;
        return l3 == Long.MAX_VALUE || l > Long.MAX_VALUE - l3 ? Long.MAX_VALUE : l + l3;
    }

    private static Object lambda$runWithDrainLock$0(Runnable runnable) {
        runnable.run();
        return null;
    }

    private void lambda$giveUpPending$0() {
        this.Zu.Zb().forEach(Zvv::lambda$giveUpPending$1);
        this.Zu.ZY().forEach(Zvv::lambda$giveUpPending$2);
    }

    private static void lambda$giveUpPending$2(Zjk zjk) {
        zjk.Zb(true);
    }

    private static void lambda$giveUpPending$1(Zuw zuw) {
        zuw.ZP(true);
    }

    private Integer lambda$pendingCount$0() {
        return this.Zu.Zb().size() + this.Zu.ZY().size();
    }

    private void lambda$drainPendingEvents$0() {
        this.Zj.ZA();
        this.ZN.Zs();
    }

    private void lambda$drainPending$0() {
        Iterator<Zuw> iterator2 = this.Zu.Zb().iterator();
        int n = Zb.ZNg();
        while (iterator2.hasNext()) {
            Zuw zuw = iterator2.next();
            this.ZI(zuw);
            if (n == 0) continue;
        }
    }
}

