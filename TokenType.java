package compilador.lexer;

public enum TokenType{
    //Tipos de dato
    INT, FLOAT, DOUBLE, BOOLEAN, VOID,

    //Identificadores
    IDENTIFIER, NUMBER, EXP, VAR, SEMICOLON, LOCKK, 

    //Palabras reservadas
    IF, FOR, WHILE, DO, SWITCH, CASE,

    //Operadores
    EQUAL, PLUS, REST, MULT, DIV, DIFERENT, OR, AND, NOT,

    //Formatos de texto
    SPACE, LINE, TABULAR, RETURN,

    //Fin de texto
    EOF   
}