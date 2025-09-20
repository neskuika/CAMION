public class Main {
    public static void main(String[] args) {
        // Crear los objetos de tipo Camion
        Camion volvoFH16 = new Camion("Volvo", "FH16", "Azul", 2022, 20000, 4, true, 75500, "Diésel", false);
        Camion scaniaR500 = new Camion("Scania", "R500", "Rojo", 2020, 18000, 3, false, 120300, "Diésel", false);
        Camion hino700 = new Camion("Hino", "700 Series", "Blanco", 2021, 15000, 2, false, 45200, "Diésel", true);

        // Probar los métodos con el camión Volvo FH16
        System.out.println("Probando Volvo FH16:");
        if (!volvoFH16.getEstadoEncendido()) {
            volvoFH16.encender(); // Encender el camión si está apagado
        }
        volvoFH16.acelerar();
        volvoFH16.frenar();
        volvoFH16.cargarMercancia();
        volvoFH16.mostrarDetalles();
        volvoFH16.imprimirMarca();
        volvoFH16.mostrarColor();
        volvoFH16.cargarCombustible("Diésel");
        volvoFH16.apagar();

        System.out.println();

        // Probar los métodos con el camión Scania R500
        System.out.println("Probando Scania R500:");
        if (!scaniaR500.getEstadoEncendido()) {
            scaniaR500.encender();
        }
        scaniaR500.acelerar();
        scaniaR500.frenar();
        scaniaR500.cargarMercancia();
        scaniaR500.mostrarDetalles();
        scaniaR500.imprimirMarca();
        scaniaR500.mostrarColor();
        scaniaR500.cargarCombustible("Diésel");
        scaniaR500.apagar();

        System.out.println();

        // Probar los métodos con el camión Hino 700 Series
        System.out.println("Probando Hino 700 Series:");
        if (hino700.getEstadoEncendido()) {
            hino700.apagar(); // Apagar el camión si está encendido
        }
        hino700.acelerar();
        hino700.frenar();
        hino700.cargarMercancia();
        hino700.mostrarDetalles();
        hino700.imprimirMarca();
        hino700.mostrarColor();
        hino700.cargarCombustible("Diésel");
        hino700.encender();
    }
}
