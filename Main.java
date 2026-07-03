public class Main {
    public static void main(String[] args) {
        String divider = "--------------------------------------------------------------";

        System.out.println("==============================================================");
        System.out.println("             ACCOUNT STATEMENT - BANKING SYSTEM");
        System.out.println("==============================================================\n");

        Customer client = new Customer("John Mukasa");

        SavingsAccount sav = new SavingsAccount("SAV-1001", 500000, 5.0);
        CurrentAccount cur = new CurrentAccount("CUR-2001", 250000, 100000);

        client.addAccount(sav);
        client.addAccount(cur);

        System.out.println("Customer : " + client.getName());
        System.out.println(divider);
        System.out.println("  Account      Details");
        System.out.println(divider);
        for (Account acct : client.getAccounts()) {
            System.out.println(acct.generateStatement());
        }
        System.out.println(divider);

        System.out.println("\n>>> DEPOSIT TRANSACTIONS\n");

        System.out.println("  Depositing UGX 150,000 into " + sav.generateStatement().split("\\|")[0].trim());
        sav.deposit(150000);
        System.out.println("  Updated : " + sav.generateStatement());

        System.out.println("\n  Depositing UGX 75,000 into " + cur.generateStatement().split("\\|")[0].trim());
        cur.deposit(75000);
        System.out.println("  Updated : " + cur.generateStatement());

        System.out.println("\n>>> WITHDRAWAL TRANSACTIONS\n");

        System.out.println("  [1] Withdraw UGX 200,000 from SAV-1001");
        boolean w1 = sav.withdraw(200000);
        System.out.println("      Result : " + (w1 ? "SUCCESS" : "DENIED"));
        System.out.println("      Status : " + sav.generateStatement());

        System.out.println("\n  [2] Withdraw UGX 1,000,000 from SAV-1001 (exceeds balance)");
        boolean w2 = sav.withdraw(1000000);
        System.out.println("      Result : " + (w2 ? "SUCCESS" : "DENIED"));
        System.out.println("      Status : " + sav.generateStatement());

        System.out.println("\n  [3] Withdraw UGX 300,000 from CUR-2001 (uses overdraft)");
        boolean w3 = cur.withdraw(300000);
        System.out.println("      Result : " + (w3 ? "SUCCESS" : "DENIED"));
        System.out.println("      Status : " + cur.generateStatement());

        System.out.println("\n>>> INTEREST APPLICATION\n");

        System.out.println("  Before interest : " + sav.generateStatement());
        sav.addInterest();
        System.out.println("  After  5.0%     : " + sav.generateStatement());

        System.out.println("\n==============================================================");
        System.out.println("                 CUSTOMER PORTFOLIO SUMMARY");
        System.out.println("==============================================================");
        System.out.println("  Customer : " + client.getName());
        System.out.println(divider);
        for (Account acct : client.getAccounts()) {
            System.out.println(acct.generateStatement());
        }
        System.out.println(divider);
        System.out.printf("  Total Net Worth : UGX %,.2f%n", client.totalWorth());
        System.out.println("==============================================================");
    }
}
