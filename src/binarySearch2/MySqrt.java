package binarySearch2;

public class MySqrt {
    public static void main(String[] args) {
        int x = 8;
        System.out.println(mySqrt(x));
    }
    static int mySqrt(int x) {
        int low = 0, high = x;
        while(low <= high){
            long mid = low + (high - low) / 2;
            long val = mid * mid;
            if(val <= x){
                low = (int) mid  + 1;
            } else {
                high = (int)mid - 1;
            }
        }
        return high;
    }
}
