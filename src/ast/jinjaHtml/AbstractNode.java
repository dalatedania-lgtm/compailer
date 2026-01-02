package ast.jinjaHtml;

public abstract class AbstractNode implements AstNode {

    private final int lineNumber;

    public AbstractNode(int lineNumber) {
        this.lineNumber = lineNumber;
    }

    @Override
    public int getLineNumber() {
        return lineNumber;
    }

    // يجب تطبيقه لاحقاً
    // @Override
    // public abstract void accept(AstVisitor visitor);

    @Override
    public String getNodeName() {
        return this.getClass().getSimpleName();
    }
}
