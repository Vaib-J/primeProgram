package binarySearch2;

public class FindTheSmallestDivisorGivenAThreshold {
    public static void main(String[] args) {
        int nums[] = {1,2,5,9};
        int t = 6;
        System.out.println(smallestDivisor(nums, t));
    }
    static int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int n = nums.length;
        int high = Integer.MIN_VALUE;

        for(int i =0; i < n; i++){
            high = Math.max(high, nums[i]);
        }
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(sum(nums, mid, threshold)){
                high = mid  - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    static boolean sum(int[] nums, int d, int t){
        int ans = 0;
        for(int i = 0; i < nums.length; i++){
            ans += (int) Math.ceil((double)nums[i] / (double) d );
            if (ans > t) return false;
        }
        return ans <= t;
    }
//    static int sum(int[] nums, int d){
//        int ans = 0;
//        for(int i = 0; i < nums.length; i++){
//            ans += (int) Math.ceil((double)nums[i] / (double) d );
//        }
//        return ans;
//    }
}
