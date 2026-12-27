import java.util.*;
class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;

        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        Deque<Integer> dq = new ArrayDeque<>();

        int minLen = Integer.MAX_VALUE;

        for (int i = 0; i <= n; i++) {

            // Check whether the current prefix gives a valid subarray
            while (!dq.isEmpty() &&
                   prefix[i] - prefix[dq.peekFirst()] >= k) {

                minLen = Math.min(minLen, i - dq.peekFirst());

                dq.pollFirst();
            }

            // Remove unnecessary prefix indices
            while (!dq.isEmpty() &&
                   prefix[i] <= prefix[dq.peekLast()]) {

                dq.pollLast();
            }

            dq.offerLast(i);
        }

        return minLen == Integer.MAX_VALUE ? -1 : minLen;
    }
}