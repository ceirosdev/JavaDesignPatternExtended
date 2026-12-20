package estructurales.Facade;

// Guía. Relación con SavingsAccount / CheckingAccount / InvestmentAccount. En el diagrama, «delega según el tipo de operación».
public class AccountFacade {
    private SavingsAccount savingsAccount;
    private CheckingAccount checkingAccount;
    private InvestmentAccount investmentAccount;

    public AccountFacade() {
        savingsAccount = new SavingsAccount();
        checkingAccount = new CheckingAccount();
        investmentAccount = new InvestmentAccount();
    }

    public void depositToSavings(double amount) {
        savingsAccount.deposit(amount);
    }

    public void withdrawFromSavings(double amount) {
        savingsAccount.withdraw(amount);
    }

    public void depositToChecking(double amount) {
        checkingAccount.deposit(amount);
    }

    public void withdrawFromChecking(double amount) {
        checkingAccount.withdraw(amount);
    }

    public void buyInvestment(double amount) {
        investmentAccount.buy(amount);
    }

    public void sellInvestment(double amount) {
        investmentAccount.sell(amount);
    }
}
