import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerName;
    private List<Account> accountsHeld;

    public Customer(String customerName) {
        this.customerName = customerName;
        this.accountsHeld = new ArrayList<>();
    }

    public void addAccount(Account acct) {
        accountsHeld.add(acct);
    }

    public double totalWorth() {
        double worth = 0;
        for (Account acct : accountsHeld) {
            worth += acct.getBalance();
        }
        return worth;
    }

    public String getName() {
        return customerName;
    }

    public List<Account> getAccounts() {
        return accountsHeld;
    }
}
