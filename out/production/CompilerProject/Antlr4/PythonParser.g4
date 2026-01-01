parser grammar PythonParser;

options { tokenVocab=PythonLexer; }


/* ===== Program ===== */

program
    : (statement NEWLINE*)* EOF
    ;

/* ===== Statements ===== */

statement
     : (import_stmt
          | assignment
          | decorator
          | function_def
          | return_stmt
          | if_stmt
          | global_stmt
          | expr) NEWLINE*  // يسمح بعد كل statement بأسطر فارغة
          | NEWLINE
    ;




/* ===== import_stmt ===== */

import_stmt
    : FROM IDENTIFIER IMPORT identifier_list
    ;

identifier_list
    : IDENTIFIER (COMMA IDENTIFIER)*
    ;

/* ===== assignment ===== */

assignment
    :  IDENTIFIER '=' expr
    ;


/* ===== decorator ===== */

decorator
    : AT postfix
    ;

/* ===== function_def ===== */

function_def
    : DEF IDENTIFIER LPAREN param_list? RPAREN COLON block
    ;

param_list
    : IDENTIFIER (COMMA IDENTIFIER)*
    ;

block
    : statement+
    ;

/* ===== return_stmt ===== */

return_stmt
    : RETURN expr?
    ;

/* ===== if_stmt ===== */

if_stmt
    : IF expr COLON block (ELSE COLON block)?
    ;

/* ===== global_stmt ===== */

global_stmt
    : GLOBAL IDENTIFIER
    ;

/* ================= EXPRESSIONS (MODIFIED) ============= */


expr
    : comparison
    ;

generator_expr
    : postfix FOR IDENTIFIER IN expr if_clause?
    ;


comparison
    : additive ((NEQ | IS | EQEQ) additive)*
    ;

additive
    : postfix (PLUS postfix)*
    ;

/* ===== postfix chain ===== */

postfix
    : atom postfix_part*
    ;

postfix_part
    : call_part
    | attribute_part
    | subscription_part
    ;


/* ===== atom ===== */

atom
    : IDENTIFIER
    | literal
    | list_literal
    | dict_literal
    | LPAREN (generator_expr | expr) RPAREN
    ;





/* ===== call / attribute / subscription ===== */

call_part
    : LPAREN arg_list? RPAREN
    ;

attribute_part
    : DOT IDENTIFIER
    ;

subscription_part
    : LBRACK expr RBRACK
    ;

/* ===== arguments ===== */

arg_list
    : argument (COMMA argument)*
    ;

argument
    : IDENTIFIER EQ expr   // keyword argument
    | expr                 // positional argument
    ;

/* ===== list_literal (UPDATED) ===== */

list_literal
    : LBRACK NEWLINE* list_items? NEWLINE* RBRACK
    ;

list_items
    : (comprehension | expr) (NEWLINE* COMMA NEWLINE* (comprehension | expr))* NEWLINE* COMMA?
    ;

/* ===== dict_literal ===== */

    dict_literal
        : '{' NEWLINE* dict_items? NEWLINE* '}'
        ;

    dict_items
        : dict_item (NEWLINE* ',' NEWLINE* dict_item)* NEWLINE* ','?
        ;

 dict_item
        : STRING ':' expr
        ;




/* ===== comprehension ===== */

comprehension
    : expr FOR IDENTIFIER IN expr if_clause?
    ;

if_clause
    : IF expr
    ;

/* ===== Literals ===== */

literal
    : INT
    | FLOAT
    | STRING
    | NONE
    ;
