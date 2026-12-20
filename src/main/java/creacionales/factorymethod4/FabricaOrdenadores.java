package creacionales.factorymethod4;

// Implementación de fábrica para ordenadores
// Guía. Relación con Fabrica. En el diagrama, «extienden».
class FabricaOrdenadores extends Fabrica {

    @Override
    public Producto crearProducto() {
        return new Ordenadores();
    }
}
