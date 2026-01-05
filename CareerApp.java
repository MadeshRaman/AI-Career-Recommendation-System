import javafx.application.Application;
import javafx.stage.Stage;

public class CareerApp extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("AI Career Recommendation System");

        ScreenManager manager = new ScreenManager(stage);
        manager.show(LoginPage.getScene(manager));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
