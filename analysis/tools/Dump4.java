import java.lang.reflect.Field;

public class Dump4 {
    public static void main(String[] args) throws Throwable {
        Class<?> c = Class.forName("burp.agentic.Zi4");
        Field fl = c.getDeclaredField("Zl");
        fl.setAccessible(true);
        Field fp = c.getDeclaredField("Zc");
        fp.setAccessible(true);
        java.lang.reflect.Method mv = c.getDeclaredMethod("values");
        mv.setAccessible(true);
        Object[] consts = (Object[]) mv.invoke(null);
        for (Object k : consts) {
            System.out.println(k + "  Zl=[" + fl.get(k) + "]  pat=[" + ((java.util.regex.Pattern) fp.get(k)).pattern() + "]");
        }
        // dump obfuscated string tables for reference
        Field fa = c.getDeclaredField("a");
        fa.setAccessible(true);
        String[] A = (String[]) fa.get(null);
        for (int i = 0; i < A.length; i++) System.out.println("a[" + i + "]=" + A[i]);
    }
}
