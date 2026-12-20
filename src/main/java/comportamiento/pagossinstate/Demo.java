package comportamiento.pagossinstate;

import static java.lang.IO.println;

public class Demo {

    void main() {
        PagoConEnum conStock = new PagoConEnum();
        conStock.cobrar();
        try {
            conStock.cancelar();
            throw new AssertionError("El pago cobrado debía rechazar la cancelación.");
        } catch (IllegalStateException error) {
            println(error.getMessage());
        }
        conStock.reembolsar();
        println("Reembolso registrado.");

        PagoConEnum sinStock = new PagoConEnum();
        sinStock.cancelar();
        try {
            sinStock.cobrar();
            throw new AssertionError("El pago cancelado debía rechazar el cobro.");
        } catch (IllegalStateException error) {
            println(error.getMessage());
        }
    }
}
