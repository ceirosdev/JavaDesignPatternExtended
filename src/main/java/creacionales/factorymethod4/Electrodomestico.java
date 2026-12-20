package creacionales.factorymethod4;

import static java.lang.IO.println;

// Implementación de productos concretos: electrodomésticos
// Guía. Relación con Producto. En el diagrama, «implementan».
class Electrodomestico implements Producto {

    @Override
    public void venta() {
        println("Venta de electrodoméstico.");
    }
}
