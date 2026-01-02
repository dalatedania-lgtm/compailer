package ast.css;

import java.util.ArrayList;
import java.util.List;

public class SelectorNode extends ASTNode {
    List<ASTNode> parts = new ArrayList<>(); // simpleSelector, pseudoClass, attributeSelector

    public SelectorNode(int lineNumber) {
        super("SelectorNode", lineNumber);
    }

    public void addPart(ASTNode part) {
        parts.add(part);
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ")");
        for (ASTNode p : parts) {
            p.printTree(indent + "  ");
        }
    }
}

