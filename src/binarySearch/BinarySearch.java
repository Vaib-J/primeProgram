package binarySearch;

public class BinarySearch {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 2, 2, 8, 8};
        int k = 8;
        System.out.println(bs(a, k));
    }

    static int bs(int[] arr, int target){
        int left = 0;
        int right = arr.length - 1;

        while(left <= right){
            int mid = left + (right - left) / 2;
            if(arr[mid] == target) return mid;
            else if(target > arr[mid]) left = mid + 1;
            else{
                right = mid - 1;
            }
        }
        return -1;
    }
}
