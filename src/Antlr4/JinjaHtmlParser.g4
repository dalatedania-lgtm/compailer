parser grammar JinjaHtmlParser;

options { tokenVocab=JinjaHtmlLexer; }

// I. Global Structure
template
    : content* EOF
    ;

content
    : htmlElement
    | HTML_TEXT
    | jinjaStatement
    | jinjaExpression
    | DOCTYPE
    | HTML_TAG_CLOSE

    ;


// II. HTML Rules

htmlElement
    : openTag (content)* HTML_TAG_CLOSE?
    ;

openTag
    : HTML_TAG_OPEN tagBody
    ;

tagBody
    : (ATTRIBUTE_NAME attrValue?)* (TAG_END_OPEN | TAG_END_CLOSE)
    ;

attrValue
    : ATTR_EQ (ATTRIBUTE_VALUE_STRING | jinjaExpression)
    ;


// III. Jinja Blocks

jinjaStatement
    : BLOCK_START statement

    ;

jinjaExpression
    : VAR_START expression VAR_END
    ;

statement
    : extendsStmt
    | blockDef
    | ifStmt
    | forStmt
    | setStmt
    ;
extendsStmt
  : EXTENDS expression BLOCK_END // <--- يجب أن تستهلك الـ %}
    ;


blockDef
    : BLOCK IDENTIFIER BLOCK_END  // <--- يستهلك الآن الـ %} الخاص بـ {% block name %}
        content* BLOCK_START ENDBLOCK BLOCK_END // يستهلك الـ {% endblock %} بالكامل
    ;


ifStmt
    : IF expression
     BLOCK_END // نهاية الـ {% if condition %}
        content* //  التعديل الحاسم هنا لاستخدام ELIFs
        (BLOCK_START ELIF expression BLOCK_END content*)* // <--- أضفنا حلقة لـ ELIFs

        //  التعديل لاستخدام ELSE
        (BLOCK_START ELSE BLOCK_END content*)? // <--- نستخدم ELSE رمز الليكسر الجديد

        BLOCK_START ENDIF BLOCK_END // يستهلك الـ {% endif %} بالكامل
    ;

elifStmt
    : ELIF expression
    ;

elseStmt
    : ELSE
    ;

forStmt
    : FOR IDENTIFIER IN expression
   BLOCK_END
     (content)* (BLOCK_START ENDFOR BLOCK_END)
    ;
// أضيفيها هنا (بعد forStmt)
setStmt
    : SET IDENTIFIER EQ expression BLOCK_END // set variable = expression %}
    ;

// IV. Jinja Expressions (التصحيح النهائي)

// يتم تعريف التعبير بثلاثة مستويات لضمان الأولوية
expression
    : expression OP_COMPARE expression         # ComparisonExpr
    | expression AND expression                # AndExpression
    | expression OP_ARITH expression           # ArithmeticExpr
    | NOT expression                             # NotExpression
    | primaryExpression                        # PrimaryExprWrapper
    ;
filterChain
    : PIPE IDENTIFIER (LPAREN argList? RPAREN)?
    ;
// القاعدة التي تبدأ التعاود الأيسر للوصول للعضو واستدعاء الدالة
primaryExpression
    : atom (DOT IDENTIFIER)* (LPAREN argList? RPAREN)? (filterChain)* # MemberAccessOrCall
    ;
// أضيفيها هنا

argList
    : expression (COMMA expression)*
    ;

atom
    : IDENTIFIER
    | STRING
    | NUMBER
    | LPAREN expression RPAREN
    ;