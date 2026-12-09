class Solution {
    public void rotate(int[] arr, int d) {
        int n = arr.length;
        d = d % n;
        

        int[] temp = new int[d];

    
        for (int i = 0; i < d; i++) {
            temp[i] = arr[(n - d) + i];
        }

        for (int i = n - d - 1; i >= 0; i--) {
            arr[i + d] = arr[i];
        }

        for (int i = 0; i < d; i++) {
            arr[i] = temp[i];
        }
    }
}