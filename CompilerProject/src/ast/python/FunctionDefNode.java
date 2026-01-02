package ast.python;

import java.util.List;

public class FunctionDefNode extends ASTNode {
    private String name;
    private List<String> params;
    private List<ASTNode> body;

    public FunctionDefNode(String name, List<String> params, List<ASTNode> body, int lineNumber) {
        super("FunctionDef", lineNumber);
        this.name = name;
        this.params = params;
        this.body = body;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ") name=" + name + " params=" + params);
        for (ASTNode stmt : body) {
            stmt.print(indent + "  ");
        }
    }
}
