package ast.jinjaHtml.nodes;

import ast.jinjaHtml.AbstractNode;
import ast.jinjaHtml.AstVisitor;
import ast.jinjaHtml.ExpressionNode;

import java.util.List;

public class FilterExpressionNode extends AbstractNode implements ExpressionNode {

    // التعبير الذي يتم تطبيق الفلاتر عليه (مثلاً: total أو cart_items)
    private final ExpressionNode baseExpression;

    // قائمة باستدعاءات الفلاتر (قد يكون callNode أو شيء أبسط)
    private final List<CallNode> filters;

    public FilterExpressionNode(ExpressionNode baseExpression, List<CallNode> filters, int lineNumber) {
        super(lineNumber);
        this.baseExpression = baseExpression;
        this.filters = filters;
    }

    public ExpressionNode getBaseExpression() {
        return baseExpression;
    }

    public List<CallNode> getFilters() {
        return filters;
    }

    @Override
    public void accept(AstVisitor visitor) {
        visitor.visitFilterExpressionNode(this); // يجب إضافة هذا المتود للـ Visitor
    }
}
