import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char currentPlayer = 'X';
        boolean gameRunning = true;

        System.out.println("🎮 Welcome to Tic Tac Toe!");
        displayBoard();

        while (gameRunning) {
            System.out.println("\nPlayer " + currentPlayer + "'s turn.");
            System.out.print("Enter row (0-2): ");
            int row = scanner.nextInt();
            System.out.print("Enter column (0-2): ");
            int col = scanner.nextInt();

            if (isValidMove(row, col)) {
                board[row][col] = currentPlayer;
                displayBoard();

                if (checkWinner(currentPlayer)) {
                    System.out.println("\n🎉 Player " + currentPlayer + " wins!");
                    gameRunning = false;
                } else if (isBoardFull()) {
                    System.out.println("\n🤝 It's a draw!");
                    gameRunning = false;
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            } else {
                System.out.println("❌ Invalid move! Try again.");
            }
        }
        scanner.close();
    }

    // Display the board
    public static void displayBoard() {
        System.out.println("\n  0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.println(" -----------");
            System.out.print(i + "| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
        }
        System.out.println(" -----------");
    }

    // Check valid move
    public static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ';
    }

    // Check if player won
    public static boolean checkWinner(char player) {
        // rows and columns
        for (int i = 0; i < 3; i++) {
            if ( (board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                 (board[0][i] == player && board[1][i] == player && board[2][i] == player) ) {
                return true;
            }
        }

        // diagonals
        return (board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
               (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }

    // Check if board is full
    public static boolean isBoardFull() {
        for (char[] row : board) {
            for (char cell : row) {
                if (cell == ' ') return false;
            }
        }
        return true;
    }
}

