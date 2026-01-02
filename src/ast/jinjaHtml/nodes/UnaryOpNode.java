package ast.jinjaHtml.nodes;

import ast.jinjaHtml.AbstractNode;
import ast.jinjaHtml.AstVisitor;
import ast.jinjaHtml.ExpressionNode;

public class UnaryOpNode extends AbstractNode implements ExpressionNode {

    private final String operator; // مثل: "not", "-" (للسالب)
    private final ExpressionNode expression;

    public UnaryOpNode(String operator, ExpressionNode expression, int lineNumber) {
        super(lineNumber);
        this.operator = operator;
        this.expression = expression;
    }

    public String getOperator() {
        return operator;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public void accept(AstVisitor visitor) {
        visitor.visitUnaryOpNode(this); // يجب إضافة هذا المتود للـ Visitor
    }
}

