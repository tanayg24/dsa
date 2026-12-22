
import java.util.*;

class Solution {
    public int findMaximumLength(int[] nums) {
        int n = nums.length;

        long[] prefix = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            prefix[i] = prefix[i - 1] + nums[i - 1];
        }

        // Key: minimum prefix threshold (reach)
        // Value: {maximum groups, ending index}
        TreeMap<Long, int[]> map = new TreeMap<>();

        map.put(0L, new int[]{0, 0});

        int[] dp = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            // Find the best previous state
            Map.Entry<Long, int[]> entry =
                map.floorEntry(prefix[i]);

            int groups = entry.getValue()[0];
            int j = entry.getValue()[1];

            dp[i] = groups + 1;

            // Threshold for this new state
            long reach = 2L * prefix[i] - prefix[j];

            // Check whether this state is dominated
            Map.Entry<Long, int[]> floor =
                map.floorEntry(reach);

            if (floor != null &&
                floor.getValue()[0] > dp[i]) {
                continue;
            }

            // Remove states dominated by current state
            Map.Entry<Long, int[]> next =
                map.ceilingEntry(reach);

            while (next != null &&
                   next.getValue()[0] <= dp[i]) {

                map.remove(next.getKey());
                next = map.ceilingEntry(reach);
            }

            map.put(reach, new int[]{dp[i], i});
        }

        return dp[n];
    }
}
