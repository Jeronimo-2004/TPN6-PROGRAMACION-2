public class Main {
    public static void main(String[] args) {


        SensorTemperatura sensor = new SensorTemperatura("Sensor de Cocina");
        CamaraSeguridad camara = new CamaraSeguridad("Camara de patio");
        AltavozInteligente altavoz = new AltavozInteligente("Altavoz de living");


        sensor.encender();
        camara.encender();
        altavoz.encender();

        System.out.println(sensor.getEstado());
        System.out.println(camara.getEstado());
        System.out.println(altavoz.getEstado());

        sensor.apagar();
        altavoz.apagar();

        sensor.mostrarHistorial();
        camara.mostrarHistorial();
        altavoz.mostrarHistorial();




    }

}