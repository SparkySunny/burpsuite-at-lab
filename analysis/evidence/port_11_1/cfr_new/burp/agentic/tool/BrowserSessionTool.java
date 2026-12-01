/*
 * Decompiled with CFR 0.152.
 */
package burp.agentic.tool;

import burp.agentic.tool.BrowserResourcePolicy;
import burp.agentic.tool.SessionBoundTool;
import burp.agentic.tool.ToolInvocation;

public interface BrowserSessionTool<A extends Record, R extends Record>
extends SessionBoundTool<A, R> {
    public ToolInvocation<R> call(A var1, String var2, BrowserResourcePolicy var3);

    @Override
    default public ToolInvocation<R> call(A a, String string) {
        return this.call(a, string, BrowserResourcePolicy.SINGLE_TAB);
    }
}

