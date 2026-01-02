package ast.css;

public class RuleNode extends ASTNode
{
    SelectorGroupNode selectorGroup;
    BlockNode block;

    public RuleNode(int lineNumber) {
        super("RuleNode", lineNumber);
    }

    public void setSelectorGroup(SelectorGroupNode sg) {
        this.selectorGroup = sg;
    }

    public void setBlock(BlockNode block) {
        this.block = block;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + nodeName + " (line " + lineNumber + ")");
        if (selectorGroup != null) selectorGroup.printTree(indent + "  ");
        if (block != null) block.printTree(indent + "  ");
    }
}

