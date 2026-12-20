package creacionales.factorymethod4;

// Ejemplo de uso
public class MainFactoryMethod {

    // Guía. Cambiar el conjunto de creadores sin alterar el contrato que usa el cliente.
    void main() {
        // Crear una fábrica de electrodomésticos
        Fabrica fabricaElectrodomestico = new FabricaElectrodomestico();

        // Utilizar la fábrica para crear un electrodoméstico
        Producto electrodomestico = fabricaElectrodomestico.crearProducto();

        // Operar con el electrodoméstico
        electrodomestico.venta();

        Fabrica fabricaRopa = new FabricaRopa();

        // Utilizar la fábrica para crear ropa
        Producto ropa = fabricaRopa.crearProducto();

        // Operar con la ropa
        ropa.venta();

        Fabrica fabricaOrdenadores = new FabricaOrdenadores();

        // Utilizar la fábrica para crear un ordenador
        Producto ordenador = fabricaOrdenadores.crearProducto();

        // Operar con el ordenador
        ordenador.venta();
    }
}
