package recursionProblems2;

public class RecursionLIVEAndDoubts {
    public static void main(String[] args) {
        double a = 3.5;
        double b = 4.0;
        System.out.println(power(a, b));
        System.out.println(fastPower(a, 4, 30));
        System.out.println(fastPower(2, -2, 1));
    }
    static double power(double a, double b){
        if(b==0) return 1;
        return a * power(a, b -1);
    }
    static double fastPower(double a, int b, int m) {
        if(b == 0){
            return 1;
        }
        if(b < 0) return fastPower(1/a, Math.abs(b), m);
        if(b % 2 == 0){
            return fastPower((a % m * a % m) % m, b/2, m);
        } else {
            return ((a % m) * (fastPower(a, b-1, m) % m)) % m  ;
        }
    }
}
