package binarySearch3;

public class FindRowWithMaximum1s {
    public static void main(String[] args) {
        int[][] m = {
                {1,1,1}, {0,0,1}, {0,0,0}
        };
        System.out.println(rowWithMax1s(m));
    }
    static int rowWithMax1s(int[][] mat) {
        int m = mat[0].length;
        int n = mat.length;

        int cnt_max = 0;
        int index = -1;
        // n x log2 M
        for(int i = 0; i < n; i++){
            int cnt_ones = m - lowerBound(mat[i], m, 1);
            if(cnt_ones > cnt_max){
                index = i;
                cnt_max = cnt_ones;
            }
        }
        return index;
    }

    static int lowerBound(int[] arr, int n, int k){
        int low = 0, high = n-1;
        int ans = n;
        while(low <= high){
            int mid = (low + high) / 2;
            if(arr[mid] >= k){
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}
