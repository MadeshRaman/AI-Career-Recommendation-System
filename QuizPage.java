import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class QuizPage {

    private static int currentQuestion = 0;

    public static int techScore = 0;
    public static int creativeScore = 0;
    public static int socialScore = 0;
    public static int analyticScore = 0;

    private static final String[] questions = {
            "Q1: Which activity do you enjoy the most?",
            "Q2: What type of problem do you like solving?",
            "Q3: What kind of work environment do you prefer?",
            "Q4: What describes you best?",
            "Q5: Which task would you pick in a group project?"
    };

    private static final String[][] options = {
            {"Writing programs or automating tasks", "Designing posters / UI screens", "Helping or guiding others"},
            {"Debugging code / logic", "Creating new ideas / designs", "Understanding people and their needs"},
            {"Quiet place with my laptop", "Creative studio with colors & boards", "Interactive place with many people"},
            {"Logical and detail-oriented", "Imaginative and artistic", "Good listener and communicator"},
            {"Code and integrate the system", "Design slides, posters or UI", "Coordinate team and present"}
    };

    private static final int[][] optionToScoreIndex = {
            {0, 1, 2},
            {0, 1, 2},
            {0, 1, 2},
            {0, 1, 2},
            {0, 1, 2}
    };

    public static Scene getScene(ScreenManager manager, String studentName) {

        currentQuestion = 0;
        techScore = 0;
        creativeScore = 0;
        socialScore = 0;
        analyticScore = 0;

        Label heading = new Label("Career Quiz");
        heading.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label nameLabel = new Label("Student: " + studentName);
        nameLabel.setStyle("-fx-font-size: 14px;");

        Label questionLabel = new Label();
        questionLabel.setStyle("-fx-font-size: 18px; -fx-wrap-text: true;");

        Button option1 = new Button();
        Button option2 = new Button();
        Button option3 = new Button();

        option1.setStyle("-fx-font-size: 14px; -fx-padding: 8px 16px;");
        option2.setStyle("-fx-font-size: 14px; -fx-padding: 8px 16px;");
        option3.setStyle("-fx-font-size: 14px; -fx-padding: 8px 16px;");

        loadQuestion(questionLabel, option1, option2, option3);

        option1.setOnAction(e -> {
            addScore(optionToScoreIndex[currentQuestion][0]);
            nextQuestionOrFinish(manager, studentName, questionLabel, option1, option2, option3);
        });

        option2.setOnAction(e -> {
            addScore(optionToScoreIndex[currentQuestion][1]);
            nextQuestionOrFinish(manager, studentName, questionLabel, option1, option2, option3);
        });

        option3.setOnAction(e -> {
            addScore(optionToScoreIndex[currentQuestion][2]);
            nextQuestionOrFinish(manager, studentName, questionLabel, option1, option2, option3);
        });

        VBox root = new VBox(15, heading, nameLabel, questionLabel, option1, option2, option3);
        root.setAlignment(Pos.TOP_LEFT);
        root.setPadding(new Insets(20));

        return new Scene(root, 650, 400);
    }

    private static void loadQuestion(Label questionLabel, Button option1, Button option2, Button option3) {
        questionLabel.setText(questions[currentQuestion]);
        option1.setText(options[currentQuestion][0]);
        option2.setText(options[currentQuestion][1]);
        option3.setText(options[currentQuestion][2]);
    }

    private static void addScore(int which) {
        switch (which) {
            case 0:
                techScore += 2;
                analyticScore += 1;
                break;
            case 1:
                creativeScore += 2;
                break;
            case 2:
                socialScore += 2;
                break;
        }
    }

    private static void nextQuestionOrFinish(
            ScreenManager manager,
            String studentName,
            Label questionLabel,
            Button option1,
            Button option2,
            Button option3
    ) {

        currentQuestion++;

        if (currentQuestion < questions.length) {
            loadQuestion(questionLabel, option1, option2, option3);
        } else {
            manager.show(ResultPage.getScene(manager, studentName, techScore, creativeScore, socialScore, analyticScore));

        }
    }
}
