package com.cardchess;

import com.cardchess.view.GameLayout;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        stage.setTitle("Card Chess");
        stage.setScene(new GameLayout().getScene());
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}