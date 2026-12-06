import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

// MODELO: acceso a la base de datos SQLite mediante JDBC
public class ContactoDAO {
    private static final String URL = "jdbc:sqlite:contactos.db";

    public ContactoDAO() throws SQLException {
        try (Connection con = DriverManager.getConnection(URL);
             Statement st = con.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS contactos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nombre TEXT NOT NULL, telefono TEXT, correo TEXT)");
        }
    }

    public List<Contacto> listar() throws SQLException {
        List<Contacto> lista = new ArrayList<>();
        try (Connection con = DriverManager.getConnection(URL);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, nombre, telefono, correo FROM contactos")) {
            while (rs.next()) {
                lista.add(new Contacto(rs.getInt("id"), rs.getString("nombre"),
                        rs.getString("telefono"), rs.getString("correo")));
            }
        }
        return lista;
    }

    public void insertar(String nombre, String telefono, String correo) throws SQLException {
        String sql = "INSERT INTO contactos(nombre, telefono, correo) VALUES (?, ?, ?)";
        try (Connection con = DriverManager.getConnection(URL);
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, telefono);
            ps.setString(3, correo);
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        try (Connection con = DriverManager.getConnection(URL);
             PreparedStatement ps = con.prepareStatement("DELETE FROM contactos WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
