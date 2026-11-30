import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/**
 * Decode Burp's obfuscated a(int,int) string-pool entries of any class.
 * (Companion of jarfind.py: jarfind finds plain constants; this decodes
 * the per-class garbled pools javap shows as a(II) calls.)
 *
 * Usage:
 *   javap -p -c -cp burpsuite_pro.jar burp.agentic.Zr0 > out.txt   # find pairs
 *   java -cp "analysis\tools;burpsuite_pro.jar" ZZ burp.agentic.Zr0 19144 -20892 ...
 * Pair extraction: each "sipush N / sipush M" feeding one
 * "invokestatic a:(II)Ljava/lang/String;" in the javap output.
 */
public class ZZ {
    public static void main(String[] a) throws Exception {
        Class<?> c = Class.forName(a[0]);
        Method m = null;
        for (Method mm : c.getDeclaredMethods()) {
            if (mm.getParameterCount() == 2 && mm.getReturnType() == String.class
                    && (mm.getModifiers() & Modifier.STATIC) != 0
                    && mm.getParameterTypes()[0] == int.class
                    && mm.getParameterTypes()[1] == int.class) {
                m = mm;
                break;
            }
        }
        if (m == null) {
            System.out.println("no static String a(int,int) in " + a[0]);
            return;
        }
        m.setAccessible(true);
        for (int i = 1; i + 1 < a.length; i += 2) {
            int x = Integer.parseInt(a[i]);
            int y = Integer.parseInt(a[i + 1]);
            System.out.println(x + "," + y + " => " + m.invoke(null, x, y));
        }
    }
}
