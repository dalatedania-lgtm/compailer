package ast.css;

public class SimpleSelectorNode extends ASTNode {
    String value;

    public SimpleSelectorNode(String value, int lineNumber) {
        super("SimpleSelectorNode", lineNumber);
        this.value = value;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + ": " + value + " (line " + lineNumber + ")");
    }
}
