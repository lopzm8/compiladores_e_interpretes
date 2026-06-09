package compilador.lexer;

//Clase que gestiona la lectura del código fuente caracter por caracter
/*  int suma = suma + 1;
    print(suma);
    
*/
public class Source {
    
    private final String input; //input = "int suma = suma + 1;"
    private int index = 0;
    private int line = 1;
    private int column = 1;

    public Source(String input) {
        this.input = input;
    }

    //este método va agregado los simbolos que aparecen en una línea de código
    public char peek() {
        if (isAtEnd()) return '\0';
        return input.charAt(index);
    }
    //Este método visualiza el valor del simbolo/caracter siguiente
    public char peekNext() {
        if (index + 1 >= input.length()) return '\0';
        return input.charAt(index + 1);
    }

    /*Este método va desplazandose a traves del input y agregando el valor actual al método peek, 
    si detecta un salto de línea modifica el valor de line y column
    */
    public char advance() {
        char current = peek();
        index++;
        if (current == '\n') {
            line++;
            column = 1;
        } else {
            column++;
        }
        return current; 
    }

    //crea un nuevo objeto Position para un conjunto de caracteres detectados
    public Position position() {
        return new Position(index, line, column);
    }

    public boolean isAtEnd() {   //2 >= 20 --> F  21 >= 20 --> T
        return index >= input.length();
    }
}