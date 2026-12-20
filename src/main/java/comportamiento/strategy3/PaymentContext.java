package comportamiento.strategy3;

// Contexto que utiliza una estrategia de pago.

// Guía. Relación con EstrategiaPago. En el diagrama, «delega en pago()».
class PaymentContext {

    private EstrategiaPago estrategiaPago;

    public PaymentContext(EstrategiaPago estrategiaPago) {
        this.estrategiaPago = estrategiaPago;
    }

    public void pay(double amount) {
        estrategiaPago.pago(amount);
    }
}
