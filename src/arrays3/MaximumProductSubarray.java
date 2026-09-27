package arrays3;

public class MaximumProductSubarray {
    public static void main(String[] args) {
        int[] a = {2,3,-2,4};
        System.out.println(maximumProductSubarray(a));
    }

    static int maximumProductSubarray(int [] a){
        int n = a.length;
        int max = Integer.MIN_VALUE;
        int prefix = 1, suffix = 1;
        for(int i = 0; i < a.length; i++){
            if(prefix == 0) prefix = 1;
            if(suffix == 0) suffix = 1;

            prefix *= a[i];
            suffix *= a[n - i  - 1];

            max = Math.max(max, Math.max(prefix, suffix));
        }
        return max;
    }
}
