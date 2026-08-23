package recursion;

public class LearnRecursionBasics {
    public static void main(String[] args) {
//        fun(4);
//        foo(4);
//        bar(3);
        System.out.println(sumOfN(5));
        System.out.println(fibonacci(8));
        System.out.println(nCr(2, 4));
        System.out.println(nCr(5,3));
    }

    static int sumOfN(int n){
        if(n == 1) return 1;
        return sumOfN(n - 1) + n;
    }

    static int fibonacci(int n) {
        if(n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n -2);
    }
    static int nCr(int n, int r){
        if(n == r || r == 0) return 1;
        return nCr(n-1,r-1) + nCr(n-1, r);
    }
    static int factorial(int n) {
        if(n <= 1) return 1;
        return n * factorial(n-1);
    }
    static void fun(int n) {
        if(n > 0) {
            System.out.println(n);
            fun(n-1);
        }
    }
    static void foo(int n) {
        if(n > 0) {
            foo(n-1);
            System.out.println(n);
        }
    }

    static void bar(int n) {
        if(n>0){
            System.out.println(n);
            bar(n-1);
            bar(n-1);
        }
    }
}
