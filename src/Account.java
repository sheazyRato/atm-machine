import java.util.ArrayList;
import java.util.List;

public class Account {
    private int accountNumber;
    private int pin;
    private double balance;
    private List<String> transactions;
    private boolean locked;

    public Account(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
        this.transactions = new ArrayList<>();
        this.locked = false;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public int getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: " + amount);
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactions.add("Withdrew: " + amount);
            return true;
        }
        return false;
    }

    public List<String> getTransactions() {
        return transactions;
    }

    public boolean isLocked() {
        return locked;
    }

    public void lockAccount() {
        this.locked = true;
    }
}
