package AST.nodes;

import AST.AbstractNode;
import AST.AstNode;
import AST.AstVisitor;
import AST.ContentNode;

import java.util.List;
public  class TemplateNode extends AbstractNode implements AstNode { // يجب أن يطبق AstNode ليعرف أنه عقدة

    private final List<ContentNode> body;

    public TemplateNode(List<ContentNode> body, int lineNumber) {
        super(lineNumber);
        this.body = body;
    }

    public List<ContentNode> getBody() {
        return body;
    }

    // متود accept غير مطبق بعد (لأن AstVisitor غير موجود)

    @Override
    public String toString() {
        return String.format("%s [Line %d]: %d elements",
                getNodeName(), getLineNumber(), body.size());
    }

    @Override
    public void accept(AstVisitor visitor) {

    }
}
