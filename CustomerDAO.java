import java.sql.*;

public class CustomerDAO {

    public void save(String id, String first, String surname, String address, String email, String password) {
        String sql = "INSERT INTO customers(customer_id,first_name,surname,address,email,password) VALUES(?,?,?,?,?,?)";
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, id); p.setString(2, first); p.setString(3, surname);
            p.setString(4, address); p.setString(5, email); p.setString(6, password);
            p.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public Customer findByEmail(String email) { return find("SELECT * FROM customers WHERE LOWER(email)=LOWER(?)", email); }
    public Customer findById(String id)       { return find("SELECT * FROM customers WHERE customer_id=?", id); }

    private Customer find(String sql, String param) {
        try (Connection c = DatabaseManager.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, param);
            try (ResultSet r = p.executeQuery()) {
                if (!r.next()) return null;
                return new Customer(r.getString("customer_id"), r.getString("first_name"), r.getString("surname"),
                    r.getString("address"), r.getString("email"), r.getString("password"));
            }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public boolean update(String id, String first, String surname, String address) {
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement p = c.prepareStatement("UPDATE customers SET first_name=?, surname=?, address=? WHERE customer_id=?")) {
            p.setString(1, first); p.setString(2, surname); p.setString(3, address); p.setString(4, id);
            return p.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public boolean delete(String id) {
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement p = c.prepareStatement("DELETE FROM customers WHERE customer_id=?")) {
            p.setString(1, id);
            return p.executeUpdate() > 0;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public int count() {
        try (Connection c = DatabaseManager.getConnection(); Statement s = c.createStatement();
             ResultSet r = s.executeQuery("SELECT COUNT(*) FROM customers")) {
            r.next(); return r.getInt(1);
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}
