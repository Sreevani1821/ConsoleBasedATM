import java.util.ArrayList;

// This class creates sample accounts and checks login details
public class Bank {
    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
        createSampleAccounts();
    }

    private void createSampleAccounts() {
        accounts.add(new Account(1001, 1234, 5000));
        accounts.add(new Account(1002, 1111, 12000));
        accounts.add(new Account(1003, 4321, 8000));
    }

    public Account login(int accountNumber, int pin) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber && account.checkPin(pin)) {
                return account;
            }
        }
        return null;
    }
}
