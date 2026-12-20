package comportamiento.strategy3;

// Creamos la interfaz.

// Guía. Contrato que comparten los tipos que implementan EstrategiaPago.
interface EstrategiaPago {

    void pago(double importe);
}
