package ast.css;

public class DeclarationNode extends ASTNode {
    String property;
    ValueNode value;

    public DeclarationNode(String property, ValueNode value, int lineNumber) {
        super("DeclarationNode", lineNumber);
        this.property = property;
        this.value = value;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + ": " + property + " (line " + lineNumber + ")");
        value.printTree(indent + "  ");
    }
}
