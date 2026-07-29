import java.util.ArrayList;

// This class stores account details and basic account actions
public class Account {
    private int accountNumber;
    private int pin;
    private double balance;
    private ArrayList<Transaction> transactions;

    public Account(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public boolean checkPin(int enterPin) {
        return this.pin == enterPin;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            transactions.add(new Transaction("Deposit", amount));
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            transactions.add(new Transaction("Withdraw", amount));
        }
    }

    public boolean changePin(int oldPin, int newPin) {
        if (oldPin == pin) {
            pin = newPin;
            return true;
        }
        return false;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
}
