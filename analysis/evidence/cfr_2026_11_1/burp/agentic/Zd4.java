/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zccc;
import burp.Zrcf;
import burp.agentic.Zig;
import burp.agentic.Zku;
import burp.agentic.Zpu;
import java.util.Arrays;
import java.util.List;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;

@Zccc
public class Zd4 {
    private final Zig ZU;
    private final Zpu Ze;
    private volatile Ed25519PublicKeyParameters ZB;

    @Zrcf
    Zd4(Zig zig, Zpu zpu) {
        this.ZU = zig;
        this.Ze = zpu;
    }

    boolean Zq(byte[] byArray, byte[] byArray2) {
        List<Ed25519PublicKeyParameters> list = this.ZU.Zj();
        Ed25519PublicKeyParameters ed25519PublicKeyParameters = this.ZB;
        int[] nArray = Zku.ZV();
        if (ed25519PublicKeyParameters != null && Zd4.Zf(ed25519PublicKeyParameters, list) && this.Ze.Zb(ed25519PublicKeyParameters, byArray, byArray2)) {
            return true;
        }
        for (Ed25519PublicKeyParameters ed25519PublicKeyParameters2 : list) {
            if (ed25519PublicKeyParameters2 != ed25519PublicKeyParameters && this.Ze.Zb(ed25519PublicKeyParameters2, byArray, byArray2)) {
                this.ZB = ed25519PublicKeyParameters2;
                return true;
            }
            if (nArray == null) continue;
        }
        this.ZB = null;
        return false;
    }

    private static boolean Zf(Ed25519PublicKeyParameters ed25519PublicKeyParameters, List<Ed25519PublicKeyParameters> list) {
        return list.stream().anyMatch(arg_0 -> Zd4.lambda$isPinned$0(ed25519PublicKeyParameters, arg_0));
    }

    private static boolean lambda$isPinned$0(Ed25519PublicKeyParameters ed25519PublicKeyParameters, Ed25519PublicKeyParameters ed25519PublicKeyParameters2) {
        return Arrays.equals(ed25519PublicKeyParameters2.getEncoded(), ed25519PublicKeyParameters.getEncoded());
    }
}

