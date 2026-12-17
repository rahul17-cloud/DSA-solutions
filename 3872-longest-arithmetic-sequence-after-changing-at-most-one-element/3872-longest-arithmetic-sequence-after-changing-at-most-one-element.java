class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        int ans = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
            ans = Math.max(ans, left[i]);
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
            ans = Math.max(ans, right[i]);
        }

        // Replacing one endpoint can extend the best subarray by 1 (up to n).
        ans = Math.min(n, ans + 1);

        // Try replacing each interior element nums[i].
        for (int i = 1; i < n - 1; i++) {
            int span = nums[i + 1] - nums[i - 1];
            if (span % 2 != 0) {
                continue;
            }
            int diff = span / 2;

            int leftLen = 1;
            if (i >= 2 && nums[i - 1] - nums[i - 2] == diff) {
                leftLen = left[i - 1];
            }

            int rightLen = 1;
            if (i + 2 < n && nums[i + 2] - nums[i + 1] == diff) {
                rightLen = right[i + 1];
            }

            ans = Math.max(ans, leftLen + 1 + rightLen);
        }

        return ans;
    }
}
