lexer grammar CSSLexer;

LBRACE      : '{' ;
RBRACE      : '}' ;
COLON       : ':' ;
SEMICOLON   : ';' ;
COMMA       : ',' ;
DOT         : '.' ;
LPAREN      : '(' ;
RPAREN      : ')' ;
LBRACKET    : '[' ;
RBRACKET    : ']' ;
EQUAL       : '=' ;
SLASH       : '/' ;


COLOR_HEX
    : '#' HEX HEX HEX (HEX HEX HEX)?
    ;
NUMBER      : '-'? [0-9]+ ('.' [0-9]+)? ;
PERCENTAGE  : NUMBER '%' ;
DIMENSION   : NUMBER ('px'|'em'|'rem'|'vh'|'vw'|'fr') ;
STRING      : '"' (~["\r\n])* '"' | '\'' (~['\r\n])* '\'' ;
CUSTOM_PROPERTY : '--' [a-zA-Z_][a-zA-Z0-9_-]* ;
IDENT       : [a-zA-Z_] [a-zA-Z0-9_-]* ;
  fragment HEX
    : [0-9a-fA-F]
    ;
WS          : [ \t\r\n]+ -> skip ;
