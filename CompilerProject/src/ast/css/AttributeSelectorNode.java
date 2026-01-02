package ast.css;

public class AttributeSelectorNode extends ASTNode {
    String attribute;
    String value;

    public AttributeSelectorNode(String attribute, String value, int lineNumber) {
        super("AttributeSelectorNode", lineNumber);
        this.attribute = attribute;
        this.value = value;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + ": [" + attribute + "=" + value + "] (line " + lineNumber + ")");
    }
}
