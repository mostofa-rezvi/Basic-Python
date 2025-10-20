
import java.util.Scanner;

public class ticTacToe {

    private final char[][] board;
    private char currentPlayer;
    private final Scanner scanner;

    public ticTacToe() {
        board = new char[3][3];
        initializeBoard();
        currentPlayer = 'X'; // Human player starts
        scanner = new Scanner(System.in);
    }

    // Initializes the board with empty spaces
    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Prints the current state of the board
    private void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // Checks if the given player has won
    private boolean checkWin(char player) {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
        }
        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
                return true;
            }
        }
        // Check diagonals
        return (board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
                (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }

    // Checks if the board is full (a tie)
    private boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    // Handles a player's move
    private void makeMove(int row, int col) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ') {
            board[row][col] = currentPlayer;
        } else {
            System.out.println("Invalid move. Try again.");
            if (currentPlayer == 'X') {
                playerMove(); // Ask human player to move again
            } else {
                // This shouldn't happen with the AI, but good for robustness
            }
        }
    }

    // Switches the current player
    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    // Human player's move
    private void playerMove() {
        System.out.println("Player " + currentPlayer + ", enter your move (row and column, e.g., 1 2):");
        int row = scanner.nextInt() - 1; // Adjust for 0-indexed array
        int col = scanner.nextInt() - 1; // Adjust for 0-indexed array
        makeMove(row, col);
    }

    // Computer player's move using Minimax
    private void computerMove() {
        System.out.println("Computer (O) is thinking...");
        int[] bestMove = findBestMove(board);
        makeMove(bestMove[0], bestMove[1]);
    }

    // Minimax algorithm to find the best move for the AI
    private int[] findBestMove(char[][] currentBoard) {
        int bestVal = -1000; // Initialize with a very low value for maximizing player
        int[] bestMove = {-1, -1};

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (currentBoard[i][j] == ' ') {
                    currentBoard[i][j] = 'O'; // Make the move for 'O' (computer)
                    int moveVal = minimax(currentBoard, 0, false); // Call minimax for human player (minimizing)
                    currentBoard[i][j] = ' '; // Undo the move
                    
                    if (moveVal > bestVal) {
                        bestVal = moveVal;
                        bestMove[0] = i;
                        bestMove[1] = j;
                    }
                }
            }
        }
        return bestMove;
    }

    // The core Minimax function
    private int minimax(char[][] currentBoard, int depth, boolean isMaximizingPlayer) {
        // Base cases: check for win/loss/tie
        if (checkWin('O')) { // Computer wins
            return 10;
        }
        if (checkWin('X')) { // Human wins
            return -10;
        }
        if (isBoardFull()) { // Tie
            return 0;
        }

        if (isMaximizingPlayer) { // Computer's turn (maximize score)
            int bestVal = -1000;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (currentBoard[i][j] == ' ') {
                        currentBoard[i][j] = 'O';
                        bestVal = Math.max(bestVal, minimax(currentBoard, depth + 1, false));
                        currentBoard[i][j] = ' ';
                    }
                }
            }
            return bestVal;
        } else { // Human's turn (minimize score)
            int bestVal = 1000;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (currentBoard[i][j] == ' ') {
                        currentBoard[i][j] = 'X';
                        bestVal = Math.min(bestVal, minimax(currentBoard, depth + 1, true));
                        currentBoard[i][j] = ' ';
                    }
                }
            }
            return bestVal;
        }
    }

    // Starts and runs the game
    public void startGame() {
        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println("You are 'X', the computer is 'O'.");
        printBoard();

        while (true) {
            if (currentPlayer == 'X') {
                playerMove();
            } else {
                computerMove();
            }

            printBoard();

            if (checkWin('X')) {
                System.out.println("Player X wins! Congratulations!");
                break;
            } else if (checkWin('O')) {
                System.out.println("Computer O wins! Better luck next time.");
                break;
            } else if (isBoardFull()) {
                System.out.println("It's a tie!");
                break;
            }

            switchPlayer();
        }
    }

    public static void main(String[] args) {
        ticTacToe game = new ticTacToe();
        game.startGame();
    }
}