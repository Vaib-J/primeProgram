package binarySearch3;

public class FindPeakGrid {
    public static void main(String[] args) {
        // mat [[10,20,15],[21,30,14],[7,16,32]]
    }
    static int[] findPeakGrid(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        int low = 0;
        int high =  m - 1;
        while(low <= high){
            int mid = low + (high - low) / 2;
            int max = findMaxIndex(mat, mid, n, m);

            int left = mid - 1 >= 0 ? mat[max][mid - 1] : -1;
            int right = mid + 1 < m ? mat[max][mid+1] : -1;
            if(mat[max][mid] > left && mat[max][mid] > right){
                return new int[] {max, mid};
            } else if(mat[max][mid] < left) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return new int[] {-1,-1};
    }
    static int findMaxIndex(int[][] mat, int mid, int n, int m){
        int ans = -1;
        int index = 01;
        for(int i = 0; i < n; i++){
            if(mat[i][mid] > ans) {
                ans = mat[i][mid];
                index = i;
            }
        }
        return index;
    }
}
