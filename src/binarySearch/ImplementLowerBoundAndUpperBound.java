package binarySearch;

public class ImplementLowerBoundAndUpperBound {


    public static void main(String[] args) {
        int[] arr  = {1,2,2,2,2,8,8,8,8,8};
        int k =  8;
        System.out.println(lowerBound(arr, k));
        System.out.println(upperBound(arr, k));
    }
    static int lowerBound(int[] arr, int k) {
        int index = -1;
        int low = 0;
        int high = arr.length - 1;

        while(low <= high){
            int mid = low + (high - low) / 2;
            if(arr[mid] == k) index = mid;
            if(k <= arr[mid]) high = mid - 1;
            else low = mid + 1;
        }
        return index;
    }

    static int upperBound(int[] arr, int k){
        int index = -1;
        int low = 0;
        int high = arr.length - 1;

        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(arr[mid] == k) index = mid;
            if(k >= arr[mid]) low = mid + 1;
            else high = mid - 1;
        }
        return index;
    }
}

