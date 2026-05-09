import java.time.LocalDateTime;
import java.util.UUID;

//8. Transaction
//• Responsibility: Records all financial transactions
//• Key Attributes: transactionId, timestamp, type, amount, sourceAccount, destinationAccount, status
//• Key Methods: getTransactionDetails()

public class Transaction {
    private String transactionId;
    private LocalDateTime timestamp;
    private String type; // Deposit, Withdrawal, Transfer
    private double amount;
    private Account sourceAccount;
    private Account destinationAccount;
    private String status; // Success, Failed

    public Transaction(String type, double amount, Account sourceAccount, Account destinationAccount, String status) {
        this.setTransactionId(UUID.randomUUID().toString()); // unique ID
        this.setTimestamp(LocalDateTime.now());
        this.setType(type);
        this.setAmount(amount);
        this.setSourceAccount(sourceAccount);
        this.setDestinationAccount(destinationAccount);
        this.setStatus(status);
    }

    public String getTransactionDetails() {
        return "🧾 Transaction ID: " + getTransactionId() +
                "\n📅 Date: " + getTimestamp() +
                "\n🔄 Type: " + getType() +
                "\n💵 Amount: $" + getAmount() +
                "\n📤 From: " + (getSourceAccount() != null ? getSourceAccount().getAccountNumber() : "N/A") +
                "\n📥 To: " + (getDestinationAccount() != null ? getDestinationAccount().getAccountNumber() : "N/A") +
                "\n📊 Status: " + getStatus() + "\n";
    }


    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Account getSourceAccount() {
        return sourceAccount;
    }

    public void setSourceAccount(Account sourceAccount) {
        this.sourceAccount = sourceAccount;
    }

    public Account getDestinationAccount() {
        return destinationAccount;
    }

    public void setDestinationAccount(Account destinationAccount) {
        this.destinationAccount = destinationAccount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
