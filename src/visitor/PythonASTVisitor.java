package visitor;


import Antlr4.PythonParser;
import Antlr4.PythonParserBaseVisitor;
import ast.python.*;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayList;
import java.util.List;

/**
 * Visitor class that traverses the ANTLR parse tree and builds an AST.
 * Implements OOP concepts: inheritance (extends PythonParserBaseVisitor)
 * and polymorphism (overrides visit methods).
 */
public class PythonASTVisitor extends PythonParserBaseVisitor<ASTNode> {

    // ==================== Program ====================
    @Override
    public ASTNode visitProgram(PythonParser.ProgramContext ctx) {
        List<ASTNode> statements = new ArrayList<>();
        for (PythonParser.StatementContext stmtCtx : ctx.statement()) {
            ASTNode node = visit(stmtCtx);
            if (node != null) {
                statements.add(node);
            }
        }
        return new ProgramNode(statements);
    }

    // ==================== Statements ====================
    @Override
    public ASTNode visitStatement(PythonParser.StatementContext ctx) {
        if (ctx.import_stmt() != null) {
            return visit(ctx.import_stmt());
        } else if (ctx.assignment() != null) {
            return visit(ctx.assignment());
        } else if (ctx.decorator() != null) {
            return visit(ctx.decorator());
        } else if (ctx.function_def() != null) {
            return visit(ctx.function_def());
        } else if (ctx.return_stmt() != null) {
            return visit(ctx.return_stmt());
        } else if (ctx.if_stmt() != null) {
            return visit(ctx.if_stmt());
        } else if (ctx.global_stmt() != null) {
            return visit(ctx.global_stmt());
        } else if (ctx.expr() != null) {
            return visit(ctx.expr());
        }
        return null; // Empty statement (NEWLINE only)
    }

    // ==================== Import Statement ====================
    @Override
    public ASTNode visitImport_stmt(PythonParser.Import_stmtContext ctx) {
        String module = ctx.IDENTIFIER().getText();
        List<String> identifiers = new ArrayList<>();
        for (TerminalNode id : ctx.identifier_list().IDENTIFIER()) {
            identifiers.add(id.getText());
        }
        return new ImportNode(module, identifiers, ctx.getStart().getLine());
    }

    // ==================== Assignment ====================
    @Override
    public ASTNode visitAssignment(PythonParser.AssignmentContext ctx) {
        String variable = ctx.IDENTIFIER().getText();
        ASTNode value = visit(ctx.expr());
        return new AssignmentNode(variable, value, ctx.getStart().getLine());
    }

    // ==================== Decorator ====================
    @Override
    public ASTNode visitDecorator(PythonParser.DecoratorContext ctx) {
        ASTNode target = visit(ctx.postfix());
        return new DecoratorNode(target, ctx.getStart().getLine());
    }

    // ==================== Function Definition ====================
    @Override
    public ASTNode visitFunction_def(PythonParser.Function_defContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        List<String> params = new ArrayList<>();
        if (ctx.param_list() != null) {
            for (TerminalNode param : ctx.param_list().IDENTIFIER()) {
                params.add(param.getText());
            }
        }
        List<ASTNode> body = new ArrayList<>();
        for (PythonParser.StatementContext stmtCtx : ctx.block().statement()) {
            ASTNode node = visit(stmtCtx);
            if (node != null) {
                body.add(node);
            }
        }
        return new FunctionDefNode(name, params, body, ctx.getStart().getLine());
    }

    // ==================== Return Statement ====================
    @Override
    public ASTNode visitReturn_stmt(PythonParser.Return_stmtContext ctx) {
        ASTNode value = null;
        if (ctx.expr() != null) {
            value = visit(ctx.expr());
        }
        return new ReturnNode(value, ctx.getStart().getLine());
    }

    // ==================== If Statement ====================
    @Override
    public ASTNode visitIf_stmt(PythonParser.If_stmtContext ctx) {
        ASTNode condition = visit(ctx.expr());

        // Then block
        List<ASTNode> thenBlock = new ArrayList<>();
        for (PythonParser.StatementContext stmtCtx : ctx.block(0).statement()) {
            ASTNode node = visit(stmtCtx);
            if (node != null) {
                thenBlock.add(node);
            }
        }

        // Else block (optional)
        List<ASTNode> elseBlock = null;
        if (ctx.block().size() > 1) {
            elseBlock = new ArrayList<>();
            for (PythonParser.StatementContext stmtCtx : ctx.block(1).statement()) {
                ASTNode node = visit(stmtCtx);
                if (node != null) {
                    elseBlock.add(node);
                }
            }
        }

        return new IfNode(condition, thenBlock, elseBlock, ctx.getStart().getLine());
    }

    // ==================== Global Statement ====================
    @Override
    public ASTNode visitGlobal_stmt(PythonParser.Global_stmtContext ctx) {
        String variable = ctx.IDENTIFIER().getText();
        return new GlobalNode(variable, ctx.getStart().getLine());
    }

    // ==================== Expressions ====================
    @Override
    public ASTNode visitExpr(PythonParser.ExprContext ctx) {
        return visit(ctx.comparison());
    }

    @Override
    public ASTNode visitComparison(PythonParser.ComparisonContext ctx) {
        ExprNode left = (ExprNode) visit(ctx.additive(0));

        if (ctx.additive().size() == 1) {
            return left;
        }

        // Handle comparison operators: !=, ==, is
        for (int i = 1; i < ctx.additive().size(); i++) {
            String op = ctx.getChild(2 * i - 1).getText(); // operator between additives
            ExprNode right = (ExprNode) visit(ctx.additive(i));
            left = new BinaryOpNode(left, op, right, ctx.getStart().getLine());
        }
        return left;
    }

    @Override
    public ASTNode visitAdditive(PythonParser.AdditiveContext ctx) {
        ExprNode left = (ExprNode) visit(ctx.postfix(0));

        if (ctx.postfix().size() == 1) {
            return left;
        }

        // Handle + operator
        for (int i = 1; i < ctx.postfix().size(); i++) {
            ExprNode right = (ExprNode) visit(ctx.postfix(i));
            left = new BinaryOpNode(left, "+", right, ctx.getStart().getLine());
        }
        return left;
    }

    // ==================== Postfix (calls, attributes, subscriptions)
    // ====================
    @Override
    public ASTNode visitPostfix(PythonParser.PostfixContext ctx) {
        ExprNode base = (ExprNode) visit(ctx.atom());

        for (PythonParser.Postfix_partContext partCtx : ctx.postfix_part()) {
            if (partCtx.call_part() != null) {
                // Function call
                List<ExprNode> args = new ArrayList<>();
                if (partCtx.call_part().arg_list() != null) {
                    for (PythonParser.ArgumentContext argCtx : partCtx.call_part().arg_list().argument()) {
                        ExprNode argExpr;
                        if (argCtx.expr() != null) {
                            argExpr = (ExprNode) visit(argCtx.expr());
                        } else {
                            argExpr = (ExprNode) visit(argCtx);
                        }
                        args.add(argExpr);
                    }
                }
                base = new CallNode(base, args, ctx.getStart().getLine());
            } else if (partCtx.attribute_part() != null) {
                // Attribute access: obj.attr
                String attr = partCtx.attribute_part().IDENTIFIER().getText();
                base = new AttributeNode(base, attr, ctx.getStart().getLine());
            } else if (partCtx.subscription_part() != null) {
                // Subscription: obj[index]
                ExprNode index = (ExprNode) visit(partCtx.subscription_part().expr());
                base = new SubscriptionNode(base, index, ctx.getStart().getLine());
            }
        }
        return base;
    }

    // ==================== Atom ====================
    @Override
    public ASTNode visitAtom(PythonParser.AtomContext ctx) {
        if (ctx.IDENTIFIER() != null) {
            return new IdentifierNode(ctx.IDENTIFIER().getText(), ctx.getStart().getLine());
        } else if (ctx.literal() != null) {
            return visit(ctx.literal());
        } else if (ctx.list_literal() != null) {
            return visit(ctx.list_literal());
        } else if (ctx.dict_literal() != null) {
            return visit(ctx.dict_literal());
        } else if (ctx.generator_expr() != null) {
            return visit(ctx.generator_expr());
        } else if (ctx.expr() != null) {
            // Parenthesized expression
            return visit(ctx.expr());
        }
        return null;
    }

    // ==================== Literal ====================
    @Override
    public ASTNode visitLiteral(PythonParser.LiteralContext ctx) {
        String value;
        if (ctx.INT() != null) {
            value = ctx.INT().getText();
        } else if (ctx.FLOAT() != null) {
            value = ctx.FLOAT().getText();
        } else if (ctx.STRING() != null) {
            value = ctx.STRING().getText();
        } else if (ctx.NONE() != null) {
            value = "None";
        } else {
            value = ctx.getText();
        }
        return new LiteralNode(value, ctx.getStart().getLine());
    }

    // ==================== List Literal ====================
    @Override
    public ASTNode visitList_literal(PythonParser.List_literalContext ctx) {
        List<ExprNode> elements = new ArrayList<>();
        if (ctx.list_items() != null) {
            // Handle expressions in list
            for (PythonParser.ExprContext exprCtx : ctx.list_items().expr()) {
                elements.add((ExprNode) visit(exprCtx));
            }
            // Handle comprehensions in list
            for (PythonParser.ComprehensionContext compCtx : ctx.list_items().comprehension()) {
                elements.add((ExprNode) visit(compCtx));
            }
        }
        return new ListNode(elements, ctx.getStart().getLine());
    }

    // ==================== Dict Literal ====================
    @Override
    public ASTNode visitDict_literal(PythonParser.Dict_literalContext ctx) {
        List<Pair<String, ExprNode>> items = new ArrayList<>();
        if (ctx.dict_items() != null) {
            for (PythonParser.Dict_itemContext itemCtx : ctx.dict_items().dict_item()) {
                String key = itemCtx.STRING().getText();
                ExprNode value = (ExprNode) visit(itemCtx.expr());
                items.add(new Pair<>(key, value));
            }
        }
        return new DictNode(items, ctx.getStart().getLine());
    }

    // ==================== Comprehension ====================
    @Override
    public ASTNode visitComprehension(PythonParser.ComprehensionContext ctx) {
        ExprNode expr = (ExprNode) visit(ctx.expr(0));
        String var = ctx.IDENTIFIER().getText();
        ExprNode iterable = (ExprNode) visit(ctx.expr(1));
        ExprNode condition = null;
        if (ctx.if_clause() != null) {
            condition = (ExprNode) visit(ctx.if_clause().expr());
        }
        return new ComprehensionNode(expr, var, iterable, condition, ctx.getStart().getLine());
    }

    // ==================== Generator Expression ====================
    @Override
    public ASTNode visitGenerator_expr(PythonParser.Generator_exprContext ctx) {
        ExprNode expr = (ExprNode) visit(ctx.postfix());
        String var = ctx.IDENTIFIER().getText();
        ExprNode iterable = (ExprNode) visit(ctx.expr());
        ExprNode condition = null;
        if (ctx.if_clause() != null) {
            condition = (ExprNode) visit(ctx.if_clause().expr());
        }
        return new ComprehensionNode(expr, var, iterable, condition, ctx.getStart().getLine());
    }
}
