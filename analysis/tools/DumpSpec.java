import java.lang.reflect.Field;

public class DumpSpec {
    public static void main(String[] args) throws Throwable {
        dump("burp.ai.sdk.burpai.spec.BurpAIHttpHeaders");
        dump("burp.ai.sdk.burpai.spec.Methods");
        dump("burp.ai.sdk.burpai.spec.RequestParams");
    }

    static void dump(String cn) throws Throwable {
        System.out.println("== " + cn + " ==");
        Class<?> c = Class.forName(cn);
        for (Field f : c.getDeclaredFields()) {
            if (f.getType() == String.class && java.lang.reflect.Modifier.isStatic(f.getModifiers())) {
                f.setAccessible(true);
                System.out.println("  " + f.getName() + " = " + f.get(null));
            }
        }
    }
}
