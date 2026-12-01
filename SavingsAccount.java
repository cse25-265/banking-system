public class SavingsAccount extends Account implements InterestBearing {

    public SavingsAccount(String accountNumber, String branch, Customer customer) {
        super(accountNumber, branch, customer);
    }

    // Overriding: Savings refuses withdrawals
    @Override
    public boolean withdraw(double amount) {
        throw new UnsupportedOperationException("Savings accounts do not allow withdrawals");
    }

    @Override
    public double calculateInterest() {
        return InterestRate.calculateInterest(getBalance(), InterestRate.SAVINGS_RATE);
    }

    @Override
    public void applyMonthlyInterest() {
        addInterest(calculateInterest());
    }
}
