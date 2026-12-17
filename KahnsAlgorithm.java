import java.util.*;

public class KahnsAlgorithm {
    public static List<Integer> topologicalSortKahn(int numNodes, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] inDegree = new int[numNodes];

        for (int i = 0; i < numNodes; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            inDegree[edge[1]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int node = 0; node < numNodes; node++) {
            if (inDegree[node] == 0) {
                queue.add(node);
            }
        }

        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);
            for (int neighbor : adj.get(node)) {
                inDegree[neighbor]--;
                if (inDegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        if (result.size() != numNodes) {
            return null;
        }
        return  result;
    }

    public static void main(String[] args) {
        int numNodes = 6;
        int[][] edges = {
                {5, 2},
                {5, 0},
                {4, 0},
                {4, 1},
                {2, 3},
                {3, 1}
        };

        List<Integer> order = topologicalSortKahn(numNodes, edges);
        System.out.println("Topological order: " + order);
    }
}
