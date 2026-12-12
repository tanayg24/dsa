
import java.util.*;

class Solution {
    public List<List<Integer>> getAncestors(int n, int[][] edges) {

        List<List<Integer>> graph = new ArrayList<>();
        int[] indegree = new int[n];

        // Build adjacency list
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            indegree[v]++;
        }

        // Store ancestors of every node
        boolean[][] ancestors = new boolean[n][n];

        // Topological sorting
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int u = queue.poll();

            for (int v : graph.get(u)) {

                // u is an ancestor of v
                ancestors[v][u] = true;

                // All ancestors of u are also ancestors of v
                for (int i = 0; i < n; i++) {
                    if (ancestors[u][i]) {
                        ancestors[v][i] = true;
                    }
                }

                indegree[v]--;

                if (indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        // Build sorted answer
        List<List<Integer>> answer = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            List<Integer> list = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                if (ancestors[i][j]) {
                    list.add(j);
                }
            }

            answer.add(list);
        }

        return answer;
    }
}
