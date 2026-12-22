class Solution {
    public int minDeletion(String s, int k) {
        char[] freq = new char[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        Arrays.sort(freq);
        int d = 0;
        int x = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) x++;
        }
        if (x <= k) return 0;
        int r = x - k;
        for (int i = 0; i < 26 && r > 0; i++) {
            if (freq[i] > 0) {
                d += freq[i];
                r--;
            }
        }
        return d;
    }
}