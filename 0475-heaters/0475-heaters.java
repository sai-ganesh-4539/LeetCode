class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(heaters);
        int ans = 0;
        for (int i = 0; i < houses.length; i++) {
            int x = houses[i];
            int l = 0;
            int r = heaters.length - 1;
            int minDist = Integer.MAX_VALUE;
            while (l <= r) {
                int mid = l + (r - l) / 2;
                int dist = Math.abs(x - heaters[mid]);
                minDist = Math.min(minDist, dist);
                if (heaters[mid] < x) {
                    l = mid + 1;
                } else if (heaters[mid] > x) {
                    r = mid - 1;
                } else {
                    minDist = 0;
                    break;
                }
            }
            ans = Math.max(ans, minDist);
        }
        return ans;
    }
}