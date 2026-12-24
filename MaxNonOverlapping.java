import java.util.*;

public class MaxNonOverlapping {
    public static List<int[]> maxNonOverlapping(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        List<int[]> selected = new ArrayList<>();
        int lastEnd = Integer.MIN_VALUE;

        for (int[] interval : intervals) {
            if (interval[0] >= lastEnd) {
                selected.add(interval);
                lastEnd = interval[1];
            }
        }

        return selected;
    }

    public static void main(String[] args) {
        int[][] intervals = {
                {1, 3},
                {2, 4},
                {3, 5},
                {6, 8},
                {7, 9},
                {9, 10}
        };

        List<int[]> selected = maxNonOverlapping(intervals);

        System.out.println("Maximum set of non-overlapping intervals:");
        for (int[] interval : selected) {
            System.out.println("[" + interval[0] + ", " + interval[1] + "]");
        }
        System.out.println("Number selected: " + selected.size());
    }
}
