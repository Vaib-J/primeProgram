package arrays1;

public class multipleRotateLeft {
    public static void main(String[] args) {
        int a[] = {1,2,3,4,5};
        int b[] = {2,3};
        int ans[][] = new int[b.length][a.length];

        //bruteforce(a, 3);

    }

    static void mutipleRotations(int a[], int b[]){
        int n = a.length;
        int m = b.length;
        int ans[][] = new int[m][n];
        int temp[] = new int[2*n];
        for(int i = 0; i < n;i++){
            temp[i] = a[i];
            temp[i+n] = a[i];
        }


    }

    static void bruteforce(int[] a, int k){
        for(int i = 0; i < k; i++){
            int temp = a[0];
            for(int j = 0; j < a.length - 1; j++){
                a[j] = a[j+1];
            }
            a[a.length - 1] = temp;
        }
    }

    static void printArray(int a[]){
        for(int x : a){
            System.out.print(x + " ");
        }
    }
}
