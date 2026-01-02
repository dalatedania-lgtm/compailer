package ast.python;

import java.util.List;

public class ProgramNode extends ASTNode {
    private List<ASTNode> statements;

    public ProgramNode(List<ASTNode> statements) {
        super("Program", 0);
        this.statements = statements;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + nodeName);
        for (ASTNode stmt : statements) {
            stmt.print(indent + "  ");
        }
    }
}
