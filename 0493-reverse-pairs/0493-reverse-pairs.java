class Solution {
    static int count = 0;
    public int reversePairs(int[] nums) {
        count = 0;
        sort(nums, 0, nums.length - 1);
        return count;
    }
    private static void sort(int[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            sort(arr, l, m);
            sort(arr, m + 1, r);
            count(arr, l, m, r);
            merge(arr, l, m, r);
        }
    }
    private static void count(int[] arr, int l, int m, int r) {
        int j = m + 1;
        for (int i = l; i <= m; i++) {
            while (j <= r && (long) arr[i] > 2L * arr[j]) j++;
            count += j - (m + 1);
        }
    }
    private static void merge(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;
        int[] L = new int[n1];
        int[] R = new int[n2];
        System.arraycopy(arr, l, L, 0, n1);
        System.arraycopy(arr, m + 1, R, 0, n2);
        int i = 0;
        int j = 0;
        int k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }
}