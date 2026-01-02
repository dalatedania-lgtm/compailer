package ast.python;

public class BinaryOpNode extends ExprNode {
    private String op;
    private ExprNode left, right;
    public BinaryOpNode(ExprNode left, String op, ExprNode right, int lineNumber) { super("BinaryOp", lineNumber); this.left = left; this.op = op; this.right = right; }
    @Override public void print(String indent) { System.out.println(indent + nodeName + " (line " + lineNumber + ") op=" + op); left.print(indent + "  "); right.print(indent + "  "); }
}
