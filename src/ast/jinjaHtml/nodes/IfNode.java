package ast.jinjaHtml.nodes;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Jinja if statement {% if condition %} ... {% endif %}.
 */
public class IfNode extends JinjaASTNode {
    private String condition;
    private List<JinjaASTNode> thenBlock = new ArrayList<>();
    private List<JinjaASTNode> elseBlock = new ArrayList<>();

    public IfNode(String condition, int lineNumber) {
        super("If", lineNumber);
        this.condition = condition;
    }

    public String getCondition() {
        return condition;
    }

    public void addThenNode(JinjaASTNode node) {
        if (node != null) {
            thenBlock.add(node);
        }
    }

    public void addElseNode(JinjaASTNode node) {
        if (node != null) {
            elseBlock.add(node);
        }
    }

    public List<JinjaASTNode> getThenBlock() {
        return thenBlock;
    }

    public List<JinjaASTNode> getElseBlock() {
        return elseBlock;
    }

    @Override
    public List<JinjaASTNode> getChildren() {
        List<JinjaASTNode> all = new ArrayList<>(thenBlock);
        all.addAll(elseBlock);
        return all;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "If (line " + lineNumber + "): " + condition);
        System.out.println(indent + "  Then:");
        for (JinjaASTNode node : thenBlock) {
            node.print(indent + "    ");
        }
        if (!elseBlock.isEmpty()) {
            System.out.println(indent + "  Else:");
            for (JinjaASTNode node : elseBlock) {
                node.print(indent + "    ");
            }
        }
    }
}
