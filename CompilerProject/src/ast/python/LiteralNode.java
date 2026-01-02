package ast.python;

public class LiteralNode extends ExprNode {
    private String value;
    public LiteralNode(String value, int lineNumber) { super("Literal", lineNumber); this.value = value; }
    @Override public void print(String indent) { System.out.println(indent + nodeName + " (line " + lineNumber + "): " + value); }
}
