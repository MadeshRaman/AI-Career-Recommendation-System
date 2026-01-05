import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class StudentMenuPage {

    public static Scene getScene(ScreenManager manager, String studentName) {

        Label title = new Label("Student Dashboard");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        Label welcome = new Label("Welcome, " + studentName);
        welcome.setStyle("-fx-font-size: 16px;");

        Button startQuiz = new Button("Start Career Quiz");
        Button viewHistory = new Button("View Assessment History");
        Button logout = new Button("Logout");

        startQuiz.setPrefWidth(260);
        viewHistory.setPrefWidth(260);
        logout.setPrefWidth(260);

        startQuiz.setOnAction(e ->
                manager.show(QuizPage.getScene(manager, studentName))
        );

        viewHistory.setOnAction(e ->
                manager.show(HistoryPage.getScene(manager, studentName))
        );

        logout.setOnAction(e ->
                manager.show(LoginPage.getScene(manager))
        );

        VBox layout = new VBox(20,
                title,
                welcome,
                startQuiz,
                viewHistory,
                logout
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));

        return new Scene(layout, 500, 400);
    }
}
