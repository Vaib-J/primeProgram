package binarySearch;

public class ImplementLowerBoundAndUpperBound {


    public static void main(String[] args) {
        int[] arr  = {1,2,2,2,2,8,8,8,8,8};
        int k =  8;
        System.out.println(lowerBound(arr, k));
        System.out.println(upperBound(arr, k));
    }
    static int lowerBound(int[] arr, int k) {
        int n = arr.length;
        int low = 0;
        int high = n - 1;
        int ans = n;

        while(low <= high){
            int mid = low + (high - low) / 2;
            if(arr[mid] >= k) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    static int upperBound(int[] arr, int k){
        int n = arr.length;
        int low = 0;
        int high = n - 1;
        int ans = n;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(arr[mid] > k) {
                ans = mid;
                high = mid - 1;
            }
            else low = mid + 1;
        }
        return ans;
    }
}

