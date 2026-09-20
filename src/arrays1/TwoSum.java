package arrays1;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int a[] = {2,1,-3,4,0,3};
        int target = 3;
        int[] ans = twoSum(a, target);
        System.out.println(ans[0] + " " + ans[1]);

        int arr[] = {4,1,2,3,1};
        target = 5;
        System.out.println(twoSumBetter(arr, target));
    }
    static int[] twoSum(int[] nums, int target) {
        //You can code here
        //Optimal Two Pointers Approach
        Arrays.sort(nums);
        int i = 0;
        int j = nums.length - 1;
        while(i < j){
            if(nums[i] + nums[j] == target) return new int[]{nums[i], nums[j]};
            if(nums[i] + nums[j] < target) i++;
            else if(nums[i] + nums[j] > target) j--;
        }
        return new int[]{-1,-1};
    }

    static boolean twoSumBetter(int[] nums, int target){
        HashMap<Integer, Integer> hm = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int complement = target - nums[i];
            if(hm.containsKey(complement)){
                return true;
            } else {
                hm.put(nums[i], i);
            }
        }
        return  false;
    }
}
