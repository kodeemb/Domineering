import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Domineering!");

        int[][] board = new int[5][5];
        int currentPlayer = 0;
        intializeBoard(board);
        printBoard(board);
        while(isGameOver(board, currentPlayer) == false) {
            System.out.println();
            makeMove(board, currentPlayer);
            printBoard(board);
            if(currentPlayer == 0){
                currentPlayer = 1;
            } else {
                currentPlayer = 0;
            }
        }
        if(currentPlayer == 0) {
            System.out.println();
            System.out.println("----------Vertical Player Wins!----------");
        } else {
            System.out.println();
            System.out.println("----------Horizontal Player Wins!----------");
        }
        printBoard(board);
    }

    private static boolean isGameOver(int[][] board, int currentPlayer) {
            for (int row = 0; row < 5; row++) {
                for (int col = 0; col < 5; col++) {
                        if (currentPlayer == 0) {
                            if (board[row][col] == -1 && board[row][col+1] == -1) {
                                return false;
                            }
                        } else {
                            if (board[row][col] == -1 && board[row + 1][col] == -1) {
                                return false;
                            }
                        }
                }
            }
            return true;
    }

    private static void makeMove(int[][] board, int currentPlayer) {
        int row;
        int col;
        if(currentPlayer == 0){
            System.out.println("Horizontal player (specify left coordinate)");
        } else if (currentPlayer == 1){
            System.out.println("Vertical player (specify top coordinate)");
        }
        System.out.println("Enter the row of your coordinate: ");
        Scanner kbd = new Scanner(System.in);
        int data = kbd.nextInt();
        row = data - 1;
        System.out.println("Enter the column of your coordinate:");
        data = kbd.nextInt();
        col = data - 1;
        while(attemptToPlacePiece(board, currentPlayer, row, col) == false){
            System.out.println("*** Move (" + (row+1) + ", " + (col+1) + ") is not legal. ***");
            System.out.println("Enter the row of your coordinate: ");
            data = kbd.nextInt();
            row = data - 1;
            System.out.println("Enter the column of your coordinate:");
            data = kbd.nextInt();
            col = data - 1;
        }
    }

    private static boolean attemptToPlacePiece(int[][] board, int currentPlayer, int row, int col) {
        if((isMoveInBounds(board, currentPlayer, row, col)) == true) {
            if(currentPlayer == 0){
                board[row][col] = 0;
                board[row][col+1] = 0;
            } else {
                board[row][col] = 1;
                board[row+1][col] = 1;
            }
            return true;
        } else {
            return false;
        }
    }

    private static boolean isMoveInBounds(int[][] board, int currentPlayer, int row, int col) {
        if(row >= 5 || row < 0){
            return false;
        }
        if(col >= 5 || col < 0){
            return false;
        }

        if(currentPlayer == 0 && (col+1) >= 5){
            return false;
        }
        if(currentPlayer == 1 && (row+1) >= 5){
            return false;
        }
        if(board[row][col] == -1) {
            if (currentPlayer == 0 && board[row][col + 1] == -1) {
                return true;
            } else if (currentPlayer == 1 && board[row + 1][col] == -1) {
                return true;
            }
        }
            return false;
    }

    private static void printBoard(int[][] board) {
        System.out.print("   ");
        for (int row = 0; row < board.length; row++) {
            System.out.print((row+1) + "  ");
        }
        spaceValue(board);
    }

    private static void spaceValue(int[][] board) {
        for (int row = 0; row < board.length; row++) {
            System.out.println();
            System.out.print((row+1) + " ");
            for (int col = 0; col < board[row].length; col++) {
                if(board[row][col] == -1) {
                    System.out.print(" ..");
                } else if (board[row][col] == 0) {
                    System.out.print(" HH");
                } else if (board[row][col] == 1) {
                    System.out.print(" VV");
                }
            }
        }
    }

    private static void intializeBoard(int[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = -1;
            }
        }
    }
}