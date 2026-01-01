package ast.css;

import java.util.ArrayList;
import java.util.List;

public class StylesheetNode extends ASTNode {
    List<RuleNode> rules = new ArrayList<>();

    public StylesheetNode(int lineNumber) {
        super("StylesheetNode", lineNumber);
    }

    public void addRule(RuleNode rule) {
        rules.add(rule);
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ")");
        for (RuleNode r : rules) {
            r.printTree(indent + "  ");
        }
    }
}

