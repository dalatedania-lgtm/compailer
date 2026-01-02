package ast.jinjaHtml.nodes;

import ast.jinjaHtml.AbstractNode;
import ast.jinjaHtml.AstVisitor;
import ast.jinjaHtml.ExpressionNode;

public class BinaryOpNode extends AbstractNode implements ExpressionNode {

    private final ExpressionNode left;
    private final String operator; // مثل: "+", "-", "*", "and", ">"
    private final ExpressionNode right;

    public BinaryOpNode(ExpressionNode left, String operator, ExpressionNode right, int lineNumber) {
        super(lineNumber);
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    public ExpressionNode getLeft() {
        return left;
    }

    public String getOperator() {
        return operator;
    }

    public ExpressionNode getRight() {
        return right;
    }

    @Override
    public void accept(AstVisitor visitor) {
        visitor.visitBinaryOpNode(this); // يجب إضافة هذا المتود للـ Visitor
    }
}
