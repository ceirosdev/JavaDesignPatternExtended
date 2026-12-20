package estructurales.Facade;

public class Main {
    // Guía. Encontrar la clase que centraliza el acceso a varios subsistemas.
    void main() {
        AccountFacade accountFacade = new AccountFacade();

        accountFacade.depositToSavings(1000);
        accountFacade.withdrawFromSavings(200);

        accountFacade.depositToChecking(500);
        accountFacade.withdrawFromChecking(100);

        accountFacade.buyInvestment(300);
        accountFacade.sellInvestment(150);
    }
}
