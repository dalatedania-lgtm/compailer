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

    public void addSimpleSelector(SimpleSelectorNode selector) {
        parts.add(selector);
    }

    public void addPseudoClass(PseudoClassNode pseudoClass) {
        parts.add(pseudoClass);
    }

    public void addAttributeSelector(AttributeSelectorNode attrSelector) {
        parts.add(attrSelector);
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ")");
        for (ASTNode p : parts) {
            p.printTree(indent + "  ");
        }
    }
}
