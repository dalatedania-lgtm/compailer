package ast.python;

public class DecoratorNode extends ASTNode {
    private ASTNode target;

    public DecoratorNode(ASTNode target, int lineNumber) {
        super("Decorator", lineNumber);
        this.target = target;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ")");
        target.print(indent + "  ");
    }
}
