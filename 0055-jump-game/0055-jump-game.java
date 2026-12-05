class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        boolean[] dp = new boolean[nums.length];
        dp[n - 1] = true;
        for (int i = n - 2; i >= 0; i--) {
            int x = Math.min(n - 1, i + nums[i]);
            for (int j = i + 1; j <= x; j++) {
                if (dp[j] == true) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[0];
    }
}