package com.cardchess;

import com.cardchess.controller.GameStartupCoordinator;
import com.cardchess.view.GameLayout;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        GameStartupCoordinator.initializeGame(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}