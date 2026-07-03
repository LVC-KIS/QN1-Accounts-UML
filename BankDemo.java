public class BankDemo {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount("SAV001", 100000, 5.0);
        CurrentAccount current = new CurrentAccount("CUR001", 20000, 50000);

        Customer elvis = new Customer("Kisige Elvis");
        elvis.addAccount(savings);
        elvis.addAccount(current);

        savings.addInterest();
        current.withdraw(60000); // allowed: goes negative but within overdraft
        savings.withdraw(200000); // refused: would go below zero

        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Total worth: UGX " + elvis.totalWorth());
    }
}
