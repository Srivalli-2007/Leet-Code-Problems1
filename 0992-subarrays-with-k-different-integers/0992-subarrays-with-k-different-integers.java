import java.util.*;

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        int n = nums.length;
        int l1 = 0, l2 = 0;
        int c1 = 0, c2 = 0;

        HashMap<Integer, Integer> h1 = new HashMap<>();
        HashMap<Integer, Integer> h2 = new HashMap<>();

        for (int r = 0; r < n; r++) {

            // At most K distinct integers
            h1.put(nums[r], h1.getOrDefault(nums[r], 0) + 1);

            while (h1.size() > k) {
                h1.put(nums[l1], h1.get(nums[l1]) - 1);

                if (h1.get(nums[l1]) == 0)
                    h1.remove(nums[l1]);

                l1++;
            }

            c1 += r - l1 + 1;

            // At most K-1 distinct integers
            h2.put(nums[r], h2.getOrDefault(nums[r], 0) + 1);

            while (h2.size() > k - 1) {
                h2.put(nums[l2], h2.get(nums[l2]) - 1);

                if (h2.get(nums[l2]) == 0)
                    h2.remove(nums[l2]);

                l2++;
            }

            c2 += r - l2 + 1;
        }

        return c1 - c2;
    }
}