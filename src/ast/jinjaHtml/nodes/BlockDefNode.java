package ast.jinjaHtml.nodes;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Jinja block definition {% block name %} ... {% endblock %}.
 */
public class BlockDefNode extends JinjaASTNode {
    private String blockName;
    private List<JinjaASTNode> content = new ArrayList<>();

    public BlockDefNode(String blockName, int lineNumber) {
        super("BlockDef", lineNumber);
        this.blockName = blockName;
    }

    public String getBlockName() {
        return blockName;
    }

    public void addContent(JinjaASTNode node) {
        if (node != null) {
            content.add(node);
        }
    }

    @Override
    public List<JinjaASTNode> getChildren() {
        return content;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "BlockDef (line " + lineNumber + "): " + blockName);
        for (JinjaASTNode node : content) {
            node.print(indent + "  ");
        }
    }
}
