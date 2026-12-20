package estructurales.Facade;

import static java.lang.IO.println;

public class InvestmentAccount {
    public void buy(double amount) {
        println("Compra de inversión por valor de " + amount + ".");
    }

    public void sell(double amount) {
        println("Venta de inversión por valor de " + amount + ".");
    }
}
