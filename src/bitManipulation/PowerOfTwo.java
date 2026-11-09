package bitManipulation;

public class PowerOfTwo {
    public static void main(String[] args) {
        int n = 13;
        int m = 16;
        System.out.println(((n&(n-1)) == 0));
        System.out.println(((m&(m-1)) == 0));
    }
}
