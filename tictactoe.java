import java.util.Random;
import java.util.Scanner;

public class tictactoe {

    static char[][] board = new char[3][3];
    static char humanSymbol;
    static char computerSymbol;
    static boolean isHumanTurn = true;
    static boolean isComputerTurn = false;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeBoard();
        printBoard();
        tossAndAssignSymbols();
        displayTossResult();
        isComputerTurn = !isHumanTurn;

        while (!isDraw()) {
            if (isHumanTurn) {
                int slot = getUserSlot();
                int row = getRowFromSlot(slot);
                int col = getColFromSlot(slot);
                System.out.println(
                        "You placed '" + humanSymbol + "' in slot " + slot + " (row " + row + ", col " + col + ").");
                printBoard();
                if (hasWon(humanSymbol)) {
                    System.out.println("You won!");
                    break;
                }
                isHumanTurn = false;
                isComputerTurn = true;
            } else if (isComputerTurn) {
                computerMove();
                printBoard();
                System.out.println("Computer placed '" + computerSymbol + "'.");
                if (hasWon(computerSymbol)) {
                    System.out.println("Computer won!");
                    break;
                }
                isComputerTurn = false;
                isHumanTurn = true;
            }
        }
        if (isDraw()) {
            System.out.println("It's a draw!");
        }
    }

    static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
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
        System.out.print("Enter your slot (1-9): ");
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Enter a valid slot (1-9): ");
        }
        int slot = scanner.nextInt();
        if (slot < 1 || slot > 9) {
            System.out.println("Invalid slot. Try again.");
            return getUserSlot();
        }
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        if (board[row][col] == '-') {
            board[row][col] = humanSymbol;
            return slot;
        }
        System.out.println("Slot already taken. Try again.");
        return getUserSlot();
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
