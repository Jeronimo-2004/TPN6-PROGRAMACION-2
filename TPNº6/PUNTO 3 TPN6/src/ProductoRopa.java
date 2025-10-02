public class ProductoRopa extends Producto {


    private String talle;

    public ProductoRopa(String nombre, double precio, String talle){
        super(nombre, precio);
        this.talle = talle;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("-Ropa: " + nombre + "\nPrecio: $" + precio + "\ntalle: " + talle);

    }
}
