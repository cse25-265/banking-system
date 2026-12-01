
public class AccountFactory {
    public static Account build(String[] row, Customer owner) {
        String no = row[0], type = row[2], branch = row[3];
        Account a;
        switch (type) {
            case "SAVINGS":
                a = new SavingsAccount(no, branch, owner);                       
                break;
            case "INVESTMENT":
                a = new InvestmentAccount(no, branch, owner, 500.0);           
                break;
            case "CHEQUE":
                a = new ChequeAccount(no, branch, owner, row[5], row[6]);       
                break;
            default:
                throw new IllegalArgumentException("Unknown account type: " + type);
        }
        a.restoreBalance(Double.parseDouble(row[4]));   
        return a;
    }
}
