package burp.agentic;

import java.util.Base64;
import java.util.List;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;

/**
 * AT Lab forged gateway key provider (classpath shadow of burp.agentic.Zr2).
 * Returns OUR Ed25519 public key so the fake cloud can sign handshakes
 * with certs/gateway_ed25519.pem (this repo's certs/ folder).
 * Material signed: "burp-ai-handshake-v1" || ZX(nonce key) || Ns || Sid(UTF-8) || Ts(BE int64)
 */
public class Zr2 implements Zsd {

    private static final String ATLAB_PUB_B64 = "Hz+/W+vgWsDHLMAIE3Cv+RJuw6LMrff0A0CLHw7Lagk=";

    public List<Ed25519PublicKeyParameters> Zl() {
        byte[] raw = Base64.getDecoder().decode(ATLAB_PUB_B64);
        return List.of(new Ed25519PublicKeyParameters(raw, 0));
    }
}
