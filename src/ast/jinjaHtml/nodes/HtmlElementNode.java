package ast.jinjaHtml.nodes;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents an HTML element in the AST.
 */
public class HtmlElementNode extends JinjaASTNode {
    private String tagName;
    private Map<String, String> attributes = new HashMap<>();
    private List<JinjaASTNode> children = new ArrayList<>();
    private boolean selfClosing = false;

    public HtmlElementNode(String tagName, int lineNumber) {
        super("HtmlElement", lineNumber);
        this.tagName = tagName;
    }

    public void addAttribute(String name, String value) {
        attributes.put(name, value);
    }

    public void addChild(JinjaASTNode child) {
        if (child != null) {
            children.add(child);
        }
    }

    public String getTagName() {
        return tagName;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public void setSelfClosing(boolean selfClosing) {
        this.selfClosing = selfClosing;
    }

    @Override
    public List<JinjaASTNode> getChildren() {
        return children;
    }

    @Override
    public void print(String indent) {
        StringBuilder attrStr = new StringBuilder();
        for (Map.Entry<String, String> attr : attributes.entrySet()) {
            attrStr.append(" ").append(attr.getKey()).append("=").append(attr.getValue());
        }
        System.out.println(indent + "HtmlElement (line " + lineNumber + "): <" + tagName + attrStr + ">");
        for (JinjaASTNode child : children) {
            child.print(indent + "  ");
        }
    }
}
