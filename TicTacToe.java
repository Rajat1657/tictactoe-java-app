import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static char currentPlayer = 'X';

    static void initBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = '-';
    }

    static void printBoard() {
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

    static void placeMark(int row, int col) {
        board[row][col] = currentPlayer;
    }

    static void switchPlayer() {
        if (currentPlayer == 'X')
            currentPlayer = 'O';
        else
            currentPlayer = 'X';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        initBoard();
        printBoard();

        for (int turn = 0; turn < 9; turn++) {
            System.out.println("Player " + currentPlayer + ", enter row (1-3) and column (1-3):");
            int row = sc.nextInt() + 1;
            int col = sc.nextInt() + 1;

            placeMark(row, col);
            printBoard();
            switchPlayer();
        }

        System.out.println("Game over!");
        sc.close();
    }
}