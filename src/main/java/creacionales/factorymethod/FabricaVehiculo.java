package creacionales.factorymethod;

// Implementación de fábrica para vehículos
// Guía. Relación con Fabrica. En el diagrama, «extienden».
class FabricaVehiculo extends Fabrica {

    @Override
    public Producto crearProducto() {
        return new Vehiculo();
    }
}
