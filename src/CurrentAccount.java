
import java.math.BigDecimal;

public class CurrentAccount extends BankAccount
        implements AccountType {

    private BigDecimal overdraftLimit;

    public CurrentAccount(
            int accountNumber,
            String holderName,
            BigDecimal balance,
            BigDecimal overdraftLimit) {

        super(accountNumber, holderName, balance);

        if (overdraftLimit == null ||
            overdraftLimit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Overdraft limit cannot be negative or null!"
            );
        }

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }

    @Override
    public BigDecimal calculateInterest() {
        return BigDecimal.ZERO;
    }

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }

    public boolean canWithdraw(BigDecimal amount) {

        if (amount == null ||
            amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        BigDecimal availableBalance =
                getBalance().add(overdraftLimit);

        return availableBalance.compareTo(amount) >= 0;
    }

    @Override
    public void displayAccount() {

        super.displayAccount();

        System.out.println("Account Type   : " + getAccountType());
        System.out.println("Overdraft Limit: Rs. " + overdraftLimit);
    }
}
