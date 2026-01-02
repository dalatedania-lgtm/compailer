package ast.css;

import java.util.ArrayList;
import java.util.List;

public class SelectorGroupNode extends ASTNode {
    List<SelectorNode> selectors = new ArrayList<>();

    public SelectorGroupNode(int lineNumber) {
        super("SelectorGroupNode", lineNumber);
    }

    public void addSelector(SelectorNode sel) {
        selectors.add(sel);
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ")");
        for (SelectorNode s : selectors) {
            s.printTree(indent + "  ");
        }
    }
}

