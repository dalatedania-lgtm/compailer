// Generated from C:/Users/Rawaa/IdeaProjects/untitled2/src/antlr/JinjaHtmlParser.g4 by ANTLR 4.13.2
package Antlr4;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link JinjaHtmlParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 *            operations with no return type.
 */
public interface JinjaHtmlParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#template}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(JinjaHtmlParser.TemplateContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#content}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContent(JinjaHtmlParser.ContentContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#htmlElement}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElement(JinjaHtmlParser.HtmlElementContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#openTag}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOpenTag(JinjaHtmlParser.OpenTagContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#tagBody}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTagBody(JinjaHtmlParser.TagBodyContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#attrValue}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttrValue(JinjaHtmlParser.AttrValueContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#jinjaStatement}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaStatement(JinjaHtmlParser.JinjaStatementContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#jinjaExpression}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJinjaExpression(JinjaHtmlParser.JinjaExpressionContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#statement}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(JinjaHtmlParser.StatementContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#extendsStmt}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExtendsStmt(JinjaHtmlParser.ExtendsStmtContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#blockDef}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockDef(JinjaHtmlParser.BlockDefContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#ifStmt}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStmt(JinjaHtmlParser.IfStmtContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#elifStmt}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElifStmt(JinjaHtmlParser.ElifStmtContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#elseStmt}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElseStmt(JinjaHtmlParser.ElseStmtContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#forStmt}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStmt(JinjaHtmlParser.ForStmtContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#setStmt}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSetStmt(JinjaHtmlParser.SetStmtContext ctx);

	/**
	 * Visit a parse tree produced by the {@code PrimaryExprWrapper}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExprWrapper(JinjaHtmlParser.PrimaryExprWrapperContext ctx);

	/**
	 * Visit a parse tree produced by the {@code AndExpression}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExpression(JinjaHtmlParser.AndExpressionContext ctx);

	/**
	 * Visit a parse tree produced by the {@code ComparisonExpr}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparisonExpr(JinjaHtmlParser.ComparisonExprContext ctx);

	/**
	 * Visit a parse tree produced by the {@code ArithmeticExpr}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArithmeticExpr(JinjaHtmlParser.ArithmeticExprContext ctx);

	/**
	 * Visit a parse tree produced by the {@code NotExpression}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotExpression(JinjaHtmlParser.NotExpressionContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#filterChain}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFilterChain(JinjaHtmlParser.FilterChainContext ctx);

	/**
	 * Visit a parse tree produced by the {@code MemberAccessOrCall}
	 * labeled alternative in {@link JinjaHtmlParser#primaryExpression}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMemberAccessOrCall(JinjaHtmlParser.MemberAccessOrCallContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#argList}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgList(JinjaHtmlParser.ArgListContext ctx);

	/**
	 * Visit a parse tree produced by {@link JinjaHtmlParser#atom}.
	 * 
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtom(JinjaHtmlParser.AtomContext ctx);
}