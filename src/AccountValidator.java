
import java.math.BigDecimal;

public class AccountValidator {

    // Validate account number
    public static void validateAccountNumber(int accountNumber)
            throws AccountNotFoundException {

        if (accountNumber <= 0) {
            throw new AccountNotFoundException(
                "Account number must be positive!"
            );
        }
    }

    // Validate account holder name
    public static void validateHolderName(String holderName)
            throws BankingException {

        if (holderName == null || holderName.trim().isEmpty()) {
            throw new BankingException(
                "Account holder name cannot be empty!"
            );
        }
    }

    // Validate initial balance
    public static void validateInitialBalance(BigDecimal balance)
            throws InvalidAmountException {

        if (balance == null ||
            balance.compareTo(BigDecimal.ZERO) < 0) {

            throw new InvalidAmountException(
                "Initial balance cannot be negative or null!"
            );
        }
    }

    // Validate deposit, withdrawal and transfer amount
    public static void validateAmount(BigDecimal amount)
            throws InvalidAmountException {

        if (amount == null ||
            amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidAmountException(
                "Transaction amount must be greater than zero!"
            );
        }
    }

    // Validate transfer accounts
    public static void validateTransfer(
            int senderAccount,
            int receiverAccount
    ) throws BankingException {

        if (senderAccount <= 0 || receiverAccount <= 0) {
            throw new BankingException(
                "Account numbers must be positive!"
            );
        }

        if (senderAccount == receiverAccount) {
            throw new BankingException(
                "Sender and receiver accounts cannot be the same!"
            );
        }
    }
}
