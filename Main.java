import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class Main extends Application {
    Stage window;
    Scene scene1, scene2, scene3, scene4, scene5;

    // Variables to hold data
    String userName = "", userAge = "", userAddress = "", userEmail = "";

    // CSS Constant Styles
    String BG_STYLE = "-fx-background-color: #2C3E50;";
    String LABEL_STYLE = "-fx-text-fill: #ECF0F1; -fx-font-size: 16px; -fx-font-weight: bold;";
    String INPUT_STYLE = "-fx-background-radius: 5; -fx-padding: 8; -fx-background-color: #34495E; -fx-text-fill: white;";
    String BUTTON_STYLE = "-fx-background-color: #3498DB; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 15; -fx-padding: 10 20;";
    String BACK_BUTTON_STYLE = "-fx-background-color: #95A5A6; -fx-text-fill: white; -fx-background-radius: 15;";

    @Override
    public void start(Stage primaryStage) {
        window = primaryStage;
        window.setTitle("Modern JavaFX Wizard");

        // --- SCENE 1 ---
        Label label1 = createStyledLabel("Step 1: Your Name");
        TextField t1 = createStyledField("Enter Name");
        Button next1 = createStyledButton("Next Step", BUTTON_STYLE);
        next1.setOnAction(e -> { userName = t1.getText(); window.setScene(scene2); });

        scene1 = new Scene(createLayout(label1, t1, next1), 400, 550);

        // --- SCENE 2 ---
        Label label2 = createStyledLabel("Step 2: Your Age");
        TextField t2 = createStyledField("Enter Age");
        Button back2 = createStyledButton("Back", BACK_BUTTON_STYLE);
        Button next2 = createStyledButton("Next Step", BUTTON_STYLE);

        back2.setOnAction(e -> window.setScene(scene1));
        next2.setOnAction(e -> { userAge = t2.getText(); window.setScene(scene3); });

        scene2 = new Scene(createLayout(label2, t2, next2, back2), 400, 550);

        // --- SCENE 3 ---
        Label label3 = createStyledLabel("Step 3: Location");
        TextField tCity = createStyledField("City");
        TextField tState = createStyledField("State");
        Button back3 = createStyledButton("Back", BACK_BUTTON_STYLE);
        Button next3 = createStyledButton("Next Step", BUTTON_STYLE);

        back3.setOnAction(e -> window.setScene(scene2));
        next3.setOnAction(e -> {
            userAddress = tCity.getText() + ", " + tState.getText();
            window.setScene(scene4);
        });

        scene3 = new Scene(createLayout(label3, tCity, tState, next3, back3), 400, 550);

        // --- SCENE 4 ---
        Label label4 = createStyledLabel("Step 4: Contact Info");
        TextField t8 = createStyledField("Email Address");
        Button next4 = createStyledButton("Complete Registration", "#27AE60"); // Green for Finish

        next4.setOnAction(e -> {
            userEmail = t8.getText();
            showFinalSummary();
            window.setScene(scene5);
        });

        scene4 = new Scene(createLayout(label4, t8, next4), 400, 550);

        window.setScene(scene1);
        window.show();
    }

    private void showFinalSummary() {
        Label header = createStyledLabel("Registration Summary");
        Label summary = new Label("Name: " + userName + "\nAge: " + userAge + 
                                 "\nLocation: " + userAddress + "\nEmail: " + userEmail);
        summary.setStyle("-fx-text-fill: #BDC3C7; -fx-font-size: 14px; -fx-border-color: #3498DB; -fx-padding: 20; -fx-border-radius: 10;");

        Button restart = createStyledButton("Restart", BUTTON_STYLE);
        restart.setOnAction(e -> window.setScene(scene1));

        scene5 = new Scene(createLayout(header, summary, restart), 400, 550);
    }

    // --- HELPER METHODS FOR CSS ---

    private VBox createLayout(javafx.scene.Node... nodes) {
        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));
        layout.setAlignment(Pos.CENTER);
        layout.setStyle(BG_STYLE); // Set the background color
        layout.getChildren().addAll(nodes);
        return layout;
    }

    private Label createStyledLabel(String text) {
        Label l = new Label(text);
        l.setStyle(LABEL_STYLE);
        return l;
    }

    private TextField createStyledField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setMaxWidth(280);
        tf.setStyle(INPUT_STYLE);
        return tf;
    }

    private Button createStyledButton(String text, String style) {
        Button b = new Button(text);
        // If 'style' is just a hex color, we build a style string around it
        if(style.startsWith("#")) {
            b.setStyle("-fx-background-color: " + style + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 15; -fx-padding: 10 20;");
        } else {
            b.setStyle(style);
        }
        return b;
    }

    public static void main(String[] args) {
        launch(args);
    }
}