package ast.css;

import java.util.List;
import java.util.ArrayList;

public class BlockNode extends ASTNode {
    List<DeclarationNode> declarations = new ArrayList<>();

    public BlockNode(int lineNumber) {
        super("BlockNode", lineNumber);
    }

    public void addDeclaration(DeclarationNode dec) {
        declarations.add(dec);
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ")");
        for (DeclarationNode d : declarations) {
            d.printTree(indent + "  ");
        }
    }
}
