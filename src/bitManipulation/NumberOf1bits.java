package bitManipulation;

public class NumberOf1bits {
    public static void main(String[] args) {
        int n = 11;
        int m = 128;

        int cnt = 0;
        while(n != 0){
            cnt++;
            n = n & (n-1);
        }
        System.out.println(cnt);
        cnt = 0;
        while(m > 1){
            cnt += (m&1);
            m = m >> 1;
        }
        if(m == 1) cnt++;
        System.out.println(cnt);
    }
}
