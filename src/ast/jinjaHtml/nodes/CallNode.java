package ast.jinjaHtml.nodes;

import ast.jinjaHtml.AbstractNode;
import ast.jinjaHtml.AstVisitor;
import ast.jinjaHtml.ExpressionNode;

import java.util.List;

public class CallNode extends AbstractNode implements ExpressionNode {

    private final String functionName;
    private final List<ExpressionNode> arguments;

    public CallNode(String functionName, List<ExpressionNode> arguments, int lineNumber) {
        super(lineNumber);
        this.functionName = functionName;
        this.arguments = arguments;
    }

    public String getFunctionName() {
        return functionName;
    }

    public List<ExpressionNode> getArguments() {
        return arguments;
    }

    @Override
    public void accept(AstVisitor visitor) {
        visitor.visitCallNode(this); // يجب إضافة هذا المتود للـ Visitor
    }
}
