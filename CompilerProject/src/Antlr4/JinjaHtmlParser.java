// Generated from C:/Users/Rawaa/IdeaProjects/untitled2/src/antlr/JinjaHtmlParser.g4 by ANTLR 4.13.2
package Antlr4;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({ "all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape" })
public class JinjaHtmlParser extends Parser {
	static {
		RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION);
	}

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache = new PredictionContextCache();
	public static final int VAR_START = 1, BLOCK_START = 2, COMMENT_START = 3, WS = 4, DOCTYPE = 5, HTML_TAG_OPEN = 6,
			HTML_TAG_CLOSE = 7, HTML_TEXT = 8, VAR_END = 9, BLOCK_END = 10, EXTENDS = 11, BLOCK = 12,
			ENDBLOCK = 13, IF = 14, ELIF = 15, ELSE = 16, ENDIF = 17, NOT = 18, FOR = 19, IN = 20,
			ENDFOR = 21, SET = 22, AND = 23, DOT = 24, COMMA = 25, LPAREN = 26, RPAREN = 27, OP_COMPARE = 28,
			OP_ARITH = 29, EQ = 30, PIPE = 31, STRING = 32, NUMBER = 33, IDENTIFIER = 34, JINJA_WS = 35,
			TAG_END_CLOSE = 36, TAG_END_OPEN = 37, ATTRIBUTE_NAME = 38, ATTR_EQ = 39, ATTRIBUTE_VALUE_STRING = 40,
			ATTRIBUTE_VAR_START = 41, TAG_WS = 42, JINJA_COMMENT = 43;
	public static final int RULE_template = 0, RULE_content = 1, RULE_htmlElement = 2, RULE_openTag = 3,
			RULE_tagBody = 4, RULE_attrValue = 5, RULE_jinjaStatement = 6, RULE_jinjaExpression = 7,
			RULE_statement = 8, RULE_extendsStmt = 9, RULE_blockDef = 10, RULE_ifStmt = 11,
			RULE_elifStmt = 12, RULE_elseStmt = 13, RULE_forStmt = 14, RULE_setStmt = 15,
			RULE_expression = 16, RULE_filterChain = 17, RULE_primaryExpression = 18,
			RULE_argList = 19, RULE_atom = 20;

	private static String[] makeRuleNames() {
		return new String[] {
				"template", "content", "htmlElement", "openTag", "tagBody", "attrValue",
				"jinjaStatement", "jinjaExpression", "statement", "extendsStmt", "blockDef",
				"ifStmt", "elifStmt", "elseStmt", "forStmt", "setStmt", "expression",
				"filterChain", "primaryExpression", "argList", "atom"
		};
	}

	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
				null, null, "'{%'", "'{#'", null, null, null, null, null, "'}}'", "'%}'",
				"'extends'", "'block'", "'endblock'", "'if'", "'elif'", "'else'", "'endif'",
				"'not'", "'for'", "'in'", "'endfor'", "'set'", "'and'", "'.'", "','",
				"'('", "')'", null, null, null, "'|'", null, null, null, null, "'/>'",
				"'>'"
		};
	}

	private static final String[] _LITERAL_NAMES = makeLiteralNames();

	private static String[] makeSymbolicNames() {
		return new String[] {
				null, "VAR_START", "BLOCK_START", "COMMENT_START", "WS", "DOCTYPE", "HTML_TAG_OPEN",
				"HTML_TAG_CLOSE", "HTML_TEXT", "VAR_END", "BLOCK_END", "EXTENDS", "BLOCK",
				"ENDBLOCK", "IF", "ELIF", "ELSE", "ENDIF", "NOT", "FOR", "IN", "ENDFOR",
				"SET", "AND", "DOT", "COMMA", "LPAREN", "RPAREN", "OP_COMPARE", "OP_ARITH",
				"EQ", "PIPE", "STRING", "NUMBER", "IDENTIFIER", "JINJA_WS", "TAG_END_CLOSE",
				"TAG_END_OPEN", "ATTRIBUTE_NAME", "ATTR_EQ", "ATTRIBUTE_VALUE_STRING",
				"ATTRIBUTE_VAR_START", "TAG_WS", "JINJA_COMMENT"
		};
	}

	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() {
		return "JinjaHtmlParser.g4";
	}

	@Override
	public String[] getRuleNames() {
		return ruleNames;
	}

	@Override
	public String getSerializedATN() {
		return _serializedATN;
	}

	@Override
	public ATN getATN() {
		return _ATN;
	}

	public JinjaHtmlParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this, _ATN, _decisionToDFA, _sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateContext extends ParserRuleContext {
		public TerminalNode EOF() {
			return getToken(JinjaHtmlParser.EOF, 0);
		}

		public List<ContentContext> content() {
			return getRuleContexts(ContentContext.class);
		}

		public ContentContext content(int i) {
			return getRuleContext(ContentContext.class, i);
		}

		public TemplateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_template;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterTemplate(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitTemplate(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitTemplate(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final TemplateContext template() throws RecognitionException {
		TemplateContext _localctx = new TemplateContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_template);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(45);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 486L) != 0)) {
					{
						{
							setState(42);
							content();
						}
					}
					setState(47);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(48);
				match(EOF);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ContentContext extends ParserRuleContext {
		public HtmlElementContext htmlElement() {
			return getRuleContext(HtmlElementContext.class, 0);
		}

		public TerminalNode HTML_TEXT() {
			return getToken(JinjaHtmlParser.HTML_TEXT, 0);
		}

		public JinjaStatementContext jinjaStatement() {
			return getRuleContext(JinjaStatementContext.class, 0);
		}

		public JinjaExpressionContext jinjaExpression() {
			return getRuleContext(JinjaExpressionContext.class, 0);
		}

		public TerminalNode DOCTYPE() {
			return getToken(JinjaHtmlParser.DOCTYPE, 0);
		}

		public TerminalNode HTML_TAG_CLOSE() {
			return getToken(JinjaHtmlParser.HTML_TAG_CLOSE, 0);
		}

		public ContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_content;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterContent(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitContent(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitContent(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final ContentContext content() throws RecognitionException {
		ContentContext _localctx = new ContentContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_content);
		try {
			setState(56);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
				case HTML_TAG_OPEN:
					enterOuterAlt(_localctx, 1); {
					setState(50);
					htmlElement();
				}
					break;
				case HTML_TEXT:
					enterOuterAlt(_localctx, 2); {
					setState(51);
					match(HTML_TEXT);
				}
					break;
				case BLOCK_START:
					enterOuterAlt(_localctx, 3); {
					setState(52);
					jinjaStatement();
				}
					break;
				case VAR_START:
					enterOuterAlt(_localctx, 4); {
					setState(53);
					jinjaExpression();
				}
					break;
				case DOCTYPE:
					enterOuterAlt(_localctx, 5); {
					setState(54);
					match(DOCTYPE);
				}
					break;
				case HTML_TAG_CLOSE:
					enterOuterAlt(_localctx, 6); {
					setState(55);
					match(HTML_TAG_CLOSE);
				}
					break;
				default:
					throw new NoViableAltException(this);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlElementContext extends ParserRuleContext {
		public OpenTagContext openTag() {
			return getRuleContext(OpenTagContext.class, 0);
		}

		public List<ContentContext> content() {
			return getRuleContexts(ContentContext.class);
		}

		public ContentContext content(int i) {
			return getRuleContext(ContentContext.class, i);
		}

		public TerminalNode HTML_TAG_CLOSE() {
			return getToken(JinjaHtmlParser.HTML_TAG_CLOSE, 0);
		}

		public HtmlElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_htmlElement;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterHtmlElement(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitHtmlElement(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitHtmlElement(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final HtmlElementContext htmlElement() throws RecognitionException {
		HtmlElementContext _localctx = new HtmlElementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_htmlElement);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
				setState(58);
				openTag();
				setState(62);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input, 2, _ctx);
				while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER) {
					if (_alt == 1) {
						{
							{
								setState(59);
								content();
							}
						}
					}
					setState(64);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input, 2, _ctx);
				}
				setState(66);
				_errHandler.sync(this);
				switch (getInterpreter().adaptivePredict(_input, 3, _ctx)) {
					case 1: {
						setState(65);
						match(HTML_TAG_CLOSE);
					}
						break;
				}
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OpenTagContext extends ParserRuleContext {
		public TerminalNode HTML_TAG_OPEN() {
			return getToken(JinjaHtmlParser.HTML_TAG_OPEN, 0);
		}

		public TagBodyContext tagBody() {
			return getRuleContext(TagBodyContext.class, 0);
		}

		public OpenTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_openTag;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterOpenTag(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitOpenTag(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitOpenTag(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final OpenTagContext openTag() throws RecognitionException {
		OpenTagContext _localctx = new OpenTagContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_openTag);
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(68);
				match(HTML_TAG_OPEN);
				setState(69);
				tagBody();
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TagBodyContext extends ParserRuleContext {
		public TerminalNode TAG_END_OPEN() {
			return getToken(JinjaHtmlParser.TAG_END_OPEN, 0);
		}

		public TerminalNode TAG_END_CLOSE() {
			return getToken(JinjaHtmlParser.TAG_END_CLOSE, 0);
		}

		public List<TerminalNode> ATTRIBUTE_NAME() {
			return getTokens(JinjaHtmlParser.ATTRIBUTE_NAME);
		}

		public TerminalNode ATTRIBUTE_NAME(int i) {
			return getToken(JinjaHtmlParser.ATTRIBUTE_NAME, i);
		}

		public List<AttrValueContext> attrValue() {
			return getRuleContexts(AttrValueContext.class);
		}

		public AttrValueContext attrValue(int i) {
			return getRuleContext(AttrValueContext.class, i);
		}

		public TagBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_tagBody;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterTagBody(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitTagBody(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitTagBody(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final TagBodyContext tagBody() throws RecognitionException {
		TagBodyContext _localctx = new TagBodyContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_tagBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(77);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la == ATTRIBUTE_NAME) {
					{
						{
							setState(71);
							match(ATTRIBUTE_NAME);
							setState(73);
							_errHandler.sync(this);
							_la = _input.LA(1);
							if (_la == ATTR_EQ) {
								{
									setState(72);
									attrValue();
								}
							}

						}
					}
					setState(79);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(80);
				_la = _input.LA(1);
				if (!(_la == TAG_END_CLOSE || _la == TAG_END_OPEN)) {
					_errHandler.recoverInline(this);
				} else {
					if (_input.LA(1) == Token.EOF)
						matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttrValueContext extends ParserRuleContext {
		public TerminalNode ATTR_EQ() {
			return getToken(JinjaHtmlParser.ATTR_EQ, 0);
		}

		public TerminalNode ATTRIBUTE_VALUE_STRING() {
			return getToken(JinjaHtmlParser.ATTRIBUTE_VALUE_STRING, 0);
		}

		public JinjaExpressionContext jinjaExpression() {
			return getRuleContext(JinjaExpressionContext.class, 0);
		}

		public AttrValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_attrValue;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterAttrValue(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitAttrValue(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitAttrValue(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final AttrValueContext attrValue() throws RecognitionException {
		AttrValueContext _localctx = new AttrValueContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_attrValue);
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(82);
				match(ATTR_EQ);
				setState(85);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
					case ATTRIBUTE_VALUE_STRING: {
						setState(83);
						match(ATTRIBUTE_VALUE_STRING);
					}
						break;
					case VAR_START: {
						setState(84);
						jinjaExpression();
					}
						break;
					default:
						throw new NoViableAltException(this);
				}
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaStatementContext extends ParserRuleContext {
		public TerminalNode BLOCK_START() {
			return getToken(JinjaHtmlParser.BLOCK_START, 0);
		}

		public StatementContext statement() {
			return getRuleContext(StatementContext.class, 0);
		}

		public JinjaStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_jinjaStatement;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterJinjaStatement(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitJinjaStatement(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitJinjaStatement(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final JinjaStatementContext jinjaStatement() throws RecognitionException {
		JinjaStatementContext _localctx = new JinjaStatementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_jinjaStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(87);
				match(BLOCK_START);
				setState(88);
				statement();
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaExpressionContext extends ParserRuleContext {
		public TerminalNode VAR_START() {
			return getToken(JinjaHtmlParser.VAR_START, 0);
		}

		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class, 0);
		}

		public TerminalNode VAR_END() {
			return getToken(JinjaHtmlParser.VAR_END, 0);
		}

		public JinjaExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_jinjaExpression;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterJinjaExpression(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitJinjaExpression(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitJinjaExpression(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final JinjaExpressionContext jinjaExpression() throws RecognitionException {
		JinjaExpressionContext _localctx = new JinjaExpressionContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_jinjaExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(90);
				match(VAR_START);
				setState(91);
				expression(0);
				setState(92);
				match(VAR_END);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public ExtendsStmtContext extendsStmt() {
			return getRuleContext(ExtendsStmtContext.class, 0);
		}

		public BlockDefContext blockDef() {
			return getRuleContext(BlockDefContext.class, 0);
		}

		public IfStmtContext ifStmt() {
			return getRuleContext(IfStmtContext.class, 0);
		}

		public ForStmtContext forStmt() {
			return getRuleContext(ForStmtContext.class, 0);
		}

		public SetStmtContext setStmt() {
			return getRuleContext(SetStmtContext.class, 0);
		}

		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_statement;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterStatement(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitStatement(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitStatement(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_statement);
		try {
			setState(99);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
				case EXTENDS:
					enterOuterAlt(_localctx, 1); {
					setState(94);
					extendsStmt();
				}
					break;
				case BLOCK:
					enterOuterAlt(_localctx, 2); {
					setState(95);
					blockDef();
				}
					break;
				case IF:
					enterOuterAlt(_localctx, 3); {
					setState(96);
					ifStmt();
				}
					break;
				case FOR:
					enterOuterAlt(_localctx, 4); {
					setState(97);
					forStmt();
				}
					break;
				case SET:
					enterOuterAlt(_localctx, 5); {
					setState(98);
					setStmt();
				}
					break;
				default:
					throw new NoViableAltException(this);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExtendsStmtContext extends ParserRuleContext {
		public TerminalNode EXTENDS() {
			return getToken(JinjaHtmlParser.EXTENDS, 0);
		}

		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class, 0);
		}

		public TerminalNode BLOCK_END() {
			return getToken(JinjaHtmlParser.BLOCK_END, 0);
		}

		public ExtendsStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_extendsStmt;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterExtendsStmt(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitExtendsStmt(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitExtendsStmt(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final ExtendsStmtContext extendsStmt() throws RecognitionException {
		ExtendsStmtContext _localctx = new ExtendsStmtContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_extendsStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(101);
				match(EXTENDS);
				setState(102);
				expression(0);
				setState(103);
				match(BLOCK_END);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockDefContext extends ParserRuleContext {
		public TerminalNode BLOCK() {
			return getToken(JinjaHtmlParser.BLOCK, 0);
		}

		public TerminalNode IDENTIFIER() {
			return getToken(JinjaHtmlParser.IDENTIFIER, 0);
		}

		public List<TerminalNode> BLOCK_END() {
			return getTokens(JinjaHtmlParser.BLOCK_END);
		}

		public TerminalNode BLOCK_END(int i) {
			return getToken(JinjaHtmlParser.BLOCK_END, i);
		}

		public TerminalNode BLOCK_START() {
			return getToken(JinjaHtmlParser.BLOCK_START, 0);
		}

		public TerminalNode ENDBLOCK() {
			return getToken(JinjaHtmlParser.ENDBLOCK, 0);
		}

		public List<ContentContext> content() {
			return getRuleContexts(ContentContext.class);
		}

		public ContentContext content(int i) {
			return getRuleContext(ContentContext.class, i);
		}

		public BlockDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_blockDef;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterBlockDef(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitBlockDef(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitBlockDef(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final BlockDefContext blockDef() throws RecognitionException {
		BlockDefContext _localctx = new BlockDefContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_blockDef);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
				setState(105);
				match(BLOCK);
				setState(106);
				match(IDENTIFIER);
				setState(107);
				match(BLOCK_END);
				setState(111);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input, 8, _ctx);
				while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER) {
					if (_alt == 1) {
						{
							{
								setState(108);
								content();
							}
						}
					}
					setState(113);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input, 8, _ctx);
				}
				setState(114);
				match(BLOCK_START);
				setState(115);
				match(ENDBLOCK);
				setState(116);
				match(BLOCK_END);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStmtContext extends ParserRuleContext {
		public TerminalNode IF() {
			return getToken(JinjaHtmlParser.IF, 0);
		}

		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}

		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class, i);
		}

		public List<TerminalNode> BLOCK_END() {
			return getTokens(JinjaHtmlParser.BLOCK_END);
		}

		public TerminalNode BLOCK_END(int i) {
			return getToken(JinjaHtmlParser.BLOCK_END, i);
		}

		public List<TerminalNode> BLOCK_START() {
			return getTokens(JinjaHtmlParser.BLOCK_START);
		}

		public TerminalNode BLOCK_START(int i) {
			return getToken(JinjaHtmlParser.BLOCK_START, i);
		}

		public TerminalNode ENDIF() {
			return getToken(JinjaHtmlParser.ENDIF, 0);
		}

		public List<ContentContext> content() {
			return getRuleContexts(ContentContext.class);
		}

		public ContentContext content(int i) {
			return getRuleContext(ContentContext.class, i);
		}

		public List<TerminalNode> ELIF() {
			return getTokens(JinjaHtmlParser.ELIF);
		}

		public TerminalNode ELIF(int i) {
			return getToken(JinjaHtmlParser.ELIF, i);
		}

		public TerminalNode ELSE() {
			return getToken(JinjaHtmlParser.ELSE, 0);
		}

		public IfStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_ifStmt;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterIfStmt(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitIfStmt(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitIfStmt(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final IfStmtContext ifStmt() throws RecognitionException {
		IfStmtContext _localctx = new IfStmtContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_ifStmt);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
				setState(118);
				match(IF);
				setState(119);
				expression(0);
				setState(120);
				match(BLOCK_END);
				setState(124);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input, 9, _ctx);
				while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER) {
					if (_alt == 1) {
						{
							{
								setState(121);
								content();
							}
						}
					}
					setState(126);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input, 9, _ctx);
				}
				setState(139);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input, 11, _ctx);
				while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER) {
					if (_alt == 1) {
						{
							{
								setState(127);
								match(BLOCK_START);
								setState(128);
								match(ELIF);
								setState(129);
								expression(0);
								setState(130);
								match(BLOCK_END);
								setState(134);
								_errHandler.sync(this);
								_alt = getInterpreter().adaptivePredict(_input, 10, _ctx);
								while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER) {
									if (_alt == 1) {
										{
											{
												setState(131);
												content();
											}
										}
									}
									setState(136);
									_errHandler.sync(this);
									_alt = getInterpreter().adaptivePredict(_input, 10, _ctx);
								}
							}
						}
					}
					setState(141);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input, 11, _ctx);
				}
				setState(151);
				_errHandler.sync(this);
				switch (getInterpreter().adaptivePredict(_input, 13, _ctx)) {
					case 1: {
						setState(142);
						match(BLOCK_START);
						setState(143);
						match(ELSE);
						setState(144);
						match(BLOCK_END);
						setState(148);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input, 12, _ctx);
						while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER) {
							if (_alt == 1) {
								{
									{
										setState(145);
										content();
									}
								}
							}
							setState(150);
							_errHandler.sync(this);
							_alt = getInterpreter().adaptivePredict(_input, 12, _ctx);
						}
					}
						break;
				}
				setState(153);
				match(BLOCK_START);
				setState(154);
				match(ENDIF);
				setState(155);
				match(BLOCK_END);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElifStmtContext extends ParserRuleContext {
		public TerminalNode ELIF() {
			return getToken(JinjaHtmlParser.ELIF, 0);
		}

		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class, 0);
		}

		public ElifStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_elifStmt;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterElifStmt(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitElifStmt(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitElifStmt(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final ElifStmtContext elifStmt() throws RecognitionException {
		ElifStmtContext _localctx = new ElifStmtContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_elifStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(157);
				match(ELIF);
				setState(158);
				expression(0);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElseStmtContext extends ParserRuleContext {
		public TerminalNode ELSE() {
			return getToken(JinjaHtmlParser.ELSE, 0);
		}

		public ElseStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_elseStmt;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterElseStmt(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitElseStmt(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitElseStmt(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final ElseStmtContext elseStmt() throws RecognitionException {
		ElseStmtContext _localctx = new ElseStmtContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_elseStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(160);
				match(ELSE);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForStmtContext extends ParserRuleContext {
		public TerminalNode FOR() {
			return getToken(JinjaHtmlParser.FOR, 0);
		}

		public TerminalNode IDENTIFIER() {
			return getToken(JinjaHtmlParser.IDENTIFIER, 0);
		}

		public TerminalNode IN() {
			return getToken(JinjaHtmlParser.IN, 0);
		}

		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class, 0);
		}

		public List<TerminalNode> BLOCK_END() {
			return getTokens(JinjaHtmlParser.BLOCK_END);
		}

		public TerminalNode BLOCK_END(int i) {
			return getToken(JinjaHtmlParser.BLOCK_END, i);
		}

		public TerminalNode BLOCK_START() {
			return getToken(JinjaHtmlParser.BLOCK_START, 0);
		}

		public TerminalNode ENDFOR() {
			return getToken(JinjaHtmlParser.ENDFOR, 0);
		}

		public List<ContentContext> content() {
			return getRuleContexts(ContentContext.class);
		}

		public ContentContext content(int i) {
			return getRuleContext(ContentContext.class, i);
		}

		public ForStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_forStmt;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterForStmt(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitForStmt(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitForStmt(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final ForStmtContext forStmt() throws RecognitionException {
		ForStmtContext _localctx = new ForStmtContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_forStmt);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
				setState(162);
				match(FOR);
				setState(163);
				match(IDENTIFIER);
				setState(164);
				match(IN);
				setState(165);
				expression(0);
				setState(166);
				match(BLOCK_END);
				setState(170);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input, 14, _ctx);
				while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER) {
					if (_alt == 1) {
						{
							{
								setState(167);
								content();
							}
						}
					}
					setState(172);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input, 14, _ctx);
				}
				{
					setState(173);
					match(BLOCK_START);
					setState(174);
					match(ENDFOR);
					setState(175);
					match(BLOCK_END);
				}
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetStmtContext extends ParserRuleContext {
		public TerminalNode SET() {
			return getToken(JinjaHtmlParser.SET, 0);
		}

		public TerminalNode IDENTIFIER() {
			return getToken(JinjaHtmlParser.IDENTIFIER, 0);
		}

		public TerminalNode EQ() {
			return getToken(JinjaHtmlParser.EQ, 0);
		}

		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class, 0);
		}

		public TerminalNode BLOCK_END() {
			return getToken(JinjaHtmlParser.BLOCK_END, 0);
		}

		public SetStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_setStmt;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterSetStmt(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitSetStmt(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitSetStmt(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final SetStmtContext setStmt() throws RecognitionException {
		SetStmtContext _localctx = new SetStmtContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_setStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(177);
				match(SET);
				setState(178);
				match(IDENTIFIER);
				setState(179);
				match(EQ);
				setState(180);
				expression(0);
				setState(181);
				match(BLOCK_END);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_expression;
		}

		public ExpressionContext() {
		}

		public void copyFrom(ExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExprWrapperContext extends ExpressionContext {
		public PrimaryExpressionContext primaryExpression() {
			return getRuleContext(PrimaryExpressionContext.class, 0);
		}

		public PrimaryExprWrapperContext(ExpressionContext ctx) {
			copyFrom(ctx);
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterPrimaryExprWrapper(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitPrimaryExprWrapper(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitPrimaryExprWrapper(this);
			else
				return visitor.visitChildren(this);
		}
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AndExpressionContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}

		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class, i);
		}

		public TerminalNode AND() {
			return getToken(JinjaHtmlParser.AND, 0);
		}

		public AndExpressionContext(ExpressionContext ctx) {
			copyFrom(ctx);
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterAndExpression(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitAndExpression(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitAndExpression(this);
			else
				return visitor.visitChildren(this);
		}
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComparisonExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}

		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class, i);
		}

		public TerminalNode OP_COMPARE() {
			return getToken(JinjaHtmlParser.OP_COMPARE, 0);
		}

		public ComparisonExprContext(ExpressionContext ctx) {
			copyFrom(ctx);
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterComparisonExpr(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitComparisonExpr(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitComparisonExpr(this);
			else
				return visitor.visitChildren(this);
		}
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArithmeticExprContext extends ExpressionContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}

		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class, i);
		}

		public TerminalNode OP_ARITH() {
			return getToken(JinjaHtmlParser.OP_ARITH, 0);
		}

		public ArithmeticExprContext(ExpressionContext ctx) {
			copyFrom(ctx);
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterArithmeticExpr(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitArithmeticExpr(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitArithmeticExpr(this);
			else
				return visitor.visitChildren(this);
		}
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NotExpressionContext extends ExpressionContext {
		public TerminalNode NOT() {
			return getToken(JinjaHtmlParser.NOT, 0);
		}

		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class, 0);
		}

		public NotExpressionContext(ExpressionContext ctx) {
			copyFrom(ctx);
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterNotExpression(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitNotExpression(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitNotExpression(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 32;
		enterRecursionRule(_localctx, 32, RULE_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
				setState(187);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
					case NOT: {
						_localctx = new NotExpressionContext(_localctx);
						_ctx = _localctx;
						_prevctx = _localctx;

						setState(184);
						match(NOT);
						setState(185);
						expression(2);
					}
						break;
					case LPAREN:
					case STRING:
					case NUMBER:
					case IDENTIFIER: {
						_localctx = new PrimaryExprWrapperContext(_localctx);
						_ctx = _localctx;
						_prevctx = _localctx;
						setState(186);
						primaryExpression();
					}
						break;
					default:
						throw new NoViableAltException(this);
				}
				_ctx.stop = _input.LT(-1);
				setState(200);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input, 17, _ctx);
				while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER) {
					if (_alt == 1) {
						if (_parseListeners != null)
							triggerExitRuleEvent();
						_prevctx = _localctx;
						{
							setState(198);
							_errHandler.sync(this);
							switch (getInterpreter().adaptivePredict(_input, 16, _ctx)) {
								case 1: {
									_localctx = new ComparisonExprContext(
											new ExpressionContext(_parentctx, _parentState));
									pushNewRecursionContext(_localctx, _startState, RULE_expression);
									setState(189);
									if (!(precpred(_ctx, 5)))
										throw new FailedPredicateException(this, "precpred(_ctx, 5)");
									setState(190);
									match(OP_COMPARE);
									setState(191);
									expression(6);
								}
									break;
								case 2: {
									_localctx = new AndExpressionContext(
											new ExpressionContext(_parentctx, _parentState));
									pushNewRecursionContext(_localctx, _startState, RULE_expression);
									setState(192);
									if (!(precpred(_ctx, 4)))
										throw new FailedPredicateException(this, "precpred(_ctx, 4)");
									setState(193);
									match(AND);
									setState(194);
									expression(5);
								}
									break;
								case 3: {
									_localctx = new ArithmeticExprContext(
											new ExpressionContext(_parentctx, _parentState));
									pushNewRecursionContext(_localctx, _startState, RULE_expression);
									setState(195);
									if (!(precpred(_ctx, 3)))
										throw new FailedPredicateException(this, "precpred(_ctx, 3)");
									setState(196);
									match(OP_ARITH);
									setState(197);
									expression(4);
								}
									break;
							}
						}
					}
					setState(202);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input, 17, _ctx);
				}
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FilterChainContext extends ParserRuleContext {
		public TerminalNode PIPE() {
			return getToken(JinjaHtmlParser.PIPE, 0);
		}

		public TerminalNode IDENTIFIER() {
			return getToken(JinjaHtmlParser.IDENTIFIER, 0);
		}

		public TerminalNode LPAREN() {
			return getToken(JinjaHtmlParser.LPAREN, 0);
		}

		public TerminalNode RPAREN() {
			return getToken(JinjaHtmlParser.RPAREN, 0);
		}

		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class, 0);
		}

		public FilterChainContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_filterChain;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterFilterChain(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitFilterChain(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitFilterChain(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final FilterChainContext filterChain() throws RecognitionException {
		FilterChainContext _localctx = new FilterChainContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_filterChain);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(203);
				match(PIPE);
				setState(204);
				match(IDENTIFIER);
				setState(210);
				_errHandler.sync(this);
				switch (getInterpreter().adaptivePredict(_input, 19, _ctx)) {
					case 1: {
						setState(205);
						match(LPAREN);
						setState(207);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 30132142080L) != 0)) {
							{
								setState(206);
								argList();
							}
						}

						setState(209);
						match(RPAREN);
					}
						break;
				}
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryExpressionContext extends ParserRuleContext {
		public PrimaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_primaryExpression;
		}

		public PrimaryExpressionContext() {
		}

		public void copyFrom(PrimaryExpressionContext ctx) {
			super.copyFrom(ctx);
		}
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MemberAccessOrCallContext extends PrimaryExpressionContext {
		public AtomContext atom() {
			return getRuleContext(AtomContext.class, 0);
		}

		public List<TerminalNode> DOT() {
			return getTokens(JinjaHtmlParser.DOT);
		}

		public TerminalNode DOT(int i) {
			return getToken(JinjaHtmlParser.DOT, i);
		}

		public List<TerminalNode> IDENTIFIER() {
			return getTokens(JinjaHtmlParser.IDENTIFIER);
		}

		public TerminalNode IDENTIFIER(int i) {
			return getToken(JinjaHtmlParser.IDENTIFIER, i);
		}

		public TerminalNode LPAREN() {
			return getToken(JinjaHtmlParser.LPAREN, 0);
		}

		public TerminalNode RPAREN() {
			return getToken(JinjaHtmlParser.RPAREN, 0);
		}

		public List<FilterChainContext> filterChain() {
			return getRuleContexts(FilterChainContext.class);
		}

		public FilterChainContext filterChain(int i) {
			return getRuleContext(FilterChainContext.class, i);
		}

		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class, 0);
		}

		public MemberAccessOrCallContext(PrimaryExpressionContext ctx) {
			copyFrom(ctx);
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterMemberAccessOrCall(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitMemberAccessOrCall(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitMemberAccessOrCall(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final PrimaryExpressionContext primaryExpression() throws RecognitionException {
		PrimaryExpressionContext _localctx = new PrimaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_primaryExpression);
		int _la;
		try {
			int _alt;
			_localctx = new MemberAccessOrCallContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
				setState(212);
				atom();
				setState(217);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input, 20, _ctx);
				while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER) {
					if (_alt == 1) {
						{
							{
								setState(213);
								match(DOT);
								setState(214);
								match(IDENTIFIER);
							}
						}
					}
					setState(219);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input, 20, _ctx);
				}
				setState(225);
				_errHandler.sync(this);
				switch (getInterpreter().adaptivePredict(_input, 22, _ctx)) {
					case 1: {
						setState(220);
						match(LPAREN);
						setState(222);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 30132142080L) != 0)) {
							{
								setState(221);
								argList();
							}
						}

						setState(224);
						match(RPAREN);
					}
						break;
				}
				setState(230);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input, 23, _ctx);
				while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER) {
					if (_alt == 1) {
						{
							{
								setState(227);
								filterChain();
							}
						}
					}
					setState(232);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input, 23, _ctx);
				}
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgListContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}

		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class, i);
		}

		public List<TerminalNode> COMMA() {
			return getTokens(JinjaHtmlParser.COMMA);
		}

		public TerminalNode COMMA(int i) {
			return getToken(JinjaHtmlParser.COMMA, i);
		}

		public ArgListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_argList;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterArgList(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitArgList(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitArgList(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final ArgListContext argList() throws RecognitionException {
		ArgListContext _localctx = new ArgListContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_argList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(233);
				expression(0);
				setState(238);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la == COMMA) {
					{
						{
							setState(234);
							match(COMMA);
							setState(235);
							expression(0);
						}
					}
					setState(240);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AtomContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() {
			return getToken(JinjaHtmlParser.IDENTIFIER, 0);
		}

		public TerminalNode STRING() {
			return getToken(JinjaHtmlParser.STRING, 0);
		}

		public TerminalNode NUMBER() {
			return getToken(JinjaHtmlParser.NUMBER, 0);
		}

		public TerminalNode LPAREN() {
			return getToken(JinjaHtmlParser.LPAREN, 0);
		}

		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class, 0);
		}

		public TerminalNode RPAREN() {
			return getToken(JinjaHtmlParser.RPAREN, 0);
		}

		public AtomContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_atom;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).enterAtom(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof JinjaHtmlParserListener)
				((JinjaHtmlParserListener) listener).exitAtom(this);
		}

		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if (visitor instanceof JinjaHtmlParserVisitor)
				return ((JinjaHtmlParserVisitor<? extends T>) visitor).visitAtom(this);
			else
				return visitor.visitChildren(this);
		}
	}

	public final AtomContext atom() throws RecognitionException {
		AtomContext _localctx = new AtomContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_atom);
		try {
			setState(248);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
				case IDENTIFIER:
					enterOuterAlt(_localctx, 1); {
					setState(241);
					match(IDENTIFIER);
				}
					break;
				case STRING:
					enterOuterAlt(_localctx, 2); {
					setState(242);
					match(STRING);
				}
					break;
				case NUMBER:
					enterOuterAlt(_localctx, 3); {
					setState(243);
					match(NUMBER);
				}
					break;
				case LPAREN:
					enterOuterAlt(_localctx, 4); {
					setState(244);
					match(LPAREN);
					setState(245);
					expression(0);
					setState(246);
					match(RPAREN);
				}
					break;
				default:
					throw new NoViableAltException(this);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
			case 16:
				return expression_sempred((ExpressionContext) _localctx, predIndex);
		}
		return true;
	}

	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
			case 0:
				return precpred(_ctx, 5);
			case 1:
				return precpred(_ctx, 4);
			case 2:
				return precpred(_ctx, 3);
		}
		return true;
	}

	public static final String _serializedATN = "\u0004\u0001+\u00fb\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"
			+
			"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002" +
			"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002" +
			"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002" +
			"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f" +
			"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012" +
			"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0001\u0000\u0005\u0000" +
			",\b\u0000\n\u0000\f\u0000/\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001" +
			"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001" +
			"9\b\u0001\u0001\u0002\u0001\u0002\u0005\u0002=\b\u0002\n\u0002\f\u0002" +
			"@\t\u0002\u0001\u0002\u0003\u0002C\b\u0002\u0001\u0003\u0001\u0003\u0001" +
			"\u0003\u0001\u0004\u0001\u0004\u0003\u0004J\b\u0004\u0005\u0004L\b\u0004" +
			"\n\u0004\f\u0004O\t\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005" +
			"\u0001\u0005\u0003\u0005V\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006" +
			"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001" +
			"\b\u0001\b\u0001\b\u0003\bd\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001" +
			"\n\u0001\n\u0001\n\u0001\n\u0005\nn\b\n\n\n\f\nq\t\n\u0001\n\u0001\n\u0001" +
			"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b" +
			"{\b\u000b\n\u000b\f\u000b~\t\u000b\u0001\u000b\u0001\u000b\u0001\u000b" +
			"\u0001\u000b\u0001\u000b\u0005\u000b\u0085\b\u000b\n\u000b\f\u000b\u0088" +
			"\t\u000b\u0005\u000b\u008a\b\u000b\n\u000b\f\u000b\u008d\t\u000b\u0001" +
			"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u0093\b\u000b\n" +
			"\u000b\f\u000b\u0096\t\u000b\u0003\u000b\u0098\b\u000b\u0001\u000b\u0001" +
			"\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r" +
			"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e" +
			"\u0005\u000e\u00a9\b\u000e\n\u000e\f\u000e\u00ac\t\u000e\u0001\u000e\u0001" +
			"\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001" +
			"\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001" +
			"\u0010\u0003\u0010\u00bc\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001" +
			"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0005" +
			"\u0010\u00c7\b\u0010\n\u0010\f\u0010\u00ca\t\u0010\u0001\u0011\u0001\u0011" +
			"\u0001\u0011\u0001\u0011\u0003\u0011\u00d0\b\u0011\u0001\u0011\u0003\u0011" +
			"\u00d3\b\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0005\u0012\u00d8\b" +
			"\u0012\n\u0012\f\u0012\u00db\t\u0012\u0001\u0012\u0001\u0012\u0003\u0012" +
			"\u00df\b\u0012\u0001\u0012\u0003\u0012\u00e2\b\u0012\u0001\u0012\u0005" +
			"\u0012\u00e5\b\u0012\n\u0012\f\u0012\u00e8\t\u0012\u0001\u0013\u0001\u0013" +
			"\u0001\u0013\u0005\u0013\u00ed\b\u0013\n\u0013\f\u0013\u00f0\t\u0013\u0001" +
			"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001" +
			"\u0014\u0003\u0014\u00f9\b\u0014\u0001\u0014\u0000\u0001 \u0015\u0000" +
			"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c" +
			"\u001e \"$&(\u0000\u0001\u0001\u0000$%\u0109\u0000-\u0001\u0000\u0000" +
			"\u0000\u00028\u0001\u0000\u0000\u0000\u0004:\u0001\u0000\u0000\u0000\u0006" +
			"D\u0001\u0000\u0000\u0000\bM\u0001\u0000\u0000\u0000\nR\u0001\u0000\u0000" +
			"\u0000\fW\u0001\u0000\u0000\u0000\u000eZ\u0001\u0000\u0000\u0000\u0010" +
			"c\u0001\u0000\u0000\u0000\u0012e\u0001\u0000\u0000\u0000\u0014i\u0001" +
			"\u0000\u0000\u0000\u0016v\u0001\u0000\u0000\u0000\u0018\u009d\u0001\u0000" +
			"\u0000\u0000\u001a\u00a0\u0001\u0000\u0000\u0000\u001c\u00a2\u0001\u0000" +
			"\u0000\u0000\u001e\u00b1\u0001\u0000\u0000\u0000 \u00bb\u0001\u0000\u0000" +
			"\u0000\"\u00cb\u0001\u0000\u0000\u0000$\u00d4\u0001\u0000\u0000\u0000" +
			"&\u00e9\u0001\u0000\u0000\u0000(\u00f8\u0001\u0000\u0000\u0000*,\u0003" +
			"\u0002\u0001\u0000+*\u0001\u0000\u0000\u0000,/\u0001\u0000\u0000\u0000" +
			"-+\u0001\u0000\u0000\u0000-.\u0001\u0000\u0000\u0000.0\u0001\u0000\u0000" +
			"\u0000/-\u0001\u0000\u0000\u000001\u0005\u0000\u0000\u00011\u0001\u0001" +
			"\u0000\u0000\u000029\u0003\u0004\u0002\u000039\u0005\b\u0000\u000049\u0003" +
			"\f\u0006\u000059\u0003\u000e\u0007\u000069\u0005\u0005\u0000\u000079\u0005" +
			"\u0007\u0000\u000082\u0001\u0000\u0000\u000083\u0001\u0000\u0000\u0000" +
			"84\u0001\u0000\u0000\u000085\u0001\u0000\u0000\u000086\u0001\u0000\u0000" +
			"\u000087\u0001\u0000\u0000\u00009\u0003\u0001\u0000\u0000\u0000:>\u0003" +
			"\u0006\u0003\u0000;=\u0003\u0002\u0001\u0000<;\u0001\u0000\u0000\u0000" +
			"=@\u0001\u0000\u0000\u0000><\u0001\u0000\u0000\u0000>?\u0001\u0000\u0000" +
			"\u0000?B\u0001\u0000\u0000\u0000@>\u0001\u0000\u0000\u0000AC\u0005\u0007" +
			"\u0000\u0000BA\u0001\u0000\u0000\u0000BC\u0001\u0000\u0000\u0000C\u0005" +
			"\u0001\u0000\u0000\u0000DE\u0005\u0006\u0000\u0000EF\u0003\b\u0004\u0000" +
			"F\u0007\u0001\u0000\u0000\u0000GI\u0005&\u0000\u0000HJ\u0003\n\u0005\u0000" +
			"IH\u0001\u0000\u0000\u0000IJ\u0001\u0000\u0000\u0000JL\u0001\u0000\u0000" +
			"\u0000KG\u0001\u0000\u0000\u0000LO\u0001\u0000\u0000\u0000MK\u0001\u0000" +
			"\u0000\u0000MN\u0001\u0000\u0000\u0000NP\u0001\u0000\u0000\u0000OM\u0001" +
			"\u0000\u0000\u0000PQ\u0007\u0000\u0000\u0000Q\t\u0001\u0000\u0000\u0000" +
			"RU\u0005\'\u0000\u0000SV\u0005(\u0000\u0000TV\u0003\u000e\u0007\u0000" +
			"US\u0001\u0000\u0000\u0000UT\u0001\u0000\u0000\u0000V\u000b\u0001\u0000" +
			"\u0000\u0000WX\u0005\u0002\u0000\u0000XY\u0003\u0010\b\u0000Y\r\u0001" +
			"\u0000\u0000\u0000Z[\u0005\u0001\u0000\u0000[\\\u0003 \u0010\u0000\\]" +
			"\u0005\t\u0000\u0000]\u000f\u0001\u0000\u0000\u0000^d\u0003\u0012\t\u0000" +
			"_d\u0003\u0014\n\u0000`d\u0003\u0016\u000b\u0000ad\u0003\u001c\u000e\u0000" +
			"bd\u0003\u001e\u000f\u0000c^\u0001\u0000\u0000\u0000c_\u0001\u0000\u0000" +
			"\u0000c`\u0001\u0000\u0000\u0000ca\u0001\u0000\u0000\u0000cb\u0001\u0000" +
			"\u0000\u0000d\u0011\u0001\u0000\u0000\u0000ef\u0005\u000b\u0000\u0000" +
			"fg\u0003 \u0010\u0000gh\u0005\n\u0000\u0000h\u0013\u0001\u0000\u0000\u0000" +
			"ij\u0005\f\u0000\u0000jk\u0005\"\u0000\u0000ko\u0005\n\u0000\u0000ln\u0003" +
			"\u0002\u0001\u0000ml\u0001\u0000\u0000\u0000nq\u0001\u0000\u0000\u0000" +
			"om\u0001\u0000\u0000\u0000op\u0001\u0000\u0000\u0000pr\u0001\u0000\u0000" +
			"\u0000qo\u0001\u0000\u0000\u0000rs\u0005\u0002\u0000\u0000st\u0005\r\u0000" +
			"\u0000tu\u0005\n\u0000\u0000u\u0015\u0001\u0000\u0000\u0000vw\u0005\u000e" +
			"\u0000\u0000wx\u0003 \u0010\u0000x|\u0005\n\u0000\u0000y{\u0003\u0002" +
			"\u0001\u0000zy\u0001\u0000\u0000\u0000{~\u0001\u0000\u0000\u0000|z\u0001" +
			"\u0000\u0000\u0000|}\u0001\u0000\u0000\u0000}\u008b\u0001\u0000\u0000" +
			"\u0000~|\u0001\u0000\u0000\u0000\u007f\u0080\u0005\u0002\u0000\u0000\u0080" +
			"\u0081\u0005\u000f\u0000\u0000\u0081\u0082\u0003 \u0010\u0000\u0082\u0086" +
			"\u0005\n\u0000\u0000\u0083\u0085\u0003\u0002\u0001\u0000\u0084\u0083\u0001" +
			"\u0000\u0000\u0000\u0085\u0088\u0001\u0000\u0000\u0000\u0086\u0084\u0001" +
			"\u0000\u0000\u0000\u0086\u0087\u0001\u0000\u0000\u0000\u0087\u008a\u0001" +
			"\u0000\u0000\u0000\u0088\u0086\u0001\u0000\u0000\u0000\u0089\u007f\u0001" +
			"\u0000\u0000\u0000\u008a\u008d\u0001\u0000\u0000\u0000\u008b\u0089\u0001" +
			"\u0000\u0000\u0000\u008b\u008c\u0001\u0000\u0000\u0000\u008c\u0097\u0001" +
			"\u0000\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008e\u008f\u0005" +
			"\u0002\u0000\u0000\u008f\u0090\u0005\u0010\u0000\u0000\u0090\u0094\u0005" +
			"\n\u0000\u0000\u0091\u0093\u0003\u0002\u0001\u0000\u0092\u0091\u0001\u0000" +
			"\u0000\u0000\u0093\u0096\u0001\u0000\u0000\u0000\u0094\u0092\u0001\u0000" +
			"\u0000\u0000\u0094\u0095\u0001\u0000\u0000\u0000\u0095\u0098\u0001\u0000" +
			"\u0000\u0000\u0096\u0094\u0001\u0000\u0000\u0000\u0097\u008e\u0001\u0000" +
			"\u0000\u0000\u0097\u0098\u0001\u0000\u0000\u0000\u0098\u0099\u0001\u0000" +
			"\u0000\u0000\u0099\u009a\u0005\u0002\u0000\u0000\u009a\u009b\u0005\u0011" +
			"\u0000\u0000\u009b\u009c\u0005\n\u0000\u0000\u009c\u0017\u0001\u0000\u0000" +
			"\u0000\u009d\u009e\u0005\u000f\u0000\u0000\u009e\u009f\u0003 \u0010\u0000" +
			"\u009f\u0019\u0001\u0000\u0000\u0000\u00a0\u00a1\u0005\u0010\u0000\u0000" +
			"\u00a1\u001b\u0001\u0000\u0000\u0000\u00a2\u00a3\u0005\u0013\u0000\u0000" +
			"\u00a3\u00a4\u0005\"\u0000\u0000\u00a4\u00a5\u0005\u0014\u0000\u0000\u00a5" +
			"\u00a6\u0003 \u0010\u0000\u00a6\u00aa\u0005\n\u0000\u0000\u00a7\u00a9" +
			"\u0003\u0002\u0001\u0000\u00a8\u00a7\u0001\u0000\u0000\u0000\u00a9\u00ac" +
			"\u0001\u0000\u0000\u0000\u00aa\u00a8\u0001\u0000\u0000\u0000\u00aa\u00ab" +
			"\u0001\u0000\u0000\u0000\u00ab\u00ad\u0001\u0000\u0000\u0000\u00ac\u00aa" +
			"\u0001\u0000\u0000\u0000\u00ad\u00ae\u0005\u0002\u0000\u0000\u00ae\u00af" +
			"\u0005\u0015\u0000\u0000\u00af\u00b0\u0005\n\u0000\u0000\u00b0\u001d\u0001" +
			"\u0000\u0000\u0000\u00b1\u00b2\u0005\u0016\u0000\u0000\u00b2\u00b3\u0005" +
			"\"\u0000\u0000\u00b3\u00b4\u0005\u001e\u0000\u0000\u00b4\u00b5\u0003 " +
			"\u0010\u0000\u00b5\u00b6\u0005\n\u0000\u0000\u00b6\u001f\u0001\u0000\u0000" +
			"\u0000\u00b7\u00b8\u0006\u0010\uffff\uffff\u0000\u00b8\u00b9\u0005\u0012" +
			"\u0000\u0000\u00b9\u00bc\u0003 \u0010\u0002\u00ba\u00bc\u0003$\u0012\u0000" +
			"\u00bb\u00b7\u0001\u0000\u0000\u0000\u00bb\u00ba\u0001\u0000\u0000\u0000" +
			"\u00bc\u00c8\u0001\u0000\u0000\u0000\u00bd\u00be\n\u0005\u0000\u0000\u00be" +
			"\u00bf\u0005\u001c\u0000\u0000\u00bf\u00c7\u0003 \u0010\u0006\u00c0\u00c1" +
			"\n\u0004\u0000\u0000\u00c1\u00c2\u0005\u0017\u0000\u0000\u00c2\u00c7\u0003" +
			" \u0010\u0005\u00c3\u00c4\n\u0003\u0000\u0000\u00c4\u00c5\u0005\u001d" +
			"\u0000\u0000\u00c5\u00c7\u0003 \u0010\u0004\u00c6\u00bd\u0001\u0000\u0000" +
			"\u0000\u00c6\u00c0\u0001\u0000\u0000\u0000\u00c6\u00c3\u0001\u0000\u0000" +
			"\u0000\u00c7\u00ca\u0001\u0000\u0000\u0000\u00c8\u00c6\u0001\u0000\u0000" +
			"\u0000\u00c8\u00c9\u0001\u0000\u0000\u0000\u00c9!\u0001\u0000\u0000\u0000" +
			"\u00ca\u00c8\u0001\u0000\u0000\u0000\u00cb\u00cc\u0005\u001f\u0000\u0000" +
			"\u00cc\u00d2\u0005\"\u0000\u0000\u00cd\u00cf\u0005\u001a\u0000\u0000\u00ce" +
			"\u00d0\u0003&\u0013\u0000\u00cf\u00ce\u0001\u0000\u0000\u0000\u00cf\u00d0" +
			"\u0001\u0000\u0000\u0000\u00d0\u00d1\u0001\u0000\u0000\u0000\u00d1\u00d3" +
			"\u0005\u001b\u0000\u0000\u00d2\u00cd\u0001\u0000\u0000\u0000\u00d2\u00d3" +
			"\u0001\u0000\u0000\u0000\u00d3#\u0001\u0000\u0000\u0000\u00d4\u00d9\u0003" +
			"(\u0014\u0000\u00d5\u00d6\u0005\u0018\u0000\u0000\u00d6\u00d8\u0005\"" +
			"\u0000\u0000\u00d7\u00d5\u0001\u0000\u0000\u0000\u00d8\u00db\u0001\u0000" +
			"\u0000\u0000\u00d9\u00d7\u0001\u0000\u0000\u0000\u00d9\u00da\u0001\u0000" +
			"\u0000\u0000\u00da\u00e1\u0001\u0000\u0000\u0000\u00db\u00d9\u0001\u0000" +
			"\u0000\u0000\u00dc\u00de\u0005\u001a\u0000\u0000\u00dd\u00df\u0003&\u0013" +
			"\u0000\u00de\u00dd\u0001\u0000\u0000\u0000\u00de\u00df\u0001\u0000\u0000" +
			"\u0000\u00df\u00e0\u0001\u0000\u0000\u0000\u00e0\u00e2\u0005\u001b\u0000" +
			"\u0000\u00e1\u00dc\u0001\u0000\u0000\u0000\u00e1\u00e2\u0001\u0000\u0000" +
			"\u0000\u00e2\u00e6\u0001\u0000\u0000\u0000\u00e3\u00e5\u0003\"\u0011\u0000" +
			"\u00e4\u00e3\u0001\u0000\u0000\u0000\u00e5\u00e8\u0001\u0000\u0000\u0000" +
			"\u00e6\u00e4\u0001\u0000\u0000\u0000\u00e6\u00e7\u0001\u0000\u0000\u0000" +
			"\u00e7%\u0001\u0000\u0000\u0000\u00e8\u00e6\u0001\u0000\u0000\u0000\u00e9" +
			"\u00ee\u0003 \u0010\u0000\u00ea\u00eb\u0005\u0019\u0000\u0000\u00eb\u00ed" +
			"\u0003 \u0010\u0000\u00ec\u00ea\u0001\u0000\u0000\u0000\u00ed\u00f0\u0001" +
			"\u0000\u0000\u0000\u00ee\u00ec\u0001\u0000\u0000\u0000\u00ee\u00ef\u0001" +
			"\u0000\u0000\u0000\u00ef\'\u0001\u0000\u0000\u0000\u00f0\u00ee\u0001\u0000" +
			"\u0000\u0000\u00f1\u00f9\u0005\"\u0000\u0000\u00f2\u00f9\u0005 \u0000" +
			"\u0000\u00f3\u00f9\u0005!\u0000\u0000\u00f4\u00f5\u0005\u001a\u0000\u0000" +
			"\u00f5\u00f6\u0003 \u0010\u0000\u00f6\u00f7\u0005\u001b\u0000\u0000\u00f7" +
			"\u00f9\u0001\u0000\u0000\u0000\u00f8\u00f1\u0001\u0000\u0000\u0000\u00f8" +
			"\u00f2\u0001\u0000\u0000\u0000\u00f8\u00f3\u0001\u0000\u0000\u0000\u00f8" +
			"\u00f4\u0001\u0000\u0000\u0000\u00f9)\u0001\u0000\u0000\u0000\u001a-8" +
			">BIMUco|\u0086\u008b\u0094\u0097\u00aa\u00bb\u00c6\u00c8\u00cf\u00d2\u00d9" +
			"\u00de\u00e1\u00e6\u00ee\u00f8";
	public static final ATN _ATN = new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}