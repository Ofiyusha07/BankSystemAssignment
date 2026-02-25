// Superclass representing a general bank account
// Contains basic deposit and withdrawal behavior
public class BankAccount {

    // Encapsulated fields (private)
    private String accountNumber;
    private double balance;

    // Constructor initializes account number and sets balance to 0
    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }

    // Deposit method with validation
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Basic withdrawal method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Getter for account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // Protected setter so subclasses can modify balance safely
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return String.format("BankAccount[%s, balance=%.2f]", accountNumber, balance);
    }
}