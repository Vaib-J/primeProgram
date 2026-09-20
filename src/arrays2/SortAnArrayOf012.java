package arrays2;


public class SortAnArrayOf012 {
    public static void main(String[] args) {
        int a[] = {0,1,1,0,1,2,1,2,0,0,0};
        sortArray(a, a.length);
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);

        }
    }
    //optimal Dutch National Flag Algorithm
    static void sortArray(int[] arr, int n){
        int low = 0;
        int mid = 0;
        int high = n - 1;

        while(mid <= high){
            if(arr[mid] == 0){
                swap(arr, mid, low);
                mid++;
                low++;
            }

            else if(arr[mid] == 1){
                mid++;
            }
            else if(arr[mid] == 2){
                swap(arr, mid, high);
                high--;
            }
        }
    }
    static void swap(int[] a, int i, int j){
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
