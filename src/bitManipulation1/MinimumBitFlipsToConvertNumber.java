package bitManipulation1;

public class MinimumBitFlipsToConvertNumber {
    public static void main(String[] args) {
        System.out.println(minBitFlips(10, 7));
    }

    public static int minBitFlips(int start, int goal) {
        int n = start ^ goal;
        System.out.println(n);
        int cnt = 0;
        while(n != 0){
            cnt++;
            n = n & (n-1);
        }
        return cnt;
    }
}
