package com.kodilla.tictactoe;

import javafx.geometry.Pos;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.geometry.Insets;

public class Cell {

    private StackPane root;
    private ImageView background;
    private final int row;
    private final int col;
    private CellType cellType;
    private char symbol;
    private final boolean isConsoleGame;

    public Cell(int row, int col, CellType cellType) {
        this.root = new StackPane();
        this.cellType = cellType;
        this.background = new ImageView(this.cellType.getImage());
        this.row = row;
        this.col = col;
        this.isConsoleGame = false;
        root.getChildren().add(background);
        Text text = new Text("Row: " + row + " Col: " + col);
        StackPane.setAlignment(text, Pos.TOP_LEFT);
        StackPane.setMargin(text, new Insets(1, 0, 0, 15));
        root.getChildren().add(text);
    }

    public Cell(int row, int col, boolean isConsoleGame){
        this.row = row;
        this.col = col;
        this.symbol = ' ';
        this.isConsoleGame = isConsoleGame;
    }

    public char getSymbol() {
        return symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public StackPane getPane() {
        return root;
    }

    public void updatePane(){
        this.background.setImage(cellType.getImage());
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public CellType getCellType() {
        return cellType;
    }

    public void setCellType(CellType cellType) {
        this.cellType = cellType;
        this.updatePane();
    }

    public StackPane getRoot() {
        return root;
    }
}
