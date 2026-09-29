package binarySearch;

import static binarySearch.ImplementLowerBoundAndUpperBound.lowerBound;
import static binarySearch.ImplementLowerBoundAndUpperBound.upperBound;

public class FirstAndLastOccurrences {
    public static void main(String[] args) {
        int[] arr = {2,4,8,8,8,11,13};
        int[] ans = firstAnsLastPosition(arr, arr.length, 8);
        System.out.println(firstOccurrence(arr, 8) + " " + lastOccurrence(arr, 8));
        System.out.println(ans[0] + " " + ans[1]);
    }
    static int[] firstAnsLastPosition(int[] arr, int n, int k){
        int lb = lowerBound(arr, k);
        if(lb == n || arr[lb] != k) return new int[] {-1,-1};
        return new int[] {lb, upperBound(arr, k) - 1};
    }

    static int firstOccurrence(int[] arr, int k){
        int n = arr.length;

        int low = 0;
        int high = n - 1;
        int ans = -1;

        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(arr[mid] == k) {
                ans = mid;
                high = mid - 1;
            }
            else if(arr[mid] > k){
                high = mid - 1;
            } else low = mid + 1;
        }
        return  ans;
    }

    static int lastOccurrence(int[] arr, int k){
        int n = arr.length;

        int low = 0;
        int high = n - 1;
        int ans = -1;

        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(arr[mid] == k) {
                ans = mid;
                low = mid + 1;
            }
            else if(arr[mid] > k){
                high = mid - 1;
            } else low = mid + 1;
        }
        return  ans;
    }
}
