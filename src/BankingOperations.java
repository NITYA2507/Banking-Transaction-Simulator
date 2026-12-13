
import java.math.BigDecimal;

public interface BankingOperations {

    boolean createAccount(
        int accountNumber,
        String holderName,
        BigDecimal initialBalance
    ) throws BankingException;

    boolean deposit(
        int accountNumber,
        BigDecimal amount
    ) throws BankingException;

    boolean withdraw(
        int accountNumber,
        BigDecimal amount
    ) throws BankingException;

    boolean transfer(
        int senderAccount,
        int receiverAccount,
        BigDecimal amount
    ) throws BankingException;
}
