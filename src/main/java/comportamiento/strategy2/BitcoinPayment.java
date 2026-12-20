package comportamiento.strategy2;

import static java.lang.IO.println;

// Estrategia de pago con Bitcoin.

// Guía. Relación con PaymentStrategy. En el diagrama, «implementan».
class BitcoinPayment implements PaymentStrategy {

    private String codigo;

    public BitcoinPayment(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public void pay(double amount) {
        println("Pagando " + amount + " usando Bitcoin: " + codigo);
    }
}
