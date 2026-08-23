package recursionProblems2;

public class MatrixPathProblem {
    public static void main(String[] args) {
        System.out.println(martrixPaths(3,3));
    }
    static int martrixPaths(int n, int m) {
        if(n == 1 || m == 1) return 1;
        return martrixPaths(n - 1, m) + martrixPaths(n, m - 1);
    }
}
