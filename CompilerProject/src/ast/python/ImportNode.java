package ast.python;

import java.util.List;

public class ImportNode extends ASTNode {
    private String module;
    private List<String> identifiers;

    public ImportNode(String module, List<String> identifiers, int lineNumber) {
        super("Import", lineNumber);
        this.module = module;
        this.identifiers = identifiers;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ") from " + module + " import " + identifiers);
    }
}
