package AST;

// File: com/yourproject/ast/AstNode.java


public interface AstNode {
    void accept(AstVisitor visitor);
    // أزلنا متود accept مؤقتاً!

    int getLineNumber();

    String getNodeName();
}