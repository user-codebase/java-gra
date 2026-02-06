package com.kodilla.tictactoe;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameEngine {

    private final Player[] players;
    private final GameBoard gameBoard;
    private Player currentPlayer;
    private final boolean isConsoleGame;
    private final File savedResults;
    private final Map<String, Integer> mapWithResults;
    private boolean isGameOver;

    public GameEngine(GameBoard gameBoard) {
        this.isGameOver = false;
        this.players = new Player[2];
        this.players[0] = new Player(PlayerType.USER, CellType.X, "Player 1");
        this.currentPlayer = players[0];
        this.gameBoard = gameBoard;
        this.isConsoleGame = false;
        this.savedResults = new File("score.list");
        this.mapWithResults = new HashMap<>();
        loadMap();
    }

    public GameEngine(GameBoard gameBoard, boolean isConsoleGame) {
        this.isGameOver = false;
        this.players = new Player[2];
        this.players[0] = new Player(PlayerType.USER, 'X', "Player 1");
        this.currentPlayer = players[0];
        this.gameBoard = gameBoard;
        this.isConsoleGame = isConsoleGame;
        this.savedResults = new File("score.list");
        this.mapWithResults = new HashMap<>();
        loadMap();
        displayResults();
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }

    public void verifyPlayers(GameType gameType){
        if (isConsoleGame) {
            switch (gameType) {
                case GameType.USERvsUSER:
                    players[1] = new Player(PlayerType.USER, 'O', "Player 2");
                    break;
                case GameType.USERvsCOMPUTER:
                    players[1] = new Player(PlayerType.COMPUTER, 'O', "Computer");
                    break;
            }
        }else{
            switch (gameType) {
                case GameType.USERvsUSER:
                    players[1] = new Player(PlayerType.USER, CellType.O, "Player 2");
                    break;
                case GameType.USERvsCOMPUTER:
                    players[1] = new Player(PlayerType.COMPUTER, CellType.O, "Computer");
                    break;
            }
        }
    }

    public boolean isValidChoice(int row, int col){
        if (row < 0 || row >= gameBoard.getBoardDimension() || col < 0 || col >= gameBoard.getBoardDimension()) {
            return false;
        }else{
            return true;
        }
    }

    public boolean isEmptyCell(int row, int col){
        if (!isValidChoice(row, col)) return false;

        if(isConsoleGame){
            if (gameBoard.getCells()[row][col].getSymbol() == ' '){
                return true;
            }else{
                return false;
            }
        }else{
            if (gameBoard.getCells()[row][col].getCellType() == CellType.EMPTY){
                return true;
            }else{
                return false;
            }
        }
    }

    public boolean isFullBoard(){
        if (isConsoleGame){
            for (int i = 0; i < gameBoard.getBoardDimension(); i++) {
                for (int j = 0; j < gameBoard.getBoardDimension(); j++) {
                    if (gameBoard.getCells()[i][j].getSymbol() == ' '){
                        return false;
                    }
                }
            }
        }else{
            for (int i = 0; i < gameBoard.getBoardDimension(); i++) {
                for (int j = 0; j < gameBoard.getBoardDimension(); j++) {
                    if (gameBoard.getCells()[i][j].getCellType() == CellType.EMPTY){
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public String getMatchResult(){
        if (isConsoleGame){
            if (checkHorizontalResultConsole() == 'X' || checkVerticalResultConsole() == 'X' || checkDiagonalResultConsole() == 'X') {
                isGameOver = true;
                return "Player 1 wins!";
            }
            if (checkHorizontalResultConsole() == 'O' || checkVerticalResultConsole() == 'O' || checkDiagonalResultConsole() == 'O') {
                isGameOver = true;
                return "Player 2 wins!";
            }
            if (isFullBoard()) {
                return "It's a tie!";
            }else{
                return "Keep playing!";
            }
        }else{
            if (checkHorizontalResult() == CellType.X || checkVerticalResult() == CellType.X || checkDiagonalResult() == CellType.X) {
                isGameOver = true;
                return "Player 1 wins!";
            }
            if (checkHorizontalResult() == CellType.O || checkVerticalResult() == CellType.O || checkDiagonalResult() == CellType.O) {
                isGameOver = true;
                return "Player 2 wins!";
            }
            if (isFullBoard()) {
                return "It's a tie!";
            }else{
                return "Keep playing!";
            }
        }
    }

    public CellType checkHorizontalResult() {

        for (int row = 0; row < gameBoard.getBoardDimension(); row++) {

            CellType current = CellType.EMPTY;
            int count = 0;

            for (int col = 0; col < gameBoard.getBoardDimension(); col++) {
                CellType next = gameBoard.getCells()[row][col].getCellType();

                if (next != CellType.EMPTY && next == current) {
                    count++;
                } else if (next != CellType.EMPTY) {
                    current = next;
                    count = 1;
                } else {
                    current = CellType.EMPTY;
                    count = 0;
                }

                if (count == gameBoard.getWinScore()) {
                    return current;
                }
            }
        }
        return CellType.EMPTY;
    }



    public char checkHorizontalResultConsole() {

        for (int row = 0; row < gameBoard.getBoardDimension(); row++) {
            int count = 0;
            char current = ' ';

            for (int col = 0; col < gameBoard.getBoardDimension(); col++) {
                char cell = gameBoard.getCells()[row][col].getSymbol();

                if (cell == current && cell != ' ') {
                    count++;
                } else {
                    current = cell;
                    count = (cell == ' ') ? 0 : 1;
                }
                if (count == gameBoard.getWinScore()) return current;
            }
        }
        return ' ';
    }

    public CellType checkVerticalResult() {

        for (int col = 0; col < gameBoard.getBoardDimension(); col++) {
            int count = 1;
            CellType current = gameBoard.getCells()[0][col].getCellType();

            if (current == CellType.EMPTY) continue;

            for (int row = 1; row < gameBoard.getBoardDimension(); row++) {
                CellType next = gameBoard.getCells()[row][col].getCellType();
                if (next == current) {
                    count++;
                    if (count == gameBoard.getWinScore()) {
                        return current;
                    }
                } else {
                    current = next;
                    count = (current == CellType.EMPTY) ? 0 : 1;
                }
            }
        }
        return CellType.EMPTY;
    }

    public char checkVerticalResultConsole() {

        for (int col = 0; col < gameBoard.getBoardDimension(); col++) {
            int count = 0;
            char current = ' ';

            for (int row = 0; row < gameBoard.getBoardDimension(); row++) {
                char cell = gameBoard.getCells()[row][col].getSymbol();

                if (cell == current && cell != ' ') {
                    count++;
                } else {
                    current = cell;
                    count = (cell == ' ') ? 0 : 1;
                }

                if (count == gameBoard.getWinScore()) return current;
            }
        }

        return ' ';
    }

    public CellType checkDiagonalResult() {

        for (int row = 0; row < gameBoard.getBoardDimension(); row++) {
            for (int col = 0; col < gameBoard.getBoardDimension(); col++) {

                CellType current = gameBoard.getCells()[row][col].getCellType();
                if (current == CellType.EMPTY) continue;

                int count = 1;

                for (int step = 1; step < gameBoard.getWinScore(); step++) {
                    int r = row + step;
                    int c = col + step;

                    if (r >= gameBoard.getBoardDimension() || c >= gameBoard.getBoardDimension()) break;

                    if (gameBoard.getCells()[r][c].getCellType() == current) {
                        count++;
                        if (count == gameBoard.getWinScore()) return current;
                    } else {
                        break;
                    }
                }
            }
        }

        for (int row = 0; row < gameBoard.getBoardDimension(); row++) {
            for (int col = 0; col < gameBoard.getBoardDimension(); col++) {

                CellType current = gameBoard.getCells()[row][col].getCellType();
                if (current == CellType.EMPTY) continue;

                int count = 1;

                for (int step = 1; step < gameBoard.getWinScore(); step++) {
                    int r = row + step;
                    int c = col - step;

                    if (r >= gameBoard.getBoardDimension() || c < 0) break;

                    if (gameBoard.getCells()[r][c].getCellType() == current) {
                        count++;
                        if (count == gameBoard.getWinScore()) return current;
                    } else {
                        break;
                    }
                }
            }
        }

        return CellType.EMPTY;
    }

    public char checkDiagonalResultConsole() {

        for (int row = 0; row < gameBoard.getBoardDimension(); row++) {
            for (int col = 0; col < gameBoard.getBoardDimension(); col++) {

                char current = gameBoard.getCells()[row][col].getSymbol();
                if (current == ' ') continue;

                int count = 1;

                for (int k = 1; k < gameBoard.getWinScore(); k++) {
                    int r = row + k;
                    int c = col + k;

                    if (r >= gameBoard.getBoardDimension() || c >= gameBoard.getBoardDimension()) break;

                    if (gameBoard.getCells()[r][c].getSymbol() == current) {
                        count++;
                        if (count == gameBoard.getWinScore()) return current;
                    } else {
                        break;
                    }
                }
            }
        }

        for (int row = 0; row < gameBoard.getBoardDimension(); row++) {
            for (int col = 0; col < gameBoard.getBoardDimension(); col++) {

                char current = gameBoard.getCells()[row][col].getSymbol();
                if (current == ' ') continue;

                int count = 1;

                for (int k = 1; k < gameBoard.getWinScore(); k++) {
                    int r = row + k;
                    int c = col - k;

                    if (r >= gameBoard.getBoardDimension() || c < 0) break;

                    if (gameBoard.getCells()[r][c].getSymbol() == current) {
                        count++;
                        if (count == gameBoard.getWinScore()) return current;
                    } else {
                        break;
                    }
                }
            }
        }
        return ' ';
    }

    public boolean setCell(int row, int col) {
        if (!isValidChoice(row, col)) return false;

        if (isConsoleGame) {
            this.gameBoard.getCells()[row][col].setSymbol(this.currentPlayer.getSymbol());
        } else {
            this.gameBoard.getCells()[row][col].setCellType(this.currentPlayer.getCellType());
            return true;
        }
        return true;
    }

    public String getCurrentPlayer() {
        if (currentPlayer == this.players[0]) return "Player 1";
        else return "Player 2";
    }

    public PlayerType getCurrentPlayerType() {
        return currentPlayer.getPlayerType();
    }

    public String getCurrentPlayerName(){
        return currentPlayer.getPlayerName();
    }

    public void switchPlayer(){
        currentPlayer = (currentPlayer == players[0]) ? players[1] : players[0];
    }

    public List<Cell> getEmptyCells(){
        List<Cell> emptyCells = new ArrayList<>();
        for (int i = 0; i < gameBoard.getBoardDimension(); i++) {
            for (int j = 0; j < gameBoard.getBoardDimension(); j++) {
                if (isConsoleGame) {
                    if (gameBoard.getCells()[i][j].getSymbol() == ' ') {
                        emptyCells.add(gameBoard.getCells()[i][j]);
                    }
                }else{
                    if (gameBoard.getCells()[i][j].getCellType() == CellType.EMPTY) {
                        emptyCells.add(gameBoard.getCells()[i][j]);
                    }
                }
            }
        }
        return emptyCells;
    }

    public void updateResults() {
        if (!isGameOver) return;
        String playerName = currentPlayer.getPlayerName();
        if (this.mapWithResults.containsKey(playerName)) {
            this.mapWithResults.put(playerName, this.mapWithResults.get(playerName) + 1);
        }else{
            this.mapWithResults.put(playerName, 1);
        }
        saveMap();
    }


    public void saveMap() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream (new FileOutputStream(savedResults));
            oos.writeObject(mapWithResults);
            oos.close();
        } catch (Exception e) {
            System.out.println("Saving Map error.");
        }
    }

    public void loadMap() {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(savedResults));
            Object readMap = ois.readObject();
            if(readMap instanceof HashMap) {
                mapWithResults.putAll((HashMap) readMap);
            }
            ois.close();
        } catch (Exception e) {
            return;
        }
    }

    public void displayResults(){
        if (mapWithResults.isEmpty()) return;
        System.out.println(StringBank.LINE_SEPARATOR.getValue());
        System.out.println(StringBank.GAME_RESULTS.getValue());
        for (Map.Entry<String, Integer>  entry : mapWithResults.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println(StringBank.LINE_SEPARATOR.getValue());
    }

    public String getResults(){
        if (mapWithResults.isEmpty()) return "";

        String resultsAsString = StringBank.GAME_RESULTS.getValue();
        for (Map.Entry<String, Integer>  entry : mapWithResults.entrySet()){
            resultsAsString += "\n" + (entry.getKey() + ": " + entry.getValue());
        }
        return resultsAsString;
    }

}
