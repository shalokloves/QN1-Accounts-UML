public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String acctNumber, double openingBalance, double overdraftLimit) {
        super(acctNumber, openingBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (currentBalance - amount < -overdraftLimit) {
            return false;
        }
        currentBalance -= amount;
        return true;
    }

    @Override
    public String generateStatement() {
        return String.format("  %-12s | Balance: UGX %,.2f | Overdraft: UGX %,.2f",
                acctNumber, currentBalance, overdraftLimit);
    }
}
