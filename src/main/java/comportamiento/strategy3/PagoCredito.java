package comportamiento.strategy3;

import static java.lang.IO.println;

// Estrategia de pago con tarjeta de crédito.

// Guía. Relación con EstrategiaPago. En el diagrama, «implementan».
class PagoCredito implements EstrategiaPago {

    private String numeroTarjeta;
    private String expirationDate;
    private String cvv;

    public PagoCredito(String numeroTarjeta, String fechaExpiracion, String cvv) {
        this.numeroTarjeta = numeroTarjeta;
        this.expirationDate = fechaExpiracion;
        this.cvv = cvv;
    }

    @Override
    public void pago(double importe) {
        println("Pagando " + importe + " con tarjeta de crédito: " + numeroTarjeta);
    }
}
