// Generated from CSSParser.g4 by ANTLR 4.13.2
package Antlr4;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CSSParser}.
 */
public interface CSSParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CSSParser#stylesheet}.
	 * @param ctx the parse tree
	 */
	void enterStylesheet(CSSParser.StylesheetContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#stylesheet}.
	 * @param ctx the parse tree
	 */
	void exitStylesheet(CSSParser.StylesheetContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#rule}.
	 * @param ctx the parse tree
	 */
	void enterRule(CSSParser.RuleContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#rule}.
	 * @param ctx the parse tree
	 */
	void exitRule(CSSParser.RuleContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#selectorGroup}.
	 * @param ctx the parse tree
	 */
	void enterSelectorGroup(CSSParser.SelectorGroupContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#selectorGroup}.
	 * @param ctx the parse tree
	 */
	void exitSelectorGroup(CSSParser.SelectorGroupContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelector(CSSParser.SelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelector(CSSParser.SelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void enterSimpleSelector(CSSParser.SimpleSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#simpleSelector}.
	 * @param ctx the parse tree
	 */
	void exitSimpleSelector(CSSParser.SimpleSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#pseudoClass}.
	 * @param ctx the parse tree
	 */
	void enterPseudoClass(CSSParser.PseudoClassContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#pseudoClass}.
	 * @param ctx the parse tree
	 */
	void exitPseudoClass(CSSParser.PseudoClassContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#attributeSelector}.
	 * @param ctx the parse tree
	 */
	void enterAttributeSelector(CSSParser.AttributeSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#attributeSelector}.
	 * @param ctx the parse tree
	 */
	void exitAttributeSelector(CSSParser.AttributeSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(CSSParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(CSSParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(CSSParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(CSSParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#property}.
	 * @param ctx the parse tree
	 */
	void enterProperty(CSSParser.PropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#property}.
	 * @param ctx the parse tree
	 */
	void exitProperty(CSSParser.PropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(CSSParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(CSSParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#valueItem}.
	 * @param ctx the parse tree
	 */
	void enterValueItem(CSSParser.ValueItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#valueItem}.
	 * @param ctx the parse tree
	 */
	void exitValueItem(CSSParser.ValueItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(CSSParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(CSSParser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#function}.
	 * @param ctx the parse tree
	 */
	void enterFunction(CSSParser.FunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#function}.
	 * @param ctx the parse tree
	 */
	void exitFunction(CSSParser.FunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CSSParser#functionArgs}.
	 * @param ctx the parse tree
	 */
	void enterFunctionArgs(CSSParser.FunctionArgsContext ctx);
	/**
	 * Exit a parse tree produced by {@link CSSParser#functionArgs}.
	 * @param ctx the parse tree
	 */
	void exitFunctionArgs(CSSParser.FunctionArgsContext ctx);
}