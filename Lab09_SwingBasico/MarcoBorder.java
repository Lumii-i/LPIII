import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class MarcoBorder extends JFrame {
    public MarcoBorder() {
        super("BorderLayout - Integrantes: [Integrante 1], [Integrante 2], [Integrante 3]");
        setLayout(new BorderLayout(5, 5));
        add(new JButton("NORTH"), BorderLayout.NORTH);
        add(new JButton("SOUTH"), BorderLayout.SOUTH);
        add(new JButton("EAST"), BorderLayout.EAST);
        add(new JButton("WEST"), BorderLayout.WEST);
        add(new JButton("CENTER"), BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        MarcoBorder marco = new MarcoBorder();
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        marco.setSize(420, 250);
        marco.setVisible(true);
    }
}
