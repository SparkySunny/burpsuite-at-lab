/*
 * Decompiled with CFR 0.152.
 */
package burp;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class Zjqm
extends Record {
    private final String zds;
    private static String[] Zy;

    public Zjqm(String string) {
        this.zds = string;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Zjqm.class, "zds", "zds"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Zjqm.class, "zds", "zds"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Zjqm.class, "zds", "zds"}, this, object);
    }

    public String Zds() {
        return this.zds;
    }

    public static void ZK(String[] stringArray) {
        Zy = stringArray;
    }

    public static String[] ZdJ() {
        return Zy;
    }

    static {
        if (Zjqm.ZdJ() != null) {
            Zjqm.ZK(new String[4]);
        }
    }
}

