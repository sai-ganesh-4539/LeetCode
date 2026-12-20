class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double x = 0.0;
        for (int i = 0; i < n; i++) {
            int mx = nums[i];
            int mn = nums[i];
            for (int j = i; j < n; j++) {
                mn = Math.min(mn, nums[j]);
                mx = Math.max(mx, nums[j]);
                x += (double) mx / mn;
            }
        }
        return x;
    }
}