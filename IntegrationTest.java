import java.util.List;

/** Full flow: register -> login -> open accounts -> deposit/withdraw -> verify database. */
public class IntegrationTest {
    static int passed = 0, failed = 0;

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (ok) passed++; else failed++;
    }

    public static void main(String[] args) {
        DatabaseManager.init();
        LoginController login = new LoginController();
        AccountController acc = new AccountController();
        String email = "test" + (System.currentTimeMillis() % 100000) + "@mail.com";

        check("Register new customer", login.register("Test", "User", "Gaborone", email, "secret1") == null);
        check("Duplicate email rejected", login.register("Test", "User", "Gaborone", email, "secret1") != null);
        Customer c = login.login(email, "secret1");
        check("Login with correct password", c != null);
        check("Login with wrong password fails", login.login(email, "wrong") == null);

        check("Open savings account (BWP1000)", acc.openAccount(c, "SAVINGS", 1000, null, null) == null);
        check("Investment below BWP500 rejected", acc.openAccount(c, "INVESTMENT", 100, null, null) != null);
        check("Open investment account (BWP500)", acc.openAccount(c, "INVESTMENT", 500, null, null) == null);

        List<String[]> rows = acc.getAccounts(c.getCustomerId());
        check("Customer holds 2 accounts", rows.size() == 2);
        String sav = null, inv = null;
        for (String[] r : rows) { if (r[2].equals("SAVINGS")) sav = r[0]; if (r[2].equals("INVESTMENT")) inv = r[0]; }

        check("Deposit 500 into savings", acc.deposit(sav, 500) == null);
        check("Negative deposit rejected", acc.deposit(sav, -5) != null);
        check("Savings withdrawal refused", acc.withdraw(sav, 100) != null);
        check("Investment withdrawal of 100 allowed", acc.withdraw(inv, 100) == null);
        check("Overdraw investment refused", acc.withdraw(inv, 99999) != null);

        double savBal = Double.parseDouble(new AccountDAO().find(sav)[4]);
        double invBal = Double.parseDouble(new AccountDAO().find(inv)[4]);
        check("Savings balance in DB = 1500", savBal == 1500.0);
        check("Investment balance in DB = 400", invBal == 400.0);
        check("Savings has 2 transactions in DB", acc.getTransactions(sav).size() == 2);
        check("Investment has 2 transactions in DB", acc.getTransactions(inv).size() == 2);

        System.out.println("\nResult: " + passed + " passed, " + failed + " failed");
    }
}
