package comportamiento.strategy2;

import static java.lang.IO.println;

// Estrategia de pago con PayPal.

// Guía. Relación con PaymentStrategy. En el diagrama, «implementan».
class PayPalPayment implements PaymentStrategy {

    private String email;
    private String password;

    public PayPalPayment(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public void pay(double amount) {
        println("Pagando " + amount + " usando PayPal: " + email);
    }
}
