
import java.util.*;

public class AccountRegistry {

    // Stores accounts without maintaining insertion order
    private Map<Integer, BankAccount> hashMap =
            new HashMap<>();

    // Maintains insertion order
    private Map<Integer, BankAccount> linkedHashMap =
            new LinkedHashMap<>();

    // Maintains sorted account numbers
    private Map<Integer, BankAccount> treeMap =
            new TreeMap<>();

    // Stores unique account numbers
    private Set<Integer> hashSet =
            new HashSet<>();

    // Maintains insertion order of unique account numbers
    private Set<Integer> linkedHashSet =
            new LinkedHashSet<>();

    // Maintains sorted unique account numbers
    private Set<Integer> treeSet =
            new TreeSet<>();

    // Register a new account
    public void addAccount(BankAccount account)
            throws DuplicateAccountException {

        if (account == null) {
            throw new IllegalArgumentException(
                "Account cannot be null!"
            );
        }

        int number = account.getAccountNumber();

        if (hashMap.containsKey(number)) {
            throw new DuplicateAccountException(
                "Account already exists: " + number
            );
        }

        hashMap.put(number, account);
        linkedHashMap.put(number, account);
        treeMap.put(number, account);

        hashSet.add(number);
        linkedHashSet.add(number);
        treeSet.add(number);
    }

    // Search account
    public BankAccount findAccount(int number) {
        return hashMap.get(number);
    }

    // Remove account
    public boolean removeAccount(int number) {

        if (!hashMap.containsKey(number)) {
            return false;
        }

        hashMap.remove(number);
        linkedHashMap.remove(number);
        treeMap.remove(number);

        hashSet.remove(number);
        linkedHashSet.remove(number);
        treeSet.remove(number);

        return true;
    }

    // Display accounts in insertion order
    public void displayInsertionOrder() {

        for (BankAccount account : linkedHashMap.values()) {
            account.displayAccount();
        }
    }

    // Display accounts in sorted order
    public void displaySortedAccounts() {

        for (BankAccount account : treeMap.values()) {
            account.displayAccount();
        }
    }

    // Display unique account numbers
    public void displayAccountNumbers() {

        System.out.println("HashSet: " + hashSet);

        System.out.println(
            "LinkedHashSet: " + linkedHashSet
        );

        System.out.println("TreeSet: " + treeSet);
    }

    public int getTotalAccounts() {
        return hashMap.size();
    }
}
