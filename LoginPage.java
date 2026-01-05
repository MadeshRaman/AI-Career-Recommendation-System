import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class LoginPage {

    public static Scene getScene(ScreenManager manager) {

        Label title = new Label("Student Login");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        TextField username = new TextField();
        username.setPromptText("Enter your name");

        PasswordField password = new PasswordField();
        password.setPromptText("Enter any password");

        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-font-size: 16px; -fx-padding: 10px 20px;");

        loginBtn.setOnAction(e -> {
            String name = username.getText();
            if (name == null || name.trim().isEmpty()) {
                title.setText("Student Login (Please enter your name)");
            } else {
                manager.show(StudentMenuPage.getScene(manager, name));
            }
        });

        VBox root = new VBox(15, title, username, password, loginBtn);
        root.setPadding(new Insets(20));

        return new Scene(root, 600, 400);
    }
}
