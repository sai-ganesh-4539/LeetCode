class Solution {
    public int secondHighest(String s) {
        int a = -1;
        int b = -1;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int num = ch - '0';
                if (num > a) {
                    b = a;
                    a = num;
                } else if (num < a && num > b) {
                    b = num;
                }
            }
        }
        return b;
    }
}