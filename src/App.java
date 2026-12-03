import account.*;
import account.serialization.BankAccountSerializer;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import currency.Currency;
import currency.MoneyPrinter;
import history.TransferLoggerService;
import person.AccountHolder;
import person.AccountHolderFactory;
import transfer.DepositService;
import transfer.TransferService;

public class App {

    @Inject
    private AccountHolderFactory accountHolderFactory;

    @Inject
    private AccountService accountService;

    @Inject
    private MoneyPrinter moneyPrinter;

    @Inject
    @Named("json")
    private BankAccountSerializer jsonSerializer;

    @Inject
    @Named("xml")
    private BankAccountSerializer xmlSerializer;

    @Inject
    private TransferLoggerService transferLoggerService;

    @Inject
    private DepositService depositService;

    @Inject
    private TransferService transferService;

    public void run() {
        AccountHolder holder = accountHolderFactory.newAccountHolder("Daniel", "Bisko");

        IO.println("ORIGINAL");
        IO.println("=========");
        BankAccount currentAccount = accountService.createCurrentAccount(holder, Currency.CZK);

        IO.println("WITH LOGGER");
        AccountService withLogger = new LoggingAccountService(accountService);
        withLogger.createBusinessAccount(holder, Currency.EUR);
        IO.println("========");

        IO.println("WITH TIME LOGGER");
        AccountService withTimeLogger = new TimeLoggingAccountService(accountService);
        withTimeLogger.createSavingsAccount(holder, Currency.CZK);
        IO.println("========");

        IO.println("WITH LOGGER AND TIME LOGGER");
        AccountService withLoggerAndTimeLogger =
                new TimeLoggingAccountService(new LoggingAccountService(accountService));
        BankAccount studentAccount = withLoggerAndTimeLogger.createStudentAccount(
                holder,
                "DELTA",
                Currency.USD
        );
        IO.println("========");

        BankAccount businessAccount = accountService.getBankAccounts().get(1);

        IO.println(xmlSerializer.serialize(currentAccount));
        IO.println(xmlSerializer.serializeAll(accountService.getBankAccounts()));

        IO.println(jsonSerializer.serialize(currentAccount));
        IO.println(jsonSerializer.serializeAll(accountService.getBankAccounts()));

        IO.println(currentAccount.getAccountNumber());
        depositService.deposit(currentAccount, 5000);
        depositService.deposit(businessAccount, 10000);

        printBalances(moneyPrinter, currentAccount, businessAccount, studentAccount);

        transferService.transfer(currentAccount, studentAccount, 1000);
        printBalances(moneyPrinter, currentAccount, businessAccount, studentAccount);

        transferService.transfer(businessAccount, currentAccount, 2000);
        printBalances(moneyPrinter, currentAccount, businessAccount, studentAccount);

        try {
            transferService.transfer(currentAccount, studentAccount, -500);
        } catch (IllegalArgumentException e) {
            IO.println("Zachycena chyba: " + e.getMessage());
        }

        try {
            transferService.transfer(currentAccount, currentAccount, 500);
        } catch (IllegalArgumentException e) {
            IO.println("Zachycena chyba: " + e.getMessage());
        }

        try {
            transferService.transfer(currentAccount, studentAccount, 999999);
        } catch (IllegalArgumentException e) {
            IO.println("Zachycena chyba: " + e.getMessage());
        }

        transferLoggerService.printHistory();
    }

    private static void printBalances(
            MoneyPrinter moneyPrinter,
            BankAccount current,
            BankAccount business,
            BankAccount student
    ) {
        IO.println("Current:  " + moneyPrinter.format(current.getBalance(), current.getCurrency()));
        IO.println("Business: " + moneyPrinter.format(business.getBalance(), business.getCurrency()));
        IO.println("Student:  " + moneyPrinter.format(student.getBalance(), student.getCurrency()));
    }
}
