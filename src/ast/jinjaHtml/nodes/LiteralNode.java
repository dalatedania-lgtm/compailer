package ast.jinjaHtml.nodes;

import ast.jinjaHtml.AbstractNode;
import ast.jinjaHtml.AstVisitor;
import ast.jinjaHtml.ExpressionNode;

public class LiteralNode extends AbstractNode implements ExpressionNode {

    private final Object value;

    // النوع: يمكن أن يكون String, Integer, Double, Boolean
    public LiteralNode(Object value, int lineNumber) {
        super(lineNumber);
        this.value = value;
    }

    public Object getValue() {
        return value;
    }

    @Override
    public void accept(AstVisitor visitor) {
        visitor.visitLiteralNode(this); // يجب إضافة هذا المتود للـ Visitor
    }
}
