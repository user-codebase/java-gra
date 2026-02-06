package com.kodilla.tictactoe;

public class Player {

    private String playerName;
    private final PlayerType playerType;
    private CellType cellType;
    private char symbol;
    private static int playerID = 0;

    public Player(PlayerType playerType, CellType cellType, String playerName) {
        this.playerType = playerType;
        this.cellType = cellType;
        this.playerName = playerName;
    }

    public Player(PlayerType playerType, char symbol, String playerName) {
        this.playerType = playerType;
        this.symbol = symbol;
        this.playerName = playerName;
    }

    private void setPlayerName(){
        if (this.playerType == PlayerType.USER) {
            this.playerName = "Player " + playerID++;
        }else{
            this.playerName = "Computer";
        }
    }

    public String getPlayerName() {
        return playerName;
    }

    public CellType getCellType() {
        return cellType;
    }

    public char getSymbol() {
        return symbol;
    }

    public PlayerType getPlayerType() {
        return playerType;
    }
}
