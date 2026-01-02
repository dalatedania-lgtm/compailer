package ast.jinjaHtml.nodes;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Jinja for loop {% for item in items %} ... {% endfor %}.
 */
public class ForLoopNode extends JinjaASTNode {
    private String variable;
    private String iterable;
    private List<JinjaASTNode> body = new ArrayList<>();

    public ForLoopNode(String variable, String iterable, int lineNumber) {
        super("ForLoop", lineNumber);
        this.variable = variable;
        this.iterable = iterable;
    }

    public String getVariable() {
        return variable;
    }

    public String getIterable() {
        return iterable;
    }

    public void addBodyNode(JinjaASTNode node) {
        if (node != null) {
            body.add(node);
        }
    }

    @Override
    public List<JinjaASTNode> getChildren() {
        return body;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "ForLoop (line " + lineNumber + "): for " + variable + " in " + iterable);
        for (JinjaASTNode node : body) {
            node.print(indent + "  ");
        }
    }
}
