package comportamiento.strategy;

// Contexto que utiliza una estrategia de pago.

// Guía. Relación con EstrategiaPago. En el diagrama, «delega en pago()».
class ContextoPago {

    private EstrategiaPago estrategiaPago;

    public ContextoPago(EstrategiaPago estrategiaPago) {
        this.estrategiaPago = estrategiaPago;
    }

    public void pay(double importe) {
        estrategiaPago.pago(importe);
    }
}
