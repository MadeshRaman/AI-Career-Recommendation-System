import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

import java.util.List;

public class HistoryPage {

    public static Scene getScene(ScreenManager manager, String username) {

        Label title = new Label("Your Previous Career Assessments");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        VBox historyBox = new VBox(15);
        historyBox.setPadding(new Insets(20));

        List<String> history = DatabaseManager.getHistory(username);

        if (history.isEmpty()) {
            Label empty = new Label("No previous assessments found");
            empty.setStyle("-fx-font-size: 14px;");
            historyBox.getChildren().add(empty);
        } else {
            for (String record : history) {
                Label card = new Label(record);
                card.setWrapText(true);
                card.setStyle("""
                    -fx-border-color: #cccccc;
                    -fx-padding: 15;
                    -fx-font-size: 14px;
                    -fx-background-radius: 6;
                """);
                historyBox.getChildren().add(card);
            }
        }

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e ->
                manager.show(StudentMenuPage.getScene(manager, username))
        );

        VBox root = new VBox(20, title, historyBox, backBtn);
        root.setPadding(new Insets(20));

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);

        return new Scene(scrollPane, 1000, 700);
    }
}
