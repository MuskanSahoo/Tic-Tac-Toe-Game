package org.example;

import java.util.Scanner;

public class TicTacToe {
    public static char[][] board = {
            {'1', '2', '3'},
            {'4', '5', '6'},
            {'7', '8', '9'}
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char currentPlayer = 'X';
        int moves = 0;

        System.out.println("=== Welcome to Tic Tac Toe ===");
        System.out.println("Choose a position (1-9) as shown below:");

        while (true) {
            printBoard();
            System.out.print("Player " + currentPlayer + " enter position (1-9): ");
            int pos = sc.nextInt();

            if (pos < 1 || pos > 9) {
                System.out.println("❌ Invalid position! Choose between 1-9.");
                continue;
            }

            // Convert position (1-9) to row and column
            int row = (pos - 1) / 3;
            int col = (pos - 1) % 3;

            if (board[row][col] == 'X' || board[row][col] == 'O') {
                System.out.println("❌ Position already taken! Try another.");
                continue;
            }

            board[row][col] = currentPlayer;
            moves++;

            if (checkWin(currentPlayer)) {
                printBoard();
                System.out.println("🎉 Player " + currentPlayer + " wins!");
                break;
            }

            if (moves == 9) {
                printBoard();
                System.out.println("🤝 It's a draw!");
                break;
            }

            // Switch player
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
        sc.close();
    }

    // Print board with grid lines
    public static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) {
                System.out.println("-----------");
            }
        }
        System.out.println();
    }

    // Check if current player wins
    public static boolean checkWin(char player) {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                    (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }
        // Check diagonals
        return (board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
                (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }
}
