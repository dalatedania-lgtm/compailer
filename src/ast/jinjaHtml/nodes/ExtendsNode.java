package ast.jinjaHtml.nodes;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Jinja extends statement {% extends "template" %}.
 */
public class ExtendsNode extends JinjaASTNode {
    private String templateName;

    public ExtendsNode(String templateName, int lineNumber) {
        super("Extends", lineNumber);
        this.templateName = templateName;
    }

    public String getTemplateName() {
        return templateName;
    }

    @Override
    public List<JinjaASTNode> getChildren() {
        return new ArrayList<>();
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "Extends (line " + lineNumber + "): " + templateName);
    }
}
