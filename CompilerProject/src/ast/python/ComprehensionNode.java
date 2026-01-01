package ast.python;

public class ComprehensionNode extends ExprNode {
    private ExprNode expr;
    private String var;
    private ExprNode iterable;
    private ExprNode condition;
    public ComprehensionNode(ExprNode expr, String var, ExprNode iterable, ExprNode condition, int lineNumber) {
        super("Comprehension", lineNumber); this.expr=expr; this.var=var; this.iterable=iterable; this.condition=condition;
    }
    @Override public void print(String indent) {
        System.out.println(indent+nodeName+" (line "+lineNumber+") var="+var);
        System.out.println(indent+"  Expr:"); expr.print(indent+"    ");
        System.out.println(indent+"  Iterable:"); iterable.print(indent+"    ");
        if(condition!=null){ System.out.println(indent+"  Condition:"); condition.print(indent+"    "); }
    }
}
