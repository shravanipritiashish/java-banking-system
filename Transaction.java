import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Transaction {
    private final String transactionId;
    private final String accountNumber;
    private final String type;
    private final double amount;
    private final String timestamp;

    public Transaction(String accountNumber, String type, double amount) {
        this.transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    @Override
    public String toString() {
        return "[" + timestamp + "] " + transactionId + " | Acc: " + accountNumber +
               " | " + type + " | ₹" + String.format("%.2f", amount);
    }
}
