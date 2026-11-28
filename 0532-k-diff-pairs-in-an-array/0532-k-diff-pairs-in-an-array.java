class Solution {
    public int findPairs(int[] nums, int k) {
        Arrays.sort(nums);
        int count = 0;
        int i = 0;
        int j = 1;
        while (j < nums.length) {
            if (i == j || nums[j] - nums[i] < k) j++;
            else if (nums[j] - nums[i] > k) i++;
            else {
                count++;
                int a = nums[i];
                int b = nums[j];
                //lets skip duplicate pairs
                while (i < nums.length && nums[i] == a) i++;
                while (j < nums.length && nums[j] == b) j++;
            }
        }
        return count;
    }
}