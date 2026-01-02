package ast.jinjaHtml.nodes;

import ast.jinjaHtml.AbstractNode;
import ast.jinjaHtml.AstVisitor;
import ast.jinjaHtml.ContentNode;
import ast.jinjaHtml.ExpressionNode;

import java.util.List;

public class IfConditionNode extends AbstractNode implements ContentNode {

    // **التصحيح:** تم جعل IfCase كلاسًا داخليًا ثابتًا (Nested Static Class)
    public static class IfCase {
        // الشرط. يكون null في حالة الـ 'else'.
        public final ExpressionNode condition;

        // محتوى البلوك الشرطي
        public final List<ContentNode> body;

        public IfCase(ExpressionNode condition, List<ContentNode> body) {
            this.condition = condition;
            this.body = body;
        }
    }

    private final List<IfCase> cases; // يتضمن جميع الحالات (if, elifs, else)

    public IfConditionNode(List<IfCase> cases, int lineNumber) {
        super(lineNumber);
        this.cases = cases;
    }

    public List<IfCase> getCases() {
        return cases;
    }

    @Override
    public void accept(AstVisitor visitor) {
        visitor.visitIfConditionNode(this);
    }
}
