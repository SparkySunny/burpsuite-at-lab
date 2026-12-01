package burp.agentic;

import java.util.Base64;
import java.util.List;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;

/**
 * AT Lab forged gateway key provider (classpath shadow of burp.agentic.Zhs,
 * Burp Suite Professional 2026.11.1). Returns OUR Ed25519 public key so the
 * fake cloud can sign handshakes with certs/gateway_ed25519.pem.
 *
 * Original role (2026.11.1): the hardcoded gateway Ed25519 public-key
 * provider for a normal Burp Pro install. Installed via Guice: Zd9.ZI()
 * returns new Zdi() for Pro (new Zdr()/Zswj only for ENTERPRISE_AGENT DAST
 * mode), and Zdi.Zb() binds `new Zhs()` as the Zig provider. The SSE
 * handshake chain Zvi -> Zip -> Zd4(Zig, Zpu) verifies the gateway's
 * X-Burp-Auth-Sig header against Zj()'s keys.
 *
 * The original trusts a 4-key rotation set stored as SPKI base64 strings
 * (44 bytes = 12-byte DER prefix + 32-byte raw key, parsed at offset 12).
 * This shadow bypasses the string layer and builds the parameters object
 * from our 32-byte raw key at offset 0 - Zd4/Zpu only consume the objects.
 */
public class Zhs implements Zig {

    private static final String ATLAB_PUB_B64 = "Hz+/W+vgWsDHLMAIE3Cv+RJuw6LMrff0A0CLHw7Lagk=";

    public List<Ed25519PublicKeyParameters> Zj() {
        byte[] raw = Base64.getDecoder().decode(ATLAB_PUB_B64);
        return List.of(new Ed25519PublicKeyParameters(raw, 0));
    }
}
