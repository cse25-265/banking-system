public class ChequeAccount extends Account {
    private String companyName;
    private String companyAddress;

    public ChequeAccount(String accountNumber, String branch, Customer customer,
                         String companyName, String companyAddress) {
        super(accountNumber, branch, customer);
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Cheque account is only for people who are working");
        }
        this.companyName = companyName;
        this.companyAddress = companyAddress;
    }

    @Override
    public boolean withdraw(double amount) {
        return processWithdrawal(amount);
    }

    public String getCompanyName() { return companyName; }
    public String getCompanyAddress() { return companyAddress; }
}
