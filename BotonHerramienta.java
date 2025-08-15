import javax.swing.JButton;
import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import javax.swing.JOptionPane;

public class BotonHerramienta extends JButton {
    public BotonHerramienta(String texto, String comando) {
        super(texto);
        this.addActionListener(e -> {
            try {
                if (comando.startsWith("http://") || comando.startsWith("https://")) {
                    // Abrir una URL web normal
                    Desktop.getDesktop().browse(new URI(comando));
                } else {
                    // Abrir una aplicación o ejecutar un comando de la terminal
                    new ProcessBuilder("cmd.exe", "/c", "start " + comando).start();
                }
            } catch (IOException | URISyntaxException ex) {
                JOptionPane.showMessageDialog(null, "Error al abrir el recurso: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
    }
}