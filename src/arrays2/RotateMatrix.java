package arrays2;

public class RotateMatrix {
    public static void main(String[] args) {
        int[][] mat = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9,10,11,12},
                {13,14,15,16}
        };
        int ans[][] = rotate(mat);
        rotateWithoutSpace(mat);
        for(int[] r : mat){
            for(int x : r){
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }

    static int[][] rotate(int[][] mat){
        int n = mat.length;
        int[][] ans = new int[n][n];
        for(int i = 0; i < n; i++){
            int col = n - i - 1;
            for(int j = 0; j < n; j++){
                int value = mat[i][j];
                ans[j][col] = value;
            }
        }
        return ans;
    }

    static void rotateWithoutSpace(int[][] mat){
        int n = mat.length;
        // o(n/2)
        for(int i = 0; i < n-1; i++){
            for(int j = i + 1; j < n; j++){
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
        // O(n * n)
        for(int i = 0; i < n; i++){
            int a = 0;
            int b = n - 1;
            while(a < b){
                int temp = mat[i][a];
                mat[i][a] = mat[i][b];
                mat[i][b] = temp;
                a++;
                b--;
            }
        }
        System.out.println();

    }
}
