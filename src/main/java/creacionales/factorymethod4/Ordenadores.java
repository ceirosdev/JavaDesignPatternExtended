package creacionales.factorymethod4;

import static java.lang.IO.println;

// Implementación de productos concretos: ordenadores
// Guía. Relación con Producto. En el diagrama, «implementan».
class Ordenadores implements Producto {

    @Override
    public void venta() {
        println("Venta de ordenadores.");
    }
}
