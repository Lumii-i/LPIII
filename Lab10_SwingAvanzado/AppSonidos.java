import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class AppSonidos extends JFrame {
    private static final String[] NOMBRES = {"Aplausos", "Campana", "Explosion"};
    private static final String[] ARCHIVOS = {"aplausos.wav", "campana.wav", "explosion.wav"};

    public AppSonidos() {
        super("Reproductor de efectos de sonido");
        setLayout(new GridLayout(1, NOMBRES.length, 10, 10));
        for (int i = 0; i < NOMBRES.length; i++) {
            final String archivo = ARCHIVOS[i];
            JButton boton = new JButton(NOMBRES[i]);
            boton.addActionListener(e -> reproducir(archivo));
            add(boton);
        }
    }

    private void reproducir(String ruta) {
        try {
            AudioInputStream flujo = AudioSystem.getAudioInputStream(new File(ruta));
            Clip clip = AudioSystem.getClip();
            clip.open(flujo);
            clip.addLineListener(evento -> {
                if (evento.getType() == LineEvent.Type.STOP) {
                    clip.close(); // libera recursos al terminar
                }
            });
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo reproducir " + ruta + ": " + ex.getMessage(),
                "Error de audio", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        AppSonidos marco = new AppSonidos();
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        marco.setSize(450, 120);
        marco.setLocationRelativeTo(null);
        marco.setVisible(true);
    }
}
