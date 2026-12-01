/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.agentic.Zc;
import burp.agentic.Zip;
import burp.agentic.Zs1;
import java.util.Base64;

public class Zku
implements Zc {
    private final Zip ZR;
    private static int[] ZD;

    public Zku(Zip zip2) {
        this.ZR = zip2;
    }

    @Override
    public void ZL(String string) {
        int n = string.indexOf(58);
        int[] nArray = Zku.ZV();
        String string2 = n <= 0 ? "" : string.substring(0, n).trim();
        String string3 = n <= 0 ? "" : string.substring(n + 1).trim();
        Zs1 zs1 = Zs1.Zl(string2);
        if (zs1 != null) {
            zs1.Zt(string3);
            switch (zs1.ordinal()) {
                case 0: {
                    this.ZR.ZZ(Base64.getDecoder().decode(string3));
                    if (nArray == null) break;
                }
                case 1: {
                    this.ZR.Zg(string3);
                    if (nArray == null) break;
                }
                case 2: {
                    this.ZR.ZL(Long.parseLong(string3));
                    if (nArray == null) break;
                }
                case 3: {
                    this.ZR.ZV(Base64.getDecoder().decode(string3));
                }
            }
        }
    }

    @Override
    public void Zq() {
        this.ZR.ZD();
    }

    public static void Zz(int[] nArray) {
        ZD = nArray;
    }

    public static int[] ZV() {
        return ZD;
    }

    static {
        if (Zku.ZV() != null) {
            Zku.Zz(new int[5]);
        }
    }
}

