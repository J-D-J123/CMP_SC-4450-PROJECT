// Generated from c:/Users/conno/CMP_SC-4450-PROJECT/deliverable3/deliverable3.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class deliverable3Parser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		TRUE=1, FALSE=2, IF=3, ELIF=4, ELSE=5, AND=6, OR=7, NOT=8, WHILE=9, FOR=10, 
		IN=11, EQUAL=12, NOT_EQUAL=13, LESS_EQUAL=14, GREATER_EQUAL=15, LESS=16, 
		GREATER=17, ASSIGN_PLUS=18, ASSIGN_MINUS=19, ASSIGN_MULT=20, ASSIGN_DIV=21, 
		ASSIGN_MOD=22, ASSIGN=23, PLUS=24, MINUS=25, MULT=26, DIV=27, MOD=28, 
		COLON=29, OPENPAR=30, CLOSEPAR=31, OPENBRACKET=32, CLOSEBRACKET=33, COMMA=34, 
		ID=35, FLOAT=36, INT=37, MULTI_LINES=38, STRING=39, NEWLINE=40, TAB=41, 
		WHITESPACE=42, HASH_COMMENT=43;
	public static final int
		RULE_program = 0, RULE_assignment = 1, RULE_statement = 2, RULE_ifStatement = 3, 
		RULE_whileStatement = 4, RULE_forStatement = 5, RULE_block1 = 6, RULE_statement1 = 7, 
		RULE_ifStatement1 = 8, RULE_whileStatement1 = 9, RULE_forStatement1 = 10, 
		RULE_block2 = 11, RULE_statement2 = 12, RULE_ifStatement2 = 13, RULE_whileStatement2 = 14, 
		RULE_forStatement2 = 15, RULE_block3 = 16, RULE_expression = 17;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "assignment", "statement", "ifStatement", "whileStatement", 
			"forStatement", "block1", "statement1", "ifStatement1", "whileStatement1", 
			"forStatement1", "block2", "statement2", "ifStatement2", "whileStatement2", 
			"forStatement2", "block3", "expression"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'True'", "'False'", "'if'", "'elif'", "'else'", "'and'", "'or'", 
			"'not'", "'while'", "'for'", "'in'", "'=='", "'!='", "'<='", "'>='", 
			"'<'", "'>'", "'+='", "'-='", "'*='", "'/='", "'%='", "'='", "'+'", "'-'", 
			"'*'", "'/'", "'%'", "':'", "'('", "')'", "'['", "']'", "','", null, 
			null, null, null, null, null, "'\\t'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "TRUE", "FALSE", "IF", "ELIF", "ELSE", "AND", "OR", "NOT", "WHILE", 
			"FOR", "IN", "EQUAL", "NOT_EQUAL", "LESS_EQUAL", "GREATER_EQUAL", "LESS", 
			"GREATER", "ASSIGN_PLUS", "ASSIGN_MINUS", "ASSIGN_MULT", "ASSIGN_DIV", 
			"ASSIGN_MOD", "ASSIGN", "PLUS", "MINUS", "MULT", "DIV", "MOD", "COLON", 
			"OPENPAR", "CLOSEPAR", "OPENBRACKET", "CLOSEBRACKET", "COMMA", "ID", 
			"FLOAT", "INT", "MULTI_LINES", "STRING", "NEWLINE", "TAB", "WHITESPACE", 
			"HASH_COMMENT"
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
	public String getGrammarFileName() { return "deliverable3.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public deliverable3Parser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(deliverable3Parser.EOF, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(deliverable3Parser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(deliverable3Parser.NEWLINE, i);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(42);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(37);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 34359739912L) != 0)) {
						{
						setState(36);
						statement();
						}
					}

					setState(39);
					match(NEWLINE);
					}
					} 
				}
				setState(44);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			}
			setState(46);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 34359739912L) != 0)) {
				{
				setState(45);
				statement();
				}
			}

			setState(48);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentContext extends ParserRuleContext {
		public Token operator;
		public TerminalNode ID() { return getToken(deliverable3Parser.ID, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(deliverable3Parser.ASSIGN, 0); }
		public TerminalNode ASSIGN_PLUS() { return getToken(deliverable3Parser.ASSIGN_PLUS, 0); }
		public TerminalNode ASSIGN_MINUS() { return getToken(deliverable3Parser.ASSIGN_MINUS, 0); }
		public TerminalNode ASSIGN_MULT() { return getToken(deliverable3Parser.ASSIGN_MULT, 0); }
		public TerminalNode ASSIGN_DIV() { return getToken(deliverable3Parser.ASSIGN_DIV, 0); }
		public TerminalNode ASSIGN_MOD() { return getToken(deliverable3Parser.ASSIGN_MOD, 0); }
		public AssignmentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignment; }
	}

	public final AssignmentContext assignment() throws RecognitionException {
		AssignmentContext _localctx = new AssignmentContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_assignment);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			match(ID);
			setState(51);
			((AssignmentContext)_localctx).operator = _input.LT(1);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 16515072L) != 0)) ) {
				((AssignmentContext)_localctx).operator = (Token)_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(52);
			expression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public WhileStatementContext whileStatement() {
			return getRuleContext(WhileStatementContext.class,0);
		}
		public ForStatementContext forStatement() {
			return getRuleContext(ForStatementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_statement);
		try {
			setState(58);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(54);
				assignment();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 2);
				{
				setState(55);
				ifStatement();
				}
				break;
			case WHILE:
				enterOuterAlt(_localctx, 3);
				{
				setState(56);
				whileStatement();
				}
				break;
			case FOR:
				enterOuterAlt(_localctx, 4);
				{
				setState(57);
				forStatement();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(deliverable3Parser.IF, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COLON() { return getTokens(deliverable3Parser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(deliverable3Parser.COLON, i);
		}
		public List<Block1Context> block1() {
			return getRuleContexts(Block1Context.class);
		}
		public Block1Context block1(int i) {
			return getRuleContext(Block1Context.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(deliverable3Parser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(deliverable3Parser.NEWLINE, i);
		}
		public List<TerminalNode> ELIF() { return getTokens(deliverable3Parser.ELIF); }
		public TerminalNode ELIF(int i) {
			return getToken(deliverable3Parser.ELIF, i);
		}
		public TerminalNode ELSE() { return getToken(deliverable3Parser.ELSE, 0); }
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_ifStatement);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(60);
			match(IF);
			setState(61);
			expression(0);
			setState(62);
			match(COLON);
			setState(63);
			block1();
			setState(72);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(64);
					match(NEWLINE);
					setState(65);
					match(ELIF);
					setState(66);
					expression(0);
					setState(67);
					match(COLON);
					setState(68);
					block1();
					}
					} 
				}
				setState(74);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
			}
			setState(79);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				{
				setState(75);
				match(NEWLINE);
				setState(76);
				match(ELSE);
				setState(77);
				match(COLON);
				setState(78);
				block1();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileStatementContext extends ParserRuleContext {
		public TerminalNode WHILE() { return getToken(deliverable3Parser.WHILE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(deliverable3Parser.COLON, 0); }
		public Block1Context block1() {
			return getRuleContext(Block1Context.class,0);
		}
		public WhileStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStatement; }
	}

	public final WhileStatementContext whileStatement() throws RecognitionException {
		WhileStatementContext _localctx = new WhileStatementContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_whileStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(81);
			match(WHILE);
			setState(82);
			expression(0);
			setState(83);
			match(COLON);
			setState(84);
			block1();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForStatementContext extends ParserRuleContext {
		public TerminalNode FOR() { return getToken(deliverable3Parser.FOR, 0); }
		public TerminalNode ID() { return getToken(deliverable3Parser.ID, 0); }
		public TerminalNode IN() { return getToken(deliverable3Parser.IN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(deliverable3Parser.COLON, 0); }
		public Block1Context block1() {
			return getRuleContext(Block1Context.class,0);
		}
		public ForStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStatement; }
	}

	public final ForStatementContext forStatement() throws RecognitionException {
		ForStatementContext _localctx = new ForStatementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_forStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(86);
			match(FOR);
			setState(87);
			match(ID);
			setState(88);
			match(IN);
			setState(89);
			expression(0);
			setState(90);
			match(COLON);
			setState(91);
			block1();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Block1Context extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(deliverable3Parser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(deliverable3Parser.NEWLINE, i);
		}
		public List<TerminalNode> TAB() { return getTokens(deliverable3Parser.TAB); }
		public TerminalNode TAB(int i) {
			return getToken(deliverable3Parser.TAB, i);
		}
		public List<Statement1Context> statement1() {
			return getRuleContexts(Statement1Context.class);
		}
		public Statement1Context statement1(int i) {
			return getRuleContext(Statement1Context.class,i);
		}
		public Block1Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block1; }
	}

	public final Block1Context block1() throws RecognitionException {
		Block1Context _localctx = new Block1Context(_ctx, getState());
		enterRule(_localctx, 12, RULE_block1);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(96); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(93);
					match(NEWLINE);
					setState(94);
					match(TAB);
					setState(95);
					statement1();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(98); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Statement1Context extends ParserRuleContext {
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public IfStatement1Context ifStatement1() {
			return getRuleContext(IfStatement1Context.class,0);
		}
		public WhileStatement1Context whileStatement1() {
			return getRuleContext(WhileStatement1Context.class,0);
		}
		public ForStatement1Context forStatement1() {
			return getRuleContext(ForStatement1Context.class,0);
		}
		public Statement1Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement1; }
	}

	public final Statement1Context statement1() throws RecognitionException {
		Statement1Context _localctx = new Statement1Context(_ctx, getState());
		enterRule(_localctx, 14, RULE_statement1);
		try {
			setState(104);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(100);
				assignment();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 2);
				{
				setState(101);
				ifStatement1();
				}
				break;
			case WHILE:
				enterOuterAlt(_localctx, 3);
				{
				setState(102);
				whileStatement1();
				}
				break;
			case FOR:
				enterOuterAlt(_localctx, 4);
				{
				setState(103);
				forStatement1();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatement1Context extends ParserRuleContext {
		public TerminalNode IF() { return getToken(deliverable3Parser.IF, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COLON() { return getTokens(deliverable3Parser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(deliverable3Parser.COLON, i);
		}
		public List<Block2Context> block2() {
			return getRuleContexts(Block2Context.class);
		}
		public Block2Context block2(int i) {
			return getRuleContext(Block2Context.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(deliverable3Parser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(deliverable3Parser.NEWLINE, i);
		}
		public List<TerminalNode> TAB() { return getTokens(deliverable3Parser.TAB); }
		public TerminalNode TAB(int i) {
			return getToken(deliverable3Parser.TAB, i);
		}
		public List<TerminalNode> ELIF() { return getTokens(deliverable3Parser.ELIF); }
		public TerminalNode ELIF(int i) {
			return getToken(deliverable3Parser.ELIF, i);
		}
		public TerminalNode ELSE() { return getToken(deliverable3Parser.ELSE, 0); }
		public IfStatement1Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement1; }
	}

	public final IfStatement1Context ifStatement1() throws RecognitionException {
		IfStatement1Context _localctx = new IfStatement1Context(_ctx, getState());
		enterRule(_localctx, 16, RULE_ifStatement1);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(106);
			match(IF);
			setState(107);
			expression(0);
			setState(108);
			match(COLON);
			setState(109);
			block2();
			setState(119);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(110);
					match(NEWLINE);
					setState(111);
					match(TAB);
					setState(112);
					match(ELIF);
					setState(113);
					expression(0);
					setState(114);
					match(COLON);
					setState(115);
					block2();
					}
					} 
				}
				setState(121);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			}
			setState(127);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				{
				setState(122);
				match(NEWLINE);
				setState(123);
				match(TAB);
				setState(124);
				match(ELSE);
				setState(125);
				match(COLON);
				setState(126);
				block2();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileStatement1Context extends ParserRuleContext {
		public TerminalNode WHILE() { return getToken(deliverable3Parser.WHILE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(deliverable3Parser.COLON, 0); }
		public Block2Context block2() {
			return getRuleContext(Block2Context.class,0);
		}
		public WhileStatement1Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStatement1; }
	}

	public final WhileStatement1Context whileStatement1() throws RecognitionException {
		WhileStatement1Context _localctx = new WhileStatement1Context(_ctx, getState());
		enterRule(_localctx, 18, RULE_whileStatement1);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(129);
			match(WHILE);
			setState(130);
			expression(0);
			setState(131);
			match(COLON);
			setState(132);
			block2();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForStatement1Context extends ParserRuleContext {
		public TerminalNode FOR() { return getToken(deliverable3Parser.FOR, 0); }
		public TerminalNode ID() { return getToken(deliverable3Parser.ID, 0); }
		public TerminalNode IN() { return getToken(deliverable3Parser.IN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(deliverable3Parser.COLON, 0); }
		public Block2Context block2() {
			return getRuleContext(Block2Context.class,0);
		}
		public ForStatement1Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStatement1; }
	}

	public final ForStatement1Context forStatement1() throws RecognitionException {
		ForStatement1Context _localctx = new ForStatement1Context(_ctx, getState());
		enterRule(_localctx, 20, RULE_forStatement1);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			match(FOR);
			setState(135);
			match(ID);
			setState(136);
			match(IN);
			setState(137);
			expression(0);
			setState(138);
			match(COLON);
			setState(139);
			block2();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Block2Context extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(deliverable3Parser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(deliverable3Parser.NEWLINE, i);
		}
		public List<TerminalNode> TAB() { return getTokens(deliverable3Parser.TAB); }
		public TerminalNode TAB(int i) {
			return getToken(deliverable3Parser.TAB, i);
		}
		public List<Statement2Context> statement2() {
			return getRuleContexts(Statement2Context.class);
		}
		public Statement2Context statement2(int i) {
			return getRuleContext(Statement2Context.class,i);
		}
		public Block2Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block2; }
	}

	public final Block2Context block2() throws RecognitionException {
		Block2Context _localctx = new Block2Context(_ctx, getState());
		enterRule(_localctx, 22, RULE_block2);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(145); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(141);
					match(NEWLINE);
					setState(142);
					match(TAB);
					setState(143);
					match(TAB);
					setState(144);
					statement2();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(147); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Statement2Context extends ParserRuleContext {
		public AssignmentContext assignment() {
			return getRuleContext(AssignmentContext.class,0);
		}
		public IfStatement2Context ifStatement2() {
			return getRuleContext(IfStatement2Context.class,0);
		}
		public WhileStatement2Context whileStatement2() {
			return getRuleContext(WhileStatement2Context.class,0);
		}
		public ForStatement2Context forStatement2() {
			return getRuleContext(ForStatement2Context.class,0);
		}
		public Statement2Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement2; }
	}

	public final Statement2Context statement2() throws RecognitionException {
		Statement2Context _localctx = new Statement2Context(_ctx, getState());
		enterRule(_localctx, 24, RULE_statement2);
		try {
			setState(153);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(149);
				assignment();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 2);
				{
				setState(150);
				ifStatement2();
				}
				break;
			case WHILE:
				enterOuterAlt(_localctx, 3);
				{
				setState(151);
				whileStatement2();
				}
				break;
			case FOR:
				enterOuterAlt(_localctx, 4);
				{
				setState(152);
				forStatement2();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatement2Context extends ParserRuleContext {
		public TerminalNode IF() { return getToken(deliverable3Parser.IF, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COLON() { return getTokens(deliverable3Parser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(deliverable3Parser.COLON, i);
		}
		public List<Block3Context> block3() {
			return getRuleContexts(Block3Context.class);
		}
		public Block3Context block3(int i) {
			return getRuleContext(Block3Context.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(deliverable3Parser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(deliverable3Parser.NEWLINE, i);
		}
		public List<TerminalNode> TAB() { return getTokens(deliverable3Parser.TAB); }
		public TerminalNode TAB(int i) {
			return getToken(deliverable3Parser.TAB, i);
		}
		public List<TerminalNode> ELIF() { return getTokens(deliverable3Parser.ELIF); }
		public TerminalNode ELIF(int i) {
			return getToken(deliverable3Parser.ELIF, i);
		}
		public TerminalNode ELSE() { return getToken(deliverable3Parser.ELSE, 0); }
		public IfStatement2Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement2; }
	}

	public final IfStatement2Context ifStatement2() throws RecognitionException {
		IfStatement2Context _localctx = new IfStatement2Context(_ctx, getState());
		enterRule(_localctx, 26, RULE_ifStatement2);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(155);
			match(IF);
			setState(156);
			expression(0);
			setState(157);
			match(COLON);
			setState(158);
			block3();
			setState(169);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(159);
					match(NEWLINE);
					setState(160);
					match(TAB);
					setState(161);
					match(TAB);
					setState(162);
					match(ELIF);
					setState(163);
					expression(0);
					setState(164);
					match(COLON);
					setState(165);
					block3();
					}
					} 
				}
				setState(171);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			}
			setState(178);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
			case 1:
				{
				setState(172);
				match(NEWLINE);
				setState(173);
				match(TAB);
				setState(174);
				match(TAB);
				setState(175);
				match(ELSE);
				setState(176);
				match(COLON);
				setState(177);
				block3();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileStatement2Context extends ParserRuleContext {
		public TerminalNode WHILE() { return getToken(deliverable3Parser.WHILE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(deliverable3Parser.COLON, 0); }
		public Block3Context block3() {
			return getRuleContext(Block3Context.class,0);
		}
		public WhileStatement2Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStatement2; }
	}

	public final WhileStatement2Context whileStatement2() throws RecognitionException {
		WhileStatement2Context _localctx = new WhileStatement2Context(_ctx, getState());
		enterRule(_localctx, 28, RULE_whileStatement2);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(180);
			match(WHILE);
			setState(181);
			expression(0);
			setState(182);
			match(COLON);
			setState(183);
			block3();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForStatement2Context extends ParserRuleContext {
		public TerminalNode FOR() { return getToken(deliverable3Parser.FOR, 0); }
		public TerminalNode ID() { return getToken(deliverable3Parser.ID, 0); }
		public TerminalNode IN() { return getToken(deliverable3Parser.IN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(deliverable3Parser.COLON, 0); }
		public Block3Context block3() {
			return getRuleContext(Block3Context.class,0);
		}
		public ForStatement2Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStatement2; }
	}

	public final ForStatement2Context forStatement2() throws RecognitionException {
		ForStatement2Context _localctx = new ForStatement2Context(_ctx, getState());
		enterRule(_localctx, 30, RULE_forStatement2);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(185);
			match(FOR);
			setState(186);
			match(ID);
			setState(187);
			match(IN);
			setState(188);
			expression(0);
			setState(189);
			match(COLON);
			setState(190);
			block3();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Block3Context extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(deliverable3Parser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(deliverable3Parser.NEWLINE, i);
		}
		public List<TerminalNode> TAB() { return getTokens(deliverable3Parser.TAB); }
		public TerminalNode TAB(int i) {
			return getToken(deliverable3Parser.TAB, i);
		}
		public List<AssignmentContext> assignment() {
			return getRuleContexts(AssignmentContext.class);
		}
		public AssignmentContext assignment(int i) {
			return getRuleContext(AssignmentContext.class,i);
		}
		public Block3Context(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block3; }
	}

	public final Block3Context block3() throws RecognitionException {
		Block3Context _localctx = new Block3Context(_ctx, getState());
		enterRule(_localctx, 32, RULE_block3);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(197); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(192);
					match(NEWLINE);
					setState(193);
					match(TAB);
					setState(194);
					match(TAB);
					setState(195);
					match(TAB);
					setState(196);
					assignment();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(199); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,14,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public Token operator;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode PLUS() { return getToken(deliverable3Parser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(deliverable3Parser.MINUS, 0); }
		public TerminalNode NOT() { return getToken(deliverable3Parser.NOT, 0); }
		public TerminalNode OPENBRACKET() { return getToken(deliverable3Parser.OPENBRACKET, 0); }
		public TerminalNode CLOSEBRACKET() { return getToken(deliverable3Parser.CLOSEBRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(deliverable3Parser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(deliverable3Parser.COMMA, i);
		}
		public TerminalNode OPENPAR() { return getToken(deliverable3Parser.OPENPAR, 0); }
		public TerminalNode CLOSEPAR() { return getToken(deliverable3Parser.CLOSEPAR, 0); }
		public TerminalNode ID() { return getToken(deliverable3Parser.ID, 0); }
		public TerminalNode INT() { return getToken(deliverable3Parser.INT, 0); }
		public TerminalNode FLOAT() { return getToken(deliverable3Parser.FLOAT, 0); }
		public TerminalNode STRING() { return getToken(deliverable3Parser.STRING, 0); }
		public TerminalNode TRUE() { return getToken(deliverable3Parser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(deliverable3Parser.FALSE, 0); }
		public TerminalNode MULT() { return getToken(deliverable3Parser.MULT, 0); }
		public TerminalNode DIV() { return getToken(deliverable3Parser.DIV, 0); }
		public TerminalNode MOD() { return getToken(deliverable3Parser.MOD, 0); }
		public TerminalNode LESS() { return getToken(deliverable3Parser.LESS, 0); }
		public TerminalNode LESS_EQUAL() { return getToken(deliverable3Parser.LESS_EQUAL, 0); }
		public TerminalNode GREATER() { return getToken(deliverable3Parser.GREATER, 0); }
		public TerminalNode GREATER_EQUAL() { return getToken(deliverable3Parser.GREATER_EQUAL, 0); }
		public TerminalNode EQUAL() { return getToken(deliverable3Parser.EQUAL, 0); }
		public TerminalNode NOT_EQUAL() { return getToken(deliverable3Parser.NOT_EQUAL, 0); }
		public TerminalNode AND() { return getToken(deliverable3Parser.AND, 0); }
		public TerminalNode OR() { return getToken(deliverable3Parser.OR, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 34;
		enterRecursionRule(_localctx, 34, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(243);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
			case 1:
				{
				setState(202);
				((ExpressionContext)_localctx).operator = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==PLUS || _la==MINUS) ) {
					((ExpressionContext)_localctx).operator = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(203);
				expression(15);
				}
				break;
			case 2:
				{
				setState(204);
				((ExpressionContext)_localctx).operator = match(NOT);
				setState(205);
				expression(11);
				}
				break;
			case 3:
				{
				setState(206);
				match(OPENBRACKET);
				setState(218);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 795693023494L) != 0)) {
					{
					setState(207);
					expression(0);
					setState(212);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,15,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(208);
							match(COMMA);
							setState(209);
							expression(0);
							}
							} 
						}
						setState(214);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,15,_ctx);
					}
					setState(216);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==COMMA) {
						{
						setState(215);
						match(COMMA);
						}
					}

					}
				}

				setState(220);
				match(CLOSEBRACKET);
				}
				break;
			case 4:
				{
				setState(221);
				match(OPENPAR);
				setState(222);
				expression(0);
				setState(223);
				match(CLOSEPAR);
				}
				break;
			case 5:
				{
				setState(225);
				match(ID);
				setState(226);
				match(OPENPAR);
				setState(235);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 795693023494L) != 0)) {
					{
					setState(227);
					expression(0);
					setState(232);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(228);
						match(COMMA);
						setState(229);
						expression(0);
						}
						}
						setState(234);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(237);
				match(CLOSEPAR);
				}
				break;
			case 6:
				{
				setState(238);
				match(ID);
				}
				break;
			case 7:
				{
				setState(239);
				match(INT);
				}
				break;
			case 8:
				{
				setState(240);
				match(FLOAT);
				}
				break;
			case 9:
				{
				setState(241);
				match(STRING);
				}
				break;
			case 10:
				{
				setState(242);
				_la = _input.LA(1);
				if ( !(_la==TRUE || _la==FALSE) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(262);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(260);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,21,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(245);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(246);
						((ExpressionContext)_localctx).operator = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 469762048L) != 0)) ) {
							((ExpressionContext)_localctx).operator = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(247);
						expression(15);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(248);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(249);
						((ExpressionContext)_localctx).operator = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
							((ExpressionContext)_localctx).operator = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(250);
						expression(14);
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(251);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(252);
						((ExpressionContext)_localctx).operator = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 258048L) != 0)) ) {
							((ExpressionContext)_localctx).operator = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(253);
						expression(13);
						}
						break;
					case 4:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(254);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(255);
						((ExpressionContext)_localctx).operator = match(AND);
						setState(256);
						expression(11);
						}
						break;
					case 5:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(257);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(258);
						((ExpressionContext)_localctx).operator = match(OR);
						setState(259);
						expression(10);
						}
						break;
					}
					} 
				}
				setState(264);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,22,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 17:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 14);
		case 1:
			return precpred(_ctx, 13);
		case 2:
			return precpred(_ctx, 12);
		case 3:
			return precpred(_ctx, 10);
		case 4:
			return precpred(_ctx, 9);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001+\u010a\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0001\u0000\u0003\u0000"+
		"&\b\u0000\u0001\u0000\u0005\u0000)\b\u0000\n\u0000\f\u0000,\t\u0000\u0001"+
		"\u0000\u0003\u0000/\b\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0003\u0002;\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0005\u0003G\b\u0003\n\u0003\f\u0003J\t\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0003\u0003P\b\u0003\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0004\u0006a\b\u0006\u000b\u0006\f\u0006b\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007i\b\u0007\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0005\bv\b\b\n\b\f\by\t\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003"+
		"\b\u0080\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0004\u000b\u0092\b\u000b\u000b\u000b\f\u000b\u0093\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0003\f\u009a\b\f\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0005"+
		"\r\u00a8\b\r\n\r\f\r\u00ab\t\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r"+
		"\u0001\r\u0003\r\u00b3\b\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0004\u0010\u00c6\b\u0010\u000b\u0010\f\u0010\u00c7\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0005\u0011\u00d3\b\u0011\n\u0011\f\u0011"+
		"\u00d6\t\u0011\u0001\u0011\u0003\u0011\u00d9\b\u0011\u0003\u0011\u00db"+
		"\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0005\u0011\u00e7"+
		"\b\u0011\n\u0011\f\u0011\u00ea\t\u0011\u0003\u0011\u00ec\b\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003"+
		"\u0011\u00f4\b\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0005\u0011\u0105"+
		"\b\u0011\n\u0011\f\u0011\u0108\t\u0011\u0001\u0011\u0000\u0001\"\u0012"+
		"\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a"+
		"\u001c\u001e \"\u0000\u0005\u0001\u0000\u0012\u0017\u0001\u0000\u0018"+
		"\u0019\u0001\u0000\u0001\u0002\u0001\u0000\u001a\u001c\u0001\u0000\f\u0011"+
		"\u011f\u0000*\u0001\u0000\u0000\u0000\u00022\u0001\u0000\u0000\u0000\u0004"+
		":\u0001\u0000\u0000\u0000\u0006<\u0001\u0000\u0000\u0000\bQ\u0001\u0000"+
		"\u0000\u0000\nV\u0001\u0000\u0000\u0000\f`\u0001\u0000\u0000\u0000\u000e"+
		"h\u0001\u0000\u0000\u0000\u0010j\u0001\u0000\u0000\u0000\u0012\u0081\u0001"+
		"\u0000\u0000\u0000\u0014\u0086\u0001\u0000\u0000\u0000\u0016\u0091\u0001"+
		"\u0000\u0000\u0000\u0018\u0099\u0001\u0000\u0000\u0000\u001a\u009b\u0001"+
		"\u0000\u0000\u0000\u001c\u00b4\u0001\u0000\u0000\u0000\u001e\u00b9\u0001"+
		"\u0000\u0000\u0000 \u00c5\u0001\u0000\u0000\u0000\"\u00f3\u0001\u0000"+
		"\u0000\u0000$&\u0003\u0004\u0002\u0000%$\u0001\u0000\u0000\u0000%&\u0001"+
		"\u0000\u0000\u0000&\'\u0001\u0000\u0000\u0000\')\u0005(\u0000\u0000(%"+
		"\u0001\u0000\u0000\u0000),\u0001\u0000\u0000\u0000*(\u0001\u0000\u0000"+
		"\u0000*+\u0001\u0000\u0000\u0000+.\u0001\u0000\u0000\u0000,*\u0001\u0000"+
		"\u0000\u0000-/\u0003\u0004\u0002\u0000.-\u0001\u0000\u0000\u0000./\u0001"+
		"\u0000\u0000\u0000/0\u0001\u0000\u0000\u000001\u0005\u0000\u0000\u0001"+
		"1\u0001\u0001\u0000\u0000\u000023\u0005#\u0000\u000034\u0007\u0000\u0000"+
		"\u000045\u0003\"\u0011\u00005\u0003\u0001\u0000\u0000\u00006;\u0003\u0002"+
		"\u0001\u00007;\u0003\u0006\u0003\u00008;\u0003\b\u0004\u00009;\u0003\n"+
		"\u0005\u0000:6\u0001\u0000\u0000\u0000:7\u0001\u0000\u0000\u0000:8\u0001"+
		"\u0000\u0000\u0000:9\u0001\u0000\u0000\u0000;\u0005\u0001\u0000\u0000"+
		"\u0000<=\u0005\u0003\u0000\u0000=>\u0003\"\u0011\u0000>?\u0005\u001d\u0000"+
		"\u0000?H\u0003\f\u0006\u0000@A\u0005(\u0000\u0000AB\u0005\u0004\u0000"+
		"\u0000BC\u0003\"\u0011\u0000CD\u0005\u001d\u0000\u0000DE\u0003\f\u0006"+
		"\u0000EG\u0001\u0000\u0000\u0000F@\u0001\u0000\u0000\u0000GJ\u0001\u0000"+
		"\u0000\u0000HF\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000\u0000IO\u0001"+
		"\u0000\u0000\u0000JH\u0001\u0000\u0000\u0000KL\u0005(\u0000\u0000LM\u0005"+
		"\u0005\u0000\u0000MN\u0005\u001d\u0000\u0000NP\u0003\f\u0006\u0000OK\u0001"+
		"\u0000\u0000\u0000OP\u0001\u0000\u0000\u0000P\u0007\u0001\u0000\u0000"+
		"\u0000QR\u0005\t\u0000\u0000RS\u0003\"\u0011\u0000ST\u0005\u001d\u0000"+
		"\u0000TU\u0003\f\u0006\u0000U\t\u0001\u0000\u0000\u0000VW\u0005\n\u0000"+
		"\u0000WX\u0005#\u0000\u0000XY\u0005\u000b\u0000\u0000YZ\u0003\"\u0011"+
		"\u0000Z[\u0005\u001d\u0000\u0000[\\\u0003\f\u0006\u0000\\\u000b\u0001"+
		"\u0000\u0000\u0000]^\u0005(\u0000\u0000^_\u0005)\u0000\u0000_a\u0003\u000e"+
		"\u0007\u0000`]\u0001\u0000\u0000\u0000ab\u0001\u0000\u0000\u0000b`\u0001"+
		"\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000c\r\u0001\u0000\u0000\u0000"+
		"di\u0003\u0002\u0001\u0000ei\u0003\u0010\b\u0000fi\u0003\u0012\t\u0000"+
		"gi\u0003\u0014\n\u0000hd\u0001\u0000\u0000\u0000he\u0001\u0000\u0000\u0000"+
		"hf\u0001\u0000\u0000\u0000hg\u0001\u0000\u0000\u0000i\u000f\u0001\u0000"+
		"\u0000\u0000jk\u0005\u0003\u0000\u0000kl\u0003\"\u0011\u0000lm\u0005\u001d"+
		"\u0000\u0000mw\u0003\u0016\u000b\u0000no\u0005(\u0000\u0000op\u0005)\u0000"+
		"\u0000pq\u0005\u0004\u0000\u0000qr\u0003\"\u0011\u0000rs\u0005\u001d\u0000"+
		"\u0000st\u0003\u0016\u000b\u0000tv\u0001\u0000\u0000\u0000un\u0001\u0000"+
		"\u0000\u0000vy\u0001\u0000\u0000\u0000wu\u0001\u0000\u0000\u0000wx\u0001"+
		"\u0000\u0000\u0000x\u007f\u0001\u0000\u0000\u0000yw\u0001\u0000\u0000"+
		"\u0000z{\u0005(\u0000\u0000{|\u0005)\u0000\u0000|}\u0005\u0005\u0000\u0000"+
		"}~\u0005\u001d\u0000\u0000~\u0080\u0003\u0016\u000b\u0000\u007fz\u0001"+
		"\u0000\u0000\u0000\u007f\u0080\u0001\u0000\u0000\u0000\u0080\u0011\u0001"+
		"\u0000\u0000\u0000\u0081\u0082\u0005\t\u0000\u0000\u0082\u0083\u0003\""+
		"\u0011\u0000\u0083\u0084\u0005\u001d\u0000\u0000\u0084\u0085\u0003\u0016"+
		"\u000b\u0000\u0085\u0013\u0001\u0000\u0000\u0000\u0086\u0087\u0005\n\u0000"+
		"\u0000\u0087\u0088\u0005#\u0000\u0000\u0088\u0089\u0005\u000b\u0000\u0000"+
		"\u0089\u008a\u0003\"\u0011\u0000\u008a\u008b\u0005\u001d\u0000\u0000\u008b"+
		"\u008c\u0003\u0016\u000b\u0000\u008c\u0015\u0001\u0000\u0000\u0000\u008d"+
		"\u008e\u0005(\u0000\u0000\u008e\u008f\u0005)\u0000\u0000\u008f\u0090\u0005"+
		")\u0000\u0000\u0090\u0092\u0003\u0018\f\u0000\u0091\u008d\u0001\u0000"+
		"\u0000\u0000\u0092\u0093\u0001\u0000\u0000\u0000\u0093\u0091\u0001\u0000"+
		"\u0000\u0000\u0093\u0094\u0001\u0000\u0000\u0000\u0094\u0017\u0001\u0000"+
		"\u0000\u0000\u0095\u009a\u0003\u0002\u0001\u0000\u0096\u009a\u0003\u001a"+
		"\r\u0000\u0097\u009a\u0003\u001c\u000e\u0000\u0098\u009a\u0003\u001e\u000f"+
		"\u0000\u0099\u0095\u0001\u0000\u0000\u0000\u0099\u0096\u0001\u0000\u0000"+
		"\u0000\u0099\u0097\u0001\u0000\u0000\u0000\u0099\u0098\u0001\u0000\u0000"+
		"\u0000\u009a\u0019\u0001\u0000\u0000\u0000\u009b\u009c\u0005\u0003\u0000"+
		"\u0000\u009c\u009d\u0003\"\u0011\u0000\u009d\u009e\u0005\u001d\u0000\u0000"+
		"\u009e\u00a9\u0003 \u0010\u0000\u009f\u00a0\u0005(\u0000\u0000\u00a0\u00a1"+
		"\u0005)\u0000\u0000\u00a1\u00a2\u0005)\u0000\u0000\u00a2\u00a3\u0005\u0004"+
		"\u0000\u0000\u00a3\u00a4\u0003\"\u0011\u0000\u00a4\u00a5\u0005\u001d\u0000"+
		"\u0000\u00a5\u00a6\u0003 \u0010\u0000\u00a6\u00a8\u0001\u0000\u0000\u0000"+
		"\u00a7\u009f\u0001\u0000\u0000\u0000\u00a8\u00ab\u0001\u0000\u0000\u0000"+
		"\u00a9\u00a7\u0001\u0000\u0000\u0000\u00a9\u00aa\u0001\u0000\u0000\u0000"+
		"\u00aa\u00b2\u0001\u0000\u0000\u0000\u00ab\u00a9\u0001\u0000\u0000\u0000"+
		"\u00ac\u00ad\u0005(\u0000\u0000\u00ad\u00ae\u0005)\u0000\u0000\u00ae\u00af"+
		"\u0005)\u0000\u0000\u00af\u00b0\u0005\u0005\u0000\u0000\u00b0\u00b1\u0005"+
		"\u001d\u0000\u0000\u00b1\u00b3\u0003 \u0010\u0000\u00b2\u00ac\u0001\u0000"+
		"\u0000\u0000\u00b2\u00b3\u0001\u0000\u0000\u0000\u00b3\u001b\u0001\u0000"+
		"\u0000\u0000\u00b4\u00b5\u0005\t\u0000\u0000\u00b5\u00b6\u0003\"\u0011"+
		"\u0000\u00b6\u00b7\u0005\u001d\u0000\u0000\u00b7\u00b8\u0003 \u0010\u0000"+
		"\u00b8\u001d\u0001\u0000\u0000\u0000\u00b9\u00ba\u0005\n\u0000\u0000\u00ba"+
		"\u00bb\u0005#\u0000\u0000\u00bb\u00bc\u0005\u000b\u0000\u0000\u00bc\u00bd"+
		"\u0003\"\u0011\u0000\u00bd\u00be\u0005\u001d\u0000\u0000\u00be\u00bf\u0003"+
		" \u0010\u0000\u00bf\u001f\u0001\u0000\u0000\u0000\u00c0\u00c1\u0005(\u0000"+
		"\u0000\u00c1\u00c2\u0005)\u0000\u0000\u00c2\u00c3\u0005)\u0000\u0000\u00c3"+
		"\u00c4\u0005)\u0000\u0000\u00c4\u00c6\u0003\u0002\u0001\u0000\u00c5\u00c0"+
		"\u0001\u0000\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000\u0000\u00c7\u00c5"+
		"\u0001\u0000\u0000\u0000\u00c7\u00c8\u0001\u0000\u0000\u0000\u00c8!\u0001"+
		"\u0000\u0000\u0000\u00c9\u00ca\u0006\u0011\uffff\uffff\u0000\u00ca\u00cb"+
		"\u0007\u0001\u0000\u0000\u00cb\u00f4\u0003\"\u0011\u000f\u00cc\u00cd\u0005"+
		"\b\u0000\u0000\u00cd\u00f4\u0003\"\u0011\u000b\u00ce\u00da\u0005 \u0000"+
		"\u0000\u00cf\u00d4\u0003\"\u0011\u0000\u00d0\u00d1\u0005\"\u0000\u0000"+
		"\u00d1\u00d3\u0003\"\u0011\u0000\u00d2\u00d0\u0001\u0000\u0000\u0000\u00d3"+
		"\u00d6\u0001\u0000\u0000\u0000\u00d4\u00d2\u0001\u0000\u0000\u0000\u00d4"+
		"\u00d5\u0001\u0000\u0000\u0000\u00d5\u00d8\u0001\u0000\u0000\u0000\u00d6"+
		"\u00d4\u0001\u0000\u0000\u0000\u00d7\u00d9\u0005\"\u0000\u0000\u00d8\u00d7"+
		"\u0001\u0000\u0000\u0000\u00d8\u00d9\u0001\u0000\u0000\u0000\u00d9\u00db"+
		"\u0001\u0000\u0000\u0000\u00da\u00cf\u0001\u0000\u0000\u0000\u00da\u00db"+
		"\u0001\u0000\u0000\u0000\u00db\u00dc\u0001\u0000\u0000\u0000\u00dc\u00f4"+
		"\u0005!\u0000\u0000\u00dd\u00de\u0005\u001e\u0000\u0000\u00de\u00df\u0003"+
		"\"\u0011\u0000\u00df\u00e0\u0005\u001f\u0000\u0000\u00e0\u00f4\u0001\u0000"+
		"\u0000\u0000\u00e1\u00e2\u0005#\u0000\u0000\u00e2\u00eb\u0005\u001e\u0000"+
		"\u0000\u00e3\u00e8\u0003\"\u0011\u0000\u00e4\u00e5\u0005\"\u0000\u0000"+
		"\u00e5\u00e7\u0003\"\u0011\u0000\u00e6\u00e4\u0001\u0000\u0000\u0000\u00e7"+
		"\u00ea\u0001\u0000\u0000\u0000\u00e8\u00e6\u0001\u0000\u0000\u0000\u00e8"+
		"\u00e9\u0001\u0000\u0000\u0000\u00e9\u00ec\u0001\u0000\u0000\u0000\u00ea"+
		"\u00e8\u0001\u0000\u0000\u0000\u00eb\u00e3\u0001\u0000\u0000\u0000\u00eb"+
		"\u00ec\u0001\u0000\u0000\u0000\u00ec\u00ed\u0001\u0000\u0000\u0000\u00ed"+
		"\u00f4\u0005\u001f\u0000\u0000\u00ee\u00f4\u0005#\u0000\u0000\u00ef\u00f4"+
		"\u0005%\u0000\u0000\u00f0\u00f4\u0005$\u0000\u0000\u00f1\u00f4\u0005\'"+
		"\u0000\u0000\u00f2\u00f4\u0007\u0002\u0000\u0000\u00f3\u00c9\u0001\u0000"+
		"\u0000\u0000\u00f3\u00cc\u0001\u0000\u0000\u0000\u00f3\u00ce\u0001\u0000"+
		"\u0000\u0000\u00f3\u00dd\u0001\u0000\u0000\u0000\u00f3\u00e1\u0001\u0000"+
		"\u0000\u0000\u00f3\u00ee\u0001\u0000\u0000\u0000\u00f3\u00ef\u0001\u0000"+
		"\u0000\u0000\u00f3\u00f0\u0001\u0000\u0000\u0000\u00f3\u00f1\u0001\u0000"+
		"\u0000\u0000\u00f3\u00f2\u0001\u0000\u0000\u0000\u00f4\u0106\u0001\u0000"+
		"\u0000\u0000\u00f5\u00f6\n\u000e\u0000\u0000\u00f6\u00f7\u0007\u0003\u0000"+
		"\u0000\u00f7\u0105\u0003\"\u0011\u000f\u00f8\u00f9\n\r\u0000\u0000\u00f9"+
		"\u00fa\u0007\u0001\u0000\u0000\u00fa\u0105\u0003\"\u0011\u000e\u00fb\u00fc"+
		"\n\f\u0000\u0000\u00fc\u00fd\u0007\u0004\u0000\u0000\u00fd\u0105\u0003"+
		"\"\u0011\r\u00fe\u00ff\n\n\u0000\u0000\u00ff\u0100\u0005\u0006\u0000\u0000"+
		"\u0100\u0105\u0003\"\u0011\u000b\u0101\u0102\n\t\u0000\u0000\u0102\u0103"+
		"\u0005\u0007\u0000\u0000\u0103\u0105\u0003\"\u0011\n\u0104\u00f5\u0001"+
		"\u0000\u0000\u0000\u0104\u00f8\u0001\u0000\u0000\u0000\u0104\u00fb\u0001"+
		"\u0000\u0000\u0000\u0104\u00fe\u0001\u0000\u0000\u0000\u0104\u0101\u0001"+
		"\u0000\u0000\u0000\u0105\u0108\u0001\u0000\u0000\u0000\u0106\u0104\u0001"+
		"\u0000\u0000\u0000\u0106\u0107\u0001\u0000\u0000\u0000\u0107#\u0001\u0000"+
		"\u0000\u0000\u0108\u0106\u0001\u0000\u0000\u0000\u0017%*.:HObhw\u007f"+
		"\u0093\u0099\u00a9\u00b2\u00c7\u00d4\u00d8\u00da\u00e8\u00eb\u00f3\u0104"+
		"\u0106";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}