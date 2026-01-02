package ast.jinjaHtml;

import ast.jinjaHtml.nodes.*;

public interface AstVisitor {

    // ----------------------------------------------------
    // I. الهيكل العام (الجذر والعناصر الأساسية)

    // لزيارة العقدة الجذرية
    public void visitTemplateNode(TemplateNode node);

    // لزيارة تعريف البلوك
    public void visitBlockDefNode(BlockDefNode node);

    // لزيارة النص العادي (HTML)
    public void visitTextNode(TextNode node);

    // لزيارة عبارة extends
    public    void visitExtendsNode(ExtendsNode node);

    // ----------------------------------------------------
    // II. عبارات التحكم (Statements) - سنضيفها لاحقاً

    public void visitIfConditionNode(IfConditionNode node);
    public void visitForLoopNode(ForLoopNode node);
    public void visitAssignmentNode(AssignmentNode node);

    // ----------------------------------------------------
    // III. التعابير (Expressions) - سنضيفها لاحقاً

    public void visitVariableNode(VariableNode node);
    public void visitBinaryOpNode(BinaryOpNode node);
    public void visitLiteralNode(LiteralNode node);

    void visitUnaryOpNode(UnaryOpNode node);

    void visitCallNode(CallNode node);

    void visitFilterExpressionNode(FilterExpressionNode node);
}
