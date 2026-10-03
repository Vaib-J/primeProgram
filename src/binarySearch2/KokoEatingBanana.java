package binarySearch2;

public class KokoEatingBanana {
    public static void main(String[] args) {
        int[] nums = {3,6,7,11};
        int h = 8;

        System.out.println(minEatingSpeed(nums, h));
    }
    static int minEatingSpeed(int[] piles, int h) {
        int n = max(piles);
        int low = 1, high = n;
        while(low <= high){
            int mid = low + (high - low) / 2;
            int totalhrs = hours(piles, mid);
            if(totalhrs <= h) {
                high = mid - 1;
            } else{
                low = mid + 1;
            }
        }
        return low;
    }
    static int max(int[] nums){
        int max = nums[0];
        for(int i = 1; i < nums.length; i++){
            if(nums[i] > max) max = nums[i];
        }
        return max;
    }
    static int hours(int[] piles, int mid){
        double hr = 0;
        for(int i = 0; i < piles.length; i++){
            hr += Math.ceil((double) piles[i] / (double) mid);
        }
        return (int) hr;
    }
}
