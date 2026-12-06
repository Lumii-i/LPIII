import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

// Modelo de datos
class Producto {
    private String nombre;
    private double precio;
    private int cantidadStock;
    private String categoria;

    public Producto(String nombre, double precio, int cantidadStock, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadStock = cantidadStock;
        this.categoria = categoria;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getCantidadStock() { return cantidadStock; }
    public void setCantidadStock(int cantidadStock) { this.cantidadStock = cantidadStock; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}

// Vista + manejo de eventos
public class AppProducto extends JFrame {
    private final Producto producto = new Producto("Mouse inalambrico", 45.50, 30, "Perifericos");

    private final JTextField campoNombre = new JTextField(producto.getNombre(), 15);
    private final JTextField campoPrecio = new JTextField(String.valueOf(producto.getPrecio()), 15);
    private final JTextField campoStock = new JTextField(String.valueOf(producto.getCantidadStock()), 15);
    private final JTextField campoCategoria = new JTextField(producto.getCategoria(), 15);
    private final JLabel etiquetaInfo = new JLabel("Presione \"Actualizar Producto\"");

    public AppProducto() {
        super("Gestion de Producto - Binding de datos");
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 5, 5));
        panelCampos.add(new JLabel("Nombre:"));
        panelCampos.add(campoNombre);
        panelCampos.add(new JLabel("Precio (S/):"));
        panelCampos.add(campoPrecio);
        panelCampos.add(new JLabel("Cantidad en stock:"));
        panelCampos.add(campoStock);
        panelCampos.add(new JLabel("Categoria:"));
        panelCampos.add(campoCategoria);
        add(panelCampos, BorderLayout.NORTH);

        JButton boton = new JButton("Actualizar Producto");
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarModelo();
            }
        });
        add(boton, BorderLayout.CENTER);
        add(etiquetaInfo, BorderLayout.SOUTH);
    }

    // Vista -> Modelo (set) y Modelo -> Vista (get)
    private void actualizarModelo() {
        try {
            double precio = Double.parseDouble(campoPrecio.getText().trim());
            int stock = Integer.parseInt(campoStock.getText().trim());
            if (precio < 0 || stock < 0) {
                throw new NumberFormatException("negativo");
            }
            producto.setNombre(campoNombre.getText().trim());
            producto.setPrecio(precio);
            producto.setCantidadStock(stock);
            producto.setCategoria(campoCategoria.getText().trim());

            etiquetaInfo.setText(String.format(
                "<html>Producto: %s<br>Precio: S/ %.2f<br>Stock: %d unidades<br>Categoria: %s</html>",
                producto.getNombre(), producto.getPrecio(),
                producto.getCantidadStock(), producto.getCategoria()));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Ingrese un precio y un stock validos (numeros no negativos).",
                "Dato invalido", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        AppProducto marco = new AppProducto();
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        marco.setSize(380, 260);
        marco.setLocationRelativeTo(null);
        marco.setVisible(true);
    }
}
