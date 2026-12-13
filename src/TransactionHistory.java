
import java.util.*;

public class TransactionHistory {

    private List<Transaction> arrayList =
            new ArrayList<>();

    private LinkedList<Transaction> linkedList =
            new LinkedList<>();

    // Add transaction to both collections
    public void addTransaction(Transaction transaction) {

        if (transaction == null) {
            throw new IllegalArgumentException(
                "Transaction cannot be null!"
            );
        }

        arrayList.add(transaction);
        linkedList.add(transaction);
    }

    // Display using Iterator
    public void displayUsingIterator() {

        Iterator<Transaction> iterator =
                arrayList.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    // Display using ListIterator
    public void displayUsingListIterator() {

        ListIterator<Transaction> iterator =
                linkedList.listIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    // Display history in reverse
    public void displayReverseHistory() {

        ListIterator<Transaction> iterator =
                linkedList.listIterator(linkedList.size());

        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }

    // Sort transaction display text
    public void sortTransactions() {

        Collections.sort(
            arrayList,
            new TransactionComparator()
        );
    }

    // Get transaction count
    public int getTransactionCount() {
        return arrayList.size();
    }

    // Return a copy of transaction history
    public List<Transaction> getHistory() {
        return new ArrayList<>(arrayList);
    }

    // Clear history
    public void clearHistory() {
        arrayList.clear();
        linkedList.clear();
    }
}
