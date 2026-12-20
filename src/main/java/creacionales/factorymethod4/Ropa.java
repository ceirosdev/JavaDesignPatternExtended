package creacionales.factorymethod4;

import static java.lang.IO.println;

// Implementación de productos concretos: ropa
// Guía. Relación con Producto. En el diagrama, «implementan».
class Ropa implements Producto {

    @Override
    public void venta() {
        println("Venta de ropa.");
    }
}
