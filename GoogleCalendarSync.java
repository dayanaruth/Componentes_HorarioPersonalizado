import java.awt.Desktop;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;

public class GoogleCalendarSync {
    
    public static void syncEvent(String nombreEvento, String diaSemana, String horaInicio, String horaFin) {
        try {
            // Obtener fecha actual para el día de la semana seleccionado
            LocalDate fecha = calcularFechaPorDiaSemana(diaSemana);
            
            // Formatear fechas para URL (formato: YYYYMMDDTHHMMSS)
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HHmmss");
            
            String fechaStr = fecha.format(dateFormatter);
            String inicioStr = horaInicio.replace(":", "") + "00";
            String finStr = horaFin.replace(":", "") + "00";
            
            // Crear URL para Google Calendar
            String url = String.format(
                "https://calendar.google.com/calendar/render?action=TEMPLATE" +
                "&text=%s" +
                "&dates=%sT%s/%sT%s" +
                "&details=Clase+registrada+desde+la+aplicación+de+Horario" +
                "&location=Aula+Virtual",
                URLEncoder.encode(nombreEvento, StandardCharsets.UTF_8),
                fechaStr,
                inicioStr,
                fechaStr,
                finStr
            );
            
            // Abrir en navegador
            Desktop.getDesktop().browse(new URI(url));
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, 
                "Error al sincronizar con Google Calendar: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private static LocalDate calcularFechaPorDiaSemana(String diaSemana) {
        LocalDate hoy = LocalDate.now();
        int diaDeseado = switch(diaSemana.toLowerCase()) {
            case "lunes" -> 1;
            case "martes" -> 2;
            case "miércoles", "miercoles" -> 3;
            case "jueves" -> 4;
            case "viernes" -> 5;
            case "sábado", "sabado" -> 6;
            default -> 0; // Domingo
        };
        
        return hoy.with(java.time.DayOfWeek.of(diaDeseado));
    }
}