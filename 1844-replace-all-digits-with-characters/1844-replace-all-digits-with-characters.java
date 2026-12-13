class Solution {
    public String replaceDigits(String s) {
        char[] c = s.toCharArray();
        int n = c.length;
        for (int i = 1; i < n; i += 2) {
            c[i] = (char) (c[i - 1] + (c[i] - '0'));
        }
        return new String(c);
    }
}