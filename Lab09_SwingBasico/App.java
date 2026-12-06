import javax.swing.JFrame;

public class App {
    public static void main(String[] args) {
        MarcoPasaje marco = new MarcoPasaje();
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        marco.setSize(520, 380);
        marco.setLocationRelativeTo(null);
        marco.setVisible(true);
    }
}
