public class EnemigoPerseguidor extends EnemigoFantasma {

    public EnemigoPerseguidor(int fila, int columna) {
        super(fila, columna);
    }

    public void perseguir(Tablero tablero, Jugador jugador) {

        int nuevaFila = fila;
        int nuevaColumna = columna;

        if (jugador.getFila() < fila) {
            nuevaFila--;
        } else if (jugador.getFila() > fila) {
            nuevaFila++;
        }
        if (jugador.getColumna() < columna) {
            nuevaColumna--;
        } else if (jugador.getColumna() > columna) {
            nuevaColumna++;
        }
        mover(tablero, nuevaFila, nuevaColumna);
    }
}
