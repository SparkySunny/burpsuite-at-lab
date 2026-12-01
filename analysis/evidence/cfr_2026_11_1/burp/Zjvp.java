/*
 * Decompiled with CFR 0.152.
 */
package burp;

import burp.Z_3t;
import burp.Z_bs;
import burp.Z_fs;
import burp.Z_z4;
import burp.Zc48;
import burp.Zcdb;
import burp.Zcdh;
import burp.Zcgb;
import burp.Zcni;
import burp.Zcto;
import burp.Zcu6;
import burp.Zd6z;
import burp.Zdh_;
import burp.Zdhc;
import burp.Zdkm;
import burp.Zdsc;
import burp.Zdv0;
import burp.Zgc_;
import burp.Zgd2;
import burp.Zgdi;
import burp.Zgev;
import burp.Zgi7;
import burp.Zgkh;
import burp.Zgnd;
import burp.Ziek;
import burp.Zixf;
import burp.Zj0e;
import burp.Zj74;
import burp.Zjeg;
import burp.Zjjr;
import burp.Zjo5;
import burp.Zjtb;
import burp.Zjxz;
import burp.Zk;
import burp.Zl1;
import burp.Zlc;
import burp.Zm30;
import burp.Zmqe;
import burp.Zmt;
import burp.Zmth;
import burp.Zn1y;
import burp.Zn3o;
import burp.Znb2;
import burp.Znd9;
import burp.Znky;
import burp.Znsf;
import burp.Zo74;
import burp.Zo9a;
import burp.Zol3;
import burp.Zopy;
import burp.Zot3;
import burp.Zr5a;
import burp.Zrcf;
import burp.Zrh2;
import burp.Zrqz;
import burp.Zrtp;
import burp.Zs1q;
import burp.Zs83;
import burp.Zsju;
import burp.Zsmr;
import burp.Zst7;
import burp.Zsub;
import burp.Zsz_;
import burp.Ztbx;
import burp.Ztp7;
import burp.Ztp_;
import burp.Ztpb;
import burp.Ztpu;
import burp.Zu17;
import burp.Zu1o;
import burp.Zu58;
import burp.Zucf;
import burp.Zuhp;
import burp.Zuld;
import burp.Zurk;
import burp.Zuvk;
import burp.Zuzo;
import burp.Zv74;
import burp.Zvck;
import burp.Zve6;
import burp.Zvik;
import burp.Zvji;
import burp.Zvw2;
import burp.Zy3u;
import burp.Zypk;
import burp.Zyu1;
import burp.Zyx8;
import burp.agentic.Zen;
import burp.agentic.Zg1;
import burp.agentic.Zg2;
import burp.agentic.Zkc;
import burp.agentic.Zqu;
import burp.agentic.Zsn;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.net.URI;
import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.swing.SwingUtilities;
import net.portswigger.Zkf;
import net.portswigger.Zwte;
import net.portswigger.browser.Zd7;
import net.portswigger.browser.Ze_;
import net.portswigger.browser.Zi3;
import net.portswigger.browser.Zi4;
import net.portswigger.browser.Zib;
import net.portswigger.browser.Ziy;
import net.portswigger.browser.Zl;
import net.portswigger.browser.Zqt;
import net.portswigger.browser.Zu9;
import net.portswigger.browser.Zux;
import net.portswigger.browser.Zw;
import net.portswigger.browser.Zz1;
import net.portswigger.browser.Zzd;
import net.portswigger.browser.Zzq;
import net.portswigger.browser.Zzz;
import net.portswigger.opentelemetry.utils.OpenTelemetryReporter;

class Zjvp
implements Zdhc {
    private final Zdkm Zp;
    private final Zjjr ZL;
    private final String ZR;
    private final Zdv0 ZI;
    private final Zr5a ZA;
    private final Zyu1 Zv;
    private final Zgi7<Zuzo> ZY;
    private final Zj0e ZK;
    private final Zdh_ Zb;
    private final Zcgb ZT;
    private final Zixf Zo;
    private final Zm30 Zl;
    private final Zs1q Z_;
    private final boolean ZU;
    private final String ZW;
    private final AtomicReference<Zuld> ZE;
    private final Zgi7<Zv74> ZC;
    private Zkc Zf;
    private Zg2 Zh;
    private Zen ZP;
    private static final String[] a;
    private static final String[] b;

    @Zrcf
    public Zjvp(Zdkm zdkm, @Zjxz Zjjr zjjr, @Z_bs(value="internalDomain") String string, @Z_bs(value="burpAi") Zn3o zn3o, Zmth zmth, @Zgkh Zsju zsju, @Zgkh Zgd2 zgd2, @Zgkh Zcto zcto, Zgdi zgdi, Zve6 zve6, Zol3 zol3, Zo9a zo9a, Zsn zsn, Zdv0 zdv0, Zjo5 zjo5, Zr5a zr5a, Zyu1 zyu1, Zgi7<Zuzo> zgi7, Zj0e zj0e, Zdh_ zdh_, Zcgb zcgb, Zot3 zot3, Zs83 zs83, Zixf zixf, Zmqe zmqe, OpenTelemetryReporter openTelemetryReporter, Zdsc zdsc, Zgi7<Zc48> zgi72, Optional<Zrtp> optional, Optional<Zgev> optional2, Zgi7<Zv74> zgi73, Zgi7<Zo74> zgi74, Zu1o zu1o) {
        String string2;
        boolean bl;
        this.ZC = zgi73;
        Zucf zucf = new Zucf(zjo5);
        String[] stringArray = Zopy.Zu();
        try {
            this.Zp = zdkm;
            this.ZL = zjjr;
            this.ZR = string;
            this.ZI = zdv0;
            this.ZA = zr5a;
            this.Zv = zyu1;
            this.ZY = zgi7;
            this.ZK = zj0e;
            this.Zb = zdh_;
            this.ZT = zcgb;
            this.Zo = zixf;
            Zjvp zjvp = this;
            bl = !zcto.Zf();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
        try {
            zjvp.ZU = bl;
            Zjvp zjvp = this;
            string2 = this.ZU ? null : Path.of(zcto.ZH().Zb(), new String[0]).getFileName().toString();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
        zjvp.ZW = string2;
        this.Z_ = Zs1q.Zp(Zjvp.a(633, 29415), Zjvp::lambda$new$0, Zjvp.a(627, 21565).formatted(string, Zjvp.a(639, -29315)));
        this.Zl = new Zm30(Zjvp.a(613, -32216), Zjvp::lambda$new$1);
        this.ZE = new AtomicReference();
        String string3 = Zk.Zc();
        Zgnd zgnd = new Zgnd(zgdi, zsju, (Supplier<String>)zn3o, () -> Zjvp.lambda$new$2(zve6), (Supplier<String>)zot3, zu1o);
        Runnable runnable = () -> this.lambda$new$3(zol3);
        Runnable runnable2 = () -> this.lambda$new$4(zo9a);
        BooleanSupplier booleanSupplier = Zjvp::lambda$new$6;
        Runnable runnable3 = () -> Zjvp.lambda$new$7(zdsc);
        BooleanSupplier booleanSupplier2 = () -> Zjvp.lambda$new$8(zgi74);
        try {
            optional2.ifPresent(arg_0 -> Zjvp.lambda$new$9(zdkm, zixf, openTelemetryReporter, arg_0));
            optional.ifPresent(arg_0 -> Zjvp.lambda$new$10(zdkm, zixf, zgi72, arg_0));
            zdkm.ZH(Zu17::Zb, new Zu17(zixf, booleanSupplier, runnable3, booleanSupplier2, this::lambda$new$12));
            zdkm.ZH(Ztp_::Zv, new Ztp_(Ziek.Zp(), zgd2, zgnd, zmth, zixf));
            zdkm.ZH(Ztpu::Zd, new Ztpu(string3, zgd2, zgnd, zmth, runnable, runnable2, zsn));
            zdkm.ZH(Ztp7::Zl, new Ztp7(string3, zgd2, zgnd, zmth, zixf, zot3, zucf, zmqe, openTelemetryReporter));
            zdkm.ZH(Ztpb::ZA, new Ztpb(string3, zgd2, zgnd, zmth, zs83, zucf, zmqe, zixf, openTelemetryReporter, zsn));
            if (stringArray == null) {
                Zrqz.ZU(new int[3]);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
    }

    @Zrcf
    void Zv(Zkc zkc) {
        this.Zf = zkc;
        zkc.ZL().ZQ(this::lambda$installAttention$0);
        this.Zp.ZH(Zurk::Zr, new Zurk(this.Zo, zkc, this::lambda$installAttention$1));
        zkc.Zl(this::lambda$installAttention$2);
        this.Zp.ZH(Znb2::ZY, new Znb2(this.Zo, zkc));
    }

    @Zrcf
    void ZL(Zg2 zg2, Zen zen, @Zgc_ Zj74 zj74, Zu58 zu58, Zqu zqu) {
        this.Zh = zg2;
        this.ZP = zen;
        Runnable runnable = () -> this.lambda$installSendContext$0(zu58, zg2);
        zj74.ZR(Zy3u.Zj, Zmt.class, Zsub.SYNC, arg_0 -> Zjvp.lambda$installSendContext$1(zen, arg_0));
        zj74.ZR(Zy3u.Zj, Zmt.class, Zsub.ASYNC, arg_0 -> Zjvp.lambda$installSendContext$2(runnable, arg_0));
        this.ZI.Zt(arg_0 -> Zjvp.lambda$installSendContext$3(runnable, arg_0));
        zj74.Zd(Zy3u.Zj, Zvck.class, Zsub.SYNC, () -> Zjvp.lambda$installSendContext$4(zen));
        zj74.ZR(Zy3u.Zj, Znsf.class, Zsub.SYNC, arg_0 -> Zjvp.lambda$installSendContext$5(zen, arg_0));
        zj74.Zd(Zy3u.Zj, Zvck.class, Zsub.ASYNC, () -> this.lambda$installSendContext$6(zqu));
        this.Zp.ZH(Z_fs::Zj, new Z_fs(this.Zo, this::lambda$installSendContext$7, this.ZE::get, zen, zqu));
    }

    @Override
    public Zcni Zo() {
        Zcni zcni;
        try {
            zcni = this.Zf == null ? Zcni.Zi : this.Zf;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
        return zcni;
    }

    private static Path Zn(String string, Zc48 zc48) {
        Path path;
        File file = Zst7.ZI(Zcdb.DATA, zc48.ZrM(), 0, Zjvp.a(608, -27967) + string + Zjvp.a(637, -15319));
        try {
            path = file == null ? null : file.toPath();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
        return path;
    }

    @Override
    public Zuld ZC(String string) {
        try {
            this.Zy();
            String string2 = Zjvp.a(635, -22056).formatted(this.ZR, string);
            String string3 = Zjvp.a(627, 21565).formatted(this.ZR, Zjvp.a(628, 30959));
            Zw zw = this.Zy(string3);
            Zz1 zz1 = zw.ZI().ZK();
            zz1.ZK().ZD(List.of(this.Zo.Zc(this.ZR)));
            Zjvp.Za(zz1, this.ZR);
            Zd7 zd7 = Zjvp.Zr(zz1, string3);
            AtomicReference<Zuld> atomicReference = new AtomicReference<Zuld>();
            Runnable runnable = Zjvp.Zx(zw, zz1, zd7, atomicReference, this.ZR, this::ZK);
            try {
                try {
                    if (this.Zf != null) {
                        this.Zf.ZS();
                    }
                }
                catch (Exception exception) {
                    throw Zjvp.a(exception);
                }
                Zcu6 zcu6 = new Zcu6(zw, zd7, string2, runnable, this.ZI, (String)this.Zb.get(), this.ZW, this.ZU, this::lambda$openPanel$0, this::lambda$openPanel$1, this::lambda$openPanel$2, this::ZH, Zjvp.ZB());
                try {
                    atomicReference.set(zcu6);
                    zcu6.Zy(this.ZK.ZD(zcu6::Zv));
                    zcu6.Zy(this.Zv::Zq);
                    this.ZE.set(zcu6);
                    if (this.Zh != null) {
                        zcu6.Zy(Zjvp.Zm(zcu6.Zz(this.Zh::Zy)));
                    }
                }
                catch (Exception exception) {
                    throw Zjvp.a(exception);
                }
                try {
                    if (this.ZP != null) {
                        zcu6.ZV(arg_0 -> this.lambda$openPanel$3(zcu6, arg_0));
                    }
                }
                catch (Exception exception) {
                    throw Zjvp.a(exception);
                }
                try {
                    zcu6.Zy(() -> this.lambda$openPanel$4(zcu6));
                    if (this.Zf != null) {
                        zcu6.ZV(arg_0 -> this.lambda$openPanel$5(zcu6, arg_0));
                    }
                }
                catch (Exception exception) {
                    throw Zjvp.a(exception);
                }
                return zcu6;
            }
            catch (Exception exception) {
                try {
                    Zwte.ZQ(exception, Zkf.UNEXPECTED);
                    if (this.Zf != null) {
                        this.Zf.Zr();
                    }
                }
                catch (Exception exception2) {
                    throw Zjvp.a(exception2);
                }
                runnable.run();
                zw.ZL();
                Zl1.ZH(null, exception);
                return null;
            }
        }
        catch (IOException | InterruptedException | Zzd | Zzz exception) {
            Zwte.ZQ(exception, Zkf.UNEXPECTED);
            Zl1.ZH(null, exception);
            return null;
        }
    }

    private static Runnable Zm(AutoCloseable autoCloseable) {
        return () -> Zjvp.lambda$closeQuietly$0(autoCloseable);
    }

    private void Zb(String string) {
        block4: {
            Zuld zuld = this.ZE.get();
            try {
                try {
                    if (zuld == null || zuld.Zo()) break block4;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
                zuld.Zw(string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
        }
    }

    private void Zo(String string) {
        block4: {
            Zuld zuld = this.ZE.get();
            try {
                try {
                    if (zuld == null || zuld.Zo()) break block4;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
                zuld.ZS(string);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
        }
    }

    private void ZH() {
        this.ZY.get().Zk(Zn1y.BURP_AI_SIDEBAR_LINK, Zjvp::lambda$openConnectPageFromSidebar$0);
    }

    private void Zy() {
        Zuld zuld = this.ZE.get();
        try {
            if (zuld != null) {
                zuld.ZB();
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
    }

    private Zw Zy(String string) throws Zzz, IOException {
        Zl zl = new Zl().Zv(new Zqt(Zypk.Zb(this.ZL))).Zg(false).ZE().Zd(this.Zp.Zh()).Zm(Zzq.SANDBOX_IF_POSSIBLE).ZN().ZC().Zv(Zjvp.a(615, 26641) + string).Zv(Zjvp.a(629, 23518));
        this.Z_.Zu();
        Path path = this.Zl.Zk();
        try {
            if (path != null) {
                zl.Zv(Zjvp.a(624, -26028) + String.valueOf(path));
            }
        }
        catch (Zzz zzz) {
            throw Zjvp.a(zzz);
        }
        try {
            if (Znd9.Zt()) {
                zl.Zs(Path.of(System.getProperty(Zjvp.a(614, 10785)), Zjvp.a(609, -20921)));
            }
        }
        catch (Zzz zzz) {
            throw Zjvp.a(zzz);
        }
        return Zlc.ZX().ZN().Zn(zl.Zb());
    }

    static void Za(Zz1 zz1, String string) throws Zzd {
        zz1.ZY(string, Path.of(System.getProperty(Zjvp.a(626, -7374)), Zjvp.a(638, -24088)));
    }

    private static Zd7 Zr(Zz1 zz1, String string) throws InterruptedException {
        return zz1.Zu().Zx(Duration.ofSeconds(5L)).orElseGet(() -> Zjvp.lambda$awaitOrCreatePage$0(zz1, string));
    }

    static void ZE(Zux zux, Zux zux2, Zuld zuld, Zw zw) {
        block8: {
            String[] stringArray = Zopy.Zu();
            try {
                if (!zux.equals(zux2)) {
                    return;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
            try {
                block7: {
                    try {
                        if (zuld == null) break block7;
                        zuld.ZB();
                        if (stringArray != null) break block8;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjvp.a(illegalArgumentException);
                    }
                }
                zw.ZL();
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
        }
    }

    private static Runnable Zx(Zw zw, Zz1 zz1, Zd7 zd7, AtomicReference<Zuld> atomicReference, String string, Consumer<String> consumer) {
        ExecutorService executorService = Executors.newSingleThreadExecutor(Zjvp::lambda$registerLifecycleHandlers$0);
        Zuvk zuvk = zz1.ZU(Ziy.ZA, arg_0 -> Zjvp.lambda$registerLifecycleHandlers$1(zd7, atomicReference, zw, arg_0), executorService);
        Zuvk zuvk2 = zz1.ZU(Ziy.Zl, arg_0 -> Zjvp.lambda$registerLifecycleHandlers$3(zd7, atomicReference, zz1, arg_0), executorService);
        Zuvk zuvk3 = zd7.Zs().ZU(Zib.ZU, arg_0 -> Zjvp.lambda$registerLifecycleHandlers$5(string, consumer, arg_0), executorService);
        return () -> Zjvp.lambda$registerLifecycleHandlers$8(zuvk, zuvk2, zuvk3, executorService);
    }

    private void ZK(String string) {
        this.ZC.get().ZE(string);
    }

    static void ZR(String string, String string2, Consumer<String> consumer, Consumer<String> consumer2) {
        block10: {
            String[] stringArray = Zopy.Zu();
            try {
                if (string == null) {
                    return;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
            String string3 = string.trim();
            try {
                try {
                    block9: {
                        try {
                            if (!Zjvp.ZQ(string3, Zjvp.a(625, -21785))) break block9;
                            consumer2.accept(string3);
                            if (stringArray != null) break block10;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw Zjvp.a(illegalArgumentException);
                        }
                    }
                    if (!Zjvp.Zg(string3, string2)) break block10;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
                consumer.accept(string3);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
        }
    }

    private static boolean ZQ(String string, String string2) {
        return Zjvp.Zd(string).map(URI::getHost).filter(string2::equalsIgnoreCase).isPresent();
    }

    private static boolean Zg(String string, String string2) {
        String string3;
        try {
            string3 = string2 == null ? "" : string2.split("/", 2)[0].split(":", 2)[0];
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
        String string4 = string3;
        return Zjvp.Zd(string).map(URI::getHost).filter(arg_0 -> Zjvp.lambda$isExternalHttpUrl$0(string4, arg_0)).isPresent();
    }

    private static Optional<URI> Zd(String string) {
        Optional<URI> optional;
        boolean bl;
        URI uRI;
        block15: {
            block13: {
                try {
                    if (string.isBlank()) {
                        return Optional.empty();
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
                try {
                    uRI = URI.create(string);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    Zwte.ZQ(illegalArgumentException, Zkf.IGNORED);
                    return Optional.empty();
                }
                String string2 = uRI.getScheme();
                try {
                    block14: {
                        try {
                            try {
                                if (string2 == null) break block13;
                                if (string2.equalsIgnoreCase(Zjvp.a(631, -15389))) break block14;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw Zjvp.a(illegalArgumentException);
                            }
                            if (!string2.equalsIgnoreCase(Zjvp.a(610, 8955))) break block13;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw Zjvp.a(illegalArgumentException);
                        }
                    }
                    bl = true;
                    break block15;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
            }
            bl = false;
        }
        boolean bl2 = bl;
        try {
            optional = bl2 ? Optional.of(uRI) : Optional.empty();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
        return optional;
    }

    private static Zcdh ZB() {
        return Zjvp::lambda$burpUi$0;
    }

    private static Zvik lambda$burpUi$0(Runnable runnable) {
        Z_z4 z_z4 = runnable::run;
        Zyx8.ZT(z_z4);
        return () -> Zjvp.lambda$burpUi$1(z_z4);
    }

    private static void lambda$burpUi$1(Z_z4 z_z4) {
        Zyx8.ZE(z_z4);
    }

    private static boolean lambda$isExternalHttpUrl$0(String string, String string2) {
        boolean bl;
        try {
            bl = !string2.equalsIgnoreCase(string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
        return bl;
    }

    private static void lambda$registerLifecycleHandlers$8(Zuvk zuvk, Zuvk zuvk2, Zuvk zuvk3, ExecutorService executorService) {
        zuvk.ZE();
        zuvk2.ZE();
        zuvk3.ZE();
        executorService.shutdown();
    }

    private static void lambda$registerLifecycleHandlers$5(String string, Consumer consumer, Zd6z zd6z) {
        zd6z.ZX().ifPresent(arg_0 -> Zjvp.lambda$registerLifecycleHandlers$6(string, consumer, arg_0));
    }

    private static void lambda$registerLifecycleHandlers$6(String string, Consumer consumer, Zi3 zi3) {
        Zjvp.ZR(zi3.Zwq(), string, Zjvp::lambda$registerLifecycleHandlers$7, consumer);
    }

    private static void lambda$registerLifecycleHandlers$7(String string) {
        Zjtb.Zv(null, string, true);
    }

    private static void lambda$registerLifecycleHandlers$3(Zd7 zd7, AtomicReference atomicReference, Zz1 zz1, Zd6z zd6z) {
        zd6z.ZX().ifPresent(arg_0 -> Zjvp.lambda$registerLifecycleHandlers$4(zd7, atomicReference, zz1, arg_0));
    }

    /*
     * Unable to fully structure code
     */
    private static void lambda$registerLifecycleHandlers$4(Zd7 var0, AtomicReference var1_1, Zz1 var2_2, Ze_ var3_3) {
        block5: {
            var4_4 = Zopy.Zu();
            if (!var3_3.Zq().equals(var0.Zd())) ** GOTO lbl12
            var6_5 = var1_1.get();
            if (var6_5 instanceof Zcu6) {
                var5_6 = (Zcu6)var6_5;
                var3_3.Zb((Consumer<Zd7>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, Zj(net.portswigger.browser.Zd7 ), (Lnet/portswigger/browser/Zd7;)V)((Zcu6)var5_6));
            }
            try {
                if (var4_4 != null) break block5;
lbl12:
                // 2 sources

                var2_2.Zu().ZG(var3_3.Zq());
                var0.Zf();
                break block5;
            }
            catch (IllegalArgumentException v0) {
                throw Zjvp.a(v0);
            }
            {
                catch (Zzd var5_7) {
                    Zwte.ZQ(var5_7, Zkf.COMMON_RUNTIME_FAILURE);
                }
            }
        }
    }

    private static void lambda$registerLifecycleHandlers$1(Zd7 zd7, AtomicReference atomicReference, Zw zw, Zd6z zd6z) {
        zd6z.ZX().ifPresent(arg_0 -> Zjvp.lambda$registerLifecycleHandlers$2(zd7, atomicReference, zw, arg_0));
    }

    private static void lambda$registerLifecycleHandlers$2(Zd7 zd7, AtomicReference atomicReference, Zw zw, Zi4 zi4) {
        Zjvp.ZE(zi4.ZZ().Zd(), zd7.Zd(), (Zuld)atomicReference.get(), zw);
    }

    private static Thread lambda$registerLifecycleHandlers$0(Runnable runnable) {
        Thread thread2 = new Thread(runnable, Zjvp.a(634, 388));
        thread2.setDaemon(true);
        return thread2;
    }

    private static Zd7 lambda$awaitOrCreatePage$0(Zz1 zz1, String string) {
        try {
            return zz1.Zu().Zt(string, new Zu9[0]);
        }
        catch (Zzd zzd) {
            Zwte.ZQ(zzd, Zkf.UNEXPECTED);
            throw new RuntimeException(Zjvp.a(636, -12458), zzd);
        }
    }

    private static void lambda$openConnectPageFromSidebar$0() {
    }

    private static void lambda$closeQuietly$0(AutoCloseable autoCloseable) {
        try {
            autoCloseable.close();
        }
        catch (Exception exception) {
            Zwte.ZQ(exception, Zkf.COMMON_RUNTIME_FAILURE);
        }
    }

    private void lambda$openPanel$5(Zcu6 zcu6, Boolean bl) {
        block4: {
            try {
                try {
                    if (this.ZE.get() != zcu6 || zcu6.Zo()) break block4;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
                this.Zf.ZW(bl);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
        }
    }

    private void lambda$openPanel$4(Zcu6 zcu6) {
        block7: {
            block8: {
                try {
                    try {
                        if (!this.ZE.compareAndSet(zcu6, null)) break block7;
                        if (this.Zf == null) break block8;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjvp.a(illegalArgumentException);
                    }
                    this.Zf.Zr();
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
            }
            try {
                if (this.ZP != null) {
                    this.ZP.Zp();
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
        }
    }

    private void lambda$openPanel$3(Zcu6 zcu6, Boolean bl) {
        block4: {
            try {
                try {
                    if (this.ZE.get() != zcu6 || zcu6.Zo()) break block4;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
                this.ZP.ZM(bl);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
        }
    }

    private void lambda$openPanel$2(String string) {
        this.Zv.ZE(string, this::Zb, this::Zo);
    }

    private String lambda$openPanel$1() {
        return this.ZA.Zf().orElse(null);
    }

    private String lambda$openPanel$0() {
        return this.ZT.ZJ().Zo;
    }

    private String lambda$installSendContext$7() {
        return this.ZI.ZJ().orElse(null);
    }

    private void lambda$installSendContext$6(Zqu zqu) {
        try {
            this.Zy();
            if (zqu != null) {
                zqu.Zx();
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
    }

    private static void lambda$installSendContext$5(Zen zen, Znsf znsf) {
        try {
            if (!znsf.ZUc()) {
                zen.ZW(Ztbx.CLOSED);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
    }

    private static void lambda$installSendContext$4(Zen zen) {
        zen.ZW(Ztbx.CLOSED);
    }

    private static void lambda$installSendContext$3(Runnable runnable, String string) {
        runnable.run();
    }

    private static void lambda$installSendContext$2(Runnable runnable, Zmt zmt) {
        runnable.run();
    }

    private static void lambda$installSendContext$1(Zen zen, Zmt zmt) {
        try {
            if (!zmt.Zem()) {
                zen.ZW(Ztbx.CLOSED);
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
    }

    private void lambda$installSendContext$0(Zu58 zu58, Zg2 zg2) {
        block8: {
            boolean bl;
            Zg2 zg22;
            block10: {
                block9: {
                    Zuld zuld = this.ZE.get();
                    try {
                        try {
                            try {
                                try {
                                    if (!zu58.Zk()) break block8;
                                    zg22 = zg2;
                                    if (zuld == null) break block9;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw Zjvp.a(illegalArgumentException);
                                }
                                if (zuld.Zo()) break block9;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw Zjvp.a(illegalArgumentException);
                            }
                            if (zuld.Zw()) break block9;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw Zjvp.a(illegalArgumentException);
                        }
                        bl = true;
                        break block10;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjvp.a(illegalArgumentException);
                    }
                }
                bl = false;
            }
            zg22.Zn(bl);
        }
    }

    private void lambda$installAttention$2(Zvw2 zvw2, Zuhp zuhp) {
        block6: {
            Zuld zuld = this.ZE.get();
            try {
                try {
                    try {
                        if (zuld == null || zuld.Zo()) break block6;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjvp.a(illegalArgumentException);
                    }
                    if (zuld.Zw()) break block6;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
                zuld.ZL(zvw2, zuhp);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
        }
    }

    private boolean lambda$installAttention$1() {
        boolean bl;
        block9: {
            block8: {
                Zuld zuld = this.ZE.get();
                try {
                    try {
                        try {
                            try {
                                if (zuld == null || zuld.Zo()) break block8;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw Zjvp.a(illegalArgumentException);
                            }
                            if (zuld.Zw()) break block8;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw Zjvp.a(illegalArgumentException);
                        }
                        if (!this.ZI.ZJ().isPresent()) break block8;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjvp.a(illegalArgumentException);
                    }
                    bl = true;
                    break block9;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
            }
            bl = false;
        }
        return bl;
    }

    private void lambda$installAttention$0(Zg1 zg1) {
        block6: {
            Zuld zuld = this.ZE.get();
            try {
                try {
                    try {
                        if (zuld == null || zuld.Zo()) break block6;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw Zjvp.a(illegalArgumentException);
                    }
                    if (zuld.Zw()) break block6;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw Zjvp.a(illegalArgumentException);
                }
                zuld.Zs(zg1.requestId(), zg1.lifecycleId(), zg1.id());
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw Zjvp.a(illegalArgumentException);
            }
        }
    }

    private UUID lambda$new$12() {
        UUID uUID;
        try {
            uUID = this.ZP == null ? null : this.ZP.ZR();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
        return uUID;
    }

    private static void lambda$new$10(Zdkm zdkm, Zixf zixf, Zgi7 zgi7, Zrtp zrtp) {
        zdkm.ZH(Zsz_::Ze, new Zsz_(zixf, zrtp, arg_0 -> Zjvp.lambda$new$11(zgi7, arg_0)));
    }

    private static Path lambda$new$11(Zgi7 zgi7, String string) {
        return Zjvp.Zn(string, (Zc48)zgi7.get());
    }

    private static void lambda$new$9(Zdkm zdkm, Zixf zixf, OpenTelemetryReporter openTelemetryReporter, Zgev zgev) {
        zdkm.ZH(Zvji::ZQ, new Zvji(zixf, zgev, openTelemetryReporter.meter()));
    }

    private static boolean lambda$new$8(Zgi7 zgi7) {
        return ((Zo74)zgi7.get()).Zh(Zjvp.a(611, -29775), new Zjeg(List.of()));
    }

    private static void lambda$new$7(Zdsc zdsc) {
        Zrh2 zrh2 = zdsc.Zc();
        zrh2.Zw(Znky.UPDATES_PATH);
        zrh2.setVisible(true);
    }

    private static boolean lambda$new$6() {
        boolean bl;
        try {
            bl = Zsmr.Zi() == Zsmr.INSTALLER;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw Zjvp.a(illegalArgumentException);
        }
        return bl;
    }

    private void lambda$new$4(Zo9a zo9a) {
        this.Zy();
        SwingUtilities.invokeLater(() -> Zjvp.lambda$new$5(zo9a));
    }

    private static void lambda$new$5(Zo9a zo9a) {
        zo9a.Zz(null);
    }

    private void lambda$new$3(Zol3 zol3) {
        this.Zy();
        zol3.ZU();
        zol3.ZI();
    }

    private static Optional lambda$new$2(Zve6 zve6) {
        return zve6.Ze(Z_3t.Zc());
    }

    private static URL lambda$new$1() {
        return Zjvp.class.getResource(Zjvp.a(630, -4112));
    }

    private static URL lambda$new$0() {
        return Zjvp.class.getClassLoader().getResource(Zjvp.a(632, 10014));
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
                var5 = new String[23];
                var3_1 = 0;
                var2_2 = "}<cm\t\u009c`N\u008f\u00b0\u00ff\t\u0011\u0006A\u00cfj\u00cd\u00da\u0083\u0086\t\u00c1S\u00b9\u00a1\u00dd_\u00dcv\u0080\u000e\u0091\u008d\u0017*\u0014Yi$DN\u0003GaD\u0004\u00a9\u0093\u00f9\u0098\u001e[A\u0019\u0007 \u00e8\u00e7\u0097\u009fSu\u009fa`\u00be\u00bfa\u00986\u000b~.\u00c23*\u00a6n6\u0003\u0093\u0015\u0085@\u0095\u0093Dnc\u00c2\u0005\u0095)\u00d9m\u00d5\u0014o'&]\u009b\u00c8\u0018\u009b\";\u00f2\u0004y\u00cb>\u00ce\u00ce\u0012\u00a7c\u0011\u00af\u0096G)\u0001&%i\u0096f\u000b\u00be\u00b7\u001b\u001c\u0006\u00b2\u0081\u008b\u00b3\bx\u0017<\u00c2\"\u0093\u009c%\u00c4\u00b4X. \u0091\u0098N\u00a4\u00a6\u00ea\u00951bYD{\u0007|\u0090*\u00d9\u00fcd\u00fc'\u001a\u00bc\u00d1Q\u00f7\u00baU<\u00ec\u00bc\u00ad\u009dU\u0000\u0011Q\u00c1\u00f6\u00e7)\u0006\u00a8\u00a6c\u00a5\u00d6(\u00a9\u00af\u00f5i\u0095y.S\u0010\u001fB\u00f9\u0018QwbX/,\u00ae\u0094b\u009b\u0087\r\u00d1D\u00f9<\u008d|X\u008c\u000e<\u00f3\u00cc\t]\u00f9\u00cd\u00b3\u00e9\u00da\u00ae\u008f\u00d1\u000e\u008az\u00c3[\u00b7#w\u0097\u00afdS\u00cf\u008ep\u001d\u00f0*$\u0004\u0000e\u00fa\u0002.GD\u001b\u0082-\u00df\u00b7\u00fc=l\u0086\u00d5\u0013|\u00d0\u0006\u00f3\u00e5t\u00a6\u0015~\u00c1\u00f5H\u008d\u00af{l\u00f0\u001a\u00d3k\u0096\u00e8j\u00e1\u00d1\u0017n~\u00b1\u0005\u00ca\u00f9\u0095\u00d5\u009e\u000f\u00b1\u000f\u00b7*\u000e2\u00b2S\u0080\u00c8\u00b6\u00a8.N\u0084\u0007\u0080\u009c\u0089\u00f9e\u00b8\u0082\u00067\u0018\u00d2\u009b\u00c2P";
                var4_3 = "}<cm\t\u009c`N\u008f\u00b0\u00ff\t\u0011\u0006A\u00cfj\u00cd\u00da\u0083\u0086\t\u00c1S\u00b9\u00a1\u00dd_\u00dcv\u0080\u000e\u0091\u008d\u0017*\u0014Yi$DN\u0003GaD\u0004\u00a9\u0093\u00f9\u0098\u001e[A\u0019\u0007 \u00e8\u00e7\u0097\u009fSu\u009fa`\u00be\u00bfa\u00986\u000b~.\u00c23*\u00a6n6\u0003\u0093\u0015\u0085@\u0095\u0093Dnc\u00c2\u0005\u0095)\u00d9m\u00d5\u0014o'&]\u009b\u00c8\u0018\u009b\";\u00f2\u0004y\u00cb>\u00ce\u00ce\u0012\u00a7c\u0011\u00af\u0096G)\u0001&%i\u0096f\u000b\u00be\u00b7\u001b\u001c\u0006\u00b2\u0081\u008b\u00b3\bx\u0017<\u00c2\"\u0093\u009c%\u00c4\u00b4X. \u0091\u0098N\u00a4\u00a6\u00ea\u00951bYD{\u0007|\u0090*\u00d9\u00fcd\u00fc'\u001a\u00bc\u00d1Q\u00f7\u00baU<\u00ec\u00bc\u00ad\u009dU\u0000\u0011Q\u00c1\u00f6\u00e7)\u0006\u00a8\u00a6c\u00a5\u00d6(\u00a9\u00af\u00f5i\u0095y.S\u0010\u001fB\u00f9\u0018QwbX/,\u00ae\u0094b\u009b\u0087\r\u00d1D\u00f9<\u008d|X\u008c\u000e<\u00f3\u00cc\t]\u00f9\u00cd\u00b3\u00e9\u00da\u00ae\u008f\u00d1\u000e\u008az\u00c3[\u00b7#w\u0097\u00afdS\u00cf\u008ep\u001d\u00f0*$\u0004\u0000e\u00fa\u0002.GD\u001b\u0082-\u00df\u00b7\u00fc=l\u0086\u00d5\u0013|\u00d0\u0006\u00f3\u00e5t\u00a6\u0015~\u00c1\u00f5H\u008d\u00af{l\u00f0\u001a\u00d3k\u0096\u00e8j\u00e1\u00d1\u0017n~\u00b1\u0005\u00ca\u00f9\u0095\u00d5\u009e\u000f\u00b1\u000f\u00b7*\u000e2\u00b2S\u0080\u00c8\u00b6\u00a8.N\u0084\u0007\u0080\u009c\u0089\u00f9e\u00b8\u0082\u00067\u0018\u00d2\u009b\u00c2P".length();
                var1_4 = 11;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 65;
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
                    var2_2 = "\u00f3\u00b5\u0098\u0090J<\u00b4\u00b50\u0087\u0086\u009b\u00cd\u0090\u001e]\u00e0\u00b3Y\u001fIj\u00c9D\u00f2d\u00c1)\u00c1\u00dd\u00e1g9\u009cUA\u008fOm\u00f1\u0007\u007fhK2";
                    var4_3 = "\u00f3\u00b5\u0098\u0090J<\u00b4\u00b50\u0087\u0086\u009b\u00cd\u0090\u001e]\u00e0\u00b3Y\u001fIj\u00c9D\u00f2d\u00c1)\u00c1\u00dd\u00e1g9\u009cUA\u008fOm\u00f1\u0007\u007fhK2".length();
                    var1_4 = 14;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 74;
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
                            v15 = 86;
                            break;
                        }
                        case 1: {
                            v15 = 16;
                            break;
                        }
                        case 2: {
                            v15 = 126;
                            break;
                        }
                        case 3: {
                            v15 = 11;
                            break;
                        }
                        case 4: {
                            v15 = 3;
                            break;
                        }
                        case 5: {
                            v15 = 104;
                            break;
                        }
                        default: {
                            v15 = 26;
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
        Zjvp.a = var5;
        Zjvp.b = new String[23];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x273) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 91;
                case 1 -> 72;
                case 2 -> 107;
                case 3 -> 223;
                case 4 -> 196;
                case 5 -> 214;
                case 6 -> 191;
                case 7 -> 89;
                case 8 -> 149;
                case 9 -> 15;
                case 10 -> 99;
                case 11 -> 57;
                case 12 -> 21;
                case 13 -> 159;
                case 14 -> 217;
                case 15 -> 69;
                case 16 -> 204;
                case 17 -> 154;
                case 18 -> 3;
                case 19 -> 42;
                case 20 -> 174;
                case 21 -> 235;
                case 22 -> 170;
                case 23 -> 208;
                case 24 -> 183;
                case 25 -> 1;
                case 26 -> 116;
                case 27 -> 172;
                case 28 -> 185;
                case 29 -> 155;
                case 30 -> 10;
                case 31 -> 241;
                case 32 -> 4;
                case 33 -> 165;
                case 34 -> 213;
                case 35 -> 101;
                case 36 -> 64;
                case 37 -> 209;
                case 38 -> 135;
                case 39 -> 123;
                case 40 -> 88;
                case 41 -> 153;
                case 42 -> 238;
                case 43 -> 27;
                case 44 -> 18;
                case 45 -> 201;
                case 46 -> 53;
                case 47 -> 49;
                case 48 -> 222;
                case 49 -> 81;
                case 50 -> 9;
                case 51 -> 104;
                case 52 -> 205;
                case 53 -> 207;
                case 54 -> 228;
                case 55 -> 86;
                case 56 -> 249;
                case 57 -> 150;
                case 58 -> 87;
                case 59 -> 84;
                case 60 -> 187;
                case 61 -> 75;
                case 62 -> 26;
                case 63 -> 65;
                case 64 -> 231;
                case 65 -> 186;
                case 66 -> 203;
                case 67 -> 195;
                case 68 -> 16;
                case 69 -> 43;
                case 70 -> 20;
                case 71 -> 39;
                case 72 -> 17;
                case 73 -> 166;
                case 74 -> 218;
                case 75 -> 5;
                case 76 -> 141;
                case 77 -> 122;
                case 78 -> 85;
                case 79 -> 197;
                case 80 -> 216;
                case 81 -> 221;
                case 82 -> 50;
                case 83 -> 142;
                case 84 -> 92;
                case 85 -> 240;
                case 86 -> 32;
                case 87 -> 58;
                case 88 -> 189;
                case 89 -> 35;
                case 90 -> 67;
                case 91 -> 152;
                case 92 -> 118;
                case 93 -> 105;
                case 94 -> 77;
                case 95 -> 151;
                case 96 -> 79;
                case 97 -> 144;
                case 98 -> 34;
                case 99 -> 227;
                case 100 -> 251;
                case 101 -> 112;
                case 102 -> 73;
                case 103 -> 188;
                case 104 -> 93;
                case 105 -> 171;
                case 106 -> 59;
                case 107 -> 190;
                case 108 -> 215;
                case 109 -> 148;
                case 110 -> 130;
                case 111 -> 2;
                case 112 -> 178;
                case 113 -> 114;
                case 114 -> 139;
                case 115 -> 46;
                case 116 -> 232;
                case 117 -> 248;
                case 118 -> 199;
                case 119 -> 12;
                case 120 -> 126;
                case 121 -> 255;
                case 122 -> 117;
                case 123 -> 6;
                case 124 -> 134;
                case 125 -> 247;
                case 126 -> 38;
                case 127 -> 245;
                case 128 -> 111;
                case 129 -> 22;
                case 130 -> 253;
                case 131 -> 78;
                case 132 -> 211;
                case 133 -> 63;
                case 134 -> 169;
                case 135 -> 121;
                case 136 -> 212;
                case 137 -> 110;
                case 138 -> 252;
                case 139 -> 128;
                case 140 -> 76;
                case 141 -> 242;
                case 142 -> 133;
                case 143 -> 175;
                case 144 -> 176;
                case 145 -> 62;
                case 146 -> 31;
                case 147 -> 8;
                case 148 -> 37;
                case 149 -> 244;
                case 150 -> 52;
                case 151 -> 237;
                case 152 -> 124;
                case 153 -> 127;
                case 154 -> 7;
                case 155 -> 68;
                case 156 -> 210;
                case 157 -> 108;
                case 158 -> 226;
                case 159 -> 74;
                case 160 -> 180;
                case 161 -> 19;
                case 162 -> 229;
                case 163 -> 140;
                case 164 -> 14;
                case 165 -> 129;
                case 166 -> 131;
                case 167 -> 147;
                case 168 -> 138;
                case 169 -> 23;
                case 170 -> 103;
                case 171 -> 224;
                case 172 -> 125;
                case 173 -> 56;
                case 174 -> 157;
                case 175 -> 234;
                case 176 -> 119;
                case 177 -> 161;
                case 178 -> 30;
                case 179 -> 179;
                case 180 -> 193;
                case 181 -> 11;
                case 182 -> 36;
                case 183 -> 33;
                case 184 -> 168;
                case 185 -> 98;
                case 186 -> 83;
                case 187 -> 80;
                case 188 -> 47;
                case 189 -> 236;
                case 190 -> 13;
                case 191 -> 200;
                case 192 -> 0;
                case 193 -> 113;
                case 194 -> 194;
                case 195 -> 120;
                case 196 -> 164;
                case 197 -> 177;
                case 198 -> 163;
                case 199 -> 41;
                case 200 -> 115;
                case 201 -> 90;
                case 202 -> 219;
                case 203 -> 145;
                case 204 -> 239;
                case 205 -> 28;
                case 206 -> 233;
                case 207 -> 162;
                case 208 -> 173;
                case 209 -> 225;
                case 210 -> 45;
                case 211 -> 97;
                case 212 -> 24;
                case 213 -> 136;
                case 214 -> 51;
                case 215 -> 61;
                case 216 -> 29;
                case 217 -> 95;
                case 218 -> 96;
                case 219 -> 40;
                case 220 -> 48;
                case 221 -> 70;
                case 222 -> 243;
                case 223 -> 94;
                case 224 -> 106;
                case 225 -> 55;
                case 226 -> 132;
                case 227 -> 246;
                case 228 -> 60;
                case 229 -> 184;
                case 230 -> 202;
                case 231 -> 181;
                case 232 -> 25;
                case 233 -> 109;
                case 234 -> 66;
                case 235 -> 102;
                case 236 -> 100;
                case 237 -> 44;
                case 238 -> 206;
                case 239 -> 156;
                case 240 -> 146;
                case 241 -> 82;
                case 242 -> 160;
                case 243 -> 54;
                case 244 -> 230;
                case 245 -> 167;
                case 246 -> 192;
                case 247 -> 182;
                case 248 -> 158;
                case 249 -> 137;
                case 250 -> 71;
                case 251 -> 220;
                case 252 -> 198;
                case 253 -> 254;
                case 254 -> 250;
                default -> 143;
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
            Zjvp.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

