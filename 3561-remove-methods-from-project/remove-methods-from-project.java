
import java.util.*;

class Solution {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {

        List<List<Integer>> graph = new ArrayList<>();

        for (int method = 0; method < n; method++) {
            graph.add(new ArrayList<>());
        }

        // Build adjacency list
        for (int[] call : invocations) {
            graph.get(call[0]).add(call[1]);
        }

        // Find suspicious methods using DFS
        boolean[] suspicious = new boolean[n];

        dfs(k, graph, suspicious);

        // Check whether an outside method invokes a suspicious method
        for (int[] call : invocations) {
            int from = call[0];
            int to = call[1];

            if (!suspicious[from] && suspicious[to]) {
                List<Integer> result = new ArrayList<>();

                for (int method = 0; method < n; method++) {
                    result.add(method);
                }

                return result;
            }
        }

        // Return non-suspicious methods
        List<Integer> result = new ArrayList<>();

        for (int method = 0; method < n; method++) {
            if (!suspicious[method]) {
                result.add(method);
            }
        }

        return result;
    }

    private void dfs(int method, List<List<Integer>> graph,
                     boolean[] suspicious) {

        suspicious[method] = true;

        for (int next : graph.get(method)) {
            if (!suspicious[next]) {
                dfs(next, graph, suspicious);
            }
        }
    }
}
