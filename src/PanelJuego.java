import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class PanelJuego extends JPanel implements KeyListener {

    private Tablero tablero;
    private Jugador jugador;

    private int puntaje = 0;

    private boolean gameOver = false;
    private boolean ganador = false;
    private long tiempoPoder = 0;
    private String poderActual = "Ninguno";


    private boolean invencible = false;
    private boolean doblePuntaje = false;
    private int velocidad = 1;
    private long ultimoMovimiento = 0;

    private ControlEnemigo controlEnemigo;

    public PanelJuego(Tablero tablero, Jugador jugador, ControlEnemigo controlEnemigo) {

        this.tablero = tablero;
        this.jugador = jugador;
        this.controlEnemigo = controlEnemigo;

        setBackground(Color.BLACK);

        setFocusable(true);
        requestFocusInWindow();


        addKeyListener(this);
        setFocusable(true);
        requestFocusInWindow();

    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.setColor(Color.WHITE);
        g.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
        g.drawString("Puntaje: " + puntaje, 10, 25);

        if(velocidad == 2){
            poderActual = "VELOCIDAD";
        }
        if(invencible){
            poderActual = "INVENCIBLE";
        }
        if(doblePuntaje){
            poderActual = "DOBLE PUNTAJE";
        }
        g.drawString(
                "Poder: " + poderActual,
                200,
                25
        );

        for (int i = 0; i < tablero.getFilas(); i++) {
            for (int j = 0; j < tablero.getColumnas(); j++) {
                if (tablero.getMapa()[i][j] == 1) {
                    g.setColor(Color.BLUE);
                } else {
                    g.setColor(Color.BLACK);
                }

                g.fillRect(
                        j * tablero.getTamañoCelda(),
                        i * tablero.getTamañoCelda() + 40,
                        tablero.getTamañoCelda(),
                        tablero.getTamañoCelda()
                );

                if (tablero.getMapa()[i][j] == 2) {

                    g.setColor(Color.WHITE);

                    g.fillOval(
                            j * tablero.getTamañoCelda() + 12,
                            i * tablero.getTamañoCelda() + 52,
                            6,
                            6
                    );
                }

                for (Poder poder : tablero.getPoderes()) {
                    int x = poder.getColumna() * tablero.getTamañoCelda();
                    int y = poder.getFila() * tablero.getTamañoCelda() + 40;

                    if (poder.getTipo().equals("VELOCIDAD")) {
                        g.setColor(Color.GREEN);
                    } else if (poder.getTipo().equals("INVENCIBLE")) {
                        g.setColor(Color.ORANGE);
                    } else if (poder.getTipo().equals("DOBLE")) {
                        g.setColor(Color.MAGENTA);
                    }

                    g.fillOval(
                            x + 7,
                            y + 7,
                            16,
                            16
                    );
                }
            }
        }

        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new java.awt.Font(
                    "Arial",
                    java.awt.Font.BOLD,
                    50
            ));
            g.drawString(
                    "GAME OVER",
                    getWidth() / 2 - 170,
                    getHeight() / 2
            );
        }
        else if (ganador) {
            g.setColor(Color.GREEN);
            g.setFont(new java.awt.Font(
                    "Arial",
                    java.awt.Font.BOLD,
                    50
            ));
            g.drawString(
                    "¡GANASTE!",
                    getWidth() / 2 - 150,
                    getHeight() / 2
            );
        }

        if (!gameOver) {
            g.setColor(Color.YELLOW);
            g.fillOval(
                    jugador.getColumna() * tablero.getTamañoCelda() + 2,
                    jugador.getFila() * tablero.getTamañoCelda() + 42,
                    tablero.getTamañoCelda() - 4,
                    tablero.getTamañoCelda() - 4
            );
        }

        for (EnemigoFantasma enemigo : controlEnemigo.getEnemigos()) {
            dibujarFantasma(
                    g,
                    enemigo.getFila(),
                    enemigo.getColumna(),
                    Color.RED
            );

        }

    }

    private void dibujarFantasma(Graphics g, int fila, int columna, Color color) {

        int x = columna * tablero.getTamañoCelda();
        int y = fila * tablero.getTamañoCelda() + 40;

        int tamaño = tablero.getTamañoCelda();

        g.setColor(color);

        g.fillRoundRect(
                x + 2,
                y + 2,
                tamaño - 4,
                tamaño - 8,
                15,
                15
        );

        g.setColor(Color.WHITE);

        g.fillOval(x + 8, y + 10, 7, 7);
        g.fillOval(x + 18, y + 10, 7, 7);

        g.setColor(Color.BLACK);

        g.fillOval(x + 10, y + 12, 3, 3);
        g.fillOval(x + 20, y + 12, 3, 3);
    }

    private void comerPunto() {

        int fila = jugador.getFila();
        int columna = jugador.getColumna();

        if (tablero.getMapa()[fila][columna] == 2) {
            tablero.getMapa()[fila][columna] = 0;
            if (doblePuntaje) {
                puntaje += 20;
            } else {
                puntaje += 10;
            }
        }

        if (tablero.getMapa()[fila][columna] == 3) {
            tablero.getMapa()[fila][columna] = 0;
            if (doblePuntaje) {
                puntaje += 100;
            } else {
                puntaje += 50;
            }
        }
    }

    private void recogerPoder() {
        int fila = jugador.getFila();
        int columna = jugador.getColumna();

        for (int i = 0; i < tablero.getPoderes().size(); i++) {
            Poder poder = tablero.getPoderes().get(i);

            if (poder.getFila() == fila &&
                    poder.getColumna() == columna) {
                if (poder.getTipo().equals("VELOCIDAD")) {
                    velocidad = 2;
                    poderActual = "VELOCIDAD";
                    tiempoPoder = System.currentTimeMillis();
                    System.out.println("Poder: VELOCIDAD");
                }
                else if (poder.getTipo().equals("INVENCIBLE")) {
                    invencible = true;
                    poderActual = "INVENCIBLE";
                    tiempoPoder = System.currentTimeMillis();
                    System.out.println("Poder: INVENCIBLE");
                }
                else if (poder.getTipo().equals("DOBLE")) {
                    doblePuntaje = true;
                    poderActual = "DOBLE PUNTAJE";
                    tiempoPoder = System.currentTimeMillis();
                    System.out.println("Poder: DOBLE PUNTAJE");
                }
                tablero.getPoderes().remove(i);
                break;
            }
        }
    }

    private void revisarPoder() {
        if(!poderActual.equals("Ninguno")) {
            if(System.currentTimeMillis() - tiempoPoder > 5000) {
                velocidad = 1;
                invencible = false;
                doblePuntaje = false;
                poderActual = "Ninguno";
            }
        }
    }

    public void revisarColision() {

        if (gameOver || ganador) {
            return;
        }

        for (EnemigoFantasma enemigo : controlEnemigo.getEnemigos()) {

            if (jugador.getFila() == enemigo.getFila()
                    && jugador.getColumna() == enemigo.getColumna()) {

                if (!invencible) {
                    gameOver = true;
                    return;
                }
            }
        }
    }

    private void revisarVictoria() {
        if (gameOver || ganador) {
            return;
        }
        for (int i = 0; i < tablero.getFilas(); i++) {
            for (int j = 0; j < tablero.getColumnas(); j++) {
                if (tablero.getMapa()[i][j] == 2) {
                    return;
                }
            }
        }
        ganador = true;
    }

    @Override
    public void keyPressed(KeyEvent e) {

        if(gameOver){
            return;
        }
        char tecla = e.getKeyChar();

        switch(tecla) {

            case 'w':
            case 'W':
                jugador.moverArriba(tablero);
                break;

            case 's':
            case 'S':
                jugador.moverAbajo(tablero);
                break;

            case 'a':
            case 'A':
                jugador.moverIzquierda(tablero);
                break;

            case 'd':
            case 'D':
                jugador.moverDerecha(tablero);
                break;
        }
        comerPunto();
        recogerPoder();
        revisarPoder();
        revisarColision();
        revisarVictoria();
        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    public void actualizar(Tablero tablero, Jugador jugador) {
        this.tablero = tablero;
        this.jugador = jugador;
        requestFocusInWindow();
        repaint();
    }
}