package ast.jinjaHtml.nodes;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class for all JinjaHtml AST nodes.
 * Each node contains line number for debugging and display purposes.
 */
public abstract class JinjaASTNode {
    protected int lineNumber;
    protected String nodeName;

    public JinjaASTNode(String nodeName, int lineNumber) {
        this.nodeName = nodeName;
        this.lineNumber = lineNumber;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public String getNodeName() {
        return nodeName;
    }

    public abstract void print(String indent);

    public abstract List<JinjaASTNode> getChildren();
}
