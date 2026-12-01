import java.sql.*;

public class DatabaseManager {
    private static final String URL = "jdbc:h2:./bankdb;AUTO_SERVER=TRUE";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, "sa", "");
    }

    public static void init() {
        try (Connection c = getConnection(); Statement s = c.createStatement()) {
            s.execute("CREATE TABLE IF NOT EXISTS customers (" +
                "customer_id VARCHAR(20) PRIMARY KEY," +
                "first_name VARCHAR(50) NOT NULL," +
                "surname VARCHAR(50) NOT NULL," +
                "address VARCHAR(100)," +
                "email VARCHAR(80) NOT NULL UNIQUE," +
                "password VARCHAR(50) NOT NULL)");
            s.execute("CREATE TABLE IF NOT EXISTS accounts (" +
                "account_number VARCHAR(20) PRIMARY KEY," +
                "customer_id VARCHAR(20) NOT NULL," +
                "type VARCHAR(15) NOT NULL," +
                "branch VARCHAR(50)," +
                "balance DECIMAL(15,2) NOT NULL DEFAULT 0," +
                "employer VARCHAR(80)," +
                "employer_address VARCHAR(100)," +
                "FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE)");
            s.execute("CREATE TABLE IF NOT EXISTS transactions (" +
                "txn_id INT AUTO_INCREMENT PRIMARY KEY," +
                "account_number VARCHAR(20) NOT NULL," +
                "type VARCHAR(15) NOT NULL," +
                "amount DECIMAL(15,2) NOT NULL," +
                "note VARCHAR(100)," +
                "txn_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (account_number) REFERENCES accounts(account_number) ON DELETE CASCADE)");
        } catch (SQLException e) {
            throw new RuntimeException("DB init failed: " + e.getMessage(), e);
        }
    }
}
