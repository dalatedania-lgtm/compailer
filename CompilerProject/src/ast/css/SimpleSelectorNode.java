package ast.css;

public class SimpleSelectorNode extends ASTNode {
    String type; // "element", "class", or "pseudo"
    String value;

    public SimpleSelectorNode(String type, String value, int lineNumber) {
        super("SimpleSelectorNode", lineNumber);
        this.type = type;
        this.value = value;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + " [" + type + "]: " + value + " (line " + lineNumber + ")");
    }
}
