package AST.nodes;

import AST.AbstractNode;
import AST.AstVisitor;
import AST.ContentNode;
import AST.ExpressionNode;

import java.util.List;

public class ForLoopNode extends AbstractNode implements ContentNode {

    // المتغيرات المعرفة في الحلقة (مثلاً "item" في for item in list)
    private final List<String> loopVariables;

    // التعبير الذي يتم التكرار عليه (مثلاً "cart_items")
    private final ExpressionNode iterableExpression;

    // محتوى الحلقة
    private final List<ContentNode> body;

    public ForLoopNode(List<String> loopVariables, ExpressionNode iterableExpression, List<ContentNode> body, int lineNumber) {
        super(lineNumber);
        this.loopVariables = loopVariables;
        this.iterableExpression = iterableExpression;
        this.body = body;
    }

    public List<String> getLoopVariables() {
        return loopVariables;
    }

    public ExpressionNode getIterableExpression() {
        return iterableExpression;
    }

    public List<ContentNode> getBody() {
        return body;
    }

    @Override
    public void accept(AstVisitor visitor) {
        visitor.visitForLoopNode(this);
    }
}