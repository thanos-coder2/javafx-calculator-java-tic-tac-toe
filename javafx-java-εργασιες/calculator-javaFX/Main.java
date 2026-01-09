import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    // πεδίο εμφάνισης αποτελέσματος
    private TextField display = new TextField();

    // μεταβλητές για πράξεις
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    @Override
    public void start(Stage stage) {

        // display για εμφανιση
        display.setEditable(false);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setPrefHeight(70);
        display.getStyleClass().add("display");

        // gridpane για τα κουμπιά
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        // δημιουργία κουμπιών
        String[][] buttons = {
                {"7", "8", "9", "/"},
                {"4", "5", "6", "*"},
                {"1", "2", "3", "-"},
                {"0", ".", "=", "+"}
        };

        for (int row = 0; row < buttons.length; row++) {
            for (int col = 0; col < buttons[row].length; col++) {
                String text = buttons[row][col];
                Button btn = createButton(text);
                grid.add(btn, col, row);
            }
        }

        // κουμπί clear
        Button clearBtn = new Button("C");
        clearBtn.setPrefSize(260, 50);
        clearBtn.getStyleClass().add("clear-button");
        clearBtn.setOnAction(e -> clear());

        // layout
        VBox root = new VBox(15, display, grid, clearBtn);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 400, 520);
        scene.getStylesheets().add("style.css");

        stage.setTitle("Calculator JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    // δημιουργία κουμπιού
    private Button createButton(String text) {
        Button btn = new Button(text);
        btn.setPrefSize(60, 60);

        if ("+-*/=".contains(text)) {
            btn.getStyleClass().add("operator-button");
        } else {
            btn.getStyleClass().add("number-button");
        }

        btn.setOnAction(e -> handleInput(text));
        return btn;
    }

    // διαχείριση εισόδου
    private void handleInput(String value) {

        if ("+-*/".contains(value)) {
            firstNumber = Double.parseDouble(display.getText());
            operator = value;
            startNewNumber = true;

        } else if ("=".equals(value)) {
            double secondNumber = Double.parseDouble(display.getText());
            double result = calculate(firstNumber, secondNumber, operator);
            display.setText(String.valueOf(result));
            startNewNumber = true;

        } else {
            if (startNewNumber) {
                display.clear();
                startNewNumber = false;
            }
            display.appendText(value);
        }
    }

    // υπολογισμοί
    private double calculate(double a, double b, String op) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> b != 0 ? a / b : 0;
            default -> 0;
        };
    }

    // καθαρισμός
    private void clear() {
        display.clear();
        firstNumber = 0;
        operator = "";
        startNewNumber = true;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
