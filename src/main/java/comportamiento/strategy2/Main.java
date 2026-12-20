package comportamiento.strategy2;

// Ejemplo de uso.
public class Main {

    // Guía. Ampliar el repertorio con un algoritmo sin alterar el contrato.
    void main() {
        // Seleccionamos la estrategia de pago.
        PaymentStrategy creditCardStrategy = new CreditCardPayment("0000 0000 0000 0000", "12/30", "000");
        PaymentStrategy paypalStrategy = new PayPalPayment("alumno@example.com", "dato-demo");
        PaymentStrategy bitcoinStrategy = new BitcoinPayment("dato-demo");

        // Contexto con la estrategia de pago con tarjeta de crédito.
        PaymentContext context = new PaymentContext(creditCardStrategy);
        context.pay(100.0);

        // Cambiamos la estrategia de pago a PayPal.
        context = new PaymentContext(paypalStrategy);
        context.pay(50.0);

        context = new PaymentContext(bitcoinStrategy);
        context.pay(150.0);
    }
}
