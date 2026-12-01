package chessreview.ui;

import javafx.application.Application;

/**
 * Entry point separat de {@link ChessReviewApp}: o clasă main care NU extinde
 * {@code Application} permite rularea din classpath (fat jar, jpackage) fără
 * ca JavaFX să fie pe module path.
 */
public final class Launcher {
    private Launcher() {}

    public static void main(String[] args) {
        Application.launch(ChessReviewApp.class, args);
    }
}
