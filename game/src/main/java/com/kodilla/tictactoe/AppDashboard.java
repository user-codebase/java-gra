package com.kodilla.tictactoe;

import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;

public class AppDashboard {

    private BorderPane applicationLayout;
    private UserNavigation userNavigation;
    private GameBoard gameBoard;
    private Scene scene;
    private GameEngine gameEngine;

    public AppDashboard() {
        this.applicationLayout = new BorderPane();
        this.gameBoard = new GameBoard(0, false);
        this.gameEngine = new GameEngine(this.gameBoard);
        this.userNavigation = new UserNavigation(this.gameEngine, this);
        this.scene = new Scene(applicationLayout, 1150, 700, Color.BLACK);
        this.createLayout();
    }

    public void updateScreen(int boardDimension) {
        this.gameBoard = new GameBoard(boardDimension, false);
        this.gameEngine = new GameEngine(this.gameBoard);
        this.userNavigation.setGameEngine(this.gameEngine);
        this.applicationLayout.setCenter(this.gameBoard.getGrid());
        this.userNavigation.addListenersToCells();
    }

    public AppDashboard(int boardDimension, boolean isConsoleGame){
        this.gameBoard = new GameBoard(boardDimension, true);
        this.gameEngine = new GameEngine(this.gameBoard, true);
    }

    private void createLayout(){
        this.applicationLayout.setTop(userNavigation.getVBox());
        this.applicationLayout.setCenter(this.gameBoard.getGrid());
    }

    public Scene getScene() {
        return scene;
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

}
