package recursion;

import java.util.ArrayList;
import java.util.List;

public class PowerSet {
    public static void main(String[] args) {
        int[] n = {1,2,3};
        System.out.println(subsets(n));

    }
    static List<List<Integer>> subsets(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        return helper(nums, 0, nums.length, new ArrayList<>(),ans);
    }
    static  List<List<Integer>> helper(int[] nums, int index, int n, List<Integer> cur, List<List<Integer>> ans){
        if(index == n){
            ans.add(cur);
            return ans;
        }
        for(int i = index; i < n; i++){
            cur.add(nums[i]);
            helper(nums, index + 1, n, cur, ans);
            cur.removeLast();
            helper(nums, index+1, n, cur, ans);
        }
        return ans;
    }
}
