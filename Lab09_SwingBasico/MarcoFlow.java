import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class MarcoFlow extends JFrame {
    public MarcoFlow() {
        super("FlowLayout - Integrantes: [Integrante 1], [Integrante 2], [Integrante 3]");
        setLayout(new FlowLayout());
        for (int i = 1; i <= 7; i++) {
            add(new JButton("Boton " + i));
        }
    }

    public static void main(String[] args) {
        MarcoFlow marco = new MarcoFlow();
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        marco.setSize(420, 150);
        marco.setVisible(true);
    }
}
