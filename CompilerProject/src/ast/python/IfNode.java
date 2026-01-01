package ast.python;

import java.util.List;

public class IfNode extends ASTNode {
    private ASTNode condition;
    private List<ASTNode> thenBlock;
    private List<ASTNode> elseBlock;

    public IfNode(ASTNode condition, List<ASTNode> thenBlock, List<ASTNode> elseBlock, int lineNumber) {
        super("If", lineNumber);
        this.condition = condition;
        this.thenBlock = thenBlock;
        this.elseBlock = elseBlock;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ")");
        System.out.println(indent + "  Condition:");
        condition.print(indent + "    ");
        System.out.println(indent + "  Then:");
        for (ASTNode stmt : thenBlock) stmt.print(indent + "    ");
        if (elseBlock != null) {
            System.out.println(indent + "  Else:");
            for (ASTNode stmt : elseBlock) stmt.print(indent + "    ");
        }
    }
}

