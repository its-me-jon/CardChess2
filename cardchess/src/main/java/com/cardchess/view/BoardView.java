package com.cardchess.view;

import com.cardchess.model.Board;

import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class BoardView extends GridPane {

    private final Board board;
    private GridPane boardView;
    
    public BoardView(Board board) {

        this.board = board;

        boardView = new GridPane();

        for (int row = 0; row < board.getRows(); row++) {
            for (int col = 0; col < board.getColumns(); col++) {

                Button button = new Button();

                button.setPrefSize(60, 60);

                boardView.add(button, col, row);
            }
        }
    }
}
