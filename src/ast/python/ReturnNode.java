package ast.python;

public class ReturnNode extends ASTNode {
    private ASTNode value;

    public ReturnNode(ASTNode value, int lineNumber) {
        super("Return", lineNumber);
        this.value = value;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ")");
        if (value != null) value.print(indent + "  ");
    }
}
