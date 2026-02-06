package com.kodilla.tictactoe;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameEngineTestSuite {


    @BeforeEach
    public void setup() {
        System.out.println("New Test Case");
    }

    @Test
    public void testGameEngineHorizontalCheckWinner(){
        //Given
        GameBoard gameBoard = new GameBoard(3, true);
        GameEngine gameEngine = new GameEngine(gameBoard, true);

        //When
        gameEngine.setCell(0,0);
        gameEngine.setCell(0,1);
        gameEngine.setCell(0,2);

        //Then
        Assertions.assertEquals("Player 1 wins!", gameEngine.getMatchResult());
        for (int i = 0; i < gameEngine.getGameBoard().getBoardDimension(); i++) {
            for (int j = 0; j < gameEngine.getGameBoard().getBoardDimension(); j++) {
                System.out.print(gameEngine.getGameBoard().getCells()[i][j].getSymbol());
                System.out.print(" | ");
            }
            System.out.println();
        }
    }

    @Test
    public void testGameEngineVerticalCheckWinner(){
        //Given
        GameBoard gameBoard = new GameBoard(3, true);
        GameEngine gameEngine = new GameEngine(gameBoard, true);

        //When
        gameEngine.setCell(0,1);
        gameEngine.setCell(1,1);
        gameEngine.setCell(2,1);

        //Then
        Assertions.assertEquals("Player 1 wins!", gameEngine.getMatchResult());

        for (int i = 0; i < gameEngine.getGameBoard().getBoardDimension(); i++) {
            for (int j = 0; j < gameEngine.getGameBoard().getBoardDimension(); j++) {
                System.out.print(gameEngine.getGameBoard().getCells()[i][j].getSymbol());
                System.out.print(" | ");
            }
            System.out.println();
        }
    }

    @Test
    public void testGameEngineDiagonalCheckWinner(){
        //Given
        GameBoard gameBoard = new GameBoard(3, true);
        GameEngine gameEngine = new GameEngine(gameBoard, true);

        //When
        gameEngine.setCell(0,2);
        gameEngine.setCell(1,1);
        gameEngine.setCell(2,0);

        //Then
        Assertions.assertEquals("Player 1 wins!", gameEngine.getMatchResult());

        for (int i = 0; i < gameEngine.getGameBoard().getBoardDimension(); i++) {
            for (int j = 0; j < gameEngine.getGameBoard().getBoardDimension(); j++) {
                System.out.print(gameEngine.getGameBoard().getCells()[i][j].getSymbol());
                System.out.print(" | ");
            }
            System.out.println();
        }
    }

    @Test
    public void testGameEngineKeepPlayingResult(){
        //Given
        GameBoard gameBoard = new GameBoard(3, true);
        GameEngine gameEngine = new GameEngine(gameBoard, true);

        //When
        gameEngine.setCell(0,2);
        gameEngine.setCell(1,1);

        //Then
        Assertions.assertEquals("Keep playing!", gameEngine.getMatchResult());

        for (int i = 0; i < gameEngine.getGameBoard().getBoardDimension(); i++) {
            for (int j = 0; j < gameEngine.getGameBoard().getBoardDimension(); j++) {
                System.out.print(gameEngine.getGameBoard().getCells()[i][j].getSymbol());
                System.out.print(" | ");
            }
            System.out.println();
        }
    }
}
