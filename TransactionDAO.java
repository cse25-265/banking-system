import java.sql.*;
import java.util.*;

/** Row layout: {txnId, type, amount, date, note} */
public class TransactionDAO {

    public void record(String accNo, String type, double amount, String note) {
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement p = c.prepareStatement("INSERT INTO transactions(account_number,type,amount,note) VALUES(?,?,?,?)")) {
            p.setString(1, accNo); p.setString(2, type); p.setDouble(3, amount); p.setString(4, note);
            p.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public List<String[]> findByAccount(String accNo) {
        List<String[]> out = new ArrayList<>();
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement p = c.prepareStatement("SELECT * FROM transactions WHERE account_number=? ORDER BY txn_id")) {
            p.setString(1, accNo);
            try (ResultSet r = p.executeQuery()) {
                while (r.next()) out.add(new String[]{ String.valueOf(r.getInt("txn_id")), r.getString("type"),
                    r.getBigDecimal("amount").toPlainString(), r.getTimestamp("txn_date").toString(), r.getString("note") });
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
        return out;
    }
}
