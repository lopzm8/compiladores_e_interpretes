package compilador.lexer;

/*Esta clase permite ubicar en dónde se encuentra el token
en el código fuente o lo que mandamos al Source*/

public class Position {
    public final int index;
    public final int line;
    public final int column;

    public Position(int index, int line, int column) {
        this.index = index;
        this.line = line;
        this.column = column;
    }

    @Override
    public String toString() { //método para cambiar los valores enteros a string
        return "line " + line + ", col " + column;
    }
}
