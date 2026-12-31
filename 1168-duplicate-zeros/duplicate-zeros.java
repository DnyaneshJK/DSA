class Solution {
    public void duplicateZeros(int[] arr) {
        int n = arr.length;
        int zeros = 0;
        for (int k = 0; k < n; k++) {
            if (arr[k] == 0) zeros++;
        }

        int j = n - 1;

        for (int i = n - 1 + zeros; j >= 0; i--) {
            if (i < n) {
                arr[i] = arr[j];
            }

            if (arr[j] == 0) {
                i--;
                if (i < n && i >= 0) {
                    arr[i] = 0;
                }
            }

            j--;
        }
    }
}