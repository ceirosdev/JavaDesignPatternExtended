package estructurales.adapterpasarela;

import static java.lang.IO.println;

// Pago al contado. Implementa directamente la interfaz.
public class PagoContado implements MetodoPago {

    @Override
    public void pagar(double cantidad) {
        println("Pago al contado de " + cantidad + " €.");
    }
}
