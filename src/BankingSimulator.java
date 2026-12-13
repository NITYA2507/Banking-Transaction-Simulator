
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankingSimulator {

    private static final Scanner sc = new Scanner(System.in);
    private static final BankService bankService = new BankService();

    public static void main(String[] args) {

        int choice = 0;

        System.out.println("====================================");
        System.out.println("     BANKING TRANSACTION SIMULATOR");
        System.out.println("====================================");

        do {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Search Account");
            System.out.println("6. Display All Accounts");
            System.out.println("7. Transaction History");
            System.out.println("8. Account Statement");
            System.out.println("9. Transaction Reports");
            System.out.println("10. Export Transactions to CSV");
            System.out.println("11. Run Concurrent Transactions");
            System.out.println("12. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        createAccount();
                        break;

                    case 2:
                        depositMoney();
                        break;

                    case 3:
                        withdrawMoney();
                        break;

                    case 4:
                        transferMoney();
                        break;

                    case 5:
                        searchAccount();
                        break;

                    case 6:
                        bankService.displayAllAccounts();
                        break;

                    case 7:
                        showHistory();
                        break;

                    case 8:
                        generateStatement();
                        break;

                    case 9:
                        displayReports();
                        break;

                    case 10:
                        exportCSV();
                        break;

                    case 11:
                        runConcurrentTransactions();
                        break;

                    case 12:
                        System.out.println(
                            "Thank you for using our banking system!"
                        );
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                choice = 0;
                System.out.println("Please enter a valid number!");

            } catch (BankingException e) {
                System.out.println("Banking Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 12);

        sc.close();
    }

    // CREATE ACCOUNT
    private static void createAccount() throws BankingException {

        System.out.print("Enter account number: ");
        int number = Integer.parseInt(sc.nextLine());

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        System.out.print("Enter initial balance: ");
        BigDecimal balance = new BigDecimal(sc.nextLine());

        if (bankService.createAccount(number, name, balance)) {
            System.out.println("Account created successfully!");
        }
    }

    // DEPOSIT
    private static void depositMoney() throws BankingException {

        System.out.print("Enter account number: ");
        int number = Integer.parseInt(sc.nextLine());

        System.out.print("Enter deposit amount: ");
        BigDecimal amount = new BigDecimal(sc.nextLine());

        if (bankService.deposit(number, amount)) {
            System.out.println("Money deposited successfully!");
        }
    }

    // WITHDRAW
    private static void withdrawMoney() throws BankingException {

        System.out.print("Enter account number: ");
        int number = Integer.parseInt(sc.nextLine());

        System.out.print("Enter withdrawal amount: ");
        BigDecimal amount = new BigDecimal(sc.nextLine());

        if (bankService.withdraw(number, amount)) {
            System.out.println("Money withdrawn successfully!");
        }
    }

    // TRANSFER
    private static void transferMoney() throws BankingException {

        System.out.print("Enter sender account number: ");
        int sender = Integer.parseInt(sc.nextLine());

        System.out.print("Enter receiver account number: ");
        int receiver = Integer.parseInt(sc.nextLine());

        System.out.print("Enter transfer amount: ");
        BigDecimal amount = new BigDecimal(sc.nextLine());

        if (bankService.transfer(sender, receiver, amount)) {
            System.out.println("Transfer completed successfully!");
        }
    }

    // SEARCH ACCOUNT
    private static void searchAccount() throws BankingException {

        System.out.print("Enter account number: ");
        int number = Integer.parseInt(sc.nextLine());

        BankAccount account = bankService.getAccount(number);
        account.displayAccount();
    }

    // TRANSACTION HISTORY
    private static void showHistory() throws BankingException {

        System.out.print("Enter account number: ");
        int number = Integer.parseInt(sc.nextLine());

        bankService.showHistory(number);
    }

    // ACCOUNT STATEMENT
    private static void generateStatement() throws BankingException {

        System.out.print("Enter account number: ");
        int number = Integer.parseInt(sc.nextLine());

        bankService.generateStatement(number);
    }

    // TRANSACTION REPORTS
    private static void displayReports() {

        System.out.print("Enter account number: ");
        int number = Integer.parseInt(sc.nextLine());

        BankingFeatureService featureService =
                new BankingFeatureService();

        featureService.displayReports(number);
    }

    // EXPORT TRANSACTIONS TO CSV
    private static void exportCSV() {

        System.out.print("Enter account number: ");
        int number = Integer.parseInt(sc.nextLine());

        BankingFeatureService featureService =
                new BankingFeatureService();

        featureService.exportCSV(number);
    }

    // MULTITHREADING
    private static void runConcurrentTransactions() {

        System.out.print("Enter account number: ");
        int accountNumber = Integer.parseInt(sc.nextLine());

        System.out.print("Enter operation (deposit/withdraw): ");
        String operation = sc.nextLine();

        if (!operation.equalsIgnoreCase("deposit")
                && !operation.equalsIgnoreCase("withdraw")) {
            System.out.println("Invalid operation!");
            return;
        }

        System.out.print("Enter amount for each transaction: ");
        BigDecimal amount = new BigDecimal(sc.nextLine());

        System.out.print("Enter number of transactions: ");
        int numberOfTasks = Integer.parseInt(sc.nextLine());

        System.out.print("Enter number of threads: ");
        int numberOfThreads = Integer.parseInt(sc.nextLine());

        if (numberOfTasks <= 0 || numberOfThreads <= 0) {
            System.out.println("Enter positive numbers!");
            return;
        }

        List<TransactionTask> tasks = new ArrayList<>();

        for (int i = 0; i < numberOfTasks; i++) {

            TransactionTask task = new TransactionTask(
                    bankService,
                    accountNumber,
                    amount,
                    operation
            );

            tasks.add(task);
        }

        TransactionExecutor executor = new TransactionExecutor();

        executor.executeTransactions(tasks, numberOfThreads);
    }
}
