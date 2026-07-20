public class EnemigoFantasma {

    protected int fila;
    protected int columna;

    public EnemigoFantasma(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public void mover(Tablero tablero, int nuevaFila, int nuevaColumna) {
        if (nuevaFila >= 0 && nuevaFila < tablero.getFilas()
                && nuevaColumna >= 0 && nuevaColumna < tablero.getColumnas()) {
            fila = nuevaFila;
            columna = nuevaColumna;
        }
    }
}