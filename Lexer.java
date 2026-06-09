package compilador.lexer;
import java.util.ArrayList;
import java.util.List;

public class Lexer {
    private final Source src;
    private final KeywordTable keywords;


    public Lexer(Source src) {
        this.src = src;
        this.keywords = new KeywordTable();
    }

    public List<Token> tokenizeAll() {
        List<Token> tokens = new ArrayList<>();
        while (!src.isAtEnd()) {
            Token t = nextToken();
            if (t != null) tokens.add(t);
        }
        tokens.add(new Token(TokenType.EOF, "", src.position(), src.position()));
        return tokens;
    }

    public Token nextToken() {
        skipWhitespaceAndComments();

        if (src.isAtEnd()) return null;

        Position start = src.position();
        char c = src.peek();

        if (Character.isLetter(c)) return identifierOrKeyword();
        if (Character.isDigit(c)) return number();

        // Manejo de operadores simples
        src.advance();
        switch (c) {
            case '+': return new Token(TokenType.PLUS, "+", start, src.position());
            case '-': return new Token(TokenType.REST, "-", start, src.position());
            case ';': return new Token(TokenType.SEMICOLON, ";", start, src.position());
            // Agregar más casos...
        }

        return null; 
    }

    private void skipWhitespaceAndComments() {
        while (!src.isAtEnd()) {
            char c = src.peek();
            if (Character.isWhitespace(c)) {
                src.advance();
            } else if (c == '/' && src.peekNext() == '/') {
                // Comentario de una línea
                while (src.peek() != '\n' && !src.isAtEnd()) src.advance();
            } else {
                break;
            }
        }
    }

    private Token identifierOrKeyword() {
        Position start = src.position();
        StringBuilder sb = new StringBuilder(); 
        
        while (Character.isLetterOrDigit(src.peek())) {
            sb.append(src.advance());
        }

        String text = sb.toString();
        TokenType type = keywords.lookup(text);
        return new Token(type, text, start, src.position());
    }

    private Token number() {
        Position start = src.position();
        StringBuilder sb = new StringBuilder();

        while (Character.isDigit(src.peek())) {
            sb.append(src.advance());
        }

        return new Token(TokenType.NUMBER, sb.toString(), start, src.position());
    }
}