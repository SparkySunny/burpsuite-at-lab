/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zrqz;
import burp.agentic.Zku;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

class Zsq {
    private static final byte[] Zo;

    Zsq() {
    }

    byte[] ZT(byte[] byArray, byte[] byArray2, String string, long l) {
        byte[] byArray3 = string.getBytes(StandardCharsets.UTF_8);
        ByteBuffer byteBuffer = ByteBuffer.allocate(Zo.length + byArray.length + byArray2.length + byArray3.length + 8);
        int[] nArray = Zku.ZV();
        byteBuffer.put(Zo);
        byteBuffer.put(byArray);
        byteBuffer.put(byArray2);
        byteBuffer.put(byArray3);
        byteBuffer.putLong(l);
        byte[] byArray4 = byteBuffer.array();
        if (nArray != null) {
            Zrqz.ZU(new int[3]);
        }
        return byArray4;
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
                char[] cArray3 = "t4ieM~i;)z{\u0004lhw*~8\u0016.".toCharArray();
                int n4 = cArray3.length;
                n3 = 0;
                n2 = 53;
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
                        case 0 -> 35;
                        case 1 -> 116;
                        case 2 -> 46;
                        case 3 -> 32;
                        case 4 -> 85;
                        case 5 -> 42;
                        default -> 53;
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
        String string = new String(cArray).intern();
        Zo = string.getBytes(StandardCharsets.UTF_8);
    }
}

