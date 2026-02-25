// Subclass representing a checking account
// Allows overdraft up to a specified limit
public class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    public CheckingAccount(String accountNumber, double overdraftLimit) {
        super(accountNumber);
        this.overdraftLimit = overdraftLimit;
    }

    // Override withdraw to allow overdraft within limit
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (getBalance() - amount >= -overdraftLimit) {
            setBalance(getBalance() - amount);
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }

    @Override
    public String toString() {
        return String.format("CheckingAccount[%s, balance=%.2f, overdraftLimit=%.1f]",
                getAccountNumber(),
                getBalance(),
                overdraftLimit);
    }
}