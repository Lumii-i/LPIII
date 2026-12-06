import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

// VISTA: solo muestra datos y expone sus componentes; no contiene logica de negocio
public class VistaContactos extends JFrame {
    private final JTextField campoNombre = new JTextField(10);
    private final JTextField campoTelefono = new JTextField(8);
    private final JTextField campoCorreo = new JTextField(12);
    private final JButton btnAgregar = new JButton("Agregar");
    private final JButton btnEliminar = new JButton("Eliminar seleccionado");
    private final DefaultTableModel modeloTabla =
            new DefaultTableModel(new Object[]{"ID", "Nombre", "Telefono", "Correo"}, 0);
    private final JTable tabla = new JTable(modeloTabla);

    public VistaContactos() {
        super("Agenda de contactos (MVC + SQLite)");
        setLayout(new BorderLayout(5, 5));

        JPanel panelForm = new JPanel(new FlowLayout());
        panelForm.add(new JLabel("Nombre:"));
        panelForm.add(campoNombre);
        panelForm.add(new JLabel("Telefono:"));
        panelForm.add(campoTelefono);
        panelForm.add(new JLabel("Correo:"));
        panelForm.add(campoCorreo);
        panelForm.add(btnAgregar);
        add(panelForm, BorderLayout.NORTH);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelSur = new JPanel(new FlowLayout());
        panelSur.add(btnEliminar);
        add(panelSur, BorderLayout.SOUTH);
    }

    public String getNombre() { return campoNombre.getText().trim(); }
    public String getTelefono() { return campoTelefono.getText().trim(); }
    public String getCorreo() { return campoCorreo.getText().trim(); }

    public int getIdSeleccionado() {
        int fila = tabla.getSelectedRow();
        return fila < 0 ? -1 : (int) modeloTabla.getValueAt(fila, 0);
    }

    public void limpiarFormulario() {
        campoNombre.setText("");
        campoTelefono.setText("");
        campoCorreo.setText("");
    }

    public void mostrarContactos(List<Contacto> contactos) {
        modeloTabla.setRowCount(0);
        for (Contacto c : contactos) {
            modeloTabla.addRow(new Object[]{c.getId(), c.getNombre(), c.getTelefono(), c.getCorreo()});
        }
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void addAgregarListener(ActionListener l) { btnAgregar.addActionListener(l); }
    public void addEliminarListener(ActionListener l) { btnEliminar.addActionListener(l); }
}
