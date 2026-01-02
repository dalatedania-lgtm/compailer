// Generated from PythonParser.g4 by ANTLR 4.13.2
package Antlr4;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link PythonParser}.
 */
public interface PythonParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link PythonParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(PythonParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(PythonParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(PythonParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(PythonParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#import_stmt}.
	 * @param ctx the parse tree
	 */
	void enterImport_stmt(PythonParser.Import_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#import_stmt}.
	 * @param ctx the parse tree
	 */
	void exitImport_stmt(PythonParser.Import_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#identifier_list}.
	 * @param ctx the parse tree
	 */
	void enterIdentifier_list(PythonParser.Identifier_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#identifier_list}.
	 * @param ctx the parse tree
	 */
	void exitIdentifier_list(PythonParser.Identifier_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(PythonParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(PythonParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#decorator}.
	 * @param ctx the parse tree
	 */
	void enterDecorator(PythonParser.DecoratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#decorator}.
	 * @param ctx the parse tree
	 */
	void exitDecorator(PythonParser.DecoratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#function_def}.
	 * @param ctx the parse tree
	 */
	void enterFunction_def(PythonParser.Function_defContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#function_def}.
	 * @param ctx the parse tree
	 */
	void exitFunction_def(PythonParser.Function_defContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#param_list}.
	 * @param ctx the parse tree
	 */
	void enterParam_list(PythonParser.Param_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#param_list}.
	 * @param ctx the parse tree
	 */
	void exitParam_list(PythonParser.Param_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(PythonParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(PythonParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#return_stmt}.
	 * @param ctx the parse tree
	 */
	void enterReturn_stmt(PythonParser.Return_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#return_stmt}.
	 * @param ctx the parse tree
	 */
	void exitReturn_stmt(PythonParser.Return_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#if_stmt}.
	 * @param ctx the parse tree
	 */
	void enterIf_stmt(PythonParser.If_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#if_stmt}.
	 * @param ctx the parse tree
	 */
	void exitIf_stmt(PythonParser.If_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#global_stmt}.
	 * @param ctx the parse tree
	 */
	void enterGlobal_stmt(PythonParser.Global_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#global_stmt}.
	 * @param ctx the parse tree
	 */
	void exitGlobal_stmt(PythonParser.Global_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(PythonParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(PythonParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#generator_expr}.
	 * @param ctx the parse tree
	 */
	void enterGenerator_expr(PythonParser.Generator_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#generator_expr}.
	 * @param ctx the parse tree
	 */
	void exitGenerator_expr(PythonParser.Generator_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#comparison}.
	 * @param ctx the parse tree
	 */
	void enterComparison(PythonParser.ComparisonContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#comparison}.
	 * @param ctx the parse tree
	 */
	void exitComparison(PythonParser.ComparisonContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#additive}.
	 * @param ctx the parse tree
	 */
	void enterAdditive(PythonParser.AdditiveContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#additive}.
	 * @param ctx the parse tree
	 */
	void exitAdditive(PythonParser.AdditiveContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#postfix}.
	 * @param ctx the parse tree
	 */
	void enterPostfix(PythonParser.PostfixContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#postfix}.
	 * @param ctx the parse tree
	 */
	void exitPostfix(PythonParser.PostfixContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#postfix_part}.
	 * @param ctx the parse tree
	 */
	void enterPostfix_part(PythonParser.Postfix_partContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#postfix_part}.
	 * @param ctx the parse tree
	 */
	void exitPostfix_part(PythonParser.Postfix_partContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterAtom(PythonParser.AtomContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitAtom(PythonParser.AtomContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#call_part}.
	 * @param ctx the parse tree
	 */
	void enterCall_part(PythonParser.Call_partContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#call_part}.
	 * @param ctx the parse tree
	 */
	void exitCall_part(PythonParser.Call_partContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#attribute_part}.
	 * @param ctx the parse tree
	 */
	void enterAttribute_part(PythonParser.Attribute_partContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#attribute_part}.
	 * @param ctx the parse tree
	 */
	void exitAttribute_part(PythonParser.Attribute_partContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#subscription_part}.
	 * @param ctx the parse tree
	 */
	void enterSubscription_part(PythonParser.Subscription_partContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#subscription_part}.
	 * @param ctx the parse tree
	 */
	void exitSubscription_part(PythonParser.Subscription_partContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#arg_list}.
	 * @param ctx the parse tree
	 */
	void enterArg_list(PythonParser.Arg_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#arg_list}.
	 * @param ctx the parse tree
	 */
	void exitArg_list(PythonParser.Arg_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterArgument(PythonParser.ArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitArgument(PythonParser.ArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#list_literal}.
	 * @param ctx the parse tree
	 */
	void enterList_literal(PythonParser.List_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#list_literal}.
	 * @param ctx the parse tree
	 */
	void exitList_literal(PythonParser.List_literalContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#list_items}.
	 * @param ctx the parse tree
	 */
	void enterList_items(PythonParser.List_itemsContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#list_items}.
	 * @param ctx the parse tree
	 */
	void exitList_items(PythonParser.List_itemsContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#dict_literal}.
	 * @param ctx the parse tree
	 */
	void enterDict_literal(PythonParser.Dict_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#dict_literal}.
	 * @param ctx the parse tree
	 */
	void exitDict_literal(PythonParser.Dict_literalContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#dict_items}.
	 * @param ctx the parse tree
	 */
	void enterDict_items(PythonParser.Dict_itemsContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#dict_items}.
	 * @param ctx the parse tree
	 */
	void exitDict_items(PythonParser.Dict_itemsContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#dict_item}.
	 * @param ctx the parse tree
	 */
	void enterDict_item(PythonParser.Dict_itemContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#dict_item}.
	 * @param ctx the parse tree
	 */
	void exitDict_item(PythonParser.Dict_itemContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#comprehension}.
	 * @param ctx the parse tree
	 */
	void enterComprehension(PythonParser.ComprehensionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#comprehension}.
	 * @param ctx the parse tree
	 */
	void exitComprehension(PythonParser.ComprehensionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#if_clause}.
	 * @param ctx the parse tree
	 */
	void enterIf_clause(PythonParser.If_clauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#if_clause}.
	 * @param ctx the parse tree
	 */
	void exitIf_clause(PythonParser.If_clauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link PythonParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(PythonParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link PythonParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(PythonParser.LiteralContext ctx);
}