/*
 * Decompiled with CFR 0.152.
 */
package burp;

import burp.Zgi7;
import burp.Zjqm;

public class Zox7
implements Zgi7<Zjqm> {
    private static final String a;

    public Zjqm Zq() {
        return new Zjqm(a);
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
                char[] cArray3 = "vud\u0002cL`1`y\\`\u0019=jrg\u001bw\u0011*l/~\u0017d".toCharArray();
                int n4 = cArray3.length;
                n3 = 0;
                n2 = 42;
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
                        case 0 -> 52;
                        case 1 -> 43;
                        case 2 -> 58;
                        case 3 -> 88;
                        case 4 -> 58;
                        case 5 -> 92;
                        default -> 101;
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

