package AST.nodes;

import AST.AbstractNode;
import AST.AstVisitor;
import AST.ContentNode;

import java.util.List;

public class BlockDefNode extends AbstractNode implements ContentNode {

    private final String blockName;
    private final List<ContentNode> body;

    public BlockDefNode(String blockName, List<ContentNode> body, int lineNumber) {
        super(lineNumber);
        this.blockName = blockName;
        this.body = body;
    }

    public String getBlockName() {
        return blockName;
    }

    public List<ContentNode> getBody() {
        return body;
    }


    public void accept(AstVisitor visitor) {
        // سيتم إضافة الاستدعاء الحقيقي لاحقاً
    }
}
