package ast.css;

public class LiteralNode extends ValueItemNode {
    String value;

    public LiteralNode(String value, int lineNumber) {
        super("LiteralNode", lineNumber);
        this.value = value;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + ": " + value + " (line " + lineNumber + ")");
    }
}
