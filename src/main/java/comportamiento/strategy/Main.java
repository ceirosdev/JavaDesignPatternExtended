package comportamiento.strategy;

// Ejemplo de uso.
public class Main {

    // Guía. Separar la selección de una estrategia de la ejecución del pago.
    void main() {
        // Seleccionamos la estrategia de pago.
        EstrategiaPago creditCardStrategy = new PagoCredito("0000 0000 0000 0000", "12/30", "000");
        EstrategiaPago paypalStrategy = new PagoPayPal("alumno@example.com", "dato-demo");

        // Contexto con la estrategia de pago con tarjeta de crédito.
        ContextoPago context = new ContextoPago(creditCardStrategy);
        context.pay(100.0);

        // Cambiamos la estrategia de pago a PayPal.
        context = new ContextoPago(paypalStrategy);
        context.pay(50.0);
    }
}
