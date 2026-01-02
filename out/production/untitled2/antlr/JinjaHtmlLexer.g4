lexer grammar JinjaHtmlLexer;

// ----------------------------------------------------------------------
// I. Global Tokens & Mode Switching (الوضع الافتراضي: DEFAULT_MODE)

VAR_START
    : '{{' -> pushMode(JINJA_MODE)
    ;

BLOCK_START
    : '{%' -> pushMode(JINJA_MODE)
    ;

COMMENT_START
    : '{#' -> pushMode(COMMENT_MODE)
    ;

// ----------------------------------------------------------------------
// II. DEFAULT_MODE (لتحليل HTML)

// 1. Whitespace (تجاهل جميع المسافات بما فيها Unicode) **يجب أن تكون في البداية**
WS : [ \t\r\n\u00A0]+ -> skip ;
DOCTYPE
    : '<!' (~[>])* '>'
    ;
// 2. فتح العلامة: يلتقط الاسم ثم يدخل وضع الخصائص (بدون 'more,')
HTML_TAG_OPEN
    : '<' [a-zA-Z_] [a-zA-Z0-9_]* -> pushMode(TAG_MODE)
    ;

// 3. إغلاق العلامة: يلتقط اسم العلامة والإغلاق
HTML_TAG_CLOSE
    : '</' [a-zA-Z_] [a-zA-Z0-9_]* [ \t\r\n\u00A0]* '>'
    ;

// 4. النص العادي: يلتقط أي شيء ليس محدد Jinja أو علامة HTML
HTML_TEXT
    : (~[<{])+
    ;

// ----------------------------------------------------------------------
// III. JINJA_MODE (لتحليل منطق القالب الداخلي)
mode JINJA_MODE;

VAR_END       : '}}' -> popMode ; // تغيير إلى popMode
BLOCK_END     : '%}' -> popMode ; // تغيير إلى popMode

// Keywords
EXTENDS       : 'extends' ;
BLOCK         : 'block' ;
ENDBLOCK      : 'endblock' ;
IF            : 'if' ;
ELIF          : 'elif' ;
ELSE          : 'else' ;
ENDIF         : 'endif' ;
NOT : 'not' ;
FOR           : 'for' ;
IN            : 'in' ;
ENDFOR        : 'endfor' ;
// أضيفي هذا مع EXTENDS, BLOCK, IF, FOR
SET: 'set';
AND           : 'and' ; // <--- جديد
 // <--- جديد
// Operators & Punctuation
DOT           : '.' ;
COMMA         : ',' ;
LPAREN        : '(' ;
RPAREN        : ')' ;
OP_COMPARE    : ('=' '=') | ('!' '=') | ('>' '=') | ('<' '=') | '>' | '<' ;
OP_ARITH      : ('+' | '-' | '*' | '/') ;
EQ            : '=' ;
PIPE: '|';
// Literals & Identifiers
STRING
    : '"' ( ~["\\] | '\\' . )* '"'
    | '\'' ( ~['\\] | '\\' . )* '\''
    ;
NUMBER        : [0-9]+ ('.' [0-9]+)? ;
IDENTIFIER    : [a-zA-Z_][a-zA-Z0-9_]* ;

// Whitespace (يتم تخطيها في وضع Jinja) **تم إضافة \u00A0**
JINJA_WS      : [ \t\r\n\u00A0]+ -> skip ;

// ----------------------------------------------------------------------
// IV. TAG_MODE (لتحليل الخصائص داخل علامة HTML المفتوحة)
mode TAG_MODE;

TAG_END_CLOSE : '/>' -> popMode ; // تغيير إلى popMode
TAG_END_OPEN  : '>' -> popMode ;  // تغيير إلى popMode

// الخصائص
ATTRIBUTE_NAME  : [a-zA-Z_][a-zA-Z0-9_-]* ;
ATTR_EQ         : '=' ;

ATTRIBUTE_VALUE_STRING
    : '"' ( ~["\\] | '\\' . )* '"'
    | '\'' ( ~['\\] | '\\' . )* '\''
    ;
ATTRIBUTE_VAR_START : '{{' -> pushMode(JINJA_MODE) ;

// Whitespace (يتم تخطيها في وضع العلامة) **تم إضافة \u00A0**
TAG_WS          : [ \t\n\r\u00A0]+ -> skip ;

// ----------------------------------------------------------------------
// V. COMMENT_MODE (لتخطي تعليقات Jinja)
mode COMMENT_MODE;

// تغيير إلى popMode
JINJA_COMMENT
    : .*? '#}' -> popMode, skip ;



//lexer grammar JinjaHtmlLexer;
//
//// Whitespace
//WS : [ \t\r\n]+ -> skip ;
//
//// HTML tokens
//TAG_OPEN        : '<' ;
//TAG_CLOSE       : '>' ;
//TAG_SLASH       : '</' ;
//SLASH_TAG_CLOSE : '/>' ;
//EQUAL           : '=' ;
//DOT             : '.' ;
//COMMA           : ',' ;
//LPAREN          : '(' ;
//RPAREN          : ')' ;
//COLON           : ':' ;
//
//// Strings with escapes
//STRING
//    : '"' (~["\\] | '\\' .)* '"'
//    | '\'' (~['\\] | '\\' .)* '\''
//    ;
//
//// Text between tags (any character except < or {)
//HTML_TEXT
//    : (~[<{])+ ;
//
//// Jinja delimiters
//BLOCK_START : '{%' ;
//BLOCK_END   : '%}' ;
//VAR_START   : '{{' ;
//VAR_END     : '}}' ;
//COMMENT_START : '{#' ;
//COMMENT_END   : '#}' ;
//
//// Identifiers & numbers
//IDENTIFIER : [a-zA-Z_][a-zA-Z0-9_]* ;
//NUMBER     : [0-9]+ ('.' [0-9]+)? ;
//
//// Keywords
//IF      : 'if' ;
//ELIF    : 'elif' ;
//ELSE    : 'else' ;
//ENDIF   : 'endif' ;
//FOR     : 'for' ;
//IN      : 'in' ;
//ENDFOR  : 'endfor' ;
//BLOCK   : 'block' ;
//ENDBLOCK: 'endblock' ;
//EXTENDS : 'extends' ;
