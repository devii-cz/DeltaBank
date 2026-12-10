package account;

import currency.Currency;
import person.AccountHolder;

public class SavingsAccount extends BankAccount implements InterestPoint {

    public static final double INTEREST_RATE = 0.05;

    public SavingsAccount(String accountNumber, AccountHolder accountHolder, Currency currency) {
        super(accountNumber, accountHolder, currency);
    }

    @Override
    public double getInterestRate() {
        return INTEREST_RATE;
    }
}
