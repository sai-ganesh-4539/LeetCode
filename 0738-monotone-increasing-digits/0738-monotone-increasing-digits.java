class Solution {
    public int monotoneIncreasingDigits(int n) {
        String s = String.valueOf(n);
        char[] arr = s.toCharArray();
        int m = arr.length;
        int mark = arr.length;
        for (int i = m - 2; i >= 0; i--) {
            if (arr[i] > arr[i + 1]) {
                arr[i]--;
                mark = i + 1;
            }
        }
        for (int i = mark; i < m; i++) {
            arr[i] = '9';
        }
        return Integer.parseInt(new String(arr));
    }
}