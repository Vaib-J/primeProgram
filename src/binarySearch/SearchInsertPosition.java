package binarySearch;

public class SearchInsertPosition {
    public static void main(String[] args) {
        int[] a = {1,3,5,6};
        int target  = 4;
        System.out.println(searchInsertPosition(a, target));
    }

    static int searchInsertPosition(int nums[], int target){
        int low = 0;
        int high = nums.length - 1;
        int index = nums.length - 1;
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(nums[mid] >= target){
                index = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return index;
    }
}
