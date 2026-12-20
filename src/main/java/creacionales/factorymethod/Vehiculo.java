package creacionales.factorymethod;

import static java.lang.IO.println;

// Implementación de productos concretos: vehículos
// Guía. Relación con Producto. En el diagrama, «implementan».
class Vehiculo implements Producto {

    @Override
    public void venta() {
        println("Venta de vehículo.");
    }
}
