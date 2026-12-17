
import java.util.*;
import java.util.function.BiFunction;
public class A_Search {


    public static Map.Entry<Integer, List<String>> astar(
            Map<String, List<Map.Entry<String, Integer>>> graph,
            String start,
            String target,
            BiFunction<String, String, Integer> heuristic
    ) {
        record State(int priority, int cost, String node, List<String> path) {}

        PriorityQueue<State> heap = new PriorityQueue<>(Comparator.comparingInt(s -> s.priority));
        Set<String> visited = new HashSet<>();

        heap.add(new State(heuristic.apply(start, target), 0, start, List.of(start)));

        while (!heap.isEmpty()) {
            State current = heap.poll();

            if (current.node.equals(target)) {
                return Map.entry(current.cost, current.path);
            }

            if (visited.contains(current.node)) {
                continue;
            }
            visited.add(current.node);

            for (var edge : graph.get(current.node)) {
                String neighbor = edge.getKey();
                int weight = edge.getValue();
                if (!visited.contains(neighbor)) {
                    int newCost = current.cost + weight;
                    int priority = newCost + heuristic.apply(neighbor, target);
                    List<String> newPath = new ArrayList<>(current.path);
                    newPath.add(neighbor);
                    heap.add(new State(priority, newCost, neighbor, newPath));
                }
            }
        }

        return Map.entry(Integer.MAX_VALUE, null);
    }

    public static int manhattanDistance(int[] a, int[] b) {
        return Math.abs(a[0] - b[0]) + Math.abs(a[1] - b[1]);
    }

    public static double euclideanDistance(int[] a, int[] b) {
        return Math.sqrt(Math.pow(a[0] - b[0], 2) + Math.pow(a[1] - b[1], 2));
    }

    public static void main(String[] args) {

    }
}
