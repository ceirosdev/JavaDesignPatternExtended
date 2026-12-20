package estructurales.Facade;

import static java.lang.IO.println;

public class SavingsAccount {
    public void deposit(double amount) {
        println("Ingreso de " + amount + " en la cuenta de ahorro.");
    }

    public void withdraw(double amount) {
        println("Retirada de " + amount + " de la cuenta de ahorro.");
    }
}
