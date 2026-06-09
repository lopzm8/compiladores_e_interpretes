package compilador.lexer;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Código de prueba: definimos una variable, un ciclo y un retorno
        String codigoFuente = "int suma = 10; \n while (suma) { return suma; }";

        // 1. Inicializamos la fuente
        Source source = new Source(codigoFuente);
        
        // 2. Inicializamos el Lexer
        Lexer lexer = new Lexer(source);

        try {
            System.out.println("--- Iniciando Análisis Léxico ---");
            
            // 3. Obtenemos todos los tokens
            List<Token> tokens = lexer.tokenizeAll();

            // 4. Imprimimos los resultados
            for (Token t : tokens) {
                System.out.println(t);
            }

            System.out.println("--- Análisis finalizado ---");
            
        } catch (Exception e) {
            System.err.println("Error durante el análisis: " + e.getMessage());
            e.printStackTrace();
        }
    }
}