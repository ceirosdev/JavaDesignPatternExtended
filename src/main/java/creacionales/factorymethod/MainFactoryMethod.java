package creacionales.factorymethod;

// Ejemplo de uso
public class MainFactoryMethod {

    // Guía. Usar un producto a través de su interfaz después de crearlo.
    void main() {
        // Crear una fábrica de electrodomésticos
        Fabrica fabricaElectrodomestico = new FabricaElectrodomestico();

        // Utilizar la fábrica para crear un electrodoméstico
        Producto electrodomestico = fabricaElectrodomestico.crearProducto();

        // Operar con el electrodoméstico
        electrodomestico.venta();

        // Crear una fábrica de ropa
        Fabrica fabricaRopa = new FabricaRopa();

        // Utilizar la fábrica para crear ropa
        Producto ropa = fabricaRopa.crearProducto();

        // Operar con la ropa
        ropa.venta();

        // Crear una fábrica de vehículos
        Fabrica fabricaVehiculo = new FabricaVehiculo();

        // Utilizar la fábrica para crear un vehículo
        Producto vehiculo = fabricaVehiculo.crearProducto();

        // Operar con el vehículo
        vehiculo.venta();
    }
}
