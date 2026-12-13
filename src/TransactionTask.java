
import java.math.BigDecimal;

public class TransactionTask implements Runnable {

    private BankService bank;
    private int accountNumber;
    private BigDecimal amount;
    private String operation;

    public TransactionTask(BankService bank, int accountNumber,
                           BigDecimal amount, String operation) {

        this.bank = bank;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.operation = operation;
    }

    @Override
    public void run() {

        String threadName = Thread.currentThread().getName();

        System.out.println("\n" + threadName + " started.");

        try {

            if (operation.equalsIgnoreCase("deposit")) {

                if (bank.deposit(accountNumber, amount)) {
                    System.out.println(threadName + ": Deposit successful!");
                }

            } else if (operation.equalsIgnoreCase("withdraw")) {

                if (bank.withdraw(accountNumber, amount)) {
                    System.out.println(threadName + ": Withdrawal successful!");
                }

            } else {

                System.out.println("Invalid transaction operation!");
            }

        } catch (BankingException e) {

            System.out.println(threadName + ": " + e.getMessage());

        } catch (Exception e) {

            System.out.println(threadName + ": Error - " + e.getMessage());
        }

        System.out.println(threadName + " completed.");
    }
}
