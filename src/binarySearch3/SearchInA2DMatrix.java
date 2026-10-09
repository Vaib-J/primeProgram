package binarySearch3;

public class SearchInA2DMatrix {
    public static void main(String[] args) {
        int[][] mat = {
                {1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}
        };
        int target = 8;
        System.out.println(searchMatrix(mat, target));
    }

    static boolean searchMatrix(int[][] mat, int target) {
        int row = mat.length;
        int col = mat[0].length;

        for(int i = 0; i < row; i++){
            if(mat[i][0] <= target && target <= mat[i][col -1]){
                return bs(mat[i], target);
            }
        }

        return false;
    }

    static boolean bs(int[] arr, int target){
        int low = 0, high = arr.length;
        while(low <= high){
            int mid = low + (high - low ) / 2;
            if(arr[mid] == target) return true;
            else if(target <= arr[mid]) high = mid - 1;
            else low = mid + 1;
        }
        return false;
    }
    //optimal
    static boolean searchMatrixOp(int[][] mat, int target) {
        int row = mat.length;
        int col = mat[0].length;

        int low = 0, high = row * col - 1;

        while(low <= high) {
            int mid = low + (high - low ) / 2;
            int r = mid / col;
            int c = mid % col;
            if(mat[r][c] == target) return true;
            else if(target < mat[r][c]) high = mid - 1;
            else low = mid + 1;
        }
        return false;
    }
}
