package ast.css;

public abstract class ASTNode {
    String nodeName;
    int lineNumber;

    public ASTNode(String nodeName, int lineNumber) {
        this.nodeName = nodeName;
        this.lineNumber = lineNumber;
    }

    public abstract void printTree(String indent);
}

