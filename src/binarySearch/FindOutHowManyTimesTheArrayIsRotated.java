package binarySearch;

public class FindOutHowManyTimesTheArrayIsRotated {
    public static void main(String[] args) {
        int[] a = {4, 5, 6, 7, 0, 1, 2, 3};
        System.out.println(sol(a, a.length));
    }

    static int sol(int[] nums, int n){
        int low = 0;
        int high = n - 1;
        int ans = Integer.MAX_VALUE;
        int rotated = -1;

        while(low <= high){
            int mid =low + (high - low)/ 2;

            if(nums[low] <= nums[mid]){
                if(nums[low] < ans) {
                    rotated = low;
                    ans = nums[low];
                }
                low = mid + 1;
            }
            else {
                if(nums[mid] < ans){
                    rotated = mid;
                    ans = nums[mid];
                }
                high = mid - 1;
            }
        }
        return rotated;
    }
}
