package estructurales.adapterpasarela;

import static java.lang.IO.println;

public class Main {

    void main() {
        println("=== PAGO AL CONTADO ===");

        MetodoPago contado = new PagoContado();
        contado.pagar(50);

        println();

        println("=== PAGO CON BIZUM ===");

        // La aplicación espera un MetodoPago; como Bizum no implementa esa interfaz, utilizamos un Adapter.
        MetodoPago bizum = new BizumAdapter(new BizumAPI());
        bizum.pagar(75);
    }
}
