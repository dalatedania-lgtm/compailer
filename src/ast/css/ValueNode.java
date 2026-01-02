package ast.css;

import java.util.ArrayList;
import java.util.List;

public class ValueNode extends ASTNode {
    List<ValueItemNode> items = new ArrayList<>();

    public ValueNode(int lineNumber) {
        super("ValueNode", lineNumber);
    }

    public void addItem(ValueItemNode item) {
        items.add(item);
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ")");
        for (ValueItemNode v : items) {
            v.printTree(indent + "  ");
        }
    }
}
