package creacionales.factorymethod4;

// Implementación de fábrica para ropa
// Guía. Relación con Fabrica. En el diagrama, «extienden».
class FabricaRopa extends Fabrica {

    @Override
    public Producto crearProducto() {
        return new Ropa();
    }
}
