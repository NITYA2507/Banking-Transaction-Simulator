
import java.math.BigDecimal;

public abstract class BankAccount implements AccountType {

    // Private data members (Encapsulation)
    private int accountNumber;
    private String holderName;
    private BigDecimal balance;

    // Constructor
    public BankAccount(
            int accountNumber,
            String holderName,
            BigDecimal balance) {

        if (accountNumber <= 0) {
            throw new IllegalArgumentException(
                "Account number must be positive!"
            );
        }

        if (holderName == null || holderName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Holder name cannot be empty!"
            );
        }

        if (balance == null ||
            balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Balance cannot be negative or null!"
            );
        }

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Getter methods
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    // Setter for holder name
    public void setHolderName(String holderName) {

        if (holderName == null ||
            holderName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Holder name cannot be empty!"
            );
        }

        this.holderName = holderName;
    }

    // Update balance
    public void setBalance(BigDecimal balance) {

        if (balance == null ||
            balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Balance cannot be negative or null!"
            );
        }

        this.balance = balance;
    }

    // Abstract method
    @Override
    public abstract String getAccountType();

    @Override
    public abstract BigDecimal calculateInterest();

    // Display account details
    public void displayAccount() {

        System.out.println("-----------------------------------");

        System.out.println(
            "Account Number : " + accountNumber
        );

        System.out.println(
            "Holder Name    : " + holderName
        );

        System.out.println(
            "Balance        : Rs. " + balance
        );

        System.out.println(
            "Account Type   : " + getAccountType()
        );

        System.out.println("-----------------------------------");
    }
}
