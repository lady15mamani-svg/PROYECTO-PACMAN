import javax.swing.JOptionPane;

public class Juego {

    private Ventana ventana;
    private PanelJuego panelJuego;
    private Tablero tablero;
    private Jugador jugador;
    private ControlEnemigo controlEnemigo;
    private javax.swing.Timer timerEnemigos;
    private String nombre;

    public Juego() {

    }

    public void iniciar() {

        nombre = JOptionPane.showInputDialog("Ingrese su nombre:");

        int filas = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese las filas del tablero (mínimo 15):"));

        int columnas = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese las columnas del tablero (mínimo 20):"));

        if (filas < 15) {
            filas = 15;
        }

        if (columnas < 20) {
            columnas = 20;
        }

        tablero = new Tablero(filas, columnas);
        jugador = new Jugador();
        controlEnemigo = new ControlEnemigo();

        controlEnemigo.agregarEnemigo(
                new EnemigoAleatorio(10,10)
        );

        timerEnemigos = new javax.swing.Timer(1000, e -> {
            controlEnemigo.moverEnemigos(tablero, jugador);
            panelJuego.revisarColision();
            panelJuego.repaint();
        });
        timerEnemigos.start();

        controlEnemigo.agregarEnemigo(
                new EnemigoAleatorio(5, 5)
        );

        controlEnemigo.agregarEnemigo(
                new EnemigoPerseguidor(7,7)
        );

        panelJuego = new PanelJuego(tablero, jugador, controlEnemigo);
        ventana = new Ventana(panelJuego, this);
        JOptionPane.showMessageDialog(null,
                "Bienvenido " + nombre + "\n¡Comienza el juego!");
    }

    public void nuevoMapa() {
        int filas = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese las filas del tablero (mínimo 15):")
        );
        int columnas = Integer.parseInt(
                JOptionPane.showInputDialog("Ingrese las columnas del tablero (mínimo 20):")
        );
        if (filas < 15) {
            filas = 15;
        }
        if (columnas < 20) {
            columnas = 20;
        }
        tablero = new Tablero(filas, columnas);
        jugador = new Jugador();

        panelJuego.actualizar(tablero, jugador);
        JOptionPane.showMessageDialog(null,
                "Nuevo mapa creado para " + nombre
        );
    }
}