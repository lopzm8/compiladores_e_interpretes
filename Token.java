package compilador.lexer;

public class Token {
    private final TokenType type;
    private final String lexeme;
    private final Position start;
    private final Position end;

    public Token(TokenType type, String lexeme, Position start, Position end) {
        this.type = type;
        this.lexeme = lexeme;
        this.start = start;
        this.end = end;
    }

    // Getters
    public TokenType getType() { 
        return type; 
    }

    public String getLexeme() { 
        return lexeme; 
    }

    @Override
    public String toString() {
        return String.format("Token(%s, '%s') at [%s]", type, lexeme, start);
    }
}