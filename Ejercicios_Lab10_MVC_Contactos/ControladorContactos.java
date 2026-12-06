import java.sql.SQLException;

// CONTROLADOR: coordina la vista y el modelo
public class ControladorContactos {
    private final VistaContactos vista;
    private final ContactoDAO dao;

    public ControladorContactos(VistaContactos vista, ContactoDAO dao) {
        this.vista = vista;
        this.dao = dao;

        vista.addAgregarListener(e -> agregar());
        vista.addEliminarListener(e -> eliminar());
        refrescar();
    }

    private void agregar() {
        if (vista.getNombre().isEmpty()) {
            vista.mostrarMensaje("El nombre es obligatorio.");
            return;
        }
        try {
            dao.insertar(vista.getNombre(), vista.getTelefono(), vista.getCorreo());
            vista.limpiarFormulario();
            refrescar();
        } catch (SQLException ex) {
            vista.mostrarMensaje("Error de base de datos: " + ex.getMessage());
        }
    }

    private void eliminar() {
        int id = vista.getIdSeleccionado();
        if (id < 0) {
            vista.mostrarMensaje("Seleccione un contacto de la tabla.");
            return;
        }
        try {
            dao.eliminar(id);
            refrescar();
        } catch (SQLException ex) {
            vista.mostrarMensaje("Error de base de datos: " + ex.getMessage());
        }
    }

    private void refrescar() {
        try {
            vista.mostrarContactos(dao.listar());
        } catch (SQLException ex) {
            vista.mostrarMensaje("Error de base de datos: " + ex.getMessage());
        }
    }
}
