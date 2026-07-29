import java.util.ArrayList;
import java.util.Scanner;

// This class handles the ATM menu and user actions
public class ATM {
    private Bank bank;
    private Account currentAccount;
    private Scanner scanner;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            if (currentAccount == null) {
                loginScreen();
            } else {
                showWelcomeMessage();
                showMenu();
                int choice = readInt("Enter Choice : ");
                handleChoice(choice);
            }
        }
    }

    private void loginScreen() {
        System.out.println("==================================");
        System.out.println("        CMR BANK ATM");
        System.out.println("==================================");
        System.out.println();

        int accountNumber = readInt("Enter Account Number : ");
        int pin = readInt("Enter PIN : ");

        currentAccount = bank.login(accountNumber, pin);

        if (currentAccount != null) {
            System.out.println();
            System.out.println("Login Successful");
            System.out.println();
        } else {
            System.out.println();
            System.out.println("Invalid Account Number or PIN");
            System.out.println();
        }
    }

    private void showWelcomeMessage() {
        System.out.println("==========================");
        System.out.println("WELCOME TO ATM");
        System.out.println("==========================");
        System.out.println();
    }

    private void showMenu() {
        System.out.println("----------------------------------");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Mini Statement");
        System.out.println("5. Change PIN");
        System.out.println("6. Logout");
        System.out.println("7. Exit");
        System.out.println("----------------------------------");
    }

    // Decide what to do based on the user menu choice
    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                checkBalance();
                break;
            case 2:
                depositMoney();
                break;
            case 3:
                withdrawMoney();
                break;
            case 4:
                miniStatement();
                break;
            case 5:
                changePin();
                break;
            case 6:
                currentAccount = null;
                System.out.println("Logout Successful");
                System.out.println();
                break;
            case 7:
                System.out.println("Thank You for Using Our ATM");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid Choice");
                break;
        }
    }

    private void checkBalance() {
        System.out.println("Current Balance : Rs." + currentAccount.getBalance());
    }

    private void depositMoney() {
        double amount = readDouble("Enter Amount : ");
        if (amount <= 0) {
            System.out.println("Please enter a valid amount");
        } else {
            currentAccount.deposit(amount);
            System.out.println("Deposit Successful");
        }
    }

    private void withdrawMoney() {
        double amount = readDouble("Enter Amount : ");
        if (amount <= 0) {
            System.out.println("Please enter a valid amount");
        } else if (amount > currentAccount.getBalance()) {
            System.out.println("Insufficient Balance");
        } else {
            currentAccount.withdraw(amount);
            System.out.println("Withdraw Successful");
        }
    }

    private void miniStatement() {
        ArrayList<Transaction> list = currentAccount.getTransactions();
        if (list.isEmpty()) {
            System.out.println("No transaction yet");
        } else {
            System.out.println("Mini Statement");
            for (Transaction t : list) {
                System.out.println(t.getType() + " : Rs." + t.getAmount());
            }
        }
    }

    private void changePin() {
        int oldPin = readInt("Enter Old PIN : ");
        int newPin = readInt("Enter New PIN : ");

        boolean done = currentAccount.changePin(oldPin, newPin);
        if (done) {
            System.out.println("PIN Changed Successfully");
        } else {
            System.out.println("Invalid Old PIN");
        }
    }

    private int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            }
        }
    }

    private double readDouble(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number");
            }
        }
    }
}
