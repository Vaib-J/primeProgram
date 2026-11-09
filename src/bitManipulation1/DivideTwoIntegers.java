package bitManipulation1;

public class DivideTwoIntegers {
    public static void main(String[] args) {
        int d1 = -2147483648;
        int d2 = 2;
        System.out.println(divide(d1, d2));
    }
    public static int divide(int dividend, int divisor) {
        if (divisor == 0) return Integer.MAX_VALUE;
        if(dividend == divisor) return 1;
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
//        boolean sign = true;
//        if(dividend >= 0 && divisor < 0) sign = false;
//        else if(dividend <= 0 && divisor > 0) sign = false;
        boolean sign = (dividend < 0) ^ (divisor < 0);
        long n = Math.abs((long)dividend);
        long d = Math.abs((long) divisor);
        long ans = 0;
        while(n >= d){
            int cnt = 0;
            while(n >= (d << (cnt+1))){
                cnt++;
            }
            ans +=(1 << cnt);
            n -= (d << cnt);
        }
        System.out.println(ans);
        if(ans >= (1 << 31) && sign){
            return Integer.MAX_VALUE;
        }
        if(ans >= (1 << 31) && !sign){
            return Integer.MIN_VALUE;
        }

        return sign ? (int) ans :(int) -ans;
    }

}
