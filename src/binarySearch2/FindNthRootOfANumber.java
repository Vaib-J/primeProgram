package binarySearch2;

public class FindNthRootOfANumber {
    public static void main(String[] args) {
        int n = 3, m = 27;
        System.out.println(NthRoot(n, m));
    }
    static int NthRoot(int N, int M) {
        int low = 1;
        int high = M;

        while(low <= high){
            int mid = low + (high - low) / 2;
            double val = Math.pow(mid, N);
            if(val == (double) M) return mid;
            else if(val < (double)M) low = mid + 1;
            else high = mid - 1;
        }

        return -1;
    }
}
