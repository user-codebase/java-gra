package com.kodilla.tictactoe;

import javafx.application.Application;
import java.util.*;

public class ConsoleNavigation {

    private final AppDashboard appDashboard;
    private static final Scanner scanner = new Scanner(System.in);
    private GameType gameType;

    public ConsoleNavigation(AppDashboard appDashboard) {
        this.appDashboard = appDashboard;
    }

    public static void main(String[] args) {
        System.out.println(StringBank.SELECT_GAME_TYPE.getValue());
        System.out.println(StringBank.CONSOLE_GAME.getValue());
        System.out.println(StringBank.JAVA_FX_GAME.getValue());
        System.out.print(StringBank.SELECT_OPTION.getValue());

        int choice = scanner.nextInt();
        if (choice == 1) {
            int boardDimension = boardDimensionChoseByUser();
            AppDashboard appDashboard = new AppDashboard(boardDimension, true);
            ConsoleNavigation consoleNavigation = new ConsoleNavigation(appDashboard);
            consoleNavigation.displayMenu();
        } else if (choice == 2) {
            launchJavaFXApp();
        } else {
            System.out.println(StringBank.INVALID_INPUT.getValue());
        }
    }

    private static int boardDimensionChoseByUser(){
        System.out.println(StringBank.SELECT_BOARD_SIZE.getValue());
        System.out.println(StringBank.BOARD_3x3.getValue());
        System.out.println(StringBank.BOARD_10x10.getValue());
        System.out.print(StringBank.INVALID_INPUT.getValue());

        int choice = scanner.nextInt();
        if (choice == 1) {
            return 3;
        } else if (choice == 2) {
            return 10;
        } else {
            System.out.println(StringBank.INVALID_INPUT.getValue());
            return -1;
        }
    }

    public static void launchJavaFXApp() {
        Application.launch(TicTacToe.class);
    }

    public void displayBoard(){
        System.out.println(StringBank.GAME_BOARD.getValue());
        for (int i = 0; i < appDashboard.getGameBoard().getBoardDimension(); i++) {
            for (int j = 0; j < appDashboard.getGameBoard().getBoardDimension(); j++) {
                System.out.print(appDashboard.getGameBoard().getCells()[i][j].getSymbol());
                System.out.print(" | ");
            }
            System.out.println();
        }
    }

    public void displayMenu(){
        System.out.println(StringBank.MENU_OPTIONS.getValue());
        System.out.println(StringBank.USERvsUSER.getValue());
        System.out.println(StringBank.USERvsCOMPUTER.getValue());
        System.out.print(StringBank.SELECT_OPTION.getValue());
        try {
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    startPlayerVsPlayer();
                    break;
                case 2:
                    startPlayerVsComputer();
                    break;
                default:
                    System.out.println(StringBank.INVALID_INPUT.getValue());
                    displayMenu();
                    break;
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println(StringBank.INVALID_INPUT.getValue());
            scanner.nextLine();
            displayMenu();
        }
    }

    private void startPlayerVsPlayer() {
        System.out.println("Starting Player vs Player game...");
        this.appDashboard.getGameEngine().verifyPlayers(GameType.USERvsUSER);
        displayBoard();
        while (this.appDashboard.getGameEngine().getMatchResult().equals("Keep playing!")) {
            handleUserInput();
        }
    }

    private void startPlayerVsComputer() {
        System.out.println("Starting Player vs Computer game...");
        this.appDashboard.getGameEngine().verifyPlayers(GameType.USERvsCOMPUTER);
        displayBoard();
        while (this.appDashboard.getGameEngine().getMatchResult().equals("Keep playing!")) {
            handleUserInput();
        }
    }

    private void handleUserInput(){
        System.out.println(this.appDashboard.getGameEngine().getCurrentPlayer());
        String[] commends = new String[2];
        commends[0] = "Row";
        commends[1] = "Column";
        Map<String, Integer> userInputs = new HashMap<>();


        if(this.appDashboard.getGameEngine().getCurrentPlayerType() == PlayerType.USER){
            for (int i = 0; i < 2; i++) {
                System.out.println(commends[i]);
                try {
                    int choice = scanner.nextInt();
                    userInputs.put(commends[i], choice);
                } catch (java.util.InputMismatchException e) {
                    System.out.println(StringBank.INVALID_INPUT.getValue());
                    scanner.nextLine();
                }
            }
        }else{
            List<Cell> listWithEmptyCells = this.appDashboard.getGameEngine().getEmptyCells();

            if (!listWithEmptyCells.isEmpty()) {
                Random random = new Random();
                int randomIndex = random.nextInt(listWithEmptyCells.size());
                Cell randomCell = listWithEmptyCells.get(randomIndex);

                try {
                    Thread.sleep(1000); // 1 second
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                userInputs.put(commends[0], randomCell.getRow());
                userInputs.put(commends[1], randomCell.getCol());
            }
        }
        for (Map.Entry<String, Integer> entry : userInputs.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        if (!this.appDashboard.getGameEngine().isValidChoice(userInputs.get(commends[0]), userInputs.get(commends[1]))) {
            System.out.println(StringBank.INVALID_INPUT.getValue());
            return;
        }

        if (!this.appDashboard.getGameEngine().isEmptyCell(userInputs.get(commends[0]), userInputs.get(commends[1]))) {
            System.out.println(StringBank.NOT_EMPTY_CELL.getValue());
            return;
        }

        this.appDashboard.getGameEngine().setCell(userInputs.get(commends[0]), userInputs.get(commends[1]));

        System.out.println(this.appDashboard.getGameEngine().getMatchResult());

        if (this.appDashboard.getGameEngine().getMatchResult().equals("Keep playing!")){
            this.appDashboard.getGameEngine().switchPlayer();
            System.out.println(this.appDashboard.getGameEngine().getCurrentPlayer());
        } else {
            System.out.println(this.appDashboard.getGameEngine().getMatchResult());
            this.appDashboard.getGameEngine().updateResults();
        }
        displayBoard();
    }
}
