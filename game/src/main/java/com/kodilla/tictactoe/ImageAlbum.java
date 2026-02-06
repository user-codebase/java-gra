package com.kodilla.tictactoe;

import javafx.scene.image.Image;

public enum ImageAlbum {

    X("x.jpg"),
    O("o.jpg"),
    EMPTY("question.jpg"),
    BACKGROUND("background.jpg");

    private final Image image;

    ImageAlbum(String fileName) {
        String imgPath = "file:src/main/resources/" + fileName;
        this.image = new Image(imgPath,75, 85, true, true);
    }

    public Image getImage() {
        return image;
    }


}
