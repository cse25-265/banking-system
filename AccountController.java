import java.util.List;

public class AccountController {
    private final AccountDAO accounts = new AccountDAO();
    private final TransactionDAO txns = new TransactionDAO();
    private final CustomerDAO customers = new CustomerDAO();

    /** Returns null on success, or an error message. */
    public String openAccount(Customer c, String type, double initial, String employer, String empAddress) {
        try {
            if (initial < 0) return "Initial deposit cannot be negative.";
            if (type.equals("INVESTMENT") && initial < 500) return "Investment account needs an initial deposit of BWP500.00.";
            if (type.equals("CHEQUE") && (employer == null || employer.isBlank()))
                return "Cheque account requires employer details.";
            String no = prefix(type) + (System.currentTimeMillis() % 10000000);
            String[] row = {no, c.getCustomerId(), type, "Main Branch", "0", employer, empAddress};
            Account a = AccountFactory.build(row, c);
            if (initial > 0) a.deposit(initial, "Opening deposit");
            accounts.save(no, c.getCustomerId(), type, "Main Branch", a.getBalance(), employer, empAddress);
            if (initial > 0) txns.record(no, "DEPOSIT", initial, "Opening deposit");
            return null;
        } catch (IllegalArgumentException e) { return e.getMessage(); }
    }

    public String deposit(String accNo, double amount) {
        try {
            Account a = load(accNo);
            a.deposit(amount);
            accounts.updateBalance(accNo, a.getBalance());
            txns.record(accNo, "DEPOSIT", amount, "Deposit");
            return null;
        } catch (IllegalArgumentException e) { return e.getMessage(); }
    }

    public String withdraw(String accNo, double amount) {
        try {
            Account a = load(accNo);
            if (!a.withdraw(amount)) return "Withdrawal refused (insufficient funds or not allowed on this account).";
            accounts.updateBalance(accNo, a.getBalance());
            txns.record(accNo, "WITHDRAWAL", amount, "Withdrawal");
            return null;
        } catch (IllegalArgumentException | UnsupportedOperationException e) { return e.getMessage(); }
    }

    public List<String[]> getAccounts(String customerId) { return accounts.findByCustomer(customerId); }
    public List<String[]> getTransactions(String accNo)  { return txns.findByAccount(accNo); }

    private Account load(String accNo) {
        String[] row = accounts.find(accNo);
        if (row == null) throw new IllegalArgumentException("Account not found.");
        return AccountFactory.build(row, customers.findById(row[1]));
    }

    private String prefix(String type) {
        return type.equals("SAVINGS") ? "SAV" : type.equals("INVESTMENT") ? "INV" : "CHQ";
    }
}
