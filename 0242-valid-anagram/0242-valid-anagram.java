class Solution {
    public boolean isAnagram(String s, String t) {
        int[] x = new int[26];
        for (int i = 0; i < s.length(); i++) {
            x[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < t.length(); i++) {
            x[t.charAt(i) - 'a']--;
        }
        for (int r : x) {
            if (r != 0) return false;
        }
        return true;
    }
}