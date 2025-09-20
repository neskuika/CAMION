public class Camion {
    // Atributos
    private String marca;
    private String modelo;
    private String color;
    private int anoFabricacion;
    private int capacidadCarga;
    private int numeroEjes;
    private boolean traccion4x4;
    private int kilometraje;
    private String combustible;
    private boolean estadoEncendido;

    // Constructor
    public Camion(String marca, String modelo, String color, int anoFabricacion, int capacidadCarga, 
                  int numeroEjes, boolean traccion4x4, int kilometraje, String combustible, boolean estadoEncendido) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.anoFabricacion = anoFabricacion;
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
        this.traccion4x4 = traccion4x4;
        this.kilometraje = kilometraje;
        this.combustible = combustible;
        this.estadoEncendido = estadoEncendido;
    }

    // Métodos
    public void encender() {
        if (!estadoEncendido) {
            estadoEncendido = true;
            System.out.println("Camión encendido");
        }
    }

    public void apagar() {
        if (estadoEncendido) {
            estadoEncendido = false;
            System.out.println("Camión apagado");
        }
    }

    public void acelerar() {
        System.out.println("El camión está acelerando");
    }

    public void frenar() {
        System.out.println("El camión está frenando");
    }

    public void cargarMercancia() {
        System.out.println("Se está cargando mercancía");
    }

    public void mostrarDetalles() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Color: " + color);
        System.out.println("Año de fabricación: " + anoFabricacion);
        System.out.println("Capacidad de carga: " + capacidadCarga + " kg");
        System.out.println("Número de ejes: " + numeroEjes);
        System.out.println("Tracción 4x4: " + (traccion4x4 ? "Sí" : "No"));
        System.out.println("Kilometraje: " + kilometraje + " km");
        System.out.println("Combustible: " + combustible);
        System.out.println("Estado: " + (estadoEncendido ? "Encendido" : "Apagado"));
    }

    public void imprimirMarca() {
        System.out.println("Marca: " + marca);
    }

    public void mostrarColor() {
        System.out.println("Color: " + color);
    }

    public void cargarCombustible(String tipoCombustible) {
        System.out.println("Se ha tanqueado con " + tipoCombustible);
    }

    // Métodos getter y setter para el estadoEncendido
    public boolean getEstadoEncendido() {
        return estadoEncendido;
    }

    public void setEstadoEncendido(boolean estadoEncendido) {
        this.estadoEncendido = estadoEncendido;
    }
}
