import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class Ventana extends JFrame {

    private PanelJuego panelJuego;

    public Ventana(PanelJuego panelJuego, Juego juego) {
        this.panelJuego = panelJuego;

        setTitle("PAC-MAN");

        setSize(900,700);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        JButton botonNuevo = new JButton("Nuevo mapa");
        botonNuevo.addActionListener(e -> {
            juego.nuevoMapa();
            panelJuego.requestFocusInWindow();
        });
        JPanel superior = new JPanel();

        superior.add(botonNuevo);

        add(superior, BorderLayout.NORTH);

        add(panelJuego, BorderLayout.CENTER);

        setVisible(true);

        panelJuego.requestFocusInWindow();
    }
}