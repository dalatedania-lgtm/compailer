package visitor;

import Antlr4.JinjaHtmlParser;
import Antlr4.JinjaHtmlParserBaseVisitor;
import ast.jinja.*;
import org.antlr.v4.runtime.tree.TerminalNode;

/**
 * Visitor for JinjaHtml parse tree that builds the AST.
 * Implements the Visitor Pattern to traverse the parse tree and construct
 * abstract syntax tree nodes with proper line numbers.
 */
public class JinjaASTVisitor extends JinjaHtmlParserBaseVisitor<JinjaASTNode> {

    // ==================== Template (Root) ====================
    @Override
    public JinjaASTNode visitTemplate(JinjaHtmlParser.TemplateContext ctx) {
        TemplateNode template = new TemplateNode(ctx.getStart().getLine());

        for (JinjaHtmlParser.ContentContext content : ctx.content()) {
            JinjaASTNode node = visit(content);
            template.addContent(node);
        }

        return template;
    }

    // ==================== Content ====================
    @Override
    public JinjaASTNode visitContent(JinjaHtmlParser.ContentContext ctx) {
        if (ctx.htmlElement() != null) {
            return visit(ctx.htmlElement());
        } else if (ctx.HTML_TEXT() != null) {
            return new TextNode(ctx.HTML_TEXT().getText(), ctx.getStart().getLine());
        } else if (ctx.jinjaStatement() != null) {
            return visit(ctx.jinjaStatement());
        } else if (ctx.jinjaExpression() != null) {
            return visit(ctx.jinjaExpression());
        } else if (ctx.DOCTYPE() != null) {
            return new TextNode(ctx.DOCTYPE().getText(), ctx.getStart().getLine());
        } else if (ctx.HTML_TAG_CLOSE() != null) {
            return new TextNode(ctx.HTML_TAG_CLOSE().getText(), ctx.getStart().getLine());
        }
        return null;
    }

    // ==================== HTML Element ====================
    @Override
    public JinjaASTNode visitHtmlElement(JinjaHtmlParser.HtmlElementContext ctx) {
        String tagName = "";
        if (ctx.openTag() != null && ctx.openTag().HTML_TAG_OPEN() != null) {
            tagName = ctx.openTag().HTML_TAG_OPEN().getText();
            // Extract tag name from <tagname
            if (tagName.startsWith("<")) {
                tagName = tagName.substring(1);
            }
        }

        HtmlElementNode element = new HtmlElementNode(tagName, ctx.getStart().getLine());

        // Process attributes
        if (ctx.openTag() != null && ctx.openTag().tagBody() != null) {
            for (TerminalNode attr : ctx.openTag().tagBody().ATTRIBUTE_NAME()) {
                element.addAttribute(attr.getText(), "");
            }
        }

        // Process children
        for (JinjaHtmlParser.ContentContext content : ctx.content()) {
            JinjaASTNode child = visit(content);
            element.addChild(child);
        }

        return element;
    }

    // ==================== Jinja Expression {{ ... }} ====================
    @Override
    public JinjaASTNode visitJinjaExpression(JinjaHtmlParser.JinjaExpressionContext ctx) {
        String expression = "";
        if (ctx.expression() != null) {
            expression = ctx.expression().getText();
        }
        return new JinjaExpressionNode(expression, ctx.getStart().getLine());
    }

    // ==================== Jinja Statement {% ... %} ====================
    @Override
    public JinjaASTNode visitJinjaStatement(JinjaHtmlParser.JinjaStatementContext ctx) {
        if (ctx.statement() != null) {
            return visit(ctx.statement());
        }
        return null;
    }

    // ==================== Statement ====================
    @Override
    public JinjaASTNode visitStatement(JinjaHtmlParser.StatementContext ctx) {
        if (ctx.extendsStmt() != null) {
            return visit(ctx.extendsStmt());
        } else if (ctx.blockDef() != null) {
            return visit(ctx.blockDef());
        } else if (ctx.ifStmt() != null) {
            return visit(ctx.ifStmt());
        } else if (ctx.forStmt() != null) {
            return visit(ctx.forStmt());
        } else if (ctx.setStmt() != null) {
            return visit(ctx.setStmt());
        }
        return null;
    }

    // ==================== Extends Statement ====================
    @Override
    public JinjaASTNode visitExtendsStmt(JinjaHtmlParser.ExtendsStmtContext ctx) {
        String templateName = "";
        if (ctx.expression() != null) {
            templateName = ctx.expression().getText();
        }
        return new ExtendsNode(templateName, ctx.getStart().getLine());
    }

    // ==================== Block Definition ====================
    @Override
    public JinjaASTNode visitBlockDef(JinjaHtmlParser.BlockDefContext ctx) {
        String blockName = "";
        if (ctx.IDENTIFIER() != null) {
            blockName = ctx.IDENTIFIER().getText();
        }

        BlockDefNode blockDef = new BlockDefNode(blockName, ctx.getStart().getLine());

        for (JinjaHtmlParser.ContentContext content : ctx.content()) {
            JinjaASTNode node = visit(content);
            blockDef.addContent(node);
        }

        return blockDef;
    }

    // ==================== If Statement ====================
    @Override
    public JinjaASTNode visitIfStmt(JinjaHtmlParser.IfStmtContext ctx) {
        String condition = "";
        if (ctx.expression(0) != null) {
            condition = ctx.expression(0).getText();
        }

        IfNode ifNode = new IfNode(condition, ctx.getStart().getLine());

        // Note: The grammar mixes all content in a single list.
        // For a more complete implementation, you would need to track
        // which content appears before/after the ELSE token.
        for (JinjaHtmlParser.ContentContext content : ctx.content()) {
            JinjaASTNode node = visit(content);
            ifNode.addThenNode(node);
        }

        return ifNode;
    }

    // ==================== For Statement ====================
    @Override
    public JinjaASTNode visitForStmt(JinjaHtmlParser.ForStmtContext ctx) {
        String variable = "";
        String iterable = "";

        if (ctx.IDENTIFIER() != null) {
            variable = ctx.IDENTIFIER().getText();
        }
        if (ctx.expression() != null) {
            iterable = ctx.expression().getText();
        }

        ForLoopNode forLoop = new ForLoopNode(variable, iterable, ctx.getStart().getLine());

        for (JinjaHtmlParser.ContentContext content : ctx.content()) {
            JinjaASTNode node = visit(content);
            forLoop.addBodyNode(node);
        }

        return forLoop;
    }

    // ==================== Set Statement ====================
    @Override
    public JinjaASTNode visitSetStmt(JinjaHtmlParser.SetStmtContext ctx) {
        // Set statement represented as a simple text node
        return new TextNode("{% set ... %}", ctx.getStart().getLine());
    }
}
