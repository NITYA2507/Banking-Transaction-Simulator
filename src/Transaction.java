
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction implements Comparable<Transaction> {

    private long transactionId;
    private int accountNumber;
    private TransactionType transactionType;
    private BigDecimal amount;
    private String description;
    private LocalDateTime transactionDate;

    public Transaction(long transactionId, int accountNumber,
                       TransactionType transactionType,
                       BigDecimal amount, String description,
                       LocalDateTime transactionDate) {

        if (transactionId <= 0) {
            throw new IllegalArgumentException("Transaction ID must be positive!");
        }

        if (accountNumber <= 0) {
            throw new IllegalArgumentException("Account number must be positive!");
        }

        if (transactionType == null) {
            throw new IllegalArgumentException("Transaction type cannot be null!");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero!");
        }

        if (transactionDate == null) {
            throw new IllegalArgumentException("Transaction date cannot be null!");
        }

        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
        this.transactionDate = transactionDate;
    }

    public long getTransactionId() {
        return transactionId;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    @Override
    public int compareTo(Transaction other) {
        return this.transactionDate.compareTo(other.transactionDate);
    }

    @Override
    public String toString() {
        return "Transaction ID: " + transactionId
                + " | Account: " + accountNumber
                + " | Type: " + transactionType
                + " | Amount: Rs. " + amount
                + " | Description: " + description
                + " | Date: " + transactionDate;
    }
}
