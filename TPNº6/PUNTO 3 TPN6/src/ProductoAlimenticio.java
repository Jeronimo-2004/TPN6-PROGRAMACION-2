 public class ProductoAlimenticio extends Producto {

    private int diasParaVencer;

    public ProductoAlimenticio(String nombre, double precio, int diasParaVencer){
        super(nombre, precio);
        this.diasParaVencer = diasParaVencer;
    }

    @Override
     public void mostrarDetalles() {
                    System.out.println("-Producto Alimenticio:" + nombre + "\nPrecio: $" + precio + "\nCaducidad en: " + diasParaVencer + " dias" );
        if (diasParaVencer <= 5) {
            System.out.println("ATENCION: PRONTO A VENCER");
        }
    }
}
