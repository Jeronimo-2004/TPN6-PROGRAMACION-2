import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class TareaReunion extends Tarea {
    private int cantidadParticipantes;

    public TareaReunion(String responsable, LocalDate inicio, LocalDate fin, int cantidadParticipantes) {
        super(responsable, inicio, fin);
        this.cantidadParticipantes = cantidadParticipantes;
    }

    @Override
    public String generarInforme() {
        return "Tarea de Reunión con " + cantidadParticipantes + " participantes" +
                " - Responsable: " + responsable +
                " - Duración: " + calcularDuracion() + " días.";
    }
}