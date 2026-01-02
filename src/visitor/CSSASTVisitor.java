package visitor;






import Antlr4.CSSParser;
import Antlr4.CSSParserBaseVisitor;
import ast.css.*;
import org.antlr.v4.runtime.tree.RuleNode;

import java.util.ArrayList;
import java.util.List;

/**
 * Visitor class that traverses the CSS ANTLR parse tree and builds an AST.
 * Implements OOP concepts: inheritance (extends CSSParserBaseVisitor)
 * and polymorphism (overrides visit methods).
 */
public class CSSASTVisitor extends CSSParserBaseVisitor<ASTNode> {

    // ==================== Stylesheet (Root) ====================
    @Override
    public ASTNode visitStylesheet(CSSParser.StylesheetContext ctx) {
        StylesheetNode stylesheet = new StylesheetNode(ctx.getStart().getLine());
        for (CSSParser.RuleContext ruleCtx : ctx.rule_()) {
            RuleNode rule = (RuleNode) visit(ruleCtx);
            if (rule != null) {
                stylesheet.addRule(rule);
            }
        }
        return stylesheet;
    }

    // ==================== Rule ====================
    @Override
    public ASTNode visitRule(CSSParser.RuleContext ctx) {
        RuleNode rule = new RuleNode(ctx.getStart().getLine());

        // Visit selector group
        if (ctx.selectorGroup() != null) {
            SelectorGroupNode selectorGroup = (SelectorGroupNode) visit(ctx.selectorGroup());
            rule.setSelectorGroup(selectorGroup);
        }

        // Visit block
        if (ctx.block() != null) {
            BlockNode block = (BlockNode) visit(ctx.block());
            rule.setBlock(block);
        }

        return rule;
    }

    // ==================== Selector Group ====================
    @Override
    public ASTNode visitSelectorGroup(CSSParser.SelectorGroupContext ctx) {
        SelectorGroupNode group = new SelectorGroupNode(ctx.getStart().getLine());
        for (CSSParser.SelectorContext selCtx : ctx.selector()) {
            SelectorNode selector = (SelectorNode) visit(selCtx);
            if (selector != null) {
                group.addSelector(selector);
            }
        }
        return group;
    }

    // ==================== Selector ====================
    @Override
    public ASTNode visitSelector(CSSParser.SelectorContext ctx) {
        SelectorNode selector = new SelectorNode(ctx.getStart().getLine());

        // Add simple selectors
        for (CSSParser.SimpleSelectorContext ssCtx : ctx.simpleSelector()) {
            SimpleSelectorNode simpleSelector = (SimpleSelectorNode) visit(ssCtx);
            if (simpleSelector != null) {
                selector.addSimpleSelector(simpleSelector);
            }
        }

        // Add pseudo classes
        for (CSSParser.PseudoClassContext pcCtx : ctx.pseudoClass()) {
            PseudoClassNode pseudoClass = (PseudoClassNode) visit(pcCtx);
            if (pseudoClass != null) {
                selector.addPseudoClass(pseudoClass);
            }
        }

        // Add attribute selectors
        for (CSSParser.AttributeSelectorContext asCtx : ctx.attributeSelector()) {
            AttributeSelectorNode attrSelector = (AttributeSelectorNode) visit(asCtx);
            if (attrSelector != null) {
                selector.addAttributeSelector(attrSelector);
            }
        }

        return selector;
    }

    // ==================== Simple Selector ====================
    @Override
    public ASTNode visitSimpleSelector(CSSParser.SimpleSelectorContext ctx) {
        String type;
        String value;

        if (ctx.DOT() != null) {
            // Class selector: .className
            type = "class";
            value = ctx.IDENT().getText();
        } else if (ctx.COLON() != null) {
            // Pseudo selector: :pseudo
            type = "pseudo";
            value = ctx.IDENT().getText();
        } else {
            // Element selector: elementName
            type = "element";
            value = ctx.IDENT().getText();
        }

        return new SimpleSelectorNode(type, value, ctx.getStart().getLine());
    }

    // ==================== Pseudo Class ====================
    @Override
    public ASTNode visitPseudoClass(CSSParser.PseudoClassContext ctx) {
        String name = ctx.IDENT().getText();
        return new PseudoClassNode(name, ctx.getStart().getLine());
    }

    // ==================== Attribute Selector ====================
    @Override
    public ASTNode visitAttributeSelector(CSSParser.AttributeSelectorContext ctx) {
        String attribute = ctx.IDENT().getText();
        String value = ctx.STRING().getText();
        return new AttributeSelectorNode(attribute, value, ctx.getStart().getLine());
    }

    // ==================== Block ====================
    @Override
    public ASTNode visitBlock(CSSParser.BlockContext ctx) {
        BlockNode block = new BlockNode(ctx.getStart().getLine());
        for (CSSParser.DeclarationContext declCtx : ctx.declaration()) {
            DeclarationNode declaration = (DeclarationNode) visit(declCtx);
            if (declaration != null) {
                block.addDeclaration(declaration);
            }
        }
        return block;
    }

    // ==================== Declaration ====================
    @Override
    public ASTNode visitDeclaration(CSSParser.DeclarationContext ctx) {
        String property = ctx.property().getText();
        ValueNode value = (ValueNode) visit(ctx.value());
        return new DeclarationNode(property, value, ctx.getStart().getLine());
    }

    // ==================== Value ====================
    @Override
    public ASTNode visitValue(CSSParser.ValueContext ctx) {
        ValueNode value = new ValueNode(ctx.getStart().getLine());
        for (CSSParser.ValueItemContext itemCtx : ctx.valueItem()) {
            ValueItemNode item = (ValueItemNode) visit(itemCtx);
            if (item != null) {
                value.addItem(item);
            }
        }
        return value;
    }

    // ==================== Value Item ====================
    @Override
    public ASTNode visitValueItem(CSSParser.ValueItemContext ctx) {
        if (ctx.literal() != null) {
            return visit(ctx.literal());
        } else if (ctx.function() != null) {
            return visit(ctx.function());
        } else if (ctx.COMMA() != null) {
            return new LiteralNode(",", ctx.getStart().getLine());
        } else if (ctx.SLASH() != null) {
            return new LiteralNode("/", ctx.getStart().getLine());
        }
        return null;
    }

    // ==================== Literal ====================
    @Override
    public ASTNode visitLiteral(CSSParser.LiteralContext ctx) {
        String value = ctx.getText();
        return new LiteralNode(value, ctx.getStart().getLine());
    }

    // ==================== Function ====================
    @Override
    public ASTNode visitFunction(CSSParser.FunctionContext ctx) {
        String name = ctx.IDENT().getText();
        List<ValueItemNode> args = new ArrayList<>();

        if (ctx.functionArgs() != null) {
            for (CSSParser.ValueItemContext itemCtx : ctx.functionArgs().valueItem()) {
                ValueItemNode item = (ValueItemNode) visit(itemCtx);
                if (item != null) {
                    args.add(item);
                }
            }
        }

        return new FunctionNode(name, args, ctx.getStart().getLine());
    }
}
