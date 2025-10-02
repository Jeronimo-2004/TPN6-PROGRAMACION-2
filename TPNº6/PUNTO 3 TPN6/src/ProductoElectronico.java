public class ProductoElectronico extends Producto {


        private int periodoGarantia;

        public ProductoElectronico(String nombre, double precio, int periodoGarantia){
            super(nombre, precio);
            this.periodoGarantia = periodoGarantia;
        }

        @Override
        public void mostrarDetalles() {
            System.out.println("-Producto Electronico: " + nombre + "\nPrecio: $" + precio + "\nGarantía hasta: " + periodoGarantia + " meses");

        }
}
