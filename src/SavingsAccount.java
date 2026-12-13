
import java.math.BigDecimal;

public class SavingsAccount extends BankAccount
        implements AccountType {

    private BigDecimal interestRate;

    public SavingsAccount(
            int accountNumber,
            String holderName,
            BigDecimal balance,
            BigDecimal interestRate) {

        super(accountNumber, holderName, balance);

        if (interestRate == null ||
            interestRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Interest rate cannot be negative or null!"
            );
        }

        this.interestRate = interestRate;
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }

    @Override
    public BigDecimal calculateInterest() {

        return getBalance().multiply(interestRate);
    }

    @Override
    public void displayAccount() {

        super.displayAccount();

        System.out.println("Account Type   : " + getAccountType());
        System.out.println("Interest Rate  : " + interestRate);
        System.out.println("Interest Amount: Rs. " + calculateInterest());
    }
}
