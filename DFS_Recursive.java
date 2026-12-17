import java.util.*;

public class DFS_Recursive {
    public static List<String> dfs(Map<String, List<String>> graph, String start, String target, Set<String> visited) {
        if (visited == null) {
            visited = new HashSet<>();
        }

        visited.add(start);
        if (start.equals(target)) {
            return new ArrayList<>(List.of(start));
        }

        for (String neighbor : graph.get(start)) {
            if (!visited.contains(neighbor)) {
                List<String> result = dfs(graph, neighbor, target, visited);
                System.out.println("Result "+result);
                if (result != null) {
                    result.add(0, start);
                    return result;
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

        List<String> path = dfs(graph, "A", "G", new HashSet<>());
        System.out.println("DFS path from A to G: " + path);
    }
}