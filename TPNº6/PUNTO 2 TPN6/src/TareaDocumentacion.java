import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class TareaDocumentacion extends Tarea {
    private String tema;

    public TareaDocumentacion(String responsable, LocalDate inicio, LocalDate fin, String tema) {
        super(responsable, inicio, fin);
        this.tema = tema;
    }

    @Override
    public String generarInforme() {
        return "Tarea de Documentación sobre " + tema +
                " - Responsable: " + responsable +
                " - Duración: " + calcularDuracion() + " días.";
    }
}