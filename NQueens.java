import java.util.*;

public class NQueens {
    public List<List<Integer>> solveNQueens(int n) {
        List<List<Integer>> solutions = new ArrayList<>();
        Set<Integer> columns = new HashSet<>();
        Set<Integer> diag1 = new HashSet<>();
        Set<Integer> diag2 = new HashSet<>();
        backtrack(0, n, new ArrayList<>(), columns, diag1, diag2, solutions);
        return solutions;
    }

    private void backtrack(int row, int n, List<Integer> placement,
                           Set<Integer> columns, Set<Integer> diag1,
                           Set<Integer> diag2, List<List<Integer>> solutions) {
        if (row == n) {
            solutions.add(new ArrayList<>(placement));
            return;
        }
        
        for (int col = 0; col < n; col++) {
            System.out.println("Row: " + row + ", Col: " + col+", Diag1: "+(row - col)+", Diag2: "+(row + col));
            if (columns.contains(col) || diag1.contains(row - col) || diag2.contains(row + col)) {
                continue;
            }

            columns.add(col);
            diag1.add(row - col);
            diag2.add(row + col);
            placement.add(col);

            backtrack(row + 1, n, placement, columns, diag1, diag2, solutions);
            System.out.println("Removed from Diag1: " + (row - col) + ", Col: " + col+", Diag2: "+(row + col));
            columns.remove(col);
            diag1.remove(row - col);
            diag2.remove(row + col);
            placement.remove(placement.size() - 1);
        }
    }

    public static void main(String[] args) {
        NQueens nQueens = new NQueens();
        int n = 4; // Change this value for different board sizes
        List<List<Integer>> solutions = nQueens.solveNQueens(n);
        System.out.println("Number of solutions for " + n + "-Queens: " + solutions.size());
        for (List<Integer> solution : solutions) {
            System.out.println(solution);
        }
    }
}
