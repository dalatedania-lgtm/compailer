parser grammar CSSParser;

options { tokenVocab=CSSLexer; }

// ROOT
stylesheet
    : rule* EOF
    ;

// RULE
rule
    : selectorGroup block
    ;

//  SELECTORS
selectorGroup
    : selector (COMMA selector)*
    ;

selector
    : simpleSelector (pseudoClass | attributeSelector | simpleSelector)*
    ;

simpleSelector
    : IDENT
    | DOT IDENT
    | COLON IDENT
    ;

pseudoClass
    : COLON IDENT
    ;

attributeSelector
    : LBRACKET IDENT EQUAL STRING RBRACKET
    ;

// BLOCK
block
    : LBRACE declaration* RBRACE
    ;

// DECLARATIONS
declaration
    : property COLON value SEMICOLON
    ;

property
    : IDENT
    | CUSTOM_PROPERTY
    ;

// VALUES
value
    : valueItem+
    ;

valueItem
    : literal
    | function
    | COMMA
    | SLASH
    ;

literal
    : NUMBER
    | DIMENSION
    | PERCENTAGE
    | COLOR_HEX
    | STRING
    | IDENT
    | CUSTOM_PROPERTY
    ;

function
    : IDENT LPAREN functionArgs? RPAREN
    ;

functionArgs
    : valueItem (COMMA valueItem)*
    ;
