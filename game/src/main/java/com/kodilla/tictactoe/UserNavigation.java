package com.kodilla.tictactoe;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Duration;
import java.util.List;
import java.util.Random;

public class UserNavigation {

    private final VBox vBox;
    private final Label message;
    private GameType gameType;
    private GameEngine gameEngine;
    private final AppDashboard appDashboard;

    public UserNavigation(GameEngine gameEngine, AppDashboard appDashboard) {
        this.vBox = new VBox(10);
        this.vBox.setAlignment(Pos.CENTER);
        this.appDashboard = appDashboard;
        this.message = new Label(StringBank.WELCOME_TEXT.getValue());
        this.gameEngine = gameEngine;
        this.askForBoardDimension();
        this.addListenersToCells();
    }

    private void askForBoardDimension(){
        HBox hBox = new HBox(10);
        hBox.setAlignment(Pos.CENTER);
        hBox.setMinSize(50, 50);

        Button threeXThree = new Button(StringBank.BOARD_3x3.getValue());
        Button tenXTen = new Button(StringBank.BOARD_10x10.getValue());
        hBox.getChildren().addAll(threeXThree, tenXTen);

        message.setText(StringBank.SELECT_BOARD_SIZE.getValue());
        message.setAlignment(Pos.CENTER);
        message.setMinSize(50, 50);
        message.setFont(Font.font(15));

        threeXThree.setOnAction(e -> {
            vBox.getChildren().remove(hBox);
            appDashboard.updateScreen(3);

            this.prepareStartScreen();
        });

        tenXTen.setOnAction(e -> {
            vBox.getChildren().remove(hBox);
            appDashboard.updateScreen(10);
            this.prepareStartScreen();
        });

        vBox.getChildren().clear();
        vBox.getChildren().addAll(message, hBox);
    }

    private void prepareStartScreen(){

        HBox hBox = new HBox(10);
        hBox.setAlignment(Pos.CENTER);

        Button playerVsPlayer = new Button(StringBank.USERvsUSER.getValue());
        Button playerVsComputer = new Button(StringBank.USERvsCOMPUTER.getValue());
        hBox.getChildren().addAll(playerVsPlayer,playerVsComputer);
        vBox.getChildren().add(hBox);

        playerVsPlayer.setOnAction(e -> {
            this.gameType = GameType.USERvsUSER;
            vBox.getChildren().remove(hBox);
            displayInputs();
            gameEngine.verifyPlayers(GameType.USERvsUSER);
        });
        playerVsComputer.setOnAction(e -> {
            this.gameType = GameType.USERvsCOMPUTER;
            vBox.getChildren().remove(hBox);
            displayInputs();
            gameEngine.verifyPlayers(GameType.USERvsCOMPUTER);
        });
    }

    public void addListenersToCells() {
        for (int i = 0; i < this.gameEngine.getGameBoard().getBoardDimension(); i++) {
            for (int j = 0; j < this.gameEngine.getGameBoard().getBoardDimension(); j++) {
                int row = i;
                int col = j;

                gameEngine.getGameBoard()
                        .getCells()[row][col]
                        .getRoot()
                        .setOnMouseClicked(e -> {
                            Label resultLabel = new Label();
                            processInput(row, col, resultLabel);
                        });
            }
        }
    }

    public void displayInputs(){
        updateMessage("Player 1");

        Label rowLabel = new Label("Row:");
        TextField rowField = new TextField();
        rowField.setPromptText("Enter number of row");
        rowField.setMaxWidth(200);
        HBox rowBox = new HBox(10);
        rowBox.getChildren().addAll(rowLabel, rowField);
        rowBox.setAlignment(Pos.CENTER);

        Label colLabel = new Label("Column:");
        TextField colField = new TextField();
        colField.setPromptText("Enter number of column");
        HBox colBox = new HBox(10);
        colBox.getChildren().addAll(colLabel, colField);
        colBox.setAlignment(Pos.CENTER);

        Button submitButton = new Button("Submit");
        Label resultLabel = new Label();
        submitButton.setOnAction(e ->
        {
            int row, col;
            row = convertTextFieldToInt(rowField);
            col = convertTextFieldToInt(colField);
            processInput(row, col, resultLabel);
        });
        rowField.setOnAction(e ->
        {
            int row, col;
            row = convertTextFieldToInt(rowField);
            col = convertTextFieldToInt(colField);
            processInput(row, col, resultLabel);
        });
        colField.setOnAction(e ->
        {
            int row, col;
            row = convertTextFieldToInt(rowField);
            col = convertTextFieldToInt(colField);
            processInput(row, col, resultLabel);
        });

        this.vBox.getChildren().addAll(rowBox,colBox, submitButton, resultLabel);
    }

    private int convertTextFieldToInt(TextField textField) {
        int number;

        try {
            number = Integer.parseInt(textField.getText());
        } catch (NumberFormatException ex) {
            return -1;
        }
        return number;
    }


    private void processInput(int row, int col, Label resultLabel) {

            if (!this.gameEngine.isValidChoice(row, col)) {
                resultLabel.setText(StringBank.INVALID_INPUT.getValue());
                return;
            }

            if (!this.gameEngine.isEmptyCell(row, col)) {
                resultLabel.setText(StringBank.NOT_EMPTY_CELL.getValue());
                return;
            }

            this.gameEngine.setCell(row, col);
            resultLabel.setText("Row: " + row + ", Column: " + col);

            this.message.setText(this.gameEngine.getMatchResult());

            if (this.gameEngine.getMatchResult().equals("Keep playing!")){
                this.gameEngine.switchPlayer();
                updateMessage(this.gameEngine.getCurrentPlayerName());



                if (this.gameType == GameType.USERvsCOMPUTER &&
                        this.gameEngine.getCurrentPlayerType() == PlayerType.COMPUTER) {

                    List<Cell> listWithEmptyCells = this.gameEngine.getEmptyCells();

                    if (!listWithEmptyCells.isEmpty()) {
                        Random random = new Random();
                        int randomIndex = random.nextInt(listWithEmptyCells.size());
                        Cell randomCell = listWithEmptyCells.get(randomIndex);

                        PauseTransition pause = new PauseTransition(Duration.seconds(1));
                        pause.setOnFinished(e -> {
                            processInput(randomCell.getRow(), randomCell.getCol(), new Label());
                        });
                        pause.play();
                    }
                }
            } else {
                this.gameEngine.updateResults();
                this.vBox.getChildren().clear();
                this.vBox.getChildren().add(new Label(this.gameEngine.getMatchResult()));

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("The End!");
                alert.setHeaderText(null);
                String stringBoxContent = "Winner: " + this.gameEngine.getMatchResult() + "\n";
                if (!this.gameEngine.getResults().isEmpty()) {
                    stringBoxContent += this.gameEngine.getResults();
                }
                alert.setContentText(stringBoxContent);
                Platform.runLater(alert::showAndWait);
            }
    }

    public VBox getVBox() {
        return this.vBox;
    }

    public void updateMessage(String message){
        this.message.setText(message);
    }

    public void setGameEngine(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }
}
