import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.Desktop;
import java.net.URI;
import javax.swing.JOptionPane;


public class HorarioApp {
    public HorarioApp() {
    }

    public static void main(String[] var0) {
        JFrame var1 = new JFrame("DEVRAFT");
        var1.setDefaultCloseOperation(3);
        var1.setSize(1000, 600); // Tamaño de la ventana ajustado
        var1.setTitle("DEVCRAFT"); // Título de la ventana

        JPanel var2 = new JPanel(new BorderLayout()); // Panel principal con BorderLayout
        var2.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15)); // Margen exterior

        // Panel central con los días de la semana
        JPanel panelCentral = new JPanel(new GridLayout(2, 3, 15, 15));
        String[] var4 = new String[]{"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado"};
        PanelDia[] var5 = new PanelDia[var4.length];

        for(int var6 = 0; var6 < var4.length; ++var6) {
            var5[var6] = new PanelDia(var4[var6]);
            panelCentral.add(var5[var6]);
        }

        // Panel de la derecha (para Apuntes, Calendario, Herramientas)
        JPanel panelDerecho = new JPanel(new GridLayout(8, 1, 10, 10)); // 8 filas, 1 columna
        panelDerecho.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));

        // Etiquetas y botones con funcionalidad
        JLabel labelApuntes = new JLabel("Apuntesss", SwingConstants.CENTER);
        panelDerecho.add(labelApuntes);
        JButton btnNotion = new BotonHerramienta("Notion", "https://www.notion.so/Apuntesssss-Octavo-24b263ba83f080dcb9a1ee1851049aa1?source=copy_link");
        panelDerecho.add(btnNotion);

        JLabel labelCalendario = new JLabel("Calendario", SwingConstants.CENTER);
        panelDerecho.add(labelCalendario);
        JButton btnGoogleCalendar = new BotonHerramienta("Google Calendar", "https://calendar.google.com/calendar/r");
        panelDerecho.add(btnGoogleCalendar);

        JLabel labelHerramientas = new JLabel("Herramientas", SwingConstants.CENTER);
        panelDerecho.add(labelHerramientas);

        JButton btnVisualStudio = new BotonHerramienta("Visual Studio (App)", "\"C:\\Program Files\\Microsoft VS Code\\Code.exe");
        panelDerecho.add(btnVisualStudio);

        JButton btnGitHub = new BotonHerramienta("Git Hub", "https://github.com/dayanaruth");
        panelDerecho.add(btnGitHub);
        JButton btnTerminal = new BotonHerramienta("Terminal", "cmd.exe"); // Para abrir la terminal, esto puede variar
        panelDerecho.add(btnTerminal);

        // Panel inferior para "JUEGOS" y "CAMBIAR TEMA"
        JPanel panelInferior = new JPanel();
        panelInferior.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        JButton btnJuegos = new JButton("JUEGOS");
        JButton btnCambiarTema = new JButton("CAMBIAR TEMA");
        
        // Agregar funcionalidad al botón "Juegos"
        btnJuegos.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "¡Juega un rato!", "Juegos", JOptionPane.INFORMATION_MESSAGE);
            // Aquí podrías agregar lógica para abrir un juego o una página de juegos
        });
        
        btnCambiarTema.addActionListener((var2x) -> {
            Color[] var3x = new Color[]{new Color(255, 230, 230), new Color(230, 255, 230), new Color(230, 230, 255), new Color(255, 255, 200)};
            Color newColor = var3x[(new Random()).nextInt(var3x.length)];
            panelCentral.setBackground(newColor);
            panelDerecho.setBackground(newColor);
            panelInferior.setBackground(newColor);
            for (PanelDia panel : var5) {
                panel.setColorFondo(newColor);
            }
        });

        panelInferior.add(btnJuegos);
        panelInferior.add(btnCambiarTema);

        // Añadir paneles al panel principal
        var2.add(panelCentral, "Center");
        var2.add(panelDerecho, "East");
        var2.add(panelInferior, "South");

        // Añadir un panel con el título "DEVRAFT" en la parte superior
        JLabel titulo = new JLabel("DEVCRAFT", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(24.0f)); // Tamaño de fuente más grande
        var2.add(titulo, "North");

        var1.add(var2);
        var1.setVisible(true);
    }
}