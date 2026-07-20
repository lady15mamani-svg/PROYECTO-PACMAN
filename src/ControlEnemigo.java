import java.util.ArrayList;

public class ControlEnemigo {

    private ArrayList<EnemigoFantasma> enemigos;

    public ControlEnemigo() {
        enemigos = new ArrayList<>();
    }

    public void agregarEnemigo(EnemigoFantasma enemigo) {
        enemigos.add(enemigo);
    }

    public ArrayList<EnemigoFantasma> getEnemigos() {
        return enemigos;
    }

    public void moverEnemigos(Tablero tablero, Jugador jugador) {
        for (EnemigoFantasma enemigo : enemigos) {
            if (enemigo instanceof EnemigoAleatorio) {
                ((EnemigoAleatorio) enemigo)
                        .moverAleatorio(tablero);
            }

            if (enemigo instanceof EnemigoPerseguidor) {
                ((EnemigoPerseguidor) enemigo)
                        .perseguir(tablero, jugador);
            }
        }
    }
}
