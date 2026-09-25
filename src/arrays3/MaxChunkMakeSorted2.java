package arrays3;

public class MaxChunkMakeSorted2 {
    public static void main(String[] args) {
        int a[] = {3,1,4,6,5,8,7};
        int b[]= {2,1,3,4,4};
        System.out.println(maxChunks2(b));
    }


    static int maxChunks2(int[] a){
        int n = a.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = a[0];
        right[n-1] = a[n-1];
        for(int i = 1; i < n; i++){
            left[i] = Math.max(left[i - 1], a[i]);
            right[n - i - 1] = Math.min(right[n - i], a[n - i - 1]);
        }

        int count = 0;
        for(int i = 0; i < n - 1; i++){
            if(left[i]  <= right[i+1]) count++;

        }
        return count + 1;
    }
}
