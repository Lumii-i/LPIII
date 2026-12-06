import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                ContactoDAO dao = new ContactoDAO();
                VistaContactos vista = new VistaContactos();
                new ControladorContactos(vista, dao);
                vista.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                vista.setSize(700, 350);
                vista.setLocationRelativeTo(null);
                vista.setVisible(true);
            } catch (SQLException ex) {
                System.err.println("No se pudo abrir la base de datos: " + ex.getMessage());
            }
        });
    }
}
