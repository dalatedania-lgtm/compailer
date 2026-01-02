lexer grammar PythonLexer;

/* Keywords */
FROM        : 'from';
IMPORT      : 'import';
DEF         : 'def';
RETURN      : 'return';
FOR : 'for';
IF          : 'if';
ELSE        : 'else';
GLOBAL      : 'global';
IN          : 'in';
IS          : 'is';
NONE        : 'None';

/* Symbols */
AT          : '@';
LPAREN      : '(';
RPAREN      : ')';
LBRACK      : '[';
RBRACK      : ']';
LBRACE      : '{';
RBRACE      : '}';
COLON       : ':';
COMMA       : ',';
DOT         : '.';
EQEQ : '==';
EQ          : '=';
NEQ         : '!=';
PLUS        : '+';

/* Literals */
INT         : [0-9]+;
FLOAT       : [0-9]+ '.' [0-9]+;
STRING      : '\'' (~['\r\n])* '\'' | '"' (~["\r\n])* '"';

/* Identifier */
IDENTIFIER  : [a-zA-Z_][a-zA-Z_0-9]*;

/* Whitespace & comments */
NEWLINE
    : ('\r'? '\n')+
    ;

WS
    : [ \t]+ -> skip
    ;
COMMENT     : '#' ~[\r\n]* -> skip;
