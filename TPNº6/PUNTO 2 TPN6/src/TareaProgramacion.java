import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class TareaProgramacion extends Tarea {
    private String lenguaje;

    public TareaProgramacion(String responsable, LocalDate inicio, LocalDate fin, String lenguaje) {
        super(responsable, inicio, fin);
        this.lenguaje = lenguaje;
    }

    @Override
    public String generarInforme() {
        return "Tarea de Programación en " + lenguaje +
                " - Responsable: " + responsable +
                " - Duración: " + calcularDuracion() + " días.";
    }
}
