package binarySearch2;

public class FindTheSmallestDivisorGivenAThreshold {
    public static void main(String[] args) {
        int nums[] = {1,2,5,9};
        int t = 6;
        System.out.println(smallestDivisor(nums, t));
    }
    static int smallestDivisor(int[] nums, int threshold) {
        int totalSum = 0;
        int low = 0;
        int high = Integer.MIN_VALUE;
        for(int num : nums){
            totalSum += num;
            high = Math.max(high, num);
        }
        if(threshold >= totalSum) return 1;
        if (threshold == nums.length) {
            return high;
        }
        int ans = 0;
        while(low <= high){
            int mid = low + (high - low) / 2;

            if(sum(nums, mid) <= threshold){
                ans = mid;
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    static int sum(int[] nums, int d){
        int ans = 0;
        for(int i = 0; i < nums.length; i++){
            ans += (int) Math.ceil((double)nums[i] / (double) d );
        }
        return ans;
    }
}
