package interest;

import account.AccountService;
import account.BankAccount;
import account.SavingsAccount;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import currency.MoneyPrinter;
import transfer.DepositService;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Singleton
public class InterestService {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final AccountService accountService;
    private final InterestCalculatorService interestCalculatorService;
    private final DepositService depositService;
    private final MoneyPrinter moneyPrinter;

    @Inject
    public InterestService(
            AccountService accountService,
            InterestCalculatorService interestCalculatorService,
            DepositService depositService,
            MoneyPrinter moneyPrinter
    ) {
        this.accountService = accountService;
        this.interestCalculatorService = interestCalculatorService;
        this.depositService = depositService;
        this.moneyPrinter = moneyPrinter;
    }

    public void applyInterest() {
        IO.println("Úročení started, " + LocalTime.now().format(TIME_FORMAT));

        for (SavingsAccount account : getSavingsAccounts()) {
            InterestCalculation calculation = interestCalculatorService.calculate(account);

            if (calculation.getNetInterest() <= 0) {
                IO.println("  " + account.getAccountNumber() + ": nulový zůstatek, nic se nepřipisuje");
                continue;
            }

            depositService.deposit(account, calculation.getNetInterest());

            IO.println("  " + account.getAccountNumber()
                    + ": úrok " + moneyPrinter.format(calculation.getGrossInterest(), account.getCurrency())
                    + ", daň " + moneyPrinter.format(calculation.getTax(), account.getCurrency())
                    + ", připsáno " + moneyPrinter.format(calculation.getNetInterest(), account.getCurrency())
                    + ", nový zůstatek " + moneyPrinter.format(account.getBalance(), account.getCurrency()));
        }

        IO.println("Úročení finished, " + LocalTime.now().format(TIME_FORMAT));
    }

    private List<SavingsAccount> getSavingsAccounts() {
        List<SavingsAccount> savingsAccounts = new ArrayList<>();

        for (BankAccount account : accountService.getBankAccounts()) {
            if (account instanceof SavingsAccount savingsAccount) {
                savingsAccounts.add(savingsAccount);
            }
        }

        return savingsAccounts;
    }
}
