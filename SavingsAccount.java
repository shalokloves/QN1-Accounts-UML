public class SavingsAccount extends Account {
    private double annualRate;

    public SavingsAccount(String acctNumber, double openingBalance, double annualRate) {
        super(acctNumber, openingBalance);
        this.annualRate = annualRate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (currentBalance - amount < 0) {
            return false;
        }
        currentBalance -= amount;
        return true;
    }

    public void addInterest() {
        currentBalance += currentBalance * annualRate / 100.0;
    }

    @Override
    public String generateStatement() {
        return String.format("  %-12s | Balance: UGX %,.2f | Rate: %.1f%%", acctNumber, currentBalance, annualRate);
    }
}
