package ast.python;

public class AssignmentNode extends ASTNode {
    private String variable;
    private ASTNode value;

    public AssignmentNode(String variable, ASTNode value, int lineNumber) {
        super("Assignment", lineNumber);
        this.variable = variable;
        this.value = value;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ") var=" + variable);
        value.print(indent + "  ");
    }
}
