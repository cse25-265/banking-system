import java.util.ArrayList;
import java.util.List;

public class Customer {
   
    private String customerId;
    private String firstName;
    private String surname;
    private String address;
    private String email;
    private String password;
    private List<Account> accounts = new ArrayList<>();

    public Customer(String customerId, String firstName, String surname,
                    String address, String email, String password) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.surname = surname;
        this.address = address;
        this.email = email;
        this.password = password;
    }
    public String getFullName() {
        return firstName + " " + surname;
    }
    public void addAccount(Account account) {
        accounts.add(account);
    }
    public List<Account> getAccounts() {
        return accounts;
    }
    public String getCustomerId() { return customerId; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }

    public boolean checkPassword(String attempt) {
        return password.equals(attempt);
    }
}
