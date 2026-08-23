package recursion;

public class recursionProblems {
    public static void main(String[] args) {
        System.out.println(nCr(5,4));
        System.out.println(nCr(5,3));

        System.out.println(josephus(3,2));
    }

    static int josephus(int n, int k) {
        return josephusHelper(n, k) + 1;
    }
    static int josephusHelper(int n, int k) {
        if(n == 1) return 0;
        return (josephusHelper(n - 1, k) + k ) % n;
    }
    static int nCr(int n, int r){
        if(n == r || r == 0) return 1;
        return nCr(n-1,r-1) + nCr(n-1, r);
    }
}
