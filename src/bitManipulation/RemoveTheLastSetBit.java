package bitManipulation;

public class RemoveTheLastSetBit {
    public static void main(String[] args) {
        int n = 13;
        System.out.println((n & (n-1)));
    }
}
