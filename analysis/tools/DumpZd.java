import java.lang.reflect.Field;

public class DumpZd {
    public static void main(String[] args) throws Throwable {
        Class<?> c = Class.forName("burp.agentic.Zi7");
        Field f = c.getDeclaredField("Zd");
        f.setAccessible(true);
        byte[] d = (byte[]) f.get(null);
        StringBuilder sb = new StringBuilder();
        for (byte b : d) sb.append(String.format("%02x", b));
        System.out.println("Zd.len=" + d.length);
        System.out.println("Zd.hex=" + sb);
        System.out.println("Zd.utf8=" + new String(d, java.nio.charset.StandardCharsets.UTF_8).replaceAll("[^\\x20-\\x7e]", "."));
    }
}
