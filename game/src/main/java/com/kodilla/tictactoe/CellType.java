package com.kodilla.tictactoe;

import javafx.scene.image.Image;

public enum CellType {

    X('X', ImageAlbum.X),
    O('O', ImageAlbum.O),
    EMPTY(' ', ImageAlbum.EMPTY);

    private final char symbol;
    private final ImageAlbum image;

    CellType(char symbol, ImageAlbum image) {
        this.symbol = symbol;
        this.image = image;
    }

    public char getSymbol() {
        return symbol;
    }

    public Image getImage() {
        return this.image.getImage();
    }
}
