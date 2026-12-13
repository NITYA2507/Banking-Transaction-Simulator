
public class TransactionMonitor {

    private boolean transactionCompleted = false;

    // A thread waits until the transaction is completed
    public synchronized void waitForTransaction() {

        while (!transactionCompleted) {

            try {
                System.out.println(
                    Thread.currentThread().getName()
                    + " is waiting for transaction completion..."
                );

                wait();

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                System.out.println("Waiting thread interrupted!");
                return;
            }
        }

        System.out.println(
            Thread.currentThread().getName()
            + " received transaction completion signal!"
        );
    }

    // Notify waiting threads
    public synchronized void markTransactionCompleted() {

        transactionCompleted = true;

        System.out.println("Transaction completed!");

        notifyAll();
    }

    // Reset monitor for another transaction
    public synchronized void reset() {
        transactionCompleted = false;
    }
}
