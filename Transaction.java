import java.time.LocalDateTime;

public class Transaction {
    private static int counter = 1; // gives each transaction its own number

    private String transactionId;
    private String transactionType;
    private double amount;
    private LocalDateTime transactionDate;
    private String note;

    public Transaction(String transactionType, double amount, String note) {
        this.transactionId = "T" + (counter++);
        this.transactionType = transactionType;
        this.amount = amount;
        this.note = note;
        this.transactionDate = LocalDateTime.now();
    }

    public String getTransactionId() { return transactionId; }
    public String getTransactionType() { return transactionType; }
    public double getAmount() { return amount; }
    public LocalDateTime getTransactionDate() { return transactionDate; }

    public String getTransactionDetails() {
        return transactionId + " | " + transactionType + " | P" + amount
                + " | " + transactionDate + " | " + note;
    }
}
