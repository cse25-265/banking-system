/** Run once: inserts 10 customers (password "pass123") with accounts and transactions. */
public class SampleData {
    public static void main(String[] args) {
        DatabaseManager.init();
        CustomerDAO cd = new CustomerDAO();
        AccountDAO ad = new AccountDAO();
        TransactionDAO td = new TransactionDAO();
        String[][] p = {
            {"Kabo","Molefe","Gaborone"}, {"Neo","Sebina","Francistown"}, {"Thato","Kgosi","Maun"},
            {"Lesedi","Moeng","Palapye"}, {"Tumelo","Dube","Kasane"}, {"Boitumelo","Phiri","Serowe"},
            {"Mpho","Ndlovu","Lobatse"}, {"Onkabetse","Rakgare","Molepolole"}, {"Naledi","Tau","Gaborone"},
            {"Gorata","Mosweu","Jwaneng"}};
        for (int i = 0; i < p.length; i++) {
            String id = String.format("C%03d", i + 1);
            String email = p[i][0].toLowerCase() + "@mail.com";
            if (cd.findByEmail(email) != null) continue;
            cd.save(id, p[i][0], p[i][1], p[i][2], email, "pass123");
            String sav = String.format("SAV%03d", i + 1);
            ad.save(sav, id, "SAVINGS", "Main Branch", 1000 + i * 100, null, null);
            td.record(sav, "DEPOSIT", 1000 + i * 100, "Opening deposit");
            if (i % 2 == 0) {
                String inv = String.format("INV%03d", i + 1);
                ad.save(inv, id, "INVESTMENT", "Main Branch", 500 + i * 50, null, null);
                td.record(inv, "DEPOSIT", 500 + i * 50, "Opening deposit");
            }
            if (i % 3 == 0) {
                String chq = String.format("CHQ%03d", i + 1);
                ad.save(chq, id, "CHEQUE", "Main Branch", 2500, "Sample Co", "Gaborone CBD");
                td.record(chq, "DEPOSIT", 2500, "Salary");
            }
        }
        System.out.println("Customers: " + cd.count() + ", Accounts: " + ad.count());
    }
}
