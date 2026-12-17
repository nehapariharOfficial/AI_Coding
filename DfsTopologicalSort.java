import java.util.*;

public class DfsTopologicalSort {
    private static final int UNVISITED = 0, IN_PROGRESS = 1, DONE = 2;

    public static List<Integer> topologicalSortDfs(int numNodes, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numNodes; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
        }

        int[] state = new int[numNodes];
        List<Integer> result = new ArrayList<>();

        for (int node = 0; node < numNodes; node++) {
            if (state[node] == UNVISITED) {
                if (!dfs(node, adj, state, result)) {
                    return null;
                }
            }
        }

        Collections.reverse(result);
        return result;
    }

    private static boolean dfs(int node, List<List<Integer>> adj, int[] state, List<Integer> result) {
        if (state[node] == IN_PROGRESS) return false;
        if (state[node] == DONE) return true;

        state[node] = IN_PROGRESS;
        for (int neighbor : adj.get(node)) {
            if (!dfs(neighbor, adj, state, result)) {
                return false;
            }
        }
        state[node] = DONE;
        result.add(node);
        return true;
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

        List<Integer> order = topologicalSortDfs(numNodes, edges);
        if (order == null) {
            System.out.println("The directed graph contains a cycle.");
        } else {
            System.out.println("DFS topological order: " + order);
        }
    }
}
