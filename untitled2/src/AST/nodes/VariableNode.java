package AST.nodes;

import AST.AbstractNode;
import AST.AstVisitor;
import AST.ExpressionNode;

import java.util.List;

public class VariableNode extends AbstractNode implements ExpressionNode {

    // اسم المتغير الأساسي (مثلاً: "product")
    private final String baseName;

    // قائمة بأسماء الأعضاء الإضافية (مثلاً: ["name"] في product.name)
    private final List<String> memberChain;

    public VariableNode(String baseName, List<String> memberChain, int lineNumber) {
        super(lineNumber);
        this.baseName = baseName;
        this.memberChain = memberChain;
    }

    public String getBaseName() {
        return baseName;
    }

    public List<String> getMemberChain() {
        return memberChain;
    }

    @Override
    public void accept(AstVisitor visitor) {
        visitor.visitVariableNode(this); // يجب إضافة هذا المتود للـ Visitor
    }
}
