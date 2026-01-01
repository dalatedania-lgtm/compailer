package ast.css;

import java.util.ArrayList;
import java.util.List;

public class FunctionNode extends ValueItemNode {
    String name;
    List<ValueItemNode> args = new ArrayList<>();

    public FunctionNode(String name, int lineNumber) {
        super("FunctionNode", lineNumber);
        this.name = name;
    }

    public FunctionNode(String name, List<ValueItemNode> args, int lineNumber) {
        super("FunctionNode", lineNumber);
        this.name = name;
        this.args = args;
    }

    public void addArg(ValueItemNode arg) {
        args.add(arg);
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + ": " + name + " (line " + lineNumber + ")");
        for (ValueItemNode a : args) {
            a.printTree(indent + "  ");
        }
    }
}
