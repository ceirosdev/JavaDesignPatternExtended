package comportamiento.strategy3;

// Ejemplo de uso.
public class Main {

    // Guía. Comparar dos diseños equivalentes aunque cambien nombres de tipos.
    void main() {
        // Seleccionamos la estrategia de pago.
        EstrategiaPago creditCardStrategy = new PagoCredito("0000 0000 0000 0000", "12/30", "000");
        EstrategiaPago paypalStrategy = new PagoPayPal("alumno@example.com", "dato-demo");

        // Contexto con la estrategia de pago con tarjeta de crédito.
        PaymentContext context = new PaymentContext(creditCardStrategy);
        context.pay(100.0);

        // Cambiamos la estrategia de pago a PayPal.
        context = new PaymentContext(paypalStrategy);
        context.pay(50.0);
    }
}
