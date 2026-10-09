package binarySearch2;

public class SplitArrayLargestSum {
    public static void main(String[] args) {
        int[] n = {7,2,5,10,8};
        int k = 2;
        System.out.println(splitArray(n,k));
    }
    static int splitArray(int[] nums, int k) {
        int n = nums.length;
        if(k > n) return -1;
        int low = Integer.MIN_VALUE;
        int high = 0;
        for(int num : nums){
            low = Math.max(low, num);
            high += num;
        }
        while(low <= high){
            int mid = low + (high - low ) / 2;
            int arr  = split(nums, mid);
            if(arr > k){
                low = mid + 1;
            } else high = mid - 1;
        }
        return  low;
    }
    static int split(int[] nums, int max){
        int painters = 1;
        int value = 0;
        for(int i = 0; i < nums.length; i++){
            if(value + nums[i] <= max){
                value += nums[i];
            }else {
                value = nums[i];
                painters += 1;
            }
        }
        return painters;
    }
}
