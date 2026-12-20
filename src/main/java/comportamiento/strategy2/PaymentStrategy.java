package comportamiento.strategy2;

// Guía. Contrato que comparten los tipos que implementan PaymentStrategy.
interface PaymentStrategy {

    void pay(double amount);
}
