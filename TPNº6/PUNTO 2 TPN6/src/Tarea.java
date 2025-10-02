import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Tarea {
    protected String responsable;
    protected LocalDate fechaInicio;
    protected LocalDate fechaFin;


    public Tarea (String responsable, LocalDate fechaInicio, LocalDate fechaFin) {
        this.responsable = responsable;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public long calcularDuracion () {
        return ChronoUnit.DAYS.between(fechaInicio, fechaFin);
    }

    public abstract String generarInforme();







}
