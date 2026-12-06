import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

// Panel donde se dibuja el grafico de lineas
class PanelGrafico extends JPanel {
    private static final String[] DIAS = {"Lun", "Mar", "Mie", "Jue", "Vie", "Sab", "Dom"};
    private double[] temperaturas = null;

    public void setTemperaturas(double[] temperaturas) {
        this.temperaturas = temperaturas;
        repaint(); // solicita redibujar el panel
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int izq = 60, der = 30, arriba = 30, abajo = 40;
        int ancho = getWidth() - izq - der;
        int alto = getHeight() - arriba - abajo;

        // Ejes
        g2.setColor(Color.BLACK);
        g2.drawLine(izq, arriba, izq, arriba + alto);
        g2.drawLine(izq, arriba + alto, izq + ancho, arriba + alto);
        g2.drawString("Temp. (C)", 5, arriba - 10);

        if (temperaturas == null) {
            g2.drawString("Ingrese las temperaturas y presione \"Mostrar Grafico\"", izq + 20, arriba + alto / 2);
            return;
        }

        double min = temperaturas[0], max = temperaturas[0];
        for (double t : temperaturas) {
            min = Math.min(min, t);
            max = Math.max(max, t);
        }
        if (max == min) {
            max = min + 1; // evita dividir entre cero
        }

        int[] xs = new int[7];
        int[] ys = new int[7];
        for (int i = 0; i < 7; i++) {
            xs[i] = izq + i * ancho / 6;
            ys[i] = arriba + alto - (int) ((temperaturas[i] - min) / (max - min) * alto);
        }

        // Marcas del eje Y (minimo y maximo)
        g2.setColor(Color.GRAY);
        g2.drawString(String.format("%.1f", max), 15, arriba + 5);
        g2.drawString(String.format("%.1f", min), 15, arriba + alto + 5);

        // Linea que une los puntos
        g2.setColor(new Color(30, 110, 200));
        g2.setStroke(new BasicStroke(2f));
        g2.drawPolyline(xs, ys, 7);

        // Puntos, valores y etiquetas de los dias
        for (int i = 0; i < 7; i++) {
            g2.setColor(Color.RED);
            g2.fillOval(xs[i] - 5, ys[i] - 5, 10, 10);
            g2.setColor(Color.BLACK);
            g2.drawString(String.format("%.1f", temperaturas[i]), xs[i] - 10, ys[i] - 10);
            g2.drawString(DIAS[i], xs[i] - 10, arriba + alto + 20);
        }
    }
}

public class AppTemperaturas extends JFrame {
    private static final String[] DIAS = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
    private final JTextField[] campos = new JTextField[7];
    private final PanelGrafico panelGrafico = new PanelGrafico();

    public AppTemperaturas() {
        super("Temperatura semanal - Grafico de lineas");
        setLayout(new BorderLayout(5, 5));

        JPanel panelEntrada = new JPanel(new GridLayout(2, 7, 5, 5));
        for (String dia : DIAS) {
            panelEntrada.add(new JLabel(dia, SwingConstants.CENTER));
        }
        for (int i = 0; i < 7; i++) {
            campos[i] = new JTextField(4);
            panelEntrada.add(campos[i]);
        }
        add(panelEntrada, BorderLayout.NORTH);

        add(panelGrafico, BorderLayout.CENTER);

        JButton boton = new JButton("Mostrar Grafico");
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarGrafico();
            }
        });
        add(boton, BorderLayout.SOUTH);
    }

    private void mostrarGrafico() {
        double[] datos = new double[7];
        try {
            for (int i = 0; i < 7; i++) {
                datos[i] = Double.parseDouble(campos[i].getText().trim());
            }
            panelGrafico.setTemperaturas(datos);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una temperatura numerica para cada dia.",
                "Dato invalido", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        AppTemperaturas marco = new AppTemperaturas();
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        marco.setSize(700, 450);
        marco.setLocationRelativeTo(null);
        marco.setVisible(true);
    }
}
