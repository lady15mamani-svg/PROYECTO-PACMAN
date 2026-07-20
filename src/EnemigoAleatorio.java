import java.util.Random;
public class EnemigoAleatorio extends EnemigoFantasma {
    private Random random;
    public EnemigoAleatorio(int fila, int columna) {
        super(fila, columna);
        random = new Random();
    }

    public void moverAleatorio(Tablero tablero) {
        int direccion = random.nextInt(4);
        switch(direccion) {
            case 0:
                mover(tablero, fila - 1, columna);
                break;
            case 1:
                mover(tablero, fila + 1, columna);
                break;
            case 2:
                mover(tablero, fila, columna - 1);
                break;
            case 3:
                mover(tablero, fila, columna + 1);
                break;
        }
    }
}
