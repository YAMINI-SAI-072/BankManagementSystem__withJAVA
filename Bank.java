import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<>();

    public void createAccount(int accountNumber, String accountHolder, double initialDeposit) {
        Account newAccount = new Account(accountNumber, accountHolder, initialDeposit);
        accounts.add(newAccount);
        System.out.println("Account created successfully!");
    }

    public Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        System.out.println("Account not found.");
        return null;
    }

    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts to display.");
            return;
        }
        for (Account account : accounts) {
            account.display();
            System.out.println("-------------------------");
        }
    }
}
