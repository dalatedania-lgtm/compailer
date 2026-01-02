package ast.python;

import java.util.List;

public class ListNode extends ExprNode {
    private List<ExprNode> elements;
    public ListNode(List<ExprNode> elements, int lineNumber) { super("List", lineNumber); this.elements = elements; }
    @Override public void print(String indent) { System.out.println(indent + nodeName + " (line " + lineNumber + ")"); for (ExprNode e: elements) e.print(indent + "  "); }
}
