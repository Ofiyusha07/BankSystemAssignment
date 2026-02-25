// Subclass representing a savings account
// Adds interest and enforces minimum balance rule
public class SavingsAccount extends BankAccount {

    private double interestRate; // Example: 0.03 = 3%

    public SavingsAccount(String accountNumber, double interestRate) {
        super(accountNumber);
        this.interestRate = interestRate;
    }

    // Override withdraw to enforce minimum balance of 100
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (getBalance() - amount >= 100) {
            setBalance(getBalance() - amount);
        } else {
            System.out.println("Cannot withdraw: minimum balance of 100 required");
        }
    }

    // Adds interest to the balance
    public void addInterest() {
        double newBalance = getBalance() + (getBalance() * interestRate);
        setBalance(newBalance);
    }

    @Override
    public String toString() {
        return String.format("SavingsAccount[%s, balance=%.2f, interestRate=%.1f%%]",
                getAccountNumber(),
                getBalance(),
                interestRate * 100);
    }
}