
import java.util.*;

public class TransactionQueue {

    // FIFO queue
    private Queue<Transaction> queue =
            new LinkedList<>();

    // Double-ended queue
    private Deque<Transaction> deque =
            new ArrayDeque<>();

    // Priority queue
    private PriorityQueue<Transaction> priorityQueue =
            new PriorityQueue<>(
                new TransactionComparator()
            );

    // Add transaction to normal queue
    public void addTransaction(Transaction transaction) {

        if (transaction == null) {
            throw new IllegalArgumentException(
                "Transaction cannot be null!"
            );
        }

        queue.offer(transaction);
        deque.offerLast(transaction);
        priorityQueue.offer(transaction);
    }

    // Process next FIFO transaction
    public Transaction processNextTransaction() {

        return queue.poll();
    }

    // View next transaction
    public Transaction viewNextTransaction() {

        return queue.peek();
    }

    // Add at front of deque
    public void addAtFront(Transaction transaction) {

        deque.offerFirst(
            Objects.requireNonNull(transaction)
        );
    }

    // Add at rear of deque
    public void addAtRear(Transaction transaction) {

        deque.offerLast(
            Objects.requireNonNull(transaction)
        );
    }

    // Remove from front
    public Transaction removeFromFront() {
        return deque.pollFirst();
    }

    // Remove from rear
    public Transaction removeFromRear() {
        return deque.pollLast();
    }

    // Get highest-priority transaction
    public Transaction getPriorityTransaction() {

        return priorityQueue.peek();
    }

    // Remove highest-priority transaction
    public Transaction processPriorityTransaction() {

        return priorityQueue.poll();
    }

    public int getQueueSize() {
        return queue.size();
    }
}
