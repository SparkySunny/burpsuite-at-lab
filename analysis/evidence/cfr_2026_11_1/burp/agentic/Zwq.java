/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.Zcmc;
import burp.Zrqz;
import burp.agentic.Zhz;
import burp.agentic.Zswv;
import burp.agentic.Zuh;
import burp.agentic.Zzw;
import burp.agentic.tool.SessionResourceAuthority;
import burp.agentic.tool.SessionResourceAuthority$Lease;
import burp.ai.sdk.mcp.network.PostResponse;
import burp.ai.sdk.mcp.transport.AccountScopedMcpSseHub;
import com.google.inject.Zm;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import net.portswigger.Zkf;
import net.portswigger.Zwte;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.json.JsonMapper;

public final class Zwq
implements SessionResourceAuthority {
    private final Zzw ZI;
    private final Zhz Zf;
    private final AccountScopedMcpSseHub ZV;
    private final JsonMapper Zd;
    private final Zcmc ZA;
    private static final String[] a;
    private static final String[] b;

    @Zm
    public Zwq(Zzw zzw, Zhz zhz, AccountScopedMcpSseHub accountScopedMcpSseHub, JsonMapper jsonMapper, Zcmc zcmc) {
        this.ZI = zzw;
        this.Zf = zhz;
        this.ZV = accountScopedMcpSseHub;
        this.Zd = jsonMapper;
        this.ZA = zcmc;
    }

    @Override
    public SessionResourceAuthority$Lease authorize(String string, @Nullable UUID uUID) throws IOException {
        SessionResourceAuthority$Lease sessionResourceAuthority$Lease;
        Zuh zuh;
        long l;
        String string2;
        String string3;
        block45: {
            block44: {
                PostResponse postResponse;
                block42: {
                    block40: {
                        UUID.fromString(string);
                        string3 = this.ZV.mcpConnectionId();
                        string2 = Zhz.ZjI();
                        try {
                            try {
                                if (string3 != null && !string3.isBlank()) break block40;
                            }
                            catch (IOException iOException) {
                                throw Zwq.a(iOException);
                            }
                            throw new IOException(Zwq.a(18186, -11947));
                        }
                        catch (IOException iOException) {
                            throw Zwq.a(iOException);
                        }
                    }
                    l = this.ZA.ZA();
                    HashMap<String, String> hashMap = new HashMap<String, String>(this.Zf.Zj2().get());
                    hashMap.put(Zwq.a(18187, -24085), Zwq.a(18185, 5300));
                    hashMap.put(Zwq.a(18189, 2066), string3);
                    hashMap.put(Zwq.a(18182, 27124), Zwq.a(18179, 18102));
                    String string4 = this.Zf.Zjt().replace(Zwq.a(18177, -16835), string) + Zwq.a(18180, 10573);
                    if (uUID != null) {
                        string4 = string4 + Zwq.a(18199, 17508) + String.valueOf(uUID);
                    }
                    postResponse = this.ZG(string4, hashMap);
                    try {
                        block41: {
                            try {
                                try {
                                    try {
                                        if (postResponse == null || postResponse.statusCode() != 200) break block41;
                                    }
                                    catch (IOException iOException) {
                                        throw Zwq.a(iOException);
                                    }
                                    if (postResponse.body() == null) break block41;
                                }
                                catch (IOException iOException) {
                                    throw Zwq.a(iOException);
                                }
                                if (postResponse.body().length() <= 4096) break block42;
                            }
                            catch (IOException iOException) {
                                throw Zwq.a(iOException);
                            }
                        }
                        throw new IOException(Zwq.a(18176, -4296));
                    }
                    catch (IOException iOException) {
                        throw Zwq.a(iOException);
                    }
                }
                Zswv zswv = this.Zd.readValue(postResponse.body(), Zswv.class);
                try {
                    Zwq.ZW(string, string3, zswv);
                    if (Zwq.a(18190, 4074).equals(zswv.leaseOutcome())) {
                        throw new IOException(Zwq.a(18188, -28953));
                    }
                }
                catch (IOException iOException) {
                    throw Zwq.a(iOException);
                }
                try {
                    if (!string3.equals(this.ZV.mcpConnectionId())) {
                        throw new IOException(Zwq.a(18183, -17701));
                    }
                }
                catch (IOException iOException) {
                    throw Zwq.a(iOException);
                }
                zuh = zswv.lease();
                try {
                    if (zuh == null) {
                        throw new IllegalStateException(Zwq.a(18196, -22655));
                    }
                }
                catch (IOException iOException) {
                    throw Zwq.a(iOException);
                }
                try {
                    block43: {
                        try {
                            try {
                                try {
                                    if (zuh.lifetimeId() == null || !string3.equals(zuh.connectionId())) break block43;
                                }
                                catch (IOException iOException) {
                                    throw Zwq.a(iOException);
                                }
                                if (zuh.validForMillis() <= 0L) break block43;
                            }
                            catch (IOException iOException) {
                                throw Zwq.a(iOException);
                            }
                            if (zuh.validForMillis() <= 15000L) break block44;
                        }
                        catch (IOException iOException) {
                            throw Zwq.a(iOException);
                        }
                    }
                    throw new IOException(Zwq.a(18198, 18006));
                }
                catch (IOException iOException) {
                    throw Zwq.a(iOException);
                }
            }
            try {
                try {
                    if (uUID == null || uUID.equals(zuh.lifetimeId())) break block45;
                }
                catch (IOException iOException) {
                    throw Zwq.a(iOException);
                }
                throw new IllegalStateException(Zwq.a(18191, -30267));
            }
            catch (IOException iOException) {
                throw Zwq.a(iOException);
            }
        }
        long l2 = l + TimeUnit.MILLISECONDS.toNanos(zuh.validForMillis());
        try {
            if (this.ZA.ZA() - l2 >= 0L) {
                throw new IllegalStateException(Zwq.a(18184, 649));
            }
        }
        catch (IOException iOException) {
            throw Zwq.a(iOException);
        }
        try {
            sessionResourceAuthority$Lease = new SessionResourceAuthority$Lease(zuh.lifetimeId(), string3, l2);
            if (string2 != null) {
                Zrqz.ZU(new int[2]);
            }
        }
        catch (IOException iOException) {
            throw Zwq.a(iOException);
        }
        return sessionResourceAuthority$Lease;
    }

    private PostResponse ZG(String string, Map<String, String> map2) throws IOException {
        try {
            return this.ZI.sendPost(string, "", map2).block(Duration.ofSeconds(3L));
        }
        catch (RuntimeException runtimeException) {
            Zwte.ZQ(runtimeException, Zkf.PROCESSED_LATER);
            throw new IOException(Zwq.a(18188, -28953), runtimeException);
        }
    }

    private static void ZW(String string, String string2, Zswv zswv) throws IOException {
        block9: {
            try {
                block8: {
                    try {
                        try {
                            try {
                                if (zswv == null || !Zwq.a(18181, -32461).equals(zswv.status())) break block8;
                            }
                            catch (IOException iOException) {
                                throw Zwq.a(iOException);
                            }
                            if (!string.equals(zswv.sessionId())) break block8;
                        }
                        catch (IOException iOException) {
                            throw Zwq.a(iOException);
                        }
                        if (string2.equals(zswv.connectionId())) break block9;
                    }
                    catch (IOException iOException) {
                        throw Zwq.a(iOException);
                    }
                }
                throw new IOException(Zwq.a(18178, -7674));
            }
            catch (IOException iOException) {
                throw Zwq.a(iOException);
            }
        }
    }

    private static IOException a(IOException iOException) {
        return iOException;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[19];
                var3_1 = 0;
                var2_2 = "\u009b\u00f3I\u0098;\u00f2\\ghh\u001f\u00e0\u001a;H(\u00c0\u0083\u00dd\u0092\u009fb\u00b5\u00b0#\u00cc\u00d9c\u0084&$\u00c7A7\f\u0012\u0085\u00f0?\bE\u009a\u00b0\u001a\u008d\u001f\u0085\u00ba\b\u00a8f\u00cf^\u00b8\u00d13\u00f3+J\u008bj\u00fb\u007fKM4<\u00bfe\u00b7\u008e?D\u0014\u0093\u00c5\u00bd4iGl\u008er\u00f3(\u00d7,\u00f1s\u00b8\u00a1<\u00c3w\u0007h\u00a6\u0011\u009fz{Z<\u00de\u00a9\u00ec\u0002##o\u00e7\"\u00aa\u0012\u0007I\u0080\u00b6\u00f9\u0002\u0094\u00c8\u0083\u00f1\u00810\u0013\u00fc\u00a9\u00a3\u0093A\u009cg\u008a\u00b0\u00b9\u00efU\u00d3m\u00e0\u0012\\zQ\u00c9\u0015I\u00f3\u00fc{o[\u00f5\u00a9/\u0017\u001cR\u00ad\u0018\u001c\b\u00ad#IF\u00b8\r\u0083\u0015/\u00e4\u00ae\u00ab\u00e2\u00cb?rd\u0081\u00daf\t\u00c7Ag\u00c18\u0093\u008fc\u0019\u009d-\u0090_\u00d9\u00d7\u009d\u00cf]\u00b6\u00b2\u0091\u00a8\u00e7\u00a3\u0010\u00bc\u0014\u00c3\u00fa\u00e8\u00a48\u00c7\u008fO\u0013\u0082#C\u00fb\u00bb\u008b\u00d1\u00bd\u00ab\u0014\u00d8@\u00c6\u00cb,\u0002=S\u00e6\u0005\u0002W\u00ed\bj?~1\u00f8\u0011\u00a1A?\u00ab(#S6a\u00b6\u00a41\u00ad\u00141D~\u000b8*w\u00a8PO\u009cr;\u00b9^\u00dc\u00dc\u00ca\u00d8\u00fbsn\u008c\u00a6\u00acv\u00ce@/\u0083\u009bvy\u00eeQ&\u00158\u00fb\u0080\u00d3s\u0095\u00e6\u00ed/;\u00d3PM\u00b4\u00ca\u009d\u00da|\r\u00d9\u00f30\u001e\u0099*\u00e7\u00eet\u00ccfh\u00c2.\u00a2\u000ehg8\u0002HYN\u00d5\u001c\foI\u00fb}\u0007?\u001b\u00c20\u00d0\u00b1\u0013<l\u00eb\u0085\u00b1\u001f\u009e\u00da0\u00c5\u0003\u0000t\u00d7\u00c5ve\u00e785\u00d1K\u00efI\u00c2\u00b9\u008fevF\u00b0\u00fb* {,K\u00e4\u0005~p\u00fdn\r\u00b3\u00bfJl5\u00eb\u0091\u00df'\u0090\u0004\u00f5\u0095Yf\u00b8#\u0087\u00af\u00fe\u00833^\u008e1\u00fe|\u00c2\u00ab\f\u00ef\u00b6\u00ca\u00e3\u00e7A\u00f0x\u0016\u008c\u00af\u00da>'\u00ad\u00d3\u0082\u00c43\u0093\u00e5\u00bd\u00ea\u00e1\u000f7\u0091n\u00d5\u00f4\u0088\u001a\u00d7\u001by\u0094d\u00e2a\u00e2v\u00caU\u00f1Z\u001a[\u00ec\u00b9\u001a\u001diQ\u00c5\u00d3\u00c0\u0004\u008d_i\u0012\u00f8\u0011\u00fc\u00ba1@\u00ce\u00e6\u00ab\u001c\u00b8a\u00b3b\u0010\u00ccB\u00d6\u0099\u00b5\u0018\"\u00a6\u00c631\u00b3F~^\u001a:\u00bb\u0098@$\u00b6\u00e7\u00dd\u007ft\u00b9\u00d8e\u0010\u00cc\u009dpg\u00a5d\u00a5dE\u0082\u008b\u00aa\u00bai\u00f1\u0018\u00d0L\u0003\u00d5\u0088CsF\u00a9R\u008a\ni\u00d5\u00e6\u0002U\n\u00c1$\u00c2\u00a7N\u00b3\u00f0_\u0015\u001d7";
                var4_3 = "\u009b\u00f3I\u0098;\u00f2\\ghh\u001f\u00e0\u001a;H(\u00c0\u0083\u00dd\u0092\u009fb\u00b5\u00b0#\u00cc\u00d9c\u0084&$\u00c7A7\f\u0012\u0085\u00f0?\bE\u009a\u00b0\u001a\u008d\u001f\u0085\u00ba\b\u00a8f\u00cf^\u00b8\u00d13\u00f3+J\u008bj\u00fb\u007fKM4<\u00bfe\u00b7\u008e?D\u0014\u0093\u00c5\u00bd4iGl\u008er\u00f3(\u00d7,\u00f1s\u00b8\u00a1<\u00c3w\u0007h\u00a6\u0011\u009fz{Z<\u00de\u00a9\u00ec\u0002##o\u00e7\"\u00aa\u0012\u0007I\u0080\u00b6\u00f9\u0002\u0094\u00c8\u0083\u00f1\u00810\u0013\u00fc\u00a9\u00a3\u0093A\u009cg\u008a\u00b0\u00b9\u00efU\u00d3m\u00e0\u0012\\zQ\u00c9\u0015I\u00f3\u00fc{o[\u00f5\u00a9/\u0017\u001cR\u00ad\u0018\u001c\b\u00ad#IF\u00b8\r\u0083\u0015/\u00e4\u00ae\u00ab\u00e2\u00cb?rd\u0081\u00daf\t\u00c7Ag\u00c18\u0093\u008fc\u0019\u009d-\u0090_\u00d9\u00d7\u009d\u00cf]\u00b6\u00b2\u0091\u00a8\u00e7\u00a3\u0010\u00bc\u0014\u00c3\u00fa\u00e8\u00a48\u00c7\u008fO\u0013\u0082#C\u00fb\u00bb\u008b\u00d1\u00bd\u00ab\u0014\u00d8@\u00c6\u00cb,\u0002=S\u00e6\u0005\u0002W\u00ed\bj?~1\u00f8\u0011\u00a1A?\u00ab(#S6a\u00b6\u00a41\u00ad\u00141D~\u000b8*w\u00a8PO\u009cr;\u00b9^\u00dc\u00dc\u00ca\u00d8\u00fbsn\u008c\u00a6\u00acv\u00ce@/\u0083\u009bvy\u00eeQ&\u00158\u00fb\u0080\u00d3s\u0095\u00e6\u00ed/;\u00d3PM\u00b4\u00ca\u009d\u00da|\r\u00d9\u00f30\u001e\u0099*\u00e7\u00eet\u00ccfh\u00c2.\u00a2\u000ehg8\u0002HYN\u00d5\u001c\foI\u00fb}\u0007?\u001b\u00c20\u00d0\u00b1\u0013<l\u00eb\u0085\u00b1\u001f\u009e\u00da0\u00c5\u0003\u0000t\u00d7\u00c5ve\u00e785\u00d1K\u00efI\u00c2\u00b9\u008fevF\u00b0\u00fb* {,K\u00e4\u0005~p\u00fdn\r\u00b3\u00bfJl5\u00eb\u0091\u00df'\u0090\u0004\u00f5\u0095Yf\u00b8#\u0087\u00af\u00fe\u00833^\u008e1\u00fe|\u00c2\u00ab\f\u00ef\u00b6\u00ca\u00e3\u00e7A\u00f0x\u0016\u008c\u00af\u00da>'\u00ad\u00d3\u0082\u00c43\u0093\u00e5\u00bd\u00ea\u00e1\u000f7\u0091n\u00d5\u00f4\u0088\u001a\u00d7\u001by\u0094d\u00e2a\u00e2v\u00caU\u00f1Z\u001a[\u00ec\u00b9\u001a\u001diQ\u00c5\u00d3\u00c0\u0004\u008d_i\u0012\u00f8\u0011\u00fc\u00ba1@\u00ce\u00e6\u00ab\u001c\u00b8a\u00b3b\u0010\u00ccB\u00d6\u0099\u00b5\u0018\"\u00a6\u00c631\u00b3F~^\u001a:\u00bb\u0098@$\u00b6\u00e7\u00dd\u007ft\u00b9\u00d8e\u0010\u00cc\u009dpg\u00a5d\u00a5dE\u0082\u008b\u00aa\u00bai\u00f1\u0018\u00d0L\u0003\u00d5\u0088CsF\u00a9R\u008a\ni\u00d5\u00e6\u0002U\n\u00c1$\u00c2\u00a7N\u00b3\u00f0_\u0015\u001d7".length();
                var1_4 = 13;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 106;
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
                    var2_2 = "k \u0097\u0087#>*\u00ae\u00b5\u00f8\u00df\u00b5\u00da)T,`h\u00e4\u000b\u00f2\u00c9)\u0015\u00ec\u009a\u00a5\u00e2\u00d8X\u0097\u00cb\u00ab (\u0000z\u0087\u00a7\u00c6\u00c9S\u00f0=\u0092_\u0016\u0094 #Q\u00fd\u00be\u0018%1\u0014\u00f5+]\u00b5\u00a1Mu";
                    var4_3 = "k \u0097\u0087#>*\u00ae\u00b5\u00f8\u00df\u00b5\u00da)T,`h\u00e4\u000b\u00f2\u00c9)\u0015\u00ec\u009a\u00a5\u00e2\u00d8X\u0097\u00cb\u00ab (\u0000z\u0087\u00a7\u00c6\u00c9S\u00f0=\u0092_\u0016\u0094 #Q\u00fd\u00be\u0018%1\u0014\u00f5+]\u00b5\u00a1Mu".length();
                    var1_4 = 22;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 9;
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
                            v15 = 56;
                            break;
                        }
                        case 1: {
                            v15 = 7;
                            break;
                        }
                        case 2: {
                            v15 = 82;
                            break;
                        }
                        case 3: {
                            v15 = 4;
                            break;
                        }
                        case 4: {
                            v15 = 21;
                            break;
                        }
                        case 5: {
                            v15 = 14;
                            break;
                        }
                        default: {
                            v15 = 52;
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
        Zwq.a = var5;
        Zwq.b = new String[19];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x4706) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 75;
                case 1 -> 56;
                case 2 -> 35;
                case 3 -> 168;
                case 4 -> 184;
                case 5 -> 215;
                case 6 -> 150;
                case 7 -> 155;
                case 8 -> 115;
                case 9 -> 236;
                case 10 -> 242;
                case 11 -> 44;
                case 12 -> 14;
                case 13 -> 52;
                case 14 -> 157;
                case 15 -> 137;
                case 16 -> 50;
                case 17 -> 12;
                case 18 -> 208;
                case 19 -> 176;
                case 20 -> 225;
                case 21 -> 100;
                case 22 -> 120;
                case 23 -> 3;
                case 24 -> 239;
                case 25 -> 219;
                case 26 -> 141;
                case 27 -> 121;
                case 28 -> 241;
                case 29 -> 41;
                case 30 -> 60;
                case 31 -> 199;
                case 32 -> 247;
                case 33 -> 165;
                case 34 -> 197;
                case 35 -> 240;
                case 36 -> 26;
                case 37 -> 138;
                case 38 -> 47;
                case 39 -> 24;
                case 40 -> 226;
                case 41 -> 178;
                case 42 -> 111;
                case 43 -> 123;
                case 44 -> 86;
                case 45 -> 161;
                case 46 -> 19;
                case 47 -> 229;
                case 48 -> 95;
                case 49 -> 234;
                case 50 -> 28;
                case 51 -> 46;
                case 52 -> 145;
                case 53 -> 254;
                case 54 -> 248;
                case 55 -> 249;
                case 56 -> 183;
                case 57 -> 109;
                case 58 -> 218;
                case 59 -> 231;
                case 60 -> 243;
                case 61 -> 10;
                case 62 -> 129;
                case 63 -> 169;
                case 64 -> 166;
                case 65 -> 195;
                case 66 -> 73;
                case 67 -> 125;
                case 68 -> 94;
                case 69 -> 185;
                case 70 -> 76;
                case 71 -> 6;
                case 72 -> 250;
                case 73 -> 151;
                case 74 -> 135;
                case 75 -> 206;
                case 76 -> 149;
                case 77 -> 200;
                case 78 -> 204;
                case 79 -> 62;
                case 80 -> 180;
                case 81 -> 11;
                case 82 -> 87;
                case 83 -> 207;
                case 84 -> 142;
                case 85 -> 101;
                case 86 -> 112;
                case 87 -> 117;
                case 88 -> 227;
                case 89 -> 108;
                case 90 -> 232;
                case 91 -> 74;
                case 92 -> 153;
                case 93 -> 82;
                case 94 -> 59;
                case 95 -> 221;
                case 96 -> 8;
                case 97 -> 29;
                case 98 -> 177;
                case 99 -> 132;
                case 100 -> 124;
                case 101 -> 245;
                case 102 -> 224;
                case 103 -> 70;
                case 104 -> 96;
                case 105 -> 189;
                case 106 -> 54;
                case 107 -> 211;
                case 108 -> 57;
                case 109 -> 61;
                case 110 -> 220;
                case 111 -> 81;
                case 112 -> 198;
                case 113 -> 160;
                case 114 -> 91;
                case 115 -> 63;
                case 116 -> 33;
                case 117 -> 83;
                case 118 -> 113;
                case 119 -> 2;
                case 120 -> 107;
                case 121 -> 175;
                case 122 -> 40;
                case 123 -> 222;
                case 124 -> 105;
                case 125 -> 246;
                case 126 -> 171;
                case 127 -> 13;
                case 128 -> 0;
                case 129 -> 203;
                case 130 -> 228;
                case 131 -> 136;
                case 132 -> 78;
                case 133 -> 17;
                case 134 -> 164;
                case 135 -> 119;
                case 136 -> 4;
                case 137 -> 191;
                case 138 -> 210;
                case 139 -> 152;
                case 140 -> 55;
                case 141 -> 230;
                case 142 -> 154;
                case 143 -> 68;
                case 144 -> 114;
                case 145 -> 9;
                case 146 -> 156;
                case 147 -> 93;
                case 148 -> 30;
                case 149 -> 216;
                case 150 -> 102;
                case 151 -> 244;
                case 152 -> 167;
                case 153 -> 205;
                case 154 -> 126;
                case 155 -> 72;
                case 156 -> 130;
                case 157 -> 209;
                case 158 -> 181;
                case 159 -> 21;
                case 160 -> 77;
                case 161 -> 182;
                case 162 -> 162;
                case 163 -> 188;
                case 164 -> 66;
                case 165 -> 69;
                case 166 -> 127;
                case 167 -> 134;
                case 168 -> 27;
                case 169 -> 42;
                case 170 -> 158;
                case 171 -> 20;
                case 172 -> 80;
                case 173 -> 32;
                case 174 -> 98;
                case 175 -> 233;
                case 176 -> 110;
                case 177 -> 133;
                case 178 -> 116;
                case 179 -> 159;
                case 180 -> 43;
                case 181 -> 45;
                case 182 -> 67;
                case 183 -> 235;
                case 184 -> 163;
                case 185 -> 18;
                case 186 -> 84;
                case 187 -> 22;
                case 188 -> 128;
                case 189 -> 237;
                case 190 -> 25;
                case 191 -> 23;
                case 192 -> 122;
                case 193 -> 79;
                case 194 -> 192;
                case 195 -> 174;
                case 196 -> 143;
                case 197 -> 36;
                case 198 -> 186;
                case 199 -> 85;
                case 200 -> 212;
                case 201 -> 106;
                case 202 -> 170;
                case 203 -> 48;
                case 204 -> 140;
                case 205 -> 217;
                case 206 -> 118;
                case 207 -> 58;
                case 208 -> 146;
                case 209 -> 38;
                case 210 -> 99;
                case 211 -> 196;
                case 212 -> 190;
                case 213 -> 65;
                case 214 -> 131;
                case 215 -> 202;
                case 216 -> 147;
                case 217 -> 179;
                case 218 -> 53;
                case 219 -> 148;
                case 220 -> 88;
                case 221 -> 139;
                case 222 -> 31;
                case 223 -> 1;
                case 224 -> 194;
                case 225 -> 97;
                case 226 -> 39;
                case 227 -> 223;
                case 228 -> 15;
                case 229 -> 255;
                case 230 -> 238;
                case 231 -> 103;
                case 232 -> 51;
                case 233 -> 172;
                case 234 -> 214;
                case 235 -> 7;
                case 236 -> 144;
                case 237 -> 34;
                case 238 -> 89;
                case 239 -> 201;
                case 240 -> 187;
                case 241 -> 213;
                case 242 -> 193;
                case 243 -> 252;
                case 244 -> 92;
                case 245 -> 5;
                case 246 -> 104;
                case 247 -> 90;
                case 248 -> 49;
                case 249 -> 253;
                case 250 -> 71;
                case 251 -> 173;
                case 252 -> 251;
                case 253 -> 64;
                case 254 -> 16;
                default -> 37;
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
            Zwq.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

