import java.util.*;

public class DFS_Iterative {



    public static List<String> dfsIterative(Map<String, List<String>> graph, String start, String target) {
        Deque<Map.Entry<String, List<String>>> stack = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();

        stack.push(Map.entry(start, List.of(start)));

        while (!stack.isEmpty()) {
            var entry = stack.pop();
            String node = entry.getKey();
            List<String> path = entry.getValue();

            if (node.equals(target)) {
                return path;
            }

            if (visited.contains(node)) {
                continue;
            }
            visited.add(node);

            for (String neighbor : graph.get(node)) {
                if (!visited.contains(neighbor)) {
                    List<String> newPath = new ArrayList<>(path);
                    newPath.add(neighbor);
                    stack.push(Map.entry(neighbor, newPath));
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

        List<String> path = dfsIterative(graph, "A", "G");
        System.out.println("DFS path from A to G: " + path);

    }
}
