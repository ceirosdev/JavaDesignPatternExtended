package estructurales.Facade;

import static java.lang.IO.println;

public class CheckingAccount {
    public void deposit(double amount) {
        println("Ingreso de " + amount + " en la cuenta corriente.");
    }

    public void withdraw(double amount) {
        println("Retirada de " + amount + " de la cuenta corriente.");
    }
}
