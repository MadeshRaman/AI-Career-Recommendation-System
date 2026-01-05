import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;

import java.time.LocalDate;

public class ResultPage {

    public static Scene getScene(ScreenManager manager, String studentName,
                                 int tech, int creative, int social, int analytic) {

        Label heading = new Label("AI Career Recommendation");
        heading.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        Label user = new Label("Student: " + studentName);

        RecommendationEngine.CareerResult[] results =
                RecommendationEngine.getTopCareers(tech, creative, social, analytic);

        RecommendationEngine.CareerResult best = results[0];

        // ✅ SAVE HISTORY HERE (THE MISSING STEP)
        String today = LocalDate.now().toString();
        String careers =
                "1. " + results[0].name + ", " +
                "2. " + results[1].name + ", " +
                "3. " + results[2].name;

        DatabaseManager.saveHistory(studentName, today, careers);

        Label careerTitle = new Label("Recommended Career:");
        careerTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label careerName = new Label(best.name);
        careerName.setStyle("-fx-font-size: 22px;");

        Label explanation = new Label("Why this suits you:\n" + best.reason);
        explanation.setWrapText(true);

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("Tech", tech));
        series.getData().add(new XYChart.Data<>("Creative", creative));
        series.getData().add(new XYChart.Data<>("Social", social));
        series.getData().add(new XYChart.Data<>("Analytical", analytic));

        chart.getData().add(series);

        Button back = new Button("Back to Menu");
        back.setOnAction(e ->
                manager.show(StudentMenuPage.getScene(manager, studentName))
        );

        VBox content = new VBox(20,
                heading,
                user,
                careerTitle,
                careerName,
                explanation,
                chart,
                back
        );
        content.setPadding(new Insets(20));

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);

        return new Scene(scroll, 1000, 700);
    }
}
