package account;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import currency.Currency;
import person.AccountHolder;

@Singleton
public class BankAccountFactory {

    private final AccountNumberGenerator accountNumberGenerator;

    @Inject
    public BankAccountFactory(AccountNumberGenerator accountNumberGenerator) {
        this.accountNumberGenerator = accountNumberGenerator;
    }

    public CurrentAccount newCurrentAccount(AccountHolder accountHolder, Currency currency) {
        return new CurrentAccount(accountNumberGenerator.generate(), accountHolder, currency);
    }

    public BusinessAccount newBusinessAccount(AccountHolder accountHolder, Currency currency) {
        return new BusinessAccount(accountNumberGenerator.generate(), accountHolder, currency);
    }

    public StudentAccount newStudentAccount(AccountHolder accountHolder, String schoolName, Currency currency) {
        return new StudentAccount(accountNumberGenerator.generate(), accountHolder, schoolName, currency);
    }

    public SavingsAccount newSavingsAccount(AccountHolder accountHolder, Currency currency) {
        return new SavingsAccount(accountNumberGenerator.generate(), accountHolder, currency);
    }
}
