package ast.python;

import java.util.List;

public class CallNode extends ExprNode {
    private ExprNode func;
    private List<ExprNode> args;
    public CallNode(ExprNode func, List<ExprNode> args, int lineNumber) { super("Call", lineNumber); this.func = func; this.args = args; }
    @Override public void print(String indent) { System.out.println(indent + nodeName + " (line " + lineNumber + ")"); func.print(indent + "  "); for(ExprNode arg: args) arg.print(indent + "  "); }
}
