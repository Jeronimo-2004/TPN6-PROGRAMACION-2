import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Producto> productos = new ArrayList<>();

        productos.add(new ProductoAlimenticio("Leche",1000,3));
        productos.add(new ProductoElectronico("Monitor",300000,12));
        productos.add(new ProductoRopa("Remera",20000,"XL"));

        System.out.println("Lista de Productos");

        for (Producto p : productos) {
            p.mostrarDetalles();
        }
    }
}