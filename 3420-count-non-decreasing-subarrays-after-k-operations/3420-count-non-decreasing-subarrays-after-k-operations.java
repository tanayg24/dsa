
class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;

        int LOG = 1;
        while ((1 << LOG) <= n) {
            LOG++;
        }

        // Prefix sums
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        // Find next strictly greater element
        int[] next = new int[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && nums[stack[top]] <= nums[i]) {
                top--;
            }

            next[i] = (top == -1) ? n : stack[top];
            stack[++top] = i;
        }

        // Binary lifting
        int[][] up = new int[LOG][n];
        long[][] sum = new long[LOG][n];

        for (int i = 0; i < n; i++) {
            up[0][i] = next[i];
            sum[0][i] = (long) nums[i] * (next[i] - i);
        }

        for (int j = 1; j < LOG; j++) {
            for (int i = 0; i < n; i++) {
                int mid = up[j - 1][i];

                if (mid == n) {
                    up[j][i] = n;
                    sum[j][i] = sum[j - 1][i];
                } else {
                    up[j][i] = up[j - 1][mid];

                    sum[j][i] =
                        sum[j - 1][i] + sum[j - 1][mid];
                }
            }
        }

        // Sliding window
        int left = 0;
        long answer = 0;

        for (int right = 0; right < n; right++) {

            while (left <= right &&
                   getCost(left, right, nums, prefix,
                           up, sum, LOG) > k) {
                left++;
            }

            answer += right - left + 1;
        }

        return answer;
    }

    private long getCost(
        int left,
        int right,
        int[] nums,
        long[] prefix,
        int[][] up,
        long[][] sum,
        int LOG
    ) {
        int node = left;
        long requiredSum = 0;

        // Calculate sum of prefix maximums
        for (int j = LOG - 1; j >= 0; j--) {
            if (up[j][node] <= right) {
                requiredSum += sum[j][node];
                node = up[j][node];
            }
        }

        requiredSum +=
            (long) nums[node] * (right - node + 1);

        // Original subarray sum
        long originalSum =
            prefix[right + 1] - prefix[left];

        return requiredSum - originalSum;
    }
}
