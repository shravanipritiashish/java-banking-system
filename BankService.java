import java.util.List;

public interface BankService {
    void createAccount(Account account);
    Account getAccount(String accountNumber);
    void deposit(String accountNumber, double amount);
    void withdraw(String accountNumber, double amount) throws InsufficientBalanceException;
    void transferFunds(String fromAccountNumber, String toAccountNumber, double amount) throws InsufficientBalanceException;
    List<Transaction> getTransactionHistory(String accountNumber);
}
