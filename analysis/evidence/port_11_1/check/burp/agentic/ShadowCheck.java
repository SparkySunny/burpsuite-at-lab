package burp.agentic;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.signers.Ed25519Signer;

/**
 * Port evidence for the 2026.11.1 Zhs shadow: offline proof that the patched
 * classpath (patch/ before the jar) makes the NEW handshake verifier chain
 * accept OUR gateway key. Runs entirely offline - no Burp, no cloud.
 *
 * Usage: java burp.agentic.ShadowCheck <base64 of the 32-byte seed of
 * certs/gateway_ed25519.pem>. Signs a test material with the seed and asks
 * the real Zd4(Zig, Zpu) from the jar to verify it through the shadowed Zhs.
 */
public class ShadowCheck {
    public static void main(String[] args) throws Exception {
        byte[] seed = Base64.getDecoder().decode(args[0]);
        Ed25519PrivateKeyParameters priv = new Ed25519PrivateKeyParameters(seed, 0);
        byte[] material = "burp-ai-handshake-v1-check".getBytes(StandardCharsets.UTF_8);
        Ed25519Signer s = new Ed25519Signer();
        s.init(true, priv);
        s.update(material, 0, material.length);
        byte[] sig = s.generateSignature();

        Zhs provider = new Zhs();
        System.out.println("Zhs.Zj() key count   = " + provider.Zj().size());
        System.out.println("pubkey == ATLAB key  = " + Base64.getEncoder()
                .encodeToString(provider.Zj().get(0).getEncoded())
                .equals("Hz+/W+vgWsDHLMAIE3Cv+RJuw6LMrff0A0CLHw7Lagk="));
        Zd4 verifier = new Zd4(provider, new Zpu());
        System.out.println("Zd4 verify(valid)   = " + verifier.Zq(material, sig));
        System.out.println("Zd4 verify(garbage) = " + verifier.Zq(material, new byte[64]));
        System.out.println("Zd4 verify(again)   = " + verifier.Zq(material, sig));
    }
}
