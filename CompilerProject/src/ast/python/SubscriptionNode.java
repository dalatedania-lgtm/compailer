package ast.python;

public class SubscriptionNode extends ExprNode {
    private ExprNode obj, index;
    public SubscriptionNode(ExprNode obj, ExprNode index, int lineNumber) { super("Subscription", lineNumber); this.obj = obj; this.index = index; }
    @Override public void print(String indent) { System.out.println(indent + nodeName + " (line " + lineNumber + ")"); obj.print(indent + "  "); index.print(indent + "  "); }
}
