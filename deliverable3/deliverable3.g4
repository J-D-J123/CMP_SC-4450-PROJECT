// define grammar 
grammar deliverable3; 

// start rule
program : (statement? NEWLINE)* statement? EOF ; 



// assignment
assignment : ID operator = ( ASSIGN
| ASSIGN_PLUS
| ASSIGN_MINUS
| ASSIGN_MULT
| ASSIGN_DIV
| ASSIGN_MOD ) expression ;

// ---------- depth 0: no tabs ----------
statement      : assignment | ifStatement | whileStatement | forStatement ;
ifStatement    : IF expression COLON block1
                 ( NEWLINE ELIF expression COLON block1 )*
                 ( NEWLINE ELSE COLON block1 )? ;
whileStatement : WHILE expression COLON block1 ;
forStatement   : FOR ID IN expression COLON block1 ;
block1         : ( NEWLINE TAB statement1 )+ ;

// ---------- depth 1: one tab ----------
statement1      : assignment | ifStatement1 | whileStatement1 | forStatement1 ;
ifStatement1    : IF expression COLON block2
                  ( NEWLINE TAB ELIF expression COLON block2 )*
                  ( NEWLINE TAB ELSE COLON block2 )? ;
whileStatement1 : WHILE expression COLON block2 ;
forStatement1   : FOR ID IN expression COLON block2 ;
block2          : ( NEWLINE TAB TAB statement2 )+ ;

// ---------- depth 2: two tabs ----------
statement2      : assignment | ifStatement2 | whileStatement2 | forStatement2 ;
ifStatement2    : IF expression COLON block3
                  ( NEWLINE TAB TAB ELIF expression COLON block3 )*
                  ( NEWLINE TAB TAB ELSE COLON block3 )? ;
whileStatement2 : WHILE expression COLON block3 ;
forStatement2   : FOR ID IN expression COLON block3 ;
block3          : ( NEWLINE TAB TAB TAB assignment )+ ;

expression : operator = ( PLUS 
| MINUS ) expression 
| expression operator = ( MULT
| DIV
| MOD ) expression 
| expression operator = ( PLUS
| MINUS ) expression
| expression operator = ( LESS
| LESS_EQUAL
| GREATER
| GREATER_EQUAL
| EQUAL
| NOT_EQUAL ) expression 
| operator = NOT expression 
| expression operator = AND expression 
| expression operator = OR expression 
| OPENBRACKET ( expression ( COMMA expression )* COMMA? )? CLOSEBRACKET
| OPENPAR expression CLOSEPAR
| ID OPENPAR ( expression ( COMMA expression )* )? CLOSEPAR
| ID
| INT
| FLOAT
| STRING 
| ( TRUE
| FALSE ) ; 

// lexer deffintions 

// keywords 
TRUE : 'True' ;
FALSE : 'False' ;
IF : 'if' ;
ELIF : 'elif' ;
ELSE : 'else' ;
AND : 'and' ;
OR : 'or' ;
NOT : 'not' ;

WHILE : 'while' ;
FOR   : 'for' ;
IN    : 'in' ;

// comparison operations 
EQUAL : '==' ;
NOT_EQUAL : '!=' ;
LESS_EQUAL : '<=' ;
GREATER_EQUAL : '>=' ;
LESS : '<' ;
GREATER : '>' ;

// assignment operations 
ASSIGN_PLUS : '+=' ;
ASSIGN_MINUS : '-=' ;
ASSIGN_MULT : '*=' ;
ASSIGN_DIV : '/=' ;
ASSIGN_MOD : '%=' ;
ASSIGN : '=' ;

// arithmetic operations 
PLUS : '+' ;
MINUS : '-' ;
MULT : '*' ;
DIV : '/' ;
MOD : '%' ;

// punctuation characters 
COLON : ':' ;
OPENPAR : '(' ;
CLOSEPAR : ')' ;
OPENBRACKET : '[' ;
CLOSEBRACKET : ']' ;
COMMA : ',' ;

// valid varaible names 
ID : [a-zA-Z_] [a-zA-Z_0-9]* ;

FLOAT : DIGIT+ '.' DIGIT* | '.' DIGIT+ ;
INT : DIGIT+ ;
MULTI_LINES
    : '\'\'\'' .*? '\'\'\'' -> skip
    ;
STRING : '"' ( ~["\\\r\n] | '\\' . )* '"' | '\'' ( ~['\\\r\n] | '\\' . )* '\'' ;
fragment DIGIT : [0-9] ;

NEWLINE : '\r'? '\n' ;

// tabs are kept via functions in python but remove spaces... 
TAB : '\t' ;

WHITESPACE : ' '+ -> skip ;

HASH_COMMENT
    : '#' ~[\r\n]* -> skip
    ;



