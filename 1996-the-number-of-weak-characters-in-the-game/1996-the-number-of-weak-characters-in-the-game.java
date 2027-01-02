class Solution {
    public int numberOfWeakCharacters(int[][] properties) {
        Arrays.sort(properties, (a, b) -> {
            if (a[0] == b[0]) {
                return a[1] - b[1];
            }
            return b[0] - a[0];
        });
        int maxDefense = 0;
        int count = 0;
        for (int i = 0; i < properties.length; i++) {
            if (properties[i][1] < maxDefense) {
                count++;
            }
            maxDefense = Math.max(maxDefense, properties[i][1]);
        }
        return count;
    }
}