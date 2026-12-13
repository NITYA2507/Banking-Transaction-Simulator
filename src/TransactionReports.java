
import java.math.BigDecimal;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class TransactionReports {

    private TransactionHistory history;

    public TransactionReports(TransactionHistory history) {
        this.history = history;
    }

    // Display all transactions
    public void displayAllTransactions() {

        List<Transaction> transactions = history.getHistory();

        transactions.forEach(transaction ->
            System.out.println(transaction)
        );
    }

    // Filter transactions by type using Stream API
    public List<Transaction> filterByType(TransactionType type) {

        return history.getHistory()
                .stream()
                .filter(t -> t.getTransactionType() == type)
                .collect(Collectors.toList());
    }

    // Sort transactions by amount using Lambda
    public List<Transaction> sortByAmount() {

        return history.getHistory()
                .stream()
                .sorted(Comparator.comparing(Transaction::getAmount))
                .collect(Collectors.toList());
    }

    // Calculate total amount for a transaction type
    public BigDecimal calculateTotal(TransactionType type) {

        return history.getHistory()
                .stream()
                .filter(t -> t.getTransactionType() == type)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Display transactions above a given amount
    public void displayLargeTransactions(BigDecimal amount) {

        history.getHistory()
                .stream()
                .filter(t -> t.getAmount().compareTo(amount) > 0)
                .forEach(System.out::println);
    }

    // Display transactions sorted by amount (descending)
    public void displaySortedTransactions() {

        history.getHistory()
                .stream()
                .sorted(Comparator.comparing(Transaction::getAmount).reversed())
                .forEach(System.out::println);
    }
}
