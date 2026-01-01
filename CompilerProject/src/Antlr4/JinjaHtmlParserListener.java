// Generated from C:/Users/Rawaa/IdeaProjects/untitled2/src/antlr/JinjaHtmlParser.g4 by ANTLR 4.13.2
package Antlr4;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link JinjaHtmlParser}.
 */
public interface JinjaHtmlParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#template}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterTemplate(JinjaHtmlParser.TemplateContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#template}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitTemplate(JinjaHtmlParser.TemplateContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#content}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterContent(JinjaHtmlParser.ContentContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#content}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitContent(JinjaHtmlParser.ContentContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#htmlElement}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterHtmlElement(JinjaHtmlParser.HtmlElementContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#htmlElement}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitHtmlElement(JinjaHtmlParser.HtmlElementContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#openTag}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterOpenTag(JinjaHtmlParser.OpenTagContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#openTag}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitOpenTag(JinjaHtmlParser.OpenTagContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#tagBody}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterTagBody(JinjaHtmlParser.TagBodyContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#tagBody}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitTagBody(JinjaHtmlParser.TagBodyContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#attrValue}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterAttrValue(JinjaHtmlParser.AttrValueContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#attrValue}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitAttrValue(JinjaHtmlParser.AttrValueContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#jinjaStatement}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterJinjaStatement(JinjaHtmlParser.JinjaStatementContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#jinjaStatement}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitJinjaStatement(JinjaHtmlParser.JinjaStatementContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#jinjaExpression}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterJinjaExpression(JinjaHtmlParser.JinjaExpressionContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#jinjaExpression}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitJinjaExpression(JinjaHtmlParser.JinjaExpressionContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#statement}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterStatement(JinjaHtmlParser.StatementContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#statement}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitStatement(JinjaHtmlParser.StatementContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#extendsStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterExtendsStmt(JinjaHtmlParser.ExtendsStmtContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#extendsStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitExtendsStmt(JinjaHtmlParser.ExtendsStmtContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#blockDef}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterBlockDef(JinjaHtmlParser.BlockDefContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#blockDef}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitBlockDef(JinjaHtmlParser.BlockDefContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#ifStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterIfStmt(JinjaHtmlParser.IfStmtContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#ifStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitIfStmt(JinjaHtmlParser.IfStmtContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#elifStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterElifStmt(JinjaHtmlParser.ElifStmtContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#elifStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitElifStmt(JinjaHtmlParser.ElifStmtContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#elseStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterElseStmt(JinjaHtmlParser.ElseStmtContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#elseStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitElseStmt(JinjaHtmlParser.ElseStmtContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#forStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterForStmt(JinjaHtmlParser.ForStmtContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#forStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitForStmt(JinjaHtmlParser.ForStmtContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#setStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterSetStmt(JinjaHtmlParser.SetStmtContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#setStmt}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitSetStmt(JinjaHtmlParser.SetStmtContext ctx);

	/**
	 * Enter a parse tree produced by the {@code PrimaryExprWrapper}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterPrimaryExprWrapper(JinjaHtmlParser.PrimaryExprWrapperContext ctx);

	/**
	 * Exit a parse tree produced by the {@code PrimaryExprWrapper}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitPrimaryExprWrapper(JinjaHtmlParser.PrimaryExprWrapperContext ctx);

	/**
	 * Enter a parse tree produced by the {@code AndExpression}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterAndExpression(JinjaHtmlParser.AndExpressionContext ctx);

	/**
	 * Exit a parse tree produced by the {@code AndExpression}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitAndExpression(JinjaHtmlParser.AndExpressionContext ctx);

	/**
	 * Enter a parse tree produced by the {@code ComparisonExpr}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterComparisonExpr(JinjaHtmlParser.ComparisonExprContext ctx);

	/**
	 * Exit a parse tree produced by the {@code ComparisonExpr}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitComparisonExpr(JinjaHtmlParser.ComparisonExprContext ctx);

	/**
	 * Enter a parse tree produced by the {@code ArithmeticExpr}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterArithmeticExpr(JinjaHtmlParser.ArithmeticExprContext ctx);

	/**
	 * Exit a parse tree produced by the {@code ArithmeticExpr}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitArithmeticExpr(JinjaHtmlParser.ArithmeticExprContext ctx);

	/**
	 * Enter a parse tree produced by the {@code NotExpression}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterNotExpression(JinjaHtmlParser.NotExpressionContext ctx);

	/**
	 * Exit a parse tree produced by the {@code NotExpression}
	 * labeled alternative in {@link JinjaHtmlParser#expression}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitNotExpression(JinjaHtmlParser.NotExpressionContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#filterChain}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterFilterChain(JinjaHtmlParser.FilterChainContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#filterChain}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitFilterChain(JinjaHtmlParser.FilterChainContext ctx);

	/**
	 * Enter a parse tree produced by the {@code MemberAccessOrCall}
	 * labeled alternative in {@link JinjaHtmlParser#primaryExpression}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterMemberAccessOrCall(JinjaHtmlParser.MemberAccessOrCallContext ctx);

	/**
	 * Exit a parse tree produced by the {@code MemberAccessOrCall}
	 * labeled alternative in {@link JinjaHtmlParser#primaryExpression}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitMemberAccessOrCall(JinjaHtmlParser.MemberAccessOrCallContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#argList}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterArgList(JinjaHtmlParser.ArgListContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#argList}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitArgList(JinjaHtmlParser.ArgListContext ctx);

	/**
	 * Enter a parse tree produced by {@link JinjaHtmlParser#atom}.
	 * 
	 * @param ctx the parse tree
	 */
	void enterAtom(JinjaHtmlParser.AtomContext ctx);

	/**
	 * Exit a parse tree produced by {@link JinjaHtmlParser#atom}.
	 * 
	 * @param ctx the parse tree
	 */
	void exitAtom(JinjaHtmlParser.AtomContext ctx);
}