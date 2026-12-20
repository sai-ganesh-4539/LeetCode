class Solution {
    public int countSubarrays(int[] nums) {
        int ans = 0;
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) ans++;
            else set.add(num);
        }     
        return ans;
    }
}