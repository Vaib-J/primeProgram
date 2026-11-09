package bitManipulation;

public class CheckIthBitSetOrNot {
    public static void main(String[] args) {
        int n = 13;
        int i = 2;
        if((n & (1 << i)) != 0) System.out.println("True");
        else System.out.println("False");

        //
        if(((n >> i) & 1) != 0) System.out.println("Bit is Set");
        else System.out.println("Bit is not set");

    }
}
