import java.util.*;

public class FirstFitDecreasing2D {
    public static int firstFitDecreasing2D(int[][] items, int cpuCap, int memCap) {
        Arrays.sort(items, (a, b) -> {
            double aMax = Math.max((double) a[0] / cpuCap, (double) a[1] / memCap);
            double bMax = Math.max((double) b[0] / cpuCap, (double) b[1] / memCap);
            return Double.compare(bMax, aMax);
        });

        List<Integer> binsCpu = new ArrayList<>();
        List<Integer> binsMem = new ArrayList<>();

        for (int[] item : items) {
            boolean placed = false;
            for (int i = 0; i < binsCpu.size(); i++) {
                if (binsCpu.get(i) + item[0] <= cpuCap && binsMem.get(i) + item[1] <= memCap) {
                    binsCpu.set(i, binsCpu.get(i) + item[0]);
                    binsMem.set(i, binsMem.get(i) + item[1]);
                    placed = true;
                    break;
                }
            }

            if (!placed) {
                binsCpu.add(item[0]);
                binsMem.add(item[1]);
            }
        }

        return binsCpu.size();
    }

    public static void main(String[] args) {
        int cpuCapacity = 10;
        int memoryCapacity = 16;
        // Each row is one task: {CPU demand, memory demand}.
        int[][] items = {
                {4, 4},
                {6, 8},
                {2, 6},
                {5, 3},
                {3, 5}
        };

        double maximumNormalizedDemand = 0.0;
        System.out.println("Task demands (CPU, memory) and normalized demand:");
        for (int i = 0; i < items.length; i++) {
            double normalizedDemand = Math.max(
                    (double) items[i][0] / cpuCapacity,
                    (double) items[i][1] / memoryCapacity);
            maximumNormalizedDemand = Math.max(maximumNormalizedDemand, normalizedDemand);
            System.out.printf("Task %d: (%d, %d), normalized demand = %.2f%n",
                    i + 1, items[i][0], items[i][1], normalizedDemand);
        }

        int[][] itemsForPacking = Arrays.stream(items)
                .map(int[]::clone)
                .toArray(int[][]::new);
        int binsRequired = firstFitDecreasing2D(itemsForPacking, cpuCapacity, memoryCapacity);

        System.out.println("CPU capacity per bin: " + cpuCapacity);
        System.out.println("Memory capacity per bin: " + memoryCapacity);
        System.out.printf("Maximum normalized resource demand: %.2f%n", maximumNormalizedDemand);
        System.out.println("Bins required: " + binsRequired);
    }
}
