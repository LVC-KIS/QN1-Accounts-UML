public class SavingsAccount extends Account implements Statement {

    private double rate; // percentage, e.g. 5.0 means 5%

    public SavingsAccount(String accountN0, double opening, double rate) {
        super(accountN0, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return false;
        }
        if (balance - amount < 0) {
            System.out.println("Withdrawal refused: insufficient funds in savings account.");
            return false;
        }
        balance -= amount;
        return true;
    }

    public void addInterest() {
        double interest = balance * (rate / 100.0);
        balance += interest;
    }
    /*@Override
    public String generateStatement() {
        return "Current Account " + accountN0 + " | Balance: UGX " + balance;
    }*/

}
