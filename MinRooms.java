import java.util.*;

public class MinRooms {
    public static int minRooms(int[][] intervals) {
        if (intervals.length == 0) return 0;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> heap = new PriorityQueue<>();

        for (int[] interval : intervals) {
            if (!heap.isEmpty() && heap.peek() <= interval[0]) {
                heap.poll();
            }
            heap.offer(interval[1]);
        }

        return heap.size();
    }

    public static void main(String[] args) {
        // Each interval is {arrival time, departure time} for one guest.
        int[][] guestIntervals = {
                {9, 10},
                {9, 12},
                {10, 11},
                {11, 12}
        };

        int roomsNeeded = minRooms(guestIntervals);

        System.out.println("Guest stay intervals (arrival, departure):");
        for (int[] interval : guestIntervals) {
            System.out.println("(" + interval[0] + ", " + interval[1] + ")");
        }
        System.out.println("Minimum hotel rooms required: " + roomsNeeded);
    }
}
