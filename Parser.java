package compilador.lexer;

import java.util.List;

public class Parser {
    private final List<Token> tokens;
    private int current = 0; // Puntero para saber qué token estamos analizando

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    // Punto de entrada del Parser
    public void parse() {
        try {
            while (!isAtEnd()) {
                statement();
            }
            System.out.println("¡Análisis sintáctico completado con éxito! El código es válido.");
        } catch (RuntimeException e) {
            System.err.println("Error sintáctico: " + e.getMessage());
        }
    }

    // Determina qué tipo de sentencia sigue
    private void statement() {
        if (match(TokenType.INT)) {
            varDeclaration();
        } else if (match(TokenType.WHILE)) {
            whileStatement();
        } else if (match(TokenType.RETURN)) {
            returnStatement();
        } else {
            throw new RuntimeException("Sentencia no reconocida en la posición: " + peek().getLexeme());
        }
    }

    // Regla: int <id> = <numero>;
    private void varDeclaration() {
        Token name = consume(TokenType.IDENTIFIER, "Se esperaba el nombre de la variable.");
        
        // Agregar EQUAL en el switch del Lexer
        consume(TokenType.EQUAL, "Se esperaba '=' después del nombre de la variable.");
        
        Token value = consume(TokenType.NUMBER, "Se esperaba un valor numérico.");
        consume(TokenType.SEMICOLON, "Se esperaba ';' al final de la declaración.");
        
        System.out.println("-> Sintaxis Válida: Declaración de variable '" + name.getLexeme() + "' con valor " + value.getLexeme());
    }

    // Regla: while ( <id> ) { <sentencias> }
    private void whileStatement() {
        // En TokenType se agrega LOCKK para '}'
        // Para alinearnos a la cadena: "while (suma) { ... }" asumiremos que se procesan caracteres especiales
        
        // Si el Lexer aún no procesa '(' hay que agregarlo al Lexer.
        // Aquí simulamos la lectura directa según los tokens en nuestra clase TokenType:
        Token condition = consume(TokenType.IDENTIFIER, "Se esperaba una condición dentro del ciclo.");
        
        // Consumimos el inicio del bloque (Si mapeas '{' en tu lexer)
        // Asegurarse de tener en KeywordTable mapeado "}" a LOCKK y "{".
        
        System.out.println("-> Sintaxis Válida: Inicio de ciclo 'while' con condición '" + condition.getLexeme() + "'");
        
        // Procesar lo que está dentro del bloque hasta encontrar el cierre
        while (!check(TokenType.LOCKK) && !isAtEnd()) {
            statement();
        }
        
        consume(TokenType.LOCKK, "Se esperaba '}' para cerrar el bloque.");
    }

    // Regla: return <id>;
    private void returnStatement() {
        Token res = consume(TokenType.IDENTIFIER, "Se esperaba un identificador o valor para retornar.");
        consume(TokenType.SEMICOLON, "Se esperaba ';' al final del return.");
        System.out.println("-> Sintaxis Válida: Sentencia de retorno de '" + res.getLexeme() + "'");
    }

    // --- MÉTODOS DE AYUDA (Helpers) ---

    // Comprueba si el token actual es de un tipo y lo consume
    private boolean match(TokenType... types) {
        for (TokenType type : types) {
            if (check(type)) {
                advance();
                return true;
            }
        }
        return false;
    }

    // Verifica el tipo del token actual sin consumirlo
    private boolean check(TokenType type) {
        if (isAtEnd()) return false;
        return peek().getType() == type;
    }

    // Avanza al siguiente token
    private Token advance() {
        if (!isAtEnd()) current++;
        return previous();
    }

    private boolean isAtEnd() {
        return peek().getType() == TokenType.EOF;
    }

    private Token peek() {
        return tokens.get(current);
    }

    private Token previous() {
        return tokens.get(current - 1);
    }

    // Obliga a que el token actual sea del tipo esperado, si no lanza error
    private Token consume(TokenType type, String message) {
        if (check(type)) return advance();
        throw new RuntimeException(message + " Encontrado: '" + peek().getLexeme() + "' en la " + peek());
    }
}