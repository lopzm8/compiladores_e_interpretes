package  compilador.lexer;
//import Compilador.lexer.TokenType;
import java.util.HashMap; //Estructuras de datos que permiten relacionar un valor
import java.util.Map;     //con una clave

/*Esta clase se encarga de diferenciar si las palabras en nuestro código fuente
o Source tienen algún tipo de identificador o si pertenecen a una variable, operador
formato de texto o palabra reservada 
*/

public class KeywordTable {
    private final Map<String, TokenType> map = new HashMap<>();

    public KeywordTable() {
        map.put("if", TokenType.IF);
        map.put("while", TokenType.WHILE);
        map.put("return", TokenType.RETURN);
        map.put("for", TokenType.FOR);
        map.put("do", TokenType.DO);
        map.put("switch", TokenType.SWITCH);
        map.put("int", TokenType.INT);
        map.put("}", TokenType.LOCKK);
        map.put(";", TokenType.SEMICOLON);
        // Agregar todos los valores del enum TokenType
    }

    public TokenType lookup(String lexeme) {  //int suma = 0
        return map.getOrDefault(lexeme, TokenType.IDENTIFIER);
    }
}