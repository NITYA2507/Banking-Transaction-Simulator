
public class TransactionManager {

    private AccountRegistry accountRegistry;
    private TransactionHistory transactionHistory;
    private TransactionQueue transactionQueue;

    public TransactionManager() {

        accountRegistry = new AccountRegistry();

        transactionHistory = new TransactionHistory();

        transactionQueue = new TransactionQueue();
    }

    // Add account
    public void registerAccount(BankAccount account)
            throws DuplicateAccountException {

        accountRegistry.addAccount(account);

        System.out.println("Account registered successfully!");
    }

    // Search account
    public BankAccount searchAccount(int accountNumber) {

        return accountRegistry.findAccount(accountNumber);
    }

    // Add transaction
    public void recordTransaction(Transaction transaction) {

        transactionHistory.addTransaction(transaction);

        transactionQueue.addTransaction(transaction);

        System.out.println("Transaction recorded!");
    }

    // Display transaction history
    public void displayTransactionHistory() {

        transactionHistory.displayUsingIterator();
    }

    // Display reverse transaction history
    public void displayReverseHistory() {

        transactionHistory.displayReverseHistory();
    }

    // Sort transactions
    public void sortTransactions() {

        transactionHistory.sortTransactions();

        System.out.println("Transactions sorted!");
    }

    // Process next pending transaction
    public void processNextTransaction() {

        Transaction transaction =
                transactionQueue.processNextTransaction();

        if (transaction == null) {
            System.out.println("No pending transactions!");
        } else {
            System.out.println("Processing transaction:");
            System.out.println(transaction);
        }
    }

    // Display accounts in sorted order
    public void displaySortedAccounts() {

        accountRegistry.displaySortedAccounts();
    }

    // Display account collection types
    public void displayAccountCollections() {

        accountRegistry.displayAccountNumbers();
    }

    public int getTotalAccounts() {

        return accountRegistry.getTotalAccounts();
    }

    public int getTotalTransactions() {

        return transactionHistory.getTransactionCount();
    }
}
