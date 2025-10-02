import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Tarea> tareas = new ArrayList<>();

        tareas.add(new TareaProgramacion("Juan", LocalDate.of(2025, 8, 1), LocalDate.of(2025, 8, 5), "Java"));
        tareas.add(new TareaDocumentacion("Ana", LocalDate.of(2025, 8, 2), LocalDate.of(2025, 8, 4), "Manual de usuario"));
        tareas.add(new TareaReunion("Pedro", LocalDate.of(2025, 8, 3), LocalDate.of(2025, 8, 3), 5));

        System.out.println("=== Informe de Progreso ===");
        for (Tarea t : tareas) {
            System.out.println(t.generarInforme());
        }
    }
}
