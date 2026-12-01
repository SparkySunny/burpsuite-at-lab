/*
 * Decompiled with CFR 0.152.
 */
package burp;

import burp.Zccc;
import burp.Zcmc;
import burp.Zixf;
import burp.Zj0s;
import burp.Zm_;
import burp.Zrcf;
import burp.Zrqz;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import net.portswigger.Zqx;

@Zccc
public class Zs83 {
    static final Duration Zj;
    static final Duration ZI;
    private final Duration Zw;
    private final Zcmc ZQ;
    private final Zqx Zc;
    private final ConcurrentHashMap<String, List<Zj0s>> Zo;
    private static final String a;

    @Zrcf
    public Zs83(Zm_ zm_, Zcmc zcmc, Zqx zqx) {
        this(Zj, zcmc, zqx);
        zm_.Zi(ZI, ZI, this::Zw);
    }

    Zs83(Duration duration, Zcmc zcmc, Zqx zqx) {
        this.Zw = duration;
        this.ZQ = zcmc;
        this.Zc = zqx;
        this.Zo = new ConcurrentHashMap();
    }

    public String ZH(String string) {
        byte[] byArray = this.Zc.Ze().Zh(33);
        String string2 = Base64.getUrlEncoder().withoutPadding().encodeToString(byArray);
        Instant instant = this.ZQ.ZI();
        int n = Zixf.Zr();
        this.Zo.compute(string, (arg_0, arg_1) -> this.lambda$mint$0(instant, string2, arg_0, arg_1));
        int n2 = n;
        if (n2 != 0) {
            Zrqz.ZU(new int[4]);
        }
        return string2;
    }

    public String Z_(String string) {
        Instant instant = this.ZQ.ZI();
        String[] stringArray = new String[]{null};
        int n = Zixf.Zr();
        this.Zo.compute(string, (arg_0, arg_1) -> this.lambda$mintOrCurrent$0(instant, stringArray, arg_0, arg_1));
        String string2 = stringArray[0];
        if (Zrqz.Zkc() == null) {
            Zixf.Zg(++n);
        }
        return string2;
    }

    public boolean Zb(String string, String string2) {
        if (string2 == null || string2.isBlank()) {
            return false;
        }
        byte[] byArray = string2.getBytes(StandardCharsets.UTF_8);
        Instant instant = this.ZQ.ZI();
        boolean[] blArray = new boolean[]{false};
        this.Zo.computeIfPresent(string, (arg_0, arg_1) -> this.lambda$validate$0(instant, byArray, blArray, arg_0, arg_1));
        return blArray[0];
    }

    void Zw() {
        Instant instant = this.ZQ.ZI();
        Iterator iterator2 = ((ConcurrentHashMap.KeySetView)this.Zo.keySet()).iterator();
        int n = Zixf.Zr();
        while (iterator2.hasNext()) {
            String string = (String)iterator2.next();
            this.Zo.computeIfPresent(string, (arg_0, arg_1) -> Zs83.lambda$purgeExpired$0(instant, arg_0, arg_1));
            if (n == 0) continue;
        }
    }

    private static void Zm(List<Zj0s> list, Instant instant) {
        list.removeIf(arg_0 -> Zs83.lambda$pruneExpired$0(instant, arg_0));
    }

    public String toString() {
        return a + this.Zo.size() + "}";
    }

    private static boolean lambda$pruneExpired$0(Instant instant, Zj0s zj0s) {
        return instant.isAfter(zj0s.Zf5());
    }

    private static List lambda$purgeExpired$0(Instant instant, String string, List list) {
        Zs83.Zm(list, instant);
        return list.isEmpty() ? null : list;
    }

    private List lambda$validate$0(Instant instant, byte[] byArray, boolean[] blArray, String string, List list) {
        Zs83.Zm(list, instant);
        int n = Zixf.Zh();
        for (int i = 0; i < list.size(); ++i) {
            Zj0s zj0s = (Zj0s)list.get(i);
            if (!MessageDigest.isEqual(zj0s.ZfO().getBytes(StandardCharsets.UTF_8), byArray)) continue;
            list.remove(i);
            list.add(new Zj0s(zj0s.ZfO(), instant.plus(this.Zw)));
            blArray[0] = true;
            if (n != 0) break;
            if (n != 0) continue;
        }
        return list.isEmpty() ? null : list;
    }

    private List lambda$mintOrCurrent$0(Instant instant, String[] stringArray, String string, List list) {
        List list2 = list == null ? new ArrayList() : list;
        Zs83.Zm(list2, instant);
        if (!list2.isEmpty()) {
            stringArray[0] = ((Zj0s)list2.get(list2.size() - 1)).ZfO();
            return list2;
        }
        byte[] byArray = this.Zc.Ze().Zh(33);
        String string2 = Base64.getUrlEncoder().withoutPadding().encodeToString(byArray);
        list2.add(new Zj0s(string2, instant.plus(this.Zw)));
        stringArray[0] = string2;
        return list2;
    }

    private List lambda$mint$0(Instant instant, String string, String string2, List list) {
        int n = Zixf.Zh();
        List list2 = list == null ? new ArrayList() : list;
        Zs83.Zm(list2, instant);
        list2.add(new Zj0s(string, instant.plus(this.Zw)));
        while (list2.size() > 128) {
            list2.removeFirst();
            if (n != 0) continue;
        }
        return list2;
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
                char[] cArray3 = "u\u0015yBdo\u0007B\u0005XXEr\fZ\u0013n_Yi\u0006O\u00136".toCharArray();
                int n4 = cArray3.length;
                n3 = 0;
                n2 = 95;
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
                        case 0 -> 126;
                        case 1 -> 63;
                        case 2 -> 84;
                        case 3 -> 115;
                        case 4 -> 117;
                        case 5 -> 95;
                        default -> 54;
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
        Zj = Duration.ofHours(1L);
        ZI = Duration.ofMinutes(30L);
    }
}

