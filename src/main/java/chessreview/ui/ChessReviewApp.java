package chessreview.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ChessReviewApp extends Application {

    @Override
    public void start(Stage stage) {
        var root = new StackPane(new Label("chess-review"));
        stage.setTitle("chess-review");
        stage.setScene(new Scene(root, 1000, 700));
        stage.show();
    }
}
