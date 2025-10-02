import java.util.ArrayList;

public class DispositivoBase implements Dispositivo {

    protected String nombre;
    protected String estado;
    protected ArrayList<String> historial;

    public DispositivoBase(String nombre) {
        this.nombre = nombre;
        this.estado = "Apagado";
        this.historial = new ArrayList<>();
        historial.add("Estado inicial: " + estado);

    }


    @Override
    public void encender() {
        estado = "Encendido";
        historial.add("Se encendió");
    }

    @Override
    public void apagar(){
        estado = "Apagado";
        historial.add("Se apagó");
    }

    @Override
    public String getEstado() {
        return estado;
    }

    public void mostrarHistorial() {
        System.out.println("Historial de " + nombre + ":");
        for(String h : historial){
            System.out.println("- " + h);

        }
    }

}
