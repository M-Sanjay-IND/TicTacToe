import java.util.Random;
import java.util.Scanner;

public class tictactoe {

    static char[][] board = new char[3][3];
    static char humanSymbol;
    static char computerSymbol;
    static boolean isHumanTurn = true;
    static boolean isComputerTurn = false;

    public static void main(String[] args) {
        initializeBoard();
        printBoard();
        tossAndAssignSymbols();
        displayTossResult();
        int slot = getUserSlot();
        int row = getRowFromSlot(slot);
        int col = getColFromSlot(slot);
        System.out.println("You placed '" + humanSymbol + "' in slot " + slot + " (row " + row + ", col " + col + ").");
        placeMove(0, 0, 'X');
        System.out.println("Computer placed '" + computerSymbol + "' in slot 1 (row 0, col 0).");
        computerMove();
        while (isHumanTurn || isComputerTurn) {
            if (isHumanTurn) {
                slot = getUserSlot();
                row = getRowFromSlot(slot);
                col = getColFromSlot(slot);
                System.out.println(
                        "You placed '" + humanSymbol + "' in slot " + slot + " (row " + row + ", col " + col + ").");
                isHumanTurn = false;
                isComputerTurn = true;
                printBoard();
                hasWon(humanSymbol);
            }
            if (isComputerTurn) {
                computerMove();
                isComputerTurn = false;
                isHumanTurn = true;
                printBoard();
                hasWon(computerSymbol);
            }
        }
    }

    static boolean hasWon(char symbol) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true;
            }
        }
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }
        return false;
    }

    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    static void printBoard() {
        System.out.println("_____");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void tossAndAssignSymbols() {
        Random rand = new Random();
        isHumanTurn = rand.nextBoolean();
        if (isHumanTurn) {
            humanSymbol = 'X';
            computerSymbol = 'O';
        } else {
            humanSymbol = 'O';
            computerSymbol = 'X';
        }
    }

    static void displayTossResult() {
        if (isHumanTurn) {
            System.out.println("You won the toss! You are '" + humanSymbol + "'.");
        } else {
            System.out.println("Computer won the toss! You are '" + humanSymbol + "'.");
        }
    }

    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your slot (1-9): ");
        int slot = scanner.nextInt();
        scanner.close();
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        if (board[row][col] == '-') {
            board[row][col] = humanSymbol;
            return slot;
        } else {
            System.out.println("Slot already taken. Try again.");
            return getUserSlot();
        }
    }

    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }

    static boolean isValidMove(int row, int col) {
        return board[row][col] == '-';
    }

    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    static void computerMove() {
        int randomRow, randomCol;
        Random rand = new Random();
        do {
            randomRow = rand.nextInt(3);
            randomCol = rand.nextInt(3);
        } while (!isValidMove(randomRow, randomCol));
        placeMove(randomRow, randomCol, computerSymbol);
    }

}
