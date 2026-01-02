package ast.jinjaHtml.nodes;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Jinja expression {{ ... }} in the AST.
 */
public class JinjaExpressionNode extends JinjaASTNode {
    private String expression;

    public JinjaExpressionNode(String expression, int lineNumber) {
        super("JinjaExpression", lineNumber);
        this.expression = expression;
    }

    public String getExpression() {
        return expression;
    }

    @Override
    public List<JinjaASTNode> getChildren() {
        return new ArrayList<>();
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "JinjaExpression (line " + lineNumber + "): {{ " + expression + " }}");
    }
}
