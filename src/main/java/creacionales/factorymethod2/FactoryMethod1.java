package creacionales.factorymethod2;

import static java.lang.IO.println;

// Interfaz para productos
// Guía. Contrato que comparten los tipos que implementan Producto.
interface Producto {

    void venta();

    void precio();
}

// Implementación de productos concretos: electrodomésticos
// Guía. Relación con Producto. En el diagrama, «implementan».
class Electrodomestico implements Producto {

    @Override
    public void venta() {
        println("Venta de electrodoméstico.");
    }

    @Override
    public void precio() {
        println("El electrodoméstico vale 1000 euros.");
    }
}

// Implementación de productos concretos: ropa
// Guía. Relación con Producto. En el diagrama, «implementan».
class Ropa implements Producto {

    @Override
    public void venta() {
        println("Venta de ropa.");
    }

    @Override
    public void precio() {
        println("La ropa vale 300 euros.");
    }
}

// Guía. Relación con Producto. En el diagrama, «implementan».
class Vehiculo implements Producto {

    @Override
    public void venta() {
        println("Venta de vehículo.");
    }

    @Override
    public void precio() {
        println("El vehículo vale 50000 euros.");
    }
}

// Guía. Relación con Producto. En el diagrama, «implementan».
class Ordenadores implements Producto {

    @Override
    public void venta() {
        println("Venta de ordenadores.");
    }

    @Override
    public void precio() {
        println("El ordenador vale 800 euros.");
    }
}

// Clase base para la fábrica de productos
abstract class Fabrica {

    public abstract Producto crearProducto();
}

// Implementación de fábrica para electrodomésticos
// Guía. Relación con Fabrica. En el diagrama, «extienden».
class FabricaElectrodomesticos extends Fabrica {

    @Override
    public Producto crearProducto() {
        return new Electrodomestico();
    }
}

// Implementación de fábrica para ropa
// Guía. Relación con Fabrica. En el diagrama, «extienden».
class FabricaRopa extends Fabrica {

    @Override
    public Producto crearProducto() {
        return new Ropa();
    }
}

// Implementación de fábrica para vehículos
// Guía. Relación con Fabrica. En el diagrama, «extienden».
class FabricaVehiculo extends Fabrica {

    @Override
    public Producto crearProducto() {
        return new Vehiculo();
    }
}

// Guía. Relación con Fabrica. En el diagrama, «extienden».
class FabricaOrdenadores extends Fabrica {

    @Override
    public Producto crearProducto() {
        return new Ordenadores();
    }
}

// Ejemplo de uso
public class FactoryMethod1 {

    // Guía. Añadir una operación al contrato de producto y comprobar sus implementaciones.
    void main() {
        // Crear una fábrica de electrodomésticos
        Fabrica fabricaElectrodomesticos = new FabricaElectrodomesticos();

        // Utilizar la fábrica para crear un electrodoméstico
        Producto electrodomestico = fabricaElectrodomesticos.crearProducto();

        // Operar con el electrodoméstico
        electrodomestico.venta();
        electrodomestico.precio();

        // Crear una fábrica de ropa
        Fabrica fabricaRopa = new FabricaRopa();

        // Utilizar la fábrica para crear ropa
        Producto ropa = fabricaRopa.crearProducto();

        // Operar con la ropa
        ropa.venta();
        ropa.precio();

        // Crear una fábrica de vehículos
        Fabrica fabricavehiculo = new FabricaVehiculo();

        Producto vehiculo = fabricavehiculo.crearProducto();

        vehiculo.venta();
        vehiculo.precio();

        // Crear una fábrica de ordenadores
        Fabrica fabricaordenadores = new FabricaOrdenadores();

        Producto ordenadores = fabricaordenadores.crearProducto();

        ordenadores.venta();
        ordenadores.precio();
    }
}
