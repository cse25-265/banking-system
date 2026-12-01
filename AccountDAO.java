import java.sql.*;
import java.util.*;

/** Row layout: {accountNumber, customerId, type, branch, balance, employer, employerAddress} */
public class AccountDAO {

    public void save(String accNo, String customerId, String type, String branch,
                     double balance, String employer, String empAddress) {
        String sql = "INSERT INTO accounts(account_number,customer_id,type,branch,balance,employer,employer_address) VALUES(?,?,?,?,?,?,?)";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, accNo); p.setString(2, customerId); p.setString(3, type); p.setString(4, branch);
            p.setDouble(5, balance); p.setString(6, employer); p.setString(7, empAddress);
            p.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public String[] find(String accNo) {
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement p = c.prepareStatement("SELECT * FROM accounts WHERE account_number=?")) {
            p.setString(1, accNo);
            try (ResultSet r = p.executeQuery()) { return r.next() ? row(r) : null; }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public List<String[]> findByCustomer(String customerId) {
        List<String[]> out = new ArrayList<>();
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement p = c.prepareStatement("SELECT * FROM accounts WHERE customer_id=? ORDER BY account_number")) {
            p.setString(1, customerId);
            try (ResultSet r = p.executeQuery()) { while (r.next()) out.add(row(r)); }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return out;
    }

    public boolean updateBalance(String accNo, double balance) {
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement p = c.prepareStatement("UPDATE accounts SET balance=? WHERE account_number=?")) {
            p.setDouble(1, balance); p.setString(2, accNo);
            return p.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public boolean delete(String accNo) {
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement p = c.prepareStatement("DELETE FROM accounts WHERE account_number=?")) {
            p.setString(1, accNo);
            return p.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public int count() {
        try (Connection c = DatabaseManager.getConnection(); Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT COUNT(*) FROM accounts")) {
            r.next(); return r.getInt(1);
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    private String[] row(ResultSet r) throws SQLException {
        return new String[]{ r.getString("account_number"), r.getString("customer_id"), r.getString("type"),
            r.getString("branch"), r.getBigDecimal("balance").toPlainString(),
            r.getString("employer"), r.getString("employer_address") };
    }
}
