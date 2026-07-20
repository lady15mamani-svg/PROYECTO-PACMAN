public class Jugador {

    private int fila;
    private int columna;

    public Jugador() {
        fila = 1;
        columna = 1;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public void moverArriba(Tablero tablero) {
        if (tablero.esLibre(fila - 1, columna)) {
            fila--;
        }
    }

    public void moverAbajo(Tablero tablero) {
        if (tablero.esLibre(fila + 1, columna)) {
            fila++;
        }
    }

    public void moverIzquierda(Tablero tablero) {
        if (tablero.esLibre(fila, columna - 1)) {
            columna--;
        }
    }

    public void moverDerecha(Tablero tablero) {
        if (tablero.esLibre(fila, columna + 1)) {
            columna++;
        }
    }
}
