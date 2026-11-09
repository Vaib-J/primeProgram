package bitManipulation1;

import java.util.HashMap;
import java.util.Map;

public class SingleNumber {
    public static void main(String[] args) {
        int[] arr = {2,2,1,1,5};
        System.out.println(singleNo(arr));
        System.out.println(singleNumber(arr));
    }
    public static int singleNo(int[] nums){
        HashMap <Integer, Integer> mpp = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            mpp.merge(nums[i], 1, Integer::sum);
        }
        for(Map.Entry<Integer,Integer> set : mpp.entrySet()){
            if(set.getValue() == 1) return set.getKey();
        }
        return 0;
    }
    public static int singleNumber(int[] nums) {
        int ans = nums[0];
        for(int i = 1; i < nums.length;i++){
            ans ^= nums[i];
        }

        return ans;
    }
}
