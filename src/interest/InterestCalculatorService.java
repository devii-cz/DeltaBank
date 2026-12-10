package interest;

import account.SavingsAccount;
import com.google.inject.Singleton;

@Singleton
public class InterestCalculatorService {

    public static final double INTEREST_TAX_RATE = 0.15;

    public InterestCalculation calculate(SavingsAccount account) {
        double balance = account.getBalance();
        if (balance <= 0) {
            return new InterestCalculation(0, 0, 0);
        }

        double grossInterest = round(balance * account.getInterestRate());
        double tax = round(grossInterest * INTEREST_TAX_RATE);
        double netInterest = round(grossInterest - tax);

        return new InterestCalculation(grossInterest, tax, netInterest);
    }

    private static double round(double amount) {
        return Math.round(amount * 100.0) / 100.0;
    }
}
