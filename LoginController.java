public class LoginController {
    private final CustomerDAO customers = new CustomerDAO();

    /** Returns the Customer if credentials are valid, otherwise null. */
    public Customer login(String email, String password) {
        if (email == null || email.isBlank() || password == null) return null;
        Customer c = customers.findByEmail(email.trim());
        return (c != null && c.checkPassword(password)) ? c : null;
    }

    /** Returns null on success, or an error message. */
    public String register(String first, String surname, String address, String email, String password) {
        if (first.isBlank() || surname.isBlank() || email.isBlank() || password.isBlank())
            return "First name, surname, email and password are required.";
        if (!email.contains("@")) return "Enter a valid email address.";
        if (password.length() < 6) return "Password must be at least 6 characters.";
        if (customers.findByEmail(email.trim()) != null) return "That email is already registered.";
        String id = "C" + (System.currentTimeMillis() % 1000000);
        customers.save(id, first.trim(), surname.trim(), address.trim(), email.trim(), password);
        return null;
    }
}
