package com.kodilla.tictactoe;

import javafx.application.Application;
import javafx.stage.Stage;


public class TicTacToe extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        AppDashboard appDashboard = new AppDashboard();

        primaryStage.setTitle("TicTacToe");
        primaryStage.setScene(appDashboard.getScene());
        primaryStage.show();

    }
}
