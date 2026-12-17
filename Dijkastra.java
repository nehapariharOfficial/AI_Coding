import java.util.*;
public class Dijkastra {


    public static Map.Entry<Integer, List<String>> dijkstra(
            Map<String, List<Map.Entry<String, Integer>>> graph, String start, String target
    ) {
        record State(int cost, String node, List<String> path) {}

        PriorityQueue<State> heap = new PriorityQueue<>(Comparator.comparingInt(s -> s.cost));
        Set<String> visited = new HashSet<>();

        heap.add(new State(0, start, List.of(start)));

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
                    List<String> newPath = new ArrayList<>(current.path);
                    newPath.add(neighbor);
                    heap.add(new State(current.cost + weight, neighbor, newPath));
                }
            }
        }

        return Map.entry(Integer.MAX_VALUE, null);
    }

    public static void main(String[] args) {
        Map<String, List<Map.Entry<String, Integer>>> graph = new HashMap<>() {{
            put("A", List.of(Map.entry("B", 4), Map.entry("D", 2)));
            put("B", List.of(Map.entry("A", 4), Map.entry("C", 3), Map.entry("D", 1)));
            put("C", List.of(Map.entry("B", 3), Map.entry("E", 6)));
            put("D", List.of(Map.entry("A", 2), Map.entry("B", 1), Map.entry("E", 5), Map.entry("F", 3)));
            put("E", List.of(Map.entry("C", 6), Map.entry("D", 5), Map.entry("F", 2)));
            put("F", List.of(Map.entry("D", 3), Map.entry("E", 2)));
        }};

        var path = dijkstra(graph,"A","C");
        System.out.println("DFS path from A to G cost: " + path.getKey());
        System.out.println("DFS path from A to G: " + path.getValue());
    }
}
