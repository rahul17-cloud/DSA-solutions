import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        
        long limit = 100000L;
        
        // Three candidate pairs from the original array
        long pair1 = (long) nums[n - 1] * nums[n - 2]; // Two largest
        long pair2 = (long) nums[0] * nums[1];         // Two smallest
        long pair3 = (long) nums[0] * nums[n - 1];     // Smallest and largest
        
        long maxProd = Long.MIN_VALUE;
        
        // Test multiplying each pair by both +10^5 and -10^5
        long[] pairs = {pair1, pair2, pair3};
        for (long p : pairs) {
            maxProd = Math.max(maxProd, p * limit);
            maxProd = Math.max(maxProd, p * -limit);
        }
        
        return maxProd;
    }
}
