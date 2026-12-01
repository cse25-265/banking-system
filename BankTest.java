public class BankTest {
    public static void main(String[] args) {
        Bank bank = new Bank("Test Bank");

        Customer c = new Customer("C001", "Thato", "Kgosi", "Gaborone",
                "thato@mail.com", "pass123");
        bank.registerCustomer(c);

        SavingsAccount sav = new SavingsAccount("S001", "Main", c);
        InvestmentAccount inv = new InvestmentAccount("I001", "Main", c, 1000);
        ChequeAccount chq = new ChequeAccount("C001", "Main", c, "ABC Ltd", "Gaborone");

        bank.openAccount(c, sav);
        bank.openAccount(c, inv);
        bank.openAccount(c, chq);

        sav.deposit(2000);
        chq.deposit(500, "Salary");
        System.out.println("Login ok: " + c.checkPassword("pass123"));

        System.out.println("Investment withdraw 200: " + inv.withdraw(200));
        System.out.println("Cheque withdraw 9999 (too much): " + chq.withdraw(9999));

        try {
            sav.withdraw(100);
        } catch (UnsupportedOperationException e) {
            System.out.println("Savings withdraw blocked: " + e.getMessage());
        }

        sav.applyMonthlyInterest();
        inv.applyMonthlyInterest();

        System.out.println("Savings balance: " + sav.getBalance()); // 2001.0
        System.out.println("Investment balance: " + inv.getBalance()); // 840.0
        System.out.println("Cheque balance: " + chq.getBalance()); // 500.0

        for (Transaction t : inv.getTransactions()) {
            System.out.println(t.getTransactionDetails());
        }
    }
}
