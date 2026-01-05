import javafx.scene.Scene;
import javafx.stage.Stage;

public class ScreenManager {

    private Stage stage;

    public ScreenManager(Stage stage) {
        this.stage = stage;
    }

    public void show(Scene scene) {
        stage.setScene(scene);
        stage.show();
    }
}
