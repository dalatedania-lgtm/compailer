package ast.jinjaHtml.nodes;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents text content in the AST.
 */
public class TextNode extends JinjaASTNode {
    private String text;

    public TextNode(String text, int lineNumber) {
        super("Text", lineNumber);
        this.text = text;
    }

    public String getText() {
        return text;
    }

    @Override
    public List<JinjaASTNode> getChildren() {
        return new ArrayList<>();
    }

    @Override
    public void print(String indent) {
        String displayText = text.length() > 30 ? text.substring(0, 27) + "..." : text;
        displayText = displayText.replace("\n", "\\n").replace("\r", "\\r");
        System.out.println(indent + "Text (line " + lineNumber + "): \"" + displayText + "\"");
    }
}
