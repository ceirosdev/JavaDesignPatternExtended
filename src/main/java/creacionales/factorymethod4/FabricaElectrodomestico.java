package creacionales.factorymethod4;

// Implementación de fábrica para electrodomésticos
// Guía. Relación con Fabrica. En el diagrama, «extienden».
class FabricaElectrodomestico extends Fabrica {

    @Override
    public Producto crearProducto() {
        return new Electrodomestico();
    }
}
