import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private String accountNumber;
    private double balance;
    private String branch;
    private Customer customer;
    private List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, String branch, Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("An account must belong to a customer");}
        this.accountNumber = accountNumber;
        this.branch = branch;
        this.customer = customer;    }

    // Overloading: same name, different inputs
    public void deposit(double amount) {
        deposit(amount, "Deposit");    }

    public void deposit(double amount, String note) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be more than 0");        }
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, note));
    }
    public abstract boolean withdraw(double amount);
    protected boolean processWithdrawal(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAWAL", amount, "Withdrawal"));
        return true;
    }

    protected void addInterest(double interest) {
        balance += interest;
        transactions.add(new Transaction("INTEREST", interest, "Monthly interest"));
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public String getBranch() { return branch; }
    public Customer getCustomer() { return customer; }
    public List<Transaction> getTransactions() { return transactions; }
    public void restoreBalance(double newBalance) { this.balance = newBalance;
}
}