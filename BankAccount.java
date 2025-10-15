/**
 * BankAccount class for Lab 6 Part 2.
 * Stores account name and balance, and provides methods for deposits, withdrawals, and displaying account info.
 *
 * @author Alessandro Greco
 * @version 1.0
 */
public class BankAccount {
    private String name;
    private double balance;

    // Default constructor
    public BankAccount() {
        name = "Unknown";
        balance = 0.0;
    }

    // Parameterized constructor
    public BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit money
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance -= amount;
        }
    }

    // Display account info
    public void display() {
        System.out.printf("Account Name: %s, Balance: $%.2f%n", name, balance);
    }
}
