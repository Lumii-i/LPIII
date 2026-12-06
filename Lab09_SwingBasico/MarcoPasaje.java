import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

public class MarcoPasaje extends JFrame {
    private static final String[] CIUDADES = {
        "Arequipa", "Lima", "Cusco", "Tacna", "Puno", "Juliaca", "Ica", "Moquegua"
    };
    private static final String[] SERVICIOS = {"Economico", "Standard", "VIP"};

    private final JTextField campoNombre = new JTextField(20);
    private final JTextField campoDocumento = new JTextField(20);
    private final JTextField campoFecha = new JTextField("dd/mm/aaaa", 20);

    private final JCheckBox chkAudifonos = new JCheckBox("Audifonos");
    private final JCheckBox chkManta = new JCheckBox("Manta");
    private final JCheckBox chkRevistas = new JCheckBox("Revistas");

    private final JRadioButton rbPrimerPiso = new JRadioButton("1er piso");
    private final JRadioButton rbSegundoPiso = new JRadioButton("2do piso");
    private final ButtonGroup grupoPiso = new ButtonGroup();

    private final JComboBox<String> cbOrigen = new JComboBox<>(CIUDADES);
    private final JComboBox<String> cbDestino = new JComboBox<>(CIUDADES);

    private final JList<String> listaServicio = new JList<>(SERVICIOS);

    private final JButton btnResumen = new JButton("Mostrar resumen");
    private final JButton btnReiniciar = new JButton("Reiniciar");

    public MarcoPasaje() {
        super("Compra de pasajes");
        setLayout(new BorderLayout(10, 10));

        JPanel panelDatos = new JPanel(new GridLayout(0, 2, 10, 8));

        panelDatos.add(new JLabel("Nombres y apellidos:"));
        panelDatos.add(campoNombre);

        panelDatos.add(new JLabel("Documento de identidad:"));
        panelDatos.add(campoDocumento);

        panelDatos.add(new JLabel("Fecha de viaje:"));
        panelDatos.add(campoFecha);

        panelDatos.add(new JLabel("Origen:"));
        panelDatos.add(cbOrigen);

        panelDatos.add(new JLabel("Destino:"));
        panelDatos.add(cbDestino);
        cbDestino.setSelectedIndex(1);

        panelDatos.add(new JLabel("Piso:"));
        grupoPiso.add(rbPrimerPiso);
        grupoPiso.add(rbSegundoPiso);
        JPanel panelPiso = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelPiso.add(rbPrimerPiso);
        panelPiso.add(rbSegundoPiso);
        panelDatos.add(panelPiso);

        panelDatos.add(new JLabel("Servicios opcionales:"));
        JPanel panelOpcionales = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelOpcionales.add(chkAudifonos);
        panelOpcionales.add(chkManta);
        panelOpcionales.add(chkRevistas);
        panelDatos.add(panelOpcionales);

        panelDatos.add(new JLabel("Calidad de servicio:"));
        listaServicio.setVisibleRowCount(3);
        listaServicio.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panelDatos.add(new JScrollPane(listaServicio));

        add(panelDatos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(btnResumen);
        panelBotones.add(btnReiniciar);
        add(panelBotones, BorderLayout.SOUTH);

        ManejadorBotones manejador = new ManejadorBotones();
        btnResumen.addActionListener(manejador);
        btnReiniciar.addActionListener(manejador);
    }

    private class ManejadorBotones implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent evento) {
            if (evento.getSource() == btnResumen) {
                mostrarResumen();
            } else if (evento.getSource() == btnReiniciar) {
                reiniciar();
            }
        }
    }

    private void mostrarResumen() {
        String nombre = campoNombre.getText().trim();
        String documento = campoDocumento.getText().trim();
        String fecha = campoFecha.getText().trim();

        if (nombre.isEmpty() || documento.isEmpty() || fecha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete nombre, documento y fecha.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!rbPrimerPiso.isSelected() && !rbSegundoPiso.isSelected()) {
            JOptionPane.showMessageDialog(this, "Seleccione el piso.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (listaServicio.getSelectedValue() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione la calidad de servicio.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (cbOrigen.getSelectedItem().equals(cbDestino.getSelectedItem())) {
            JOptionPane.showMessageDialog(this, "El origen y el destino deben ser distintos.",
                    "Ruta invalida", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String piso = rbPrimerPiso.isSelected() ? "1er piso" : "2do piso";

        StringBuilder opcionales = new StringBuilder();
        if (chkAudifonos.isSelected()) opcionales.append("Audifonos ");
        if (chkManta.isSelected()) opcionales.append("Manta ");
        if (chkRevistas.isSelected()) opcionales.append("Revistas ");
        if (opcionales.length() == 0) opcionales.append("Ninguno");

        String resumen = String.format(
                "Pasajero: %s%nDocumento: %s%nFecha de viaje: %s%nOrigen: %s%nDestino: %s%n"
                + "Piso: %s%nServicios opcionales: %s%nCalidad de servicio: %s",
                nombre, documento, fecha, cbOrigen.getSelectedItem(), cbDestino.getSelectedItem(),
                piso, opcionales.toString().trim(), listaServicio.getSelectedValue());

        JOptionPane.showMessageDialog(this, resumen, "Resumen del pasaje",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void reiniciar() {
        campoNombre.setText("");
        campoDocumento.setText("");
        campoFecha.setText("dd/mm/aaaa");
        chkAudifonos.setSelected(false);
        chkManta.setSelected(false);
        chkRevistas.setSelected(false);
        grupoPiso.clearSelection();
        cbOrigen.setSelectedIndex(0);
        cbDestino.setSelectedIndex(1);
        listaServicio.clearSelection();
    }
}
