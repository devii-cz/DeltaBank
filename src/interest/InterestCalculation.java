package interest;

public class InterestCalculation {

    private final double grossInterest;
    private final double tax;
    private final double netInterest;

    public InterestCalculation(double grossInterest, double tax, double netInterest) {
        this.grossInterest = grossInterest;
        this.tax = tax;
        this.netInterest = netInterest;
    }

    public double getGrossInterest() {
        return grossInterest;
    }

    public double getTax() {
        return tax;
    }

    public double getNetInterest() {
        return netInterest;
    }
}
