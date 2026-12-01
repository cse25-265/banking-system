import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
public class LoginView {
    private final LoginController ctrl = new LoginController();

    public void show(Stage stage) {
        TextField email = new TextField(); email.setPromptText("Email");
        PasswordField pw = new PasswordField(); pw.setPromptText("Password");
        Label msg = new Label();
        Button login = new Button("Login");
        login.setOnAction(e -> {
            Customer c = ctrl.login(email.getText(), pw.getText());
            if (c == null) msg.setText("Invalid email or password.");
            else new AccountView(c).show(stage);
        });
        VBox loginBox = new VBox(10, new Label("Welcome back"), email, pw, login, msg);
        loginBox.setPadding(new Insets(15));

        TextField f = new TextField(), s = new TextField(), a = new TextField(), em = new TextField();
        f.setPromptText("First name"); s.setPromptText("Surname"); a.setPromptText("Address"); em.setPromptText("Email");
        PasswordField rp = new PasswordField(); rp.setPromptText("Password (min 6)");
        Label rmsg = new Label();
        Button reg = new Button("Register");
        reg.setOnAction(e -> {
            String err = ctrl.register(f.getText(), s.getText(), a.getText(), em.getText(), rp.getText());
            rmsg.setText(err == null ? "Registered! Go to the Login tab." : err);
        });
        VBox regBox = new VBox(10, f, s, a, em, rp, reg, rmsg);
        regBox.setPadding(new Insets(15));

        TabPane tabs = new TabPane(new Tab("Login", loginBox), new Tab("Register", regBox));
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        stage.setTitle("Banking System");
        stage.setScene(new Scene(tabs, 380, 430));
        stage.show();
    }
}
