import java.util.*;

public class FirstFitDecreasing {
    public static int firstFitDecreasing(int[] items, int binCapacity) {
        Integer[] sorted = Arrays.stream(items).boxed().toArray(Integer[]::new);
        Arrays.sort(sorted, Collections.reverseOrder());
        List<Integer> bins = new ArrayList<>();

        for (int item : sorted) {
            boolean placed = false;
            for (int i = 0; i < bins.size(); i++) {
                if (bins.get(i) + item <= binCapacity) {
                    bins.set(i, bins.get(i) + item);
                    placed = true;
                    break;
                }
            }

            if (!placed) {
                bins.add(item);
            }
        }

        return bins.size();
    }

    public static void main(String[] args) {
        int[] items = {7, 5, 5, 4, 3, 2, 2};
        int binCapacity = 10;
        int totalSize = Arrays.stream(items).sum();
        int binsRequired = firstFitDecreasing(items, binCapacity);

        System.out.println("Items: " + Arrays.toString(items));
        System.out.println("Total size: " + totalSize);
        System.out.println("Bin size: " + binCapacity);
        System.out.println("Bins required (First Fit Decreasing): " + binsRequired);
    }
}
