import java.util.ArrayList;

public class Tablero {

    private int filas;
    private int columnas;
    private int tamañoCelda;

    private int[][] mapa;
    private ArrayList<Poder> poderes;

    public Tablero(int filas, int columnas) {

        this.filas = filas;
        this.columnas = columnas;
        this.tamañoCelda = 30;

        mapa = new int[filas][columnas];

        poderes = new ArrayList<>();

        generarMapa();
        crearPoderes();
    }

    private void generarMapa() {

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (i == 0 || j == 0 || i == filas - 1 || j == columnas - 1) {
                    mapa[i][j] = 1;
                } else {
                    mapa[i][j] = 2;
                }
            }
        }

        java.util.Random random = new java.util.Random();
        for (int i = 2; i < filas - 2; i++) {
            for (int j = 2; j < columnas - 2; j++) {
                if (random.nextInt(100) < 15) {
                    mapa[i][j] = 1;
                }
            }
        }

        mapa[1][1] = 0;
        mapa[1][2] = 0;
        mapa[2][1] = 0;

    }

    public int[][] getMapa() {
        return mapa;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public int getTamañoCelda() {
        return tamañoCelda;
    }

    public boolean esLibre(int fila, int columna) {
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas) {
            return false;
        }
        return mapa[fila][columna] != 1;
    }
    private void crearPoderes() {

        poderes.add(
                new Poder(2, 2, "VELOCIDAD")
        );

        poderes.add(
                new Poder(filas - 3, 2, "INVENCIBLE")
        );

        poderes.add(
                new Poder(filas / 2, columnas - 3, "DOBLE")
        );
    }
    public ArrayList<Poder> getPoderes() {
        return poderes;
    }
}