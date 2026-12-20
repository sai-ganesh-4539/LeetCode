class Solution {
    public int countSubarrays(int[] nums) {
        int ans = 0;
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num)) ans++;
        }     
        return ans;
    }
}