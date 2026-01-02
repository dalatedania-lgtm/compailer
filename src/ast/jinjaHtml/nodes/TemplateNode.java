package ast.jinjaHtml.nodes;

import java.util.ArrayList;
import java.util.List;

/**
 * Root node for JinjaHtml AST representing a template file.
 */
public class TemplateNode extends JinjaASTNode {
    private List<JinjaASTNode> content = new ArrayList<>();

    public TemplateNode(int lineNumber) {
        super("Template", lineNumber);
    }

    public void addContent(JinjaASTNode node) {
        if (node != null) {
            content.add(node);
        }
    }

    public List<JinjaASTNode> getContent() {
        return content;
    }

    @Override
    public List<JinjaASTNode> getChildren() {
        return content;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "Template (line " + lineNumber + ")");
        for (JinjaASTNode node : content) {
            node.print(indent + "  ");
        }
    }
}
