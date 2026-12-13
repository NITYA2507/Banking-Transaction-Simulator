
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TransactionExecutor {

    public void executeTransactions(
            List<TransactionTask> tasks, int numberOfThreads) {

        if (tasks == null || tasks.isEmpty()) {
            System.out.println("No transactions to execute!");
            return;
        }

        if (numberOfThreads <= 0) {
            throw new IllegalArgumentException(
                "Number of threads must be positive!"
            );
        }

        ExecutorService executor =
                Executors.newFixedThreadPool(numberOfThreads);

        try {

            for (TransactionTask task : tasks) {
                executor.submit(task);
            }

            executor.shutdown();

            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                System.out.println("Transactions are taking too long!");
                executor.shutdownNow();
            } else {
                System.out.println(
                    "All transaction tasks have finished!"
                );
            }

        } catch (InterruptedException e) {

            executor.shutdownNow();
            Thread.currentThread().interrupt();

            System.out.println("Transaction execution interrupted!");

        }
    }
}
