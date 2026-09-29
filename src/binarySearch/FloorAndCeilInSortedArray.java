package binarySearch;

public class FloorAndCeilInSortedArray {
    public static void main(String[] args) {
        int[] arr = {3, 4, 4, 7, 8, 10};
        int x = 8;
        System.out.println(floor(arr,x));
        System.out.println(ceil(arr, x));
    }

    static int floor(int[] arr, int k) {
        int n = arr.length;
        int low = 0;
        int high = n - 1;
        int ans = n;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(arr[mid] <= k){
                ans = mid;
                low = mid + 1;
            } else{
                high = mid - 1;
            }
        }
        return arr[ans];
    }
    static int ceil(int[] arr, int k){
        int n = arr.length;
        int low = 0;
        int high = n - 1;
        int ans = n;
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(arr[mid] >= k) {
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        return arr[ans];
    }
}
