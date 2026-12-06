class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int n = candies.length;
        int max = 0;
        List<Boolean> result = new ArrayList<>();
        for (int num : candies) {
            if (num > max) max = num;
        }
        for (int i = 0; i < n; i++){
            candies[i] += extraCandies;
        }
        for (int i = 0; i < n; i++) {
            if (candies[i] >= max) result.add(true);
            else result.add(false);
        }
        return result;
    }
}