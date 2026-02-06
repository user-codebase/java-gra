package com.kodilla.tictactoe;

public enum StringBank {
    MENU_OPTIONS("MENU OPTIONS:"),
    USERvsUSER("1. User vs User"),
    USERvsCOMPUTER("2. User vs Computer"),
    SELECT_OPTION("Please select an option (1 or 2): "),
    INVALID_INPUT("Invalid option. Please try again."),
    GAME_BOARD("GAME BOARD:"),
    BOARD_3x3("1. 3x3"),
    BOARD_10x10("2. 10x10"),
    SELECT_BOARD_SIZE("Please select board size:"),
    CONSOLE_GAME("1. Console game"),
    JAVA_FX_GAME("2. JavaFX game"),
    SELECT_GAME_TYPE("Please select game option:"),
    GAME_RESULTS("Game Results (Winners):"),
    LINE_SEPARATOR("================"),
    NOT_EMPTY_CELL("Cell is not empty!"),
    WELCOME_TEXT("Welcome to Tic Tac Toe!");

    private final String value;

    StringBank(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
