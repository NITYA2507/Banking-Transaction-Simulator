
import java.util.ArrayList;
import java.util.List;

public class GenericRepository<T> {

    private List<T> items;

    public GenericRepository() {
        items = new ArrayList<>();
    }

    // Add an item
    public void add(T item) {
        items.add(item);
    }

    // Get an item by index
    public T get(int index) {
        if (index < 0 || index >= items.size()) {
            throw new IndexOutOfBoundsException("Invalid index!");
        }
        return items.get(index);
    }

    // Display all items
    public void displayAll() {
        for (T item : items) {
            System.out.println(item);
        }
    }

    // Remove an item
    public boolean remove(T item) {
        return items.remove(item);
    }

    // Get total number of items
    public int size() {
        return items.size();
    }

    // Check whether repository is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
