package binarySearch2;

public class PaintersPartition {
    public static void main(String[] args) {
        int A  = 2;
        int B = 5;
        int[] C = {1,10};

        System.out.println(paint(A,B,C));


    }
    static int paint(int A, int B, int[] C) {
        // Your code goes here
        int n = C.length;
        long low = Integer.MIN_VALUE;
        long high = 0;
        for(int c : C){
            low = Math.max(c, low);
            high = high + c;
        }
        while(low <= high){
            long mid = low + (high - low ) / 2;
            int a = maxPaint(C, mid);
            if(a > A){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return (int) (((double)low * (double) B) % 10000003) ;
    }

    static int maxPaint(int[] C, long boards){
        int painter = 1;
        long value = 0;
        for(int i = 0; i < C.length; i++){
            if(value + C[i] <= boards){
                value += C[i];
            } else {
                painter++;
                value = C[i];
            }
        }
        return painter;
    }
}
