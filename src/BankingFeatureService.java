
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BankingFeatureService {

    // Fetch actual transactions from MySQL
    public List<Transaction> getTransactions(int accountNumber) {

        List<Transaction> transactions = new ArrayList<>();

        String sql = "SELECT * FROM transactions "
                   + "WHERE account_number = ? "
                   + "ORDER BY transaction_date, transaction_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String type = rs.getString("transaction_type");

                    TransactionType transactionType;

                    if (type.equals("TRANSFER_SENT")
                            || type.equals("TRANSFER_RECEIVED")) {

                        transactionType = TransactionType.TRANSFER;

                    } else {
                        transactionType = TransactionType.valueOf(type);
                    }

                    Timestamp timestamp =
                            rs.getTimestamp("transaction_date");

                    LocalDateTime date =
                            timestamp.toLocalDateTime();

                    Transaction transaction = new Transaction(
                            rs.getLong("transaction_id"),
                            rs.getInt("account_number"),
                            transactionType,
                            rs.getBigDecimal("amount"),
                            rs.getString("description"),
                            date
                    );

                    transactions.add(transaction);
                }
            }

        } catch (SQLException e) {

            System.out.println(
                "Error fetching transactions: " + e.getMessage()
            );
        }

        return transactions;
    }

    // Display reports using Lambda and Stream API
    public void displayReports(int accountNumber) {

        List<Transaction> transactions =
                getTransactions(accountNumber);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found!");
            return;
        }

        TransactionHistory history = new TransactionHistory();

        for (Transaction transaction : transactions) {
            history.addTransaction(transaction);
        }

        TransactionReports reports =
                new TransactionReports(history);

        System.out.println("\n========== ALL TRANSACTIONS ==========");
        reports.displayAllTransactions();

        System.out.println("\n========== SORTED BY AMOUNT ==========");
        reports.displaySortedTransactions();

        System.out.println("\n========== DEPOSIT TOTAL ==========");
        System.out.println(
            "Rs. " + reports.calculateTotal(TransactionType.DEPOSIT)
        );

        System.out.println("\n========== WITHDRAWAL TOTAL ==========");
        System.out.println(
            "Rs. " + reports.calculateTotal(TransactionType.WITHDRAWAL)
        );
    }

    // Export actual MySQL records to CSV
    public void exportCSV(int accountNumber) {

        List<Transaction> transactions =
                getTransactions(accountNumber);

        if (transactions.isEmpty()) {
            System.out.println("No transactions available to export!");
            return;
        }

        FileHandlingService fileService =
                new FileHandlingService();

        String fileName =
                "account_" + accountNumber + "_transactions.csv";

        fileService.exportTransactionsToCSV(
                transactions, fileName
        );
    }
}
