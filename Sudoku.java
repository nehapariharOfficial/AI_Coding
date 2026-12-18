import java.util.*;

public class Sudoku {
    public boolean solveSudoku(int[][] board) {
        Set<Integer>[][] possible = new HashSet[9][9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                possible[r][c] = new HashSet<>();
                for (int v = 1; v <= 9; v++) possible[r][c].add(v);
            }
        }

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != 0) {
                    propagate(possible, r, c, board[r][c]);
                }
            }
        }

        return backtrack(board, possible);
    }

    private void propagate(Set<Integer>[][] possible, int row, int col, int val) {
        for (int i = 0; i < 9; i++) {
            possible[row][i].remove(val);
            possible[i][col].remove(val);
        }
        int boxR = 3 * (row / 3), boxC = 3 * (col / 3);
        for (int r = boxR; r < boxR + 3; r++) {
            for (int c = boxC; c < boxC + 3; c++) {
                possible[r][c].remove(val);
            }
        }
    }

    private boolean backtrack(int[][] board, Set<Integer>[][] possible) {
        int[] cell = findEmptyCell(board);
        if (cell == null) return true;

        int row = cell[0], col = cell[1];
        for (int val : new ArrayList<>(possible[row][col])) {
            if (isValidPlacement(board, row, col, val)) {
                board[row][col] = val;
                Set<Integer>[][] saved = savePossible(possible);
                propagate(possible, row, col, val);

                if (backtrack(board, possible)) return true;

                board[row][col] = 0;
                restorePossible(possible, saved);
            }
        }

        return false;
    }

    private int[] findEmptyCell(int[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == 0) return new int[]{r, c};
            }
        }
        return null;
    }

    private boolean isValidPlacement(int[][] board, int row, int col, int val) {
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == val || board[i][col] == val) return false;
        }
        int boxR = 3 * (row / 3), boxC = 3 * (col / 3);
        for (int r = boxR; r < boxR + 3; r++) {
            for (int c = boxC; c < boxC + 3; c++) {
                if (board[r][c] == val) return false;
            }
        }
        return true;
    }

    private Set<Integer>[][] savePossible(Set<Integer>[][] possible) {
        Set<Integer>[][] saved = new HashSet[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                saved[i][j] = new HashSet<>(possible[i][j]);
            }
        }
        return saved;
    }

    private void restorePossible(Set<Integer>[][] possible, Set<Integer>[][] saved) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                possible[i][j] = saved[i][j];
            }
        }
    }
 
    public static void main(String[] args) {
        Sudoku sudoku = new Sudoku();

        // 0 represents an empty cell. The goal is to fill every row, column,
        // and 3x3 box with the digits 1 through 9 without repeating a digit.
        int[][] board = {
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        System.out.println("Sudoku puzzle (0 means empty):");
        printBoard(board);

        if (sudoku.solveSudoku(board)) {
            System.out.println("\nSolved Sudoku:");
            printBoard(board);
        } else {
            System.out.println("\nNo solution exists for this Sudoku puzzle.");
        }
    }

    private static void printBoard(int[][] board) {
        for (int row = 0; row < board.length; row++) {
            if (row > 0 && row % 3 == 0) {
                System.out.println("------+-------+------");
            }

            for (int col = 0; col < board[row].length; col++) {
                if (col > 0 && col % 3 == 0) {
                    System.out.print("| ");
                }
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }
}
