import java.util.*;
public class BFS {
    public static List<String> bfs(Map<String, List<String>> graph, String start, String target) {
        Queue<Map.Entry<String, List<String>>> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(Map.entry(start, List.of(start)));
        visited.add(start);

        while (!queue.isEmpty()) {
            var entry = queue.poll();
            String node = entry.getKey();
            List<String> path = entry.getValue();

            if (node.equals(target)) {
                return path;
            }

            for (String neighbor : graph.get(node)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    List<String> newPath = new ArrayList<>(path);
                    newPath.add(neighbor);
                    queue.add(Map.entry(neighbor, newPath));
                }
            }
        }

        return null;
    }
    public static void main(String[] args) {
        Map<String, List<String>> graph = new LinkedHashMap<>();
        graph.put("A", Arrays.asList("B", "C"));
        graph.put("B", Arrays.asList("D", "E"));
        graph.put("C", Arrays.asList("F","G"));
        graph.put("D", Collections.emptyList());
        graph.put("E", Collections.emptyList());
        graph.put("F", Collections.emptyList());
        graph.put("G", Collections.emptyList());

        List<String> path = bfs(graph, "A", "G");
        System.out.println("DFS path from A to G: " + path);

    }
}
