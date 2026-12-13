class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        int[] freq = new int[100];
        long ans = 0;
        for (int i = d; i < n; i++) {
            freq[sum(nums[i - d])]++;
            ans += freq[sum(nums[i])];
        }
        return ans;
    }
    private int sum(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}