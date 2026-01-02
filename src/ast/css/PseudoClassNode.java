package ast.css;

public class PseudoClassNode extends ASTNode {
    String value;

    public PseudoClassNode(String value, int lineNumber) {
        super("PseudoClassNode", lineNumber);
        this.value = value;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + ": " + value + " (line " + lineNumber + ")");
    }
}

