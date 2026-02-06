package com.kodilla.tictactoe;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;

public class GameBoard {

    private GridPane grid;
    private final int boardDimension;
    private final int winScore;
    private ImageAlbum imageAlbum;
    private Cell[][] cells;

    public GameBoard(int boardDimension) {
        this.boardDimension = boardDimension;
        if (boardDimension == 10) {
            this.winScore = 5;
        }else{
            this.winScore = 3;
        }
    }

    public GameBoard(int boardDimension, boolean isConsoleGame) {
        this(boardDimension);
        if (isConsoleGame){
            this.generateConsoleBoard();
        }else{
            this.grid = new GridPane();
            this.imageAlbum = ImageAlbum.BACKGROUND;
            this.adjustGrid();
            this.generateBoard();
        }
    }

    public int getWinScore() {
        return winScore;
    }

    private void adjustGrid() {
        BackgroundSize backgroundSize = new BackgroundSize(100, 100, true, true, true, false);
        BackgroundImage backgroundImage = new BackgroundImage(this.imageAlbum.getImage(), BackgroundRepeat.REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, backgroundSize);
        Background background = new Background(backgroundImage);
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(11.5, 12.5, 13.5, 14.5));
        grid.setHgap(5.5);
        grid.setVgap(5.5);
        grid.setBackground(background);
    }

    private void generateBoard(){
        this.cells = new Cell[this.boardDimension][this.boardDimension];
        for (int row = 0; row < this.boardDimension; row++) {
            for (int col = 0; col < this.boardDimension; col++) {
                cells[row][col] = new Cell(row ,col, CellType.EMPTY);
                this.grid.add(cells[row][col].getPane(), col, row);
            }
        }
    }

    public void generateConsoleBoard(){
        this.cells = new Cell[this.boardDimension][this.boardDimension];
        for (int row = 0; row < this.boardDimension; row++) {
            for (int col = 0; col < this.boardDimension; col++) {
                cells[row][col] = new Cell(row ,col, true);
            }
        }
    }

    public Cell[][] getCells() {
        return cells;
    }

    public int getBoardDimension() {
        return boardDimension;
    }

    public GridPane getGrid() {
        return grid;
    }
}
