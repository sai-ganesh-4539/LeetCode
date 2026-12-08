class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            total += nums[i];
        }
        long left = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long right = total - left;
            long lavg = left / (i + 1);
            long ravg = 0;
            if (i != n - 1) ravg = right / (n - i - 1);
            long d = Math.abs(lavg - ravg);
            if (d < min) {
                min = d;
                ans = i;
            }
        }
        return ans;
    }
}