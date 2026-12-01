/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic;

import burp.agentic.Zig;
import java.util.Base64;
import java.util.List;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;

public class Zhs
implements Zig {
    private static final String[] a;
    private static final String[] b;

    /*
     * Exception decompiling
     */
    @Override
    public List<Ed25519PublicKeyParameters> Zj() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static Ed25519PublicKeyParameters Zt(String string) {
        return new Ed25519PublicKeyParameters(Base64.getDecoder().decode(string), 12);
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block20: {
            block19: {
                var5 = new String[4];
                var3_1 = 0;
                var2_2 = "j\u00bb8\u00e9\u00e5 @\u0006%\u00c0\u00129JhX\u000e7\u0001W\u00a1@u\u00ff\u00dd\u007f2\u00f3\u00b2u\u00fa\u00c7\u00fe\u0005\u0086\u00d0]\u00a0z\u00d9d\u00c645\u00b9vd=s\u00f7R\u0097B\\&i\u00a4\u00877\u00d8\u0085<\u00d1*O\u00db\u000bf\u009d\u00ce\u009e\u00d9e\u001a\u00a4\f\u0085\u0082\u00ef\u00b1.\u00b3\u009f=}\u00bd\u008a\u00f2&|\u00db\u0019\u00b1{T\u00d4\u00c6\u00c5D'H+\u00b8\u0003\u00e0\u00b1,\b'\u001c?\u00f4!p\u00f43\u001a\u00ab\u0084\u00c5`\u00e4";
                var4_3 = "j\u00bb8\u00e9\u00e5 @\u0006%\u00c0\u00129JhX\u000e7\u0001W\u00a1@u\u00ff\u00dd\u007f2\u00f3\u00b2u\u00fa\u00c7\u00fe\u0005\u0086\u00d0]\u00a0z\u00d9d\u00c645\u00b9vd=s\u00f7R\u0097B\\&i\u00a4\u00877\u00d8\u0085<\u00d1*O\u00db\u000bf\u009d\u00ce\u009e\u00d9e\u001a\u00a4\f\u0085\u0082\u00ef\u00b1.\u00b3\u009f=}\u00bd\u008a\u00f2&|\u00db\u0019\u00b1{T\u00d4\u00c6\u00c5D'H+\u00b8\u0003\u00e0\u00b1,\b'\u001c?\u00f4!p\u00f43\u001a\u00ab\u0084\u00c5`\u00e4".length();
                var1_4 = 60;
                var0_5 = -1;
lbl7:
                // 2 sources

                while (true) {
                    v0 = 81;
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
                    var2_2 = "\u0093\u00f5\u00c4\u00e3\u00b9\u00a2\b\u0095\u00efq\u0088\u00cc\u00da\u0015\u0089b\u008b`\u00e0\u008e\u00fa6<\u00b0'\u00cf\u00d1\u0088\u0000\u009c\u0011\u0086|\u0093s\u00ea\u00fc\u00d6B\u00be\u00a1i\u00b5x9\r\u00a9$zQ0\u00ad\u0006:p=!\u00e2\u00c0x<$\u008b2,g[\u00d3\u00aa\u0094\u0096\u00e707\u008a4\u0091\u0019 \u001e\f\u00f4\u001e\u009cxG\u001edV;RqD\u00f3\u00f8S\u00f0\u00ff\rWzh;\u00f8\u00b3\u0093p\u00d5(\u00e8\u008d\u00a5\u00bc\u00ec\u00ebm\u0082\u00f6\u00e00\u00e0";
                    var4_3 = "\u0093\u00f5\u00c4\u00e3\u00b9\u00a2\b\u0095\u00efq\u0088\u00cc\u00da\u0015\u0089b\u008b`\u00e0\u008e\u00fa6<\u00b0'\u00cf\u00d1\u0088\u0000\u009c\u0011\u0086|\u0093s\u00ea\u00fc\u00d6B\u00be\u00a1i\u00b5x9\r\u00a9$zQ0\u00ad\u0006:p=!\u00e2\u00c0x<$\u008b2,g[\u00d3\u00aa\u0094\u0096\u00e707\u008a4\u0091\u0019 \u001e\f\u00f4\u001e\u009cxG\u001edV;RqD\u00f3\u00f8S\u00f0\u00ff\rWzh;\u00f8\u00b3\u0093p\u00d5(\u00e8\u008d\u00a5\u00bc\u00ec\u00ebm\u0082\u00f6\u00e00\u00e0".length();
                    var1_4 = 60;
                    var0_5 = -1;
lbl22:
                    // 2 sources

                    while (true) {
                        v0 = 118;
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
                            v15 = 103;
                            break;
                        }
                        case 1: {
                            v15 = 36;
                            break;
                        }
                        case 2: {
                            v15 = 105;
                            break;
                        }
                        case 3: {
                            v15 = 61;
                            break;
                        }
                        case 4: {
                            v15 = 116;
                            break;
                        }
                        case 5: {
                            v15 = 9;
                            break;
                        }
                        default: {
                            v15 = 90;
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
        Zhs.a = var5;
        Zhs.b = new String[4];
    }

    private static String a(int n, int n2) {
        int n3 = (n ^ 0x4990) & 0xFFFF;
        if (b[n3] == null) {
            int n4;
            char[] cArray = a[n3].toCharArray();
            int n5 = switch (cArray[0] & 0xFF) {
                case 0 -> 223;
                case 1 -> 231;
                case 2 -> 200;
                case 3 -> 81;
                case 4 -> 32;
                case 5 -> 97;
                case 6 -> 148;
                case 7 -> 204;
                case 8 -> 222;
                case 9 -> 78;
                case 10 -> 12;
                case 11 -> 212;
                case 12 -> 184;
                case 13 -> 206;
                case 14 -> 141;
                case 15 -> 236;
                case 16 -> 111;
                case 17 -> 175;
                case 18 -> 3;
                case 19 -> 108;
                case 20 -> 179;
                case 21 -> 102;
                case 22 -> 226;
                case 23 -> 57;
                case 24 -> 205;
                case 25 -> 100;
                case 26 -> 133;
                case 27 -> 139;
                case 28 -> 165;
                case 29 -> 67;
                case 30 -> 237;
                case 31 -> 142;
                case 32 -> 247;
                case 33 -> 50;
                case 34 -> 80;
                case 35 -> 197;
                case 36 -> 86;
                case 37 -> 159;
                case 38 -> 53;
                case 39 -> 127;
                case 40 -> 79;
                case 41 -> 59;
                case 42 -> 126;
                case 43 -> 186;
                case 44 -> 161;
                case 45 -> 47;
                case 46 -> 43;
                case 47 -> 116;
                case 48 -> 202;
                case 49 -> 253;
                case 50 -> 132;
                case 51 -> 87;
                case 52 -> 106;
                case 53 -> 149;
                case 54 -> 174;
                case 55 -> 136;
                case 56 -> 118;
                case 57 -> 185;
                case 58 -> 14;
                case 59 -> 173;
                case 60 -> 40;
                case 61 -> 150;
                case 62 -> 183;
                case 63 -> 84;
                case 64 -> 69;
                case 65 -> 190;
                case 66 -> 234;
                case 67 -> 238;
                case 68 -> 98;
                case 69 -> 181;
                case 70 -> 209;
                case 71 -> 46;
                case 72 -> 38;
                case 73 -> 144;
                case 74 -> 172;
                case 75 -> 21;
                case 76 -> 24;
                case 77 -> 251;
                case 78 -> 91;
                case 79 -> 194;
                case 80 -> 137;
                case 81 -> 36;
                case 82 -> 66;
                case 83 -> 153;
                case 84 -> 208;
                case 85 -> 244;
                case 86 -> 39;
                case 87 -> 219;
                case 88 -> 225;
                case 89 -> 26;
                case 90 -> 224;
                case 91 -> 41;
                case 92 -> 124;
                case 93 -> 239;
                case 94 -> 60;
                case 95 -> 4;
                case 96 -> 134;
                case 97 -> 48;
                case 98 -> 85;
                case 99 -> 152;
                case 100 -> 221;
                case 101 -> 76;
                case 102 -> 5;
                case 103 -> 168;
                case 104 -> 233;
                case 105 -> 211;
                case 106 -> 71;
                case 107 -> 229;
                case 108 -> 122;
                case 109 -> 6;
                case 110 -> 19;
                case 111 -> 29;
                case 112 -> 171;
                case 113 -> 240;
                case 114 -> 77;
                case 115 -> 243;
                case 116 -> 45;
                case 117 -> 58;
                case 118 -> 114;
                case 119 -> 73;
                case 120 -> 154;
                case 121 -> 9;
                case 122 -> 64;
                case 123 -> 70;
                case 124 -> 92;
                case 125 -> 103;
                case 126 -> 210;
                case 127 -> 131;
                case 128 -> 7;
                case 129 -> 235;
                case 130 -> 90;
                case 131 -> 157;
                case 132 -> 2;
                case 133 -> 155;
                case 134 -> 23;
                case 135 -> 255;
                case 136 -> 16;
                case 137 -> 151;
                case 138 -> 213;
                case 139 -> 68;
                case 140 -> 129;
                case 141 -> 17;
                case 142 -> 65;
                case 143 -> 61;
                case 144 -> 187;
                case 145 -> 96;
                case 146 -> 135;
                case 147 -> 33;
                case 148 -> 182;
                case 149 -> 146;
                case 150 -> 54;
                case 151 -> 22;
                case 152 -> 37;
                case 153 -> 72;
                case 154 -> 104;
                case 155 -> 0;
                case 156 -> 160;
                case 157 -> 220;
                case 158 -> 10;
                case 159 -> 195;
                case 160 -> 62;
                case 161 -> 196;
                case 162 -> 252;
                case 163 -> 89;
                case 164 -> 95;
                case 165 -> 167;
                case 166 -> 143;
                case 167 -> 192;
                case 168 -> 215;
                case 169 -> 27;
                case 170 -> 128;
                case 171 -> 115;
                case 172 -> 158;
                case 173 -> 117;
                case 174 -> 176;
                case 175 -> 93;
                case 176 -> 130;
                case 177 -> 199;
                case 178 -> 242;
                case 179 -> 166;
                case 180 -> 18;
                case 181 -> 246;
                case 182 -> 75;
                case 183 -> 11;
                case 184 -> 13;
                case 185 -> 218;
                case 186 -> 169;
                case 187 -> 109;
                case 188 -> 193;
                case 189 -> 119;
                case 190 -> 120;
                case 191 -> 35;
                case 192 -> 248;
                case 193 -> 227;
                case 194 -> 125;
                case 195 -> 121;
                case 196 -> 63;
                case 197 -> 83;
                case 198 -> 44;
                case 199 -> 170;
                case 200 -> 123;
                case 201 -> 230;
                case 202 -> 217;
                case 203 -> 164;
                case 204 -> 51;
                case 205 -> 241;
                case 206 -> 162;
                case 207 -> 254;
                case 208 -> 113;
                case 209 -> 99;
                case 210 -> 145;
                case 211 -> 138;
                case 212 -> 147;
                case 213 -> 198;
                case 214 -> 107;
                case 215 -> 15;
                case 216 -> 105;
                case 217 -> 214;
                case 218 -> 34;
                case 219 -> 88;
                case 220 -> 56;
                case 221 -> 110;
                case 222 -> 245;
                case 223 -> 191;
                case 224 -> 8;
                case 225 -> 250;
                case 226 -> 94;
                case 227 -> 31;
                case 228 -> 232;
                case 229 -> 201;
                case 230 -> 189;
                case 231 -> 20;
                case 232 -> 82;
                case 233 -> 30;
                case 234 -> 25;
                case 235 -> 101;
                case 236 -> 28;
                case 237 -> 178;
                case 238 -> 163;
                case 239 -> 216;
                case 240 -> 74;
                case 241 -> 177;
                case 242 -> 180;
                case 243 -> 249;
                case 244 -> 42;
                case 245 -> 1;
                case 246 -> 49;
                case 247 -> 156;
                case 248 -> 188;
                case 249 -> 228;
                case 250 -> 140;
                case 251 -> 55;
                case 252 -> 207;
                case 253 -> 203;
                case 254 -> 52;
                default -> 112;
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
            Zhs.b[n3] = new String(cArray).intern();
        }
        return b[n3];
    }
}

