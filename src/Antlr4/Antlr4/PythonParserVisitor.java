// Generated from PythonParser.g4 by ANTLR 4.13.2
package Antlr4;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link PythonParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface PythonParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link PythonParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(PythonParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(PythonParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#import_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImport_stmt(PythonParser.Import_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#identifier_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifier_list(PythonParser.Identifier_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#assignment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(PythonParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#decorator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecorator(PythonParser.DecoratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#function_def}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunction_def(PythonParser.Function_defContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#param_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParam_list(PythonParser.Param_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(PythonParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#return_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturn_stmt(PythonParser.Return_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#if_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf_stmt(PythonParser.If_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#global_stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGlobal_stmt(PythonParser.Global_stmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(PythonParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#generator_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGenerator_expr(PythonParser.Generator_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#comparison}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparison(PythonParser.ComparisonContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#additive}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditive(PythonParser.AdditiveContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#postfix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfix(PythonParser.PostfixContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#postfix_part}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfix_part(PythonParser.Postfix_partContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtom(PythonParser.AtomContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#call_part}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCall_part(PythonParser.Call_partContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#attribute_part}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttribute_part(PythonParser.Attribute_partContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#subscription_part}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubscription_part(PythonParser.Subscription_partContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#arg_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArg_list(PythonParser.Arg_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument(PythonParser.ArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#list_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_literal(PythonParser.List_literalContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#list_items}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_items(PythonParser.List_itemsContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#dict_literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDict_literal(PythonParser.Dict_literalContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#dict_items}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDict_items(PythonParser.Dict_itemsContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#dict_item}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDict_item(PythonParser.Dict_itemContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#comprehension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComprehension(PythonParser.ComprehensionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#if_clause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf_clause(PythonParser.If_clauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link PythonParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(PythonParser.LiteralContext ctx);
}