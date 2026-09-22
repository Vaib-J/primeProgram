package arrays2;

public class MaximumSubarraySum {
    public static void main(String[] args) {
        int[] nums = {-2, -3, 4, -1, -2, 5, -3};

    }
    static int bruteforceSolution(int[] nums){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int sum = 0;
                for(int k = i; k <= j; k++){
                    sum += nums[k];
                }
                max = Math.max(sum, max);
            }

        }
        return max;
    }
    static int betterSolution(int[] nums){
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                max = Math.max(sum, max);
            }

        }
        return max;
    }

    static int optimalSolution(int[] nums){
        int n = nums.length;
        long sum = 0, maxi = Long.MIN_VALUE;
        for(int i =0; i < n; i++){
            sum += nums[i];

            if(sum > maxi){
                maxi = sum;
            }

            if(sum < 0){
                sum = 0;
            }
        }
        return (int) maxi;
    }
}
