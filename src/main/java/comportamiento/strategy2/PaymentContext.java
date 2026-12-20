package comportamiento.strategy2;

// Contexto que utiliza una estrategia de pago.

// Guía. Relación con PaymentStrategy. En el diagrama, «delega en pay()».
class PaymentContext {

    private PaymentStrategy paymentStrategy;

    public PaymentContext(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void pay(double amount) {
        paymentStrategy.pay(amount);
    }
}
