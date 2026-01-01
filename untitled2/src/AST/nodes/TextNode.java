package AST.nodes;

import AST.AbstractNode;
import AST.AstVisitor;
import AST.ContentNode;

public class TextNode extends AbstractNode implements ContentNode {

    private final String text;

    public TextNode(String text, int lineNumber) {
        super(lineNumber);
        this.text = text;
    }

    public String getText() {
        return text;
    }

    // متود الـ Visitor (ستظهر مشكلة AstVisitor حتى ننشئها)
    @Override
    public void accept(AstVisitor visitor) {
        // سيتم إضافة الاستدعاء الحقيقي لاحقاً
    }

    @Override
    public String toString() {
        String snippet = text.trim().substring(0, Math.min(text.trim().length(), 30));
        return String.format("%s [Line %d]: \"%s...\"",
                getNodeName(), getLineNumber(), snippet.replace('\n', ' '));
    }
}
