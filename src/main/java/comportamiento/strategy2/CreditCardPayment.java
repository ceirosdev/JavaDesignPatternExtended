package comportamiento.strategy2;

import static java.lang.IO.println;

// Estrategia de pago con tarjeta de crédito.

// Guía. Relación con PaymentStrategy. En el diagrama, «implementan».
class CreditCardPayment implements PaymentStrategy {

    private String cardNumber;
    private String expirationDate;
    private String cvv;

    public CreditCardPayment(String cardNumber, String expirationDate, String cvv) {
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
        this.cvv = cvv;
    }

    @Override
    public void pay(double amount) {
        println("Pagando " + amount + " con tarjeta de crédito: " + cardNumber);
    }
}
