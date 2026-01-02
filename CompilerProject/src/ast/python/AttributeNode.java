package ast.python;

public class AttributeNode extends ExprNode {
    private ExprNode obj;
    private String attr;
    public AttributeNode(ExprNode obj, String attr, int lineNumber) { super("Attribute", lineNumber); this.obj = obj; this.attr = attr; }
    @Override public void print(String indent) { System.out.println(indent + nodeName + " (line " + lineNumber + ") attr=" + attr); obj.print(indent + "  "); }
}
