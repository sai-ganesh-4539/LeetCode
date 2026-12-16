class Solution {
    public String longestPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        sb.append("^");
        for (int i = 0; i < s.length(); i++) {
            sb.append("#");
            sb.append(s.charAt(i));
        }
        sb.append("#$");
        String str = sb.toString();
        int[] P = new int[str.length()];
        int center = 0;
        int right = 0;
        for (int i = 1; i < str.length() - 1; i++) {
            int mirror = 2 * center - i;
            if (i < right) {
                P[i] = Math.min(right - i, P[mirror]);
            }
            while (str.charAt(i + P[i] + 1) == str.charAt(i - P[i] - 1)) {
                P[i]++;
            }
            if (i + P[i] > right) {
                center = i;
                right = i + P[i];
            }
        }
        int maxLen = 0;
        int centerIndex = 0;
        for (int i = 1; i < P.length - 1; i++) {
            if (P[i] > maxLen) {
                maxLen = P[i];
                centerIndex = i;
            }
        }
        int start = (centerIndex - maxLen) / 2;
        String x = s.substring(start, start + maxLen);
        return x;
    }
}