import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.List;
public class AccountView {
    private final AccountController ctrl = new AccountController();
    private final Customer customer;
    private final ListView<String> list = new ListView<>();
    private final TextArea history = new TextArea();
    private final Label status = new Label();
    private List<String[]> rows;

    public AccountView(Customer customer) { this.customer = customer; }

    public void show(Stage stage) {
        history.setEditable(false);
        TextField amount = new TextField(); amount.setPromptText("Amount (BWP)");
        Button dep = new Button("Deposit"), wd = new Button("Withdraw"), out = new Button("Logout");
        dep.setOnAction(e -> act(amount, true));
        wd.setOnAction(e -> act(amount, false));
        out.setOnAction(e -> new LoginView().show(stage));
        list.getSelectionModel().selectedIndexProperty().addListener((o, a, b) -> showHistory());

        ComboBox<String> type = new ComboBox<>();
        type.getItems().addAll("SAVINGS", "INVESTMENT", "CHEQUE"); type.getSelectionModel().selectFirst();
        TextField init = new TextField(); init.setPromptText("Initial deposit");
        TextField emp = new TextField(); emp.setPromptText("Employer (cheque)");
        TextField empA = new TextField(); empA.setPromptText("Employer address (cheque)");
        Button open = new Button("Open account");
        open.setOnAction(e -> {
            try {
                double d = init.getText().isBlank() ? 0 : Double.parseDouble(init.getText());
                String err = ctrl.openAccount(customer, type.getValue(), d, emp.getText(), empA.getText());
                status.setText(err == null ? "Account opened." : err);
                refresh();
            } catch (NumberFormatException ex) { status.setText("Enter a valid amount."); }
        });

        VBox root = new VBox(8, new Label("Hello, " + customer.getFullName()), list,
            new HBox(8, amount, dep, wd), new Label("Transactions"), history,
            new Label("Open a new account"), new HBox(8, type, init), emp, empA, open, status, out);
        root.setPadding(new Insets(12));
        stage.setScene(new Scene(root, 460, 700));
        refresh();
    }

    private void act(TextField amount, boolean deposit) {
        int i = list.getSelectionModel().getSelectedIndex();
        if (i < 0) { status.setText("Select an account first."); return; }
        try {
            double d = Double.parseDouble(amount.getText());
            String no = rows.get(i)[0];
            String err = deposit ? ctrl.deposit(no, d) : ctrl.withdraw(no, d);
            status.setText(err == null ? "Done." : err);
            refresh(); list.getSelectionModel().select(i);
        } catch (NumberFormatException ex) { status.setText("Enter a valid amount."); }
    }

    private void refresh() {
        rows = ctrl.getAccounts(customer.getCustomerId());
        list.getItems().clear();
        for (String[] r : rows) list.getItems().add(r[2] + "  " + r[0] + "   BWP " + r[4]);
        history.clear();
    }

    private void showHistory() {
        int i = list.getSelectionModel().getSelectedIndex();
        if (i < 0 || i >= rows.size()) return;
        StringBuilder sb = new StringBuilder();
        for (String[] t : ctrl.getTransactions(rows.get(i)[0]))
            sb.append(t[3], 0, 16).append("  ").append(t[1]).append("  BWP ").append(t[2]).append('\n');
        history.setText(sb.toString());
    }
}
