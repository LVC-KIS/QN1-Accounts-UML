public class CurrentAccount extends Account implements Statement {

    private double overdraft;

    public CurrentAccount(String accountN0, double opening, double overdraft) {
        super(accountN0, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return false;
        }
        if (balance - amount < -overdraft) {
            System.out.println("Withdrawal refused: exceeds overdraft limit.");
            return false;
        }
        balance -= amount;
        return true;
    }
    /*@Override
    public String generateStatement() {
        return "Current Account " + accountN0 + " | Balance: UGX " + balance;
    }*/

}
