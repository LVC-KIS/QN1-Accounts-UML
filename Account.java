public abstract class Account {

    protected String accountN0;
    protected double balance;

    public Account(String accountN0, double opening) {
        this.accountN0 = accountN0;
        this.balance = opening;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
    }

    // Each account type decides its own withdrawal rule.
    public abstract boolean withdraw(double amount);

    public double getBalance() {
        return balance;
    }

    public String generateStatement() {
        return "Account Number: " + accountN0 + " | Balance: " + balance;
    }
}
