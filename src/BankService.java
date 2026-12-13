
import java.math.BigDecimal;

public class BankService implements BankingOperations {

    private BankDAO bankDAO;

    public BankService() {
        bankDAO = new BankDAO();
    }

    // CREATE ACCOUNT
    @Override
    public boolean createAccount(int accountNumber, String holderName,
                                 BigDecimal initialBalance)
                                 throws BankingException {

        AccountValidator.validateAccountNumber(accountNumber);
        AccountValidator.validateHolderName(holderName);
        AccountValidator.validateInitialBalance(initialBalance);

        if (bankDAO.findAccount(accountNumber) != null) {
            throw new DuplicateAccountException(
                    "Account already exists!");
        }

        return bankDAO.createAccount(
                accountNumber, holderName, initialBalance);
    }

    // DEPOSIT
    @Override
    public boolean deposit(int accountNumber, BigDecimal amount)
                           throws BankingException {

        AccountValidator.validateAccountNumber(accountNumber);
        AccountValidator.validateAmount(amount);

        if (bankDAO.findAccount(accountNumber) == null) {
            throw new AccountNotFoundException(
                    "Account not found!");
        }

        return bankDAO.deposit(accountNumber, amount);
    }

    // WITHDRAW
    @Override
    public boolean withdraw(int accountNumber, BigDecimal amount)
                            throws BankingException {

        AccountValidator.validateAccountNumber(accountNumber);
        AccountValidator.validateAmount(amount);

        BankAccount account = bankDAO.findAccount(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException(
                    "Account not found!");
        }

        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance!");
        }

        return bankDAO.withdraw(accountNumber, amount);
    }

    // TRANSFER
    @Override
    public boolean transfer(int senderAccount, int receiverAccount,
                             BigDecimal amount)
                             throws BankingException {

        AccountValidator.validateTransfer(
                senderAccount, receiverAccount);

        AccountValidator.validateAmount(amount);

        BankAccount sender = bankDAO.findAccount(senderAccount);
        BankAccount receiver = bankDAO.findAccount(receiverAccount);

        if (sender == null) {
            throw new AccountNotFoundException(
                    "Sender account not found!");
        }

        if (receiver == null) {
            throw new AccountNotFoundException(
                    "Receiver account not found!");
        }

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException(
                    "Insufficient balance for transfer!");
        }

        return bankDAO.transfer(
                senderAccount, receiverAccount, amount);
    }

    // SEARCH ACCOUNT
    public BankAccount getAccount(int accountNumber)
                                  throws BankingException {

        AccountValidator.validateAccountNumber(accountNumber);

        BankAccount account = bankDAO.findAccount(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException(
                    "Account not found!");
        }

        return account;
    }

    // DISPLAY ALL ACCOUNTS
    public void displayAllAccounts() {
        bankDAO.displayAllAccounts();
    }

    // TRANSACTION HISTORY
    public void showHistory(int accountNumber)
                           throws BankingException {

        AccountValidator.validateAccountNumber(accountNumber);

        if (bankDAO.findAccount(accountNumber) == null) {
            throw new AccountNotFoundException(
                    "Account not found!");
        }

        bankDAO.showHistory(accountNumber);
    }

    // ACCOUNT STATEMENT
    public void generateStatement(int accountNumber)
                                  throws BankingException {

        AccountValidator.validateAccountNumber(accountNumber);

        if (bankDAO.findAccount(accountNumber) == null) {
            throw new AccountNotFoundException(
                    "Account not found!");
        }

        bankDAO.generateStatement(accountNumber);
    }
}
