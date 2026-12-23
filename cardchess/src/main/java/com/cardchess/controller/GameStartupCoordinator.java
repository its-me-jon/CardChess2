package com.cardchess.controller;

import com.cardchess.model.Board;
import com.cardchess.view.BoardView;
import com.cardchess.view.GameLayout;

import javafx.stage.Stage;

public class GameStartupCoordinator {

    private static final int BOARD_SIZE = 9;

    public static void initializeGame(Stage stage) {
        
        Board board = new Board(BOARD_SIZE, BOARD_SIZE);
        BoardView boardView = new BoardView(board);

        GameLayout gameLayout = new GameLayout(boardView);

        stage.setTitle("Card Chess");
        stage.setScene(gameLayout.getScene());
        stage.show();
    }
}