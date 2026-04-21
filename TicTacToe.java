import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static char currentPlayer = 'X';
    static Scanner sc = new Scanner(System.in);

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

    static int getUserInput() {
        System.out.println("Player " + currentPlayer + ", enter a slot (1-9):");
        return sc.nextInt();
    }

    static int[] getIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid move! Slot out of bounds.");
            return false;
        }
        if (board[row][col] != '-') {
            System.out.println("Invalid move! Cell already occupied.");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        initBoard();
        printBoard();

        for (int turn = 0; turn < 9; turn++) {
            int[] index;
            do {
                int slot = getUserInput();
                index = getIndex(slot);
            } while (!isValidMove(index[0], index[1]));

            placeMark(index[0], index[1]);
            printBoard();
            switchPlayer();
        }

        System.out.println("Game over!");
        sc.close();
    }
}