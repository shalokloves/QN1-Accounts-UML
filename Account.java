public abstract class Account implements Statement {
    protected String acctNumber;
    protected double currentBalance;

    public Account(String acctNumber, double openingBalance) {
        this.acctNumber = acctNumber;
        this.currentBalance = openingBalance;
    }

    public void deposit(double amount) {
        currentBalance += amount;
    }

    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return currentBalance;
    }

    @Override
    public String generateStatement() {
        return String.format("  %-12s | Balance: UGX %,.2f", acctNumber, currentBalance);
    }
}
