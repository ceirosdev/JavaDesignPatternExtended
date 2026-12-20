package comportamiento.strategy3;

import static java.lang.IO.println;

// Estrategia de pago con PayPal.

// Guía. Relación con EstrategiaPago. En el diagrama, «implementan».
class PagoPayPal implements EstrategiaPago {

    private String email;
    private String password;

    public PagoPayPal(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public void pago(double importe) {
        println("Pagando " + importe + " usando PayPal: " + email);
    }
}
