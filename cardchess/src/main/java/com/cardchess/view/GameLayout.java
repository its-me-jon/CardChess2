package com.cardchess.view;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;

public class GameLayout {

    private final Scene scene;

    public GameLayout() {

        BorderPane root = new BorderPane();
        root.setCenter(new Label("Card Chess"));

        scene = new Scene(root, 1000, 800);
    }

    public Scene getScene() {
        return scene;
    }
}