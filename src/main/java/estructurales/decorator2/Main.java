package estructurales.decorator2;

import static java.lang.IO.println;

public class Main {
    // Guía. Extender el resultado conservando el contrato original.
    void main() {
        Compra compra = new CompraBasica("Gracias por la compra de su coche.");

        // Decorar la compra con el aviso de extras.
        Compra mensajeDecorado =
                new CompraConExtras(compra, "¡Su coche tiene varios extras!");

        println(mensajeDecorado.obtenerContenido());
    }
}
