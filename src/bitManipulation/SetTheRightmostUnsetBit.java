package bitManipulation;

public class SetTheRightmostUnsetBit {
    public static int setRightmostUnsetBit(int n) {
        // Your code goes here
        if((n & n+1) == 0) return n;
        return n | (n+1);
    }

    public static void main(String[] args) {
        System.out.println(setRightmostUnsetBit(11));
        System.out.println(setRightmostUnsetBit(3));
    }
}
