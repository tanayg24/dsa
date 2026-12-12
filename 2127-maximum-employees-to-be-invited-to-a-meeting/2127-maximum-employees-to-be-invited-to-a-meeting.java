
import java.util.*;

class Solution {
    public int maximumInvitations(int[] favorite) {
        int n = favorite.length;

        int[] indegree = new int[n];
        int[] longestChain = new int[n];

        // Calculate indegree
        for (int i = 0; i < n; i++) {
            indegree[favorite[i]]++;
        }

        // Initially, every employee has a chain length of 1
        Arrays.fill(longestChain, 1);

        // Topological sorting: remove nodes not in cycles
        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int employee = queue.poll();
            int next = favorite[employee];

            longestChain[next] = Math.max(
                longestChain[next],
                longestChain[employee] + 1
            );

            indegree[next]--;

            if (indegree[next] == 0) {
                queue.offer(next);
            }
        }

        int maxCycle = 0;
        int totalPairs = 0;

        boolean[] visited = new boolean[n];

        // Find remaining cycles
        for (int i = 0; i < n; i++) {
            if (indegree[i] > 0 && !visited[i]) {

                List<Integer> cycle = new ArrayList<>();

                int current = i;

                while (!visited[current]) {
                    visited[current] = true;
                    cycle.add(current);
                    current = favorite[current];
                }

                int cycleSize = cycle.size();

                if (cycleSize == 2) {
                    // Add longest chains on both sides
                    int a = cycle.get(0);
                    int b = cycle.get(1);

                    totalPairs += longestChain[a] + longestChain[b];
                } else {
                    // Cycles of length 3 or more
                    maxCycle = Math.max(maxCycle, cycleSize);
                }
            }
        }

        return Math.max(maxCycle, totalPairs);
    }
}
