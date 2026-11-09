package bitManipulation;

public class ToggleIthBit {
    public static void main(String[] args) {
        int n = 12;
        int i = 2;
        System.out.println((n ^ (1 << i)));
    }
}
