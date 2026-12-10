import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankServiceImpl implements BankService {
    private final Map<String, Account> accounts = new HashMap<>();
    private final List<Transaction> transactions = new ArrayList<>();

    @Override
    public void createAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }
        if (accounts.containsKey(account.getAccountNumber())) {
            throw new IllegalArgumentException("Account number " + account.getAccountNumber() + " already exists.");
        }
        accounts.put(account.getAccountNumber(), account);
    }

    @Override
    public Account getAccount(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        return acc;
    }

    @Override
    public void deposit(String accountNumber, double amount) {
        Account acc = getAccount(accountNumber);
        acc.deposit(amount);
        transactions.add(new Transaction(accountNumber, "DEPOSIT", amount));
    }

    @Override
    public void withdraw(String accountNumber, double amount) throws InsufficientBalanceException {
        Account acc = getAccount(accountNumber);
        acc.withdraw(amount);
        transactions.add(new Transaction(accountNumber, "WITHDRAWAL", amount));
    }

    @Override
    public void transferFunds(String fromAccountNumber, String toAccountNumber, double amount) throws InsufficientBalanceException {
        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new IllegalArgumentException("Cannot transfer funds to the same account.");
        }
        Account source = getAccount(fromAccountNumber);
        Account target = getAccount(toAccountNumber);

        // Polymorphic withdraw() enforces SavingsAccount min balance or CurrentAccount overdraft
        source.withdraw(amount);
        target.deposit(amount);

        transactions.add(new Transaction(fromAccountNumber, "TRANSFER_OUT -> " + toAccountNumber, amount));
        transactions.add(new Transaction(toAccountNumber, "TRANSFER_IN <- " + fromAccountNumber, amount));
    }

    @Override
    public List<Transaction> getTransactionHistory(String accountNumber) {
        getAccount(accountNumber); // Validate account exists
        List<Transaction> result = new ArrayList<>();
        for (Transaction txn : transactions) {
            if (txn.toString().contains("Acc: " + accountNumber + " ")) {
                result.add(txn);
            }
        }
        return result;
    }
}
