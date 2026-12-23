package com.cardchess.view;

import com.cardchess.controller.GameStartupCoordinator;
import com.cardchess.model.Board;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;

public class GameLayout {

    private final Scene scene;

    public GameLayout(BoardView boardView) {

        BorderPane root = new BorderPane();
        root.setTop(new Label("Card Chess"));
        root.setCenter(boardView);
        root.setBottom(new Label("Player Area"));

        scene = new Scene(root, 1000, 800);
    }

    public Scene getScene() {
        return scene;
    }
}