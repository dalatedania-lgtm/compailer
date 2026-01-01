// Generated from CSSLexer.g4 by ANTLR 4.13.2
package Antlr4;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class CSSLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		LBRACE=1, RBRACE=2, COLON=3, SEMICOLON=4, COMMA=5, DOT=6, LPAREN=7, RPAREN=8, 
		LBRACKET=9, RBRACKET=10, EQUAL=11, SLASH=12, COLOR_HEX=13, NUMBER=14, 
		PERCENTAGE=15, DIMENSION=16, STRING=17, CUSTOM_PROPERTY=18, IDENT=19, 
		WS=20;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"LBRACE", "RBRACE", "COLON", "SEMICOLON", "COMMA", "DOT", "LPAREN", "RPAREN", 
			"LBRACKET", "RBRACKET", "EQUAL", "SLASH", "COLOR_HEX", "NUMBER", "PERCENTAGE", 
			"DIMENSION", "STRING", "CUSTOM_PROPERTY", "IDENT", "HEX", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'{'", "'}'", "':'", "';'", "','", "'.'", "'('", "')'", "'['", 
			"']'", "'='", "'/'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "LBRACE", "RBRACE", "COLON", "SEMICOLON", "COMMA", "DOT", "LPAREN", 
			"RPAREN", "LBRACKET", "RBRACKET", "EQUAL", "SLASH", "COLOR_HEX", "NUMBER", 
			"PERCENTAGE", "DIMENSION", "STRING", "CUSTOM_PROPERTY", "IDENT", "WS"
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


	public CSSLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "CSSLexer.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0014\u009c\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014"+
		"\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\fL\b\f\u0001\r\u0003"+
		"\rO\b\r\u0001\r\u0004\rR\b\r\u000b\r\f\rS\u0001\r\u0001\r\u0004\rX\b\r"+
		"\u000b\r\f\rY\u0003\r\\\b\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0003\u000fo\b\u000f\u0001\u0010\u0001\u0010\u0005"+
		"\u0010s\b\u0010\n\u0010\f\u0010v\t\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0005\u0010{\b\u0010\n\u0010\f\u0010~\t\u0010\u0001\u0010\u0003"+
		"\u0010\u0081\b\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0005\u0011\u0088\b\u0011\n\u0011\f\u0011\u008b\t\u0011\u0001\u0012"+
		"\u0001\u0012\u0005\u0012\u008f\b\u0012\n\u0012\f\u0012\u0092\t\u0012\u0001"+
		"\u0013\u0001\u0013\u0001\u0014\u0004\u0014\u0097\b\u0014\u000b\u0014\f"+
		"\u0014\u0098\u0001\u0014\u0001\u0014\u0000\u0000\u0015\u0001\u0001\u0003"+
		"\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f\b\u0011"+
		"\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e\u001d\u000f\u001f\u0010"+
		"!\u0011#\u0012%\u0013\'\u0000)\u0014\u0001\u0000\u0007\u0001\u000009\u0003"+
		"\u0000\n\n\r\r\"\"\u0003\u0000\n\n\r\r\'\'\u0003\u0000AZ__az\u0005\u0000"+
		"--09AZ__az\u0003\u000009AFaf\u0003\u0000\t\n\r\r  \u00aa\u0000\u0001\u0001"+
		"\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001"+
		"\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000"+
		"\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000"+
		"\u0000\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000"+
		"\u0000\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000"+
		"\u0000\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000"+
		"\u0000\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000"+
		"\u0000\u0000\u001f\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000"+
		"\u0000#\u0001\u0000\u0000\u0000\u0000%\u0001\u0000\u0000\u0000\u0000)"+
		"\u0001\u0000\u0000\u0000\u0001+\u0001\u0000\u0000\u0000\u0003-\u0001\u0000"+
		"\u0000\u0000\u0005/\u0001\u0000\u0000\u0000\u00071\u0001\u0000\u0000\u0000"+
		"\t3\u0001\u0000\u0000\u0000\u000b5\u0001\u0000\u0000\u0000\r7\u0001\u0000"+
		"\u0000\u0000\u000f9\u0001\u0000\u0000\u0000\u0011;\u0001\u0000\u0000\u0000"+
		"\u0013=\u0001\u0000\u0000\u0000\u0015?\u0001\u0000\u0000\u0000\u0017A"+
		"\u0001\u0000\u0000\u0000\u0019C\u0001\u0000\u0000\u0000\u001bN\u0001\u0000"+
		"\u0000\u0000\u001d]\u0001\u0000\u0000\u0000\u001f`\u0001\u0000\u0000\u0000"+
		"!\u0080\u0001\u0000\u0000\u0000#\u0082\u0001\u0000\u0000\u0000%\u008c"+
		"\u0001\u0000\u0000\u0000\'\u0093\u0001\u0000\u0000\u0000)\u0096\u0001"+
		"\u0000\u0000\u0000+,\u0005{\u0000\u0000,\u0002\u0001\u0000\u0000\u0000"+
		"-.\u0005}\u0000\u0000.\u0004\u0001\u0000\u0000\u0000/0\u0005:\u0000\u0000"+
		"0\u0006\u0001\u0000\u0000\u000012\u0005;\u0000\u00002\b\u0001\u0000\u0000"+
		"\u000034\u0005,\u0000\u00004\n\u0001\u0000\u0000\u000056\u0005.\u0000"+
		"\u00006\f\u0001\u0000\u0000\u000078\u0005(\u0000\u00008\u000e\u0001\u0000"+
		"\u0000\u00009:\u0005)\u0000\u0000:\u0010\u0001\u0000\u0000\u0000;<\u0005"+
		"[\u0000\u0000<\u0012\u0001\u0000\u0000\u0000=>\u0005]\u0000\u0000>\u0014"+
		"\u0001\u0000\u0000\u0000?@\u0005=\u0000\u0000@\u0016\u0001\u0000\u0000"+
		"\u0000AB\u0005/\u0000\u0000B\u0018\u0001\u0000\u0000\u0000CD\u0005#\u0000"+
		"\u0000DE\u0003\'\u0013\u0000EF\u0003\'\u0013\u0000FK\u0003\'\u0013\u0000"+
		"GH\u0003\'\u0013\u0000HI\u0003\'\u0013\u0000IJ\u0003\'\u0013\u0000JL\u0001"+
		"\u0000\u0000\u0000KG\u0001\u0000\u0000\u0000KL\u0001\u0000\u0000\u0000"+
		"L\u001a\u0001\u0000\u0000\u0000MO\u0005-\u0000\u0000NM\u0001\u0000\u0000"+
		"\u0000NO\u0001\u0000\u0000\u0000OQ\u0001\u0000\u0000\u0000PR\u0007\u0000"+
		"\u0000\u0000QP\u0001\u0000\u0000\u0000RS\u0001\u0000\u0000\u0000SQ\u0001"+
		"\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000T[\u0001\u0000\u0000\u0000"+
		"UW\u0005.\u0000\u0000VX\u0007\u0000\u0000\u0000WV\u0001\u0000\u0000\u0000"+
		"XY\u0001\u0000\u0000\u0000YW\u0001\u0000\u0000\u0000YZ\u0001\u0000\u0000"+
		"\u0000Z\\\u0001\u0000\u0000\u0000[U\u0001\u0000\u0000\u0000[\\\u0001\u0000"+
		"\u0000\u0000\\\u001c\u0001\u0000\u0000\u0000]^\u0003\u001b\r\u0000^_\u0005"+
		"%\u0000\u0000_\u001e\u0001\u0000\u0000\u0000`n\u0003\u001b\r\u0000ab\u0005"+
		"p\u0000\u0000bo\u0005x\u0000\u0000cd\u0005e\u0000\u0000do\u0005m\u0000"+
		"\u0000ef\u0005r\u0000\u0000fg\u0005e\u0000\u0000go\u0005m\u0000\u0000"+
		"hi\u0005v\u0000\u0000io\u0005h\u0000\u0000jk\u0005v\u0000\u0000ko\u0005"+
		"w\u0000\u0000lm\u0005f\u0000\u0000mo\u0005r\u0000\u0000na\u0001\u0000"+
		"\u0000\u0000nc\u0001\u0000\u0000\u0000ne\u0001\u0000\u0000\u0000nh\u0001"+
		"\u0000\u0000\u0000nj\u0001\u0000\u0000\u0000nl\u0001\u0000\u0000\u0000"+
		"o \u0001\u0000\u0000\u0000pt\u0005\"\u0000\u0000qs\b\u0001\u0000\u0000"+
		"rq\u0001\u0000\u0000\u0000sv\u0001\u0000\u0000\u0000tr\u0001\u0000\u0000"+
		"\u0000tu\u0001\u0000\u0000\u0000uw\u0001\u0000\u0000\u0000vt\u0001\u0000"+
		"\u0000\u0000w\u0081\u0005\"\u0000\u0000x|\u0005\'\u0000\u0000y{\b\u0002"+
		"\u0000\u0000zy\u0001\u0000\u0000\u0000{~\u0001\u0000\u0000\u0000|z\u0001"+
		"\u0000\u0000\u0000|}\u0001\u0000\u0000\u0000}\u007f\u0001\u0000\u0000"+
		"\u0000~|\u0001\u0000\u0000\u0000\u007f\u0081\u0005\'\u0000\u0000\u0080"+
		"p\u0001\u0000\u0000\u0000\u0080x\u0001\u0000\u0000\u0000\u0081\"\u0001"+
		"\u0000\u0000\u0000\u0082\u0083\u0005-\u0000\u0000\u0083\u0084\u0005-\u0000"+
		"\u0000\u0084\u0085\u0001\u0000\u0000\u0000\u0085\u0089\u0007\u0003\u0000"+
		"\u0000\u0086\u0088\u0007\u0004\u0000\u0000\u0087\u0086\u0001\u0000\u0000"+
		"\u0000\u0088\u008b\u0001\u0000\u0000\u0000\u0089\u0087\u0001\u0000\u0000"+
		"\u0000\u0089\u008a\u0001\u0000\u0000\u0000\u008a$\u0001\u0000\u0000\u0000"+
		"\u008b\u0089\u0001\u0000\u0000\u0000\u008c\u0090\u0007\u0003\u0000\u0000"+
		"\u008d\u008f\u0007\u0004\u0000\u0000\u008e\u008d\u0001\u0000\u0000\u0000"+
		"\u008f\u0092\u0001\u0000\u0000\u0000\u0090\u008e\u0001\u0000\u0000\u0000"+
		"\u0090\u0091\u0001\u0000\u0000\u0000\u0091&\u0001\u0000\u0000\u0000\u0092"+
		"\u0090\u0001\u0000\u0000\u0000\u0093\u0094\u0007\u0005\u0000\u0000\u0094"+
		"(\u0001\u0000\u0000\u0000\u0095\u0097\u0007\u0006\u0000\u0000\u0096\u0095"+
		"\u0001\u0000\u0000\u0000\u0097\u0098\u0001\u0000\u0000\u0000\u0098\u0096"+
		"\u0001\u0000\u0000\u0000\u0098\u0099\u0001\u0000\u0000\u0000\u0099\u009a"+
		"\u0001\u0000\u0000\u0000\u009a\u009b\u0006\u0014\u0000\u0000\u009b*\u0001"+
		"\u0000\u0000\u0000\r\u0000KNSY[nt|\u0080\u0089\u0090\u0098\u0001\u0006"+
		"\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}