import burp.agentic.tool.BurpProduct;
import burp.agentic.tool.McpBurpTool;
import burp.agentic.tool.ToolGroup;

/** Runtime dump of the 2026.11.1 McpBurpTool registry: id / groups / PRO-DAST availability. */
public class ToolDump {
    public static void main(String[] args) {
        for (McpBurpTool t : McpBurpTool.values()) {
            StringBuilder g = new StringBuilder();
            for (ToolGroup grp : t.groups()) g.append(grp.name()).append(',');
            String pro = t.availability().isAvailableIn(BurpProduct.PRO) ? "PRO" : "-";
            String dast = t.availability().isAvailableIn(BurpProduct.DAST) ? "DAST" : "-";
            String withheld = t.availability().withholdingFrom(BurpProduct.PRO)
                    .map(w -> "withheld:" + w).orElse("");
            System.out.printf("%-36s %-6s %-6s %-40s %s%n",
                    t.id(), pro, dast, g, withheld);
        }
    }
}
