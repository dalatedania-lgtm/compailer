package ast.python;

public class GlobalNode extends ASTNode {
    private String variable;

    public GlobalNode(String variable, int lineNumber) {
        super("Global", lineNumber);
        this.variable = variable;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ") var=" + variable);
    }
}
