package ast.jinjaHtml;

public interface AstNode {
    void accept(AstVisitor visitor);
    // أزلنا متود accept مؤقتاً!

    int getLineNumber();

    String getNodeName();
}
