package AST.nodes;

import AST.AbstractNode;
import AST.AstVisitor;
import AST.ContentNode;
import AST.ExpressionNode;

public class ExtendsNode extends AbstractNode implements ContentNode {

    // اسم القالب الأب يجب أن يكون تعبيراً (عادة سلسلة نصية)
    private final ExpressionNode templatePath;

    public ExtendsNode(ExpressionNode templatePath, int lineNumber) {
        super(lineNumber);
        this.templatePath = templatePath;
    }

    public ExpressionNode getTemplatePath() {
        return templatePath;
    }

    @Override
    public void accept(AstVisitor visitor) {
        // سيتم إضافة الاستدعاء الحقيقي لاحقاً
    }
}
