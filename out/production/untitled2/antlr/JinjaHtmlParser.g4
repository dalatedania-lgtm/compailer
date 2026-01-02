parser grammar JinjaHtmlParser;

options { tokenVocab=JinjaHtmlLexer; }

// ----------------------------------------------------------------------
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
//    | BLOCK_START
    ;

// ----------------------------------------------------------------------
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

// ----------------------------------------------------------------------
// III. Jinja Blocks

jinjaStatement
    : BLOCK_START statement
    //BLOCK_END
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
//    | ENDBLOCK
//    | ENDIF
//    | ENDFOR
    ;
extendsStmt
  : EXTENDS expression BLOCK_END // <--- يجب أن تستهلك الـ %}
    ;
//extendsStmt
//    : EXTENDS expression
//    ;

blockDef
    : BLOCK IDENTIFIER BLOCK_END  // <--- يستهلك الآن الـ %} الخاص بـ {% block name %}
        content* BLOCK_START ENDBLOCK BLOCK_END // يستهلك الـ {% endblock %} بالكامل
    ;
//blockDef
//    : BLOCK IDENTIFIER
//    ;

ifStmt
    : IF expression
     BLOCK_END // نهاية الـ {% if condition %}
        content* // ** التعديل الحاسم هنا لاستخدام ELIFs **
        (BLOCK_START ELIF expression BLOCK_END content*)* // <--- أضفنا حلقة لـ ELIFs

        // ** التعديل لاستخدام ELSE **
        (BLOCK_START ELSE BLOCK_END content*)? // <--- نستخدم ELSE رمز الليكسر الجديد

        BLOCK_START ENDIF BLOCK_END // يستهلك الـ {% endif %} بالكامل
    ;
// القواعد التالية (elifStmt و elseStmt) لم تعد ضرورية، لكن تركها لا يضر طالما لا يتم استدعاؤها.
// elifStmt : ELIF expression ;
// elseStmt : ELSE ;


//ifStmt
//    : IF expression
//     BLOCK_END // نهاية الـ {% if condition %}
//        content* (BLOCK_START ELSE BLOCK_END content*)? // جزء ELSE اختياري
//        BLOCK_START ENDIF BLOCK_END // بداية ونهاية الـ {% endif %}
//    ;
//ifStmt
//    : IF expression BLOCK_END (content)* (BLOCK_START elifStmt BLOCK_END)* (BLOCK_START elseStmt BLOCK_END)? (BLOCK_START ENDIF BLOCK_END)
//    ;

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
// ----------------------------------------------------------------------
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



//parser grammar JinjaHtmlParser;
//
//options { tokenVocab=JinjaHtmlLexer; }
//
//template
//    : content* EOF
//    ;
//
//// Content can be HTML, Jinja blocks, or expressions
//content
//    : html
//    | jinjaBlock
//    | jinjaExpr
//    ;
//
//// HTML rules
//html
//    : TAG_OPEN IDENTIFIER (attribute)* TAG_CLOSE content* TAG_SLASH? IDENTIFIER TAG_CLOSE?
//    | HTML_TEXT
//    ;
//
//// HTML attributes
//attribute
//    : IDENTIFIER EQUAL (STRING | jinjaExpr)
//    ;
//
//// Jinja blocks
//jinjaBlock
//    : BLOCK_START EXTENDS STRING BLOCK_END
//    | BLOCK_START BLOCK IDENTIFIER BLOCK_END content* BLOCK_START ENDBLOCK BLOCK_END
//    | BLOCK_START IF condition BLOCK_END content* (BLOCK_START ELIF condition BLOCK_END content*)* (BLOCK_START ELSE BLOCK_END content*)? BLOCK_START ENDIF BLOCK_END
//    | BLOCK_START FOR IDENTIFIER IN IDENTIFIER BLOCK_END content* BLOCK_START ENDFOR BLOCK_END
//    ;
//
//// Jinja expressions
//jinjaExpr
//    : VAR_START expression VAR_END
//    ;
//
//// Conditions and expressions
//condition
//    : expression
//    ;
//
//expression
//    : IDENTIFIER (DOT IDENTIFIER)* (LPAREN (expression (COMMA expression)*)? RPAREN)?
//    | STRING
//    | NUMBER
//    ;
