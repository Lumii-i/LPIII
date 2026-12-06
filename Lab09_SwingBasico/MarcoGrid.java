import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class MarcoGrid extends JFrame {
    public MarcoGrid() {
        super("GridLayout - Integrantes: [Integrante 1], [Integrante 2], [Integrante 3]");
        setLayout(new GridLayout(3, 3, 5, 5));
        for (int i = 1; i <= 9; i++) {
            add(new JButton("Boton " + i));
        }
    }

    public static void main(String[] args) {
        MarcoGrid marco = new MarcoGrid();
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        marco.setSize(350, 250);
        marco.setVisible(true);
    }
}
