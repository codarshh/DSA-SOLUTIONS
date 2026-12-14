class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low = 0;
        int sum = 0;
        int result = Integer.MAX_VALUE;

        for (int high = 0; high < nums.length; high++) {
            sum += nums[high];
            // System.out.println(sum);
            
            while (sum >= target) {
                int len = high - low + 1;
                result = Math.min(result, len);
                sum -= nums[low];
                low++;
            }
        }
        if (result == Integer.MAX_VALUE) {
            return 0;
        }
        return result;
    }
}