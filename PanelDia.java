// Source code is decompiled from a .class file using FernFlower decompiler.
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;

public class PanelDia extends JPanel {
    private JTextArea areaHorario;
    private String nombreDia;
    private JComboBox<String> comboMaterias;

    public PanelDia(String var1) {
        this.nombreDia = var1;
        this.setLayout(new BorderLayout());
        this.setBorder(BorderFactory.createTitledBorder(var1));
        String[] materias = {"Ing. Software", "Informática Forense", "Practica Empresarial", "Reingenieria de Sistemas", "Robótica"};
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(materias);
        model.setSelectedItem(null); // Esto asegura que no haya nada seleccionado
        this.comboMaterias = new JComboBox<>(model);
        this.add(this.comboMaterias, "North");
        this.areaHorario = new JTextArea();
        this.areaHorario.setEditable(false);
        this.add(new JScrollPane(this.areaHorario), "Center");
        JPanel var2 = new JPanel(new GridLayout(1, 3));
        JButton var3 = new JButton("Añadir");
        var3.addActionListener((var1x) -> {
            this.agregarMateria();
        });
        JButton var4 = new JButton("Sincronizar");
        var4.addActionListener((var1x) -> {
            this.sincronizarCalendario();
        });
        JButton btnBorrar = new JButton("Borrar"); // Nuevo botón
        btnBorrar.addActionListener((e) -> {
            this.borrarMaterias(); // Llama al nuevo método para borrar
        });

        var2.add(var3);
        var2.add(var4);
        var2.add(btnBorrar);

        this.add(var2, "South");
    }

    private void agregarMateria() {
        String var1 = (String) this.comboMaterias.getSelectedItem();
        if (var1 != null && !var1.isEmpty()) {
            this.areaHorario.append(var1 + "\n");
        } else {
            JOptionPane.showMessageDialog(this, "Por favor ingrese una materia", "Campo vacío", 2);
        }

    }
    private void borrarMaterias() {
        // Muestra un mensaje de confirmación antes de borrar
        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea borrar todas las materias?", "Confirmar borrado", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            this.areaHorario.setText(""); // Borra todo el texto del JTextArea
        }
    }

    private void sincronizarCalendario() {
        if (this.areaHorario.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay materias registradas", "Error", 0);
        } else {
            String var1 = JOptionPane.showInputDialog(this, "Hora de inicio (HH:mm):", "09:00");
            if (var1 != null) {
                String var2 = JOptionPane.showInputDialog(this, "Hora de fin (HH:mm):", "11:00");
                if (var2 != null) {
                    GoogleCalendarSync.syncEvent(this.areaHorario.getText().split("\n")[0], this.nombreDia, var1, var2);
                }

            }
        }
    }

    public void setColorFondo(Color var1) {
        this.setBackground(var1);
        this.areaHorario.setBackground(var1);
    }
}