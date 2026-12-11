class Solution {
    public boolean reorderedPowerOf2(int n) {
        int[] arr = new int[10];
        while (n > 0) {
            arr[n % 10]++;
            n = n / 10;
        }
        for (int i = 0; i < 31; i++) {
            int num = (int)Math.pow(2, i);
            int[] temp = new int[10];
            while (num > 0) {
                temp[num % 10]++;
                num = num / 10;
            }
            boolean flag = true;
            for (int j = 0; j < 10; j++) {
                if (arr[j] != temp[j]) {
                    flag = false;
                    break;
                }
            }
            if (flag) return true;
        }
        return false;
    }
}