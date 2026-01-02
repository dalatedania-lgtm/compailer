package ast.python;



import java.util.List;

public class DictNode extends ExprNode {
    private List<Pair<String, ExprNode>> items;
    public DictNode(List<Pair<String, ExprNode>> items, int lineNumber) { super("Dict", lineNumber); this.items = items; }
    @Override public void print(String indent) { System.out.println(indent + nodeName + " (line " + lineNumber + ")"); for(Pair<String, ExprNode> p: items){ System.out.println(indent+"  Key: "+p.getKey()); p.getValue().print(indent+"    "); } }
}



