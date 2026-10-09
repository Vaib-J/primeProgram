package binarySearch2;

import java.util.Arrays;

public class AggressiveCows {
    public static void main(String[] args) {
        int[] cows = {0,3,4,7,9,10};
        int n = 4;
        System.out.println(aggressiveCows(cows, n));
    }


    static int aggressiveCows(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length;
        // min of all consecutive distance difference
        int low = 1;
        int high = nums[n-1] - nums[0];

        while(low <= high){
            int mid = low + (high - low )/ 2;
            if(canWePlace(nums, mid, k)){
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return high;
    }

    static boolean canWePlace(int[] nums, int dist, int cows){
        int cnt = 1, last = nums[0];
        for(int i = 1; i < nums.length; i++){
            if(nums[i] - last >= dist){
                cnt++;
                last = nums[i];
            }
            if(cnt >= cows) return true;
        }

        return false;
    }
}
