package arrays3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class MajorityElement2 {
    public static void main(String[] args) {
        int[] A = {2,2,1,3,1,1,3,1,1};
        System.out.println(betterSolution(A));
    }


    static ArrayList<Integer> betterSolution(int[] v){
        ArrayList<Integer> ls = new ArrayList<>();

        HashMap<Integer,Integer> mpp = new HashMap<>();

        int n = v.length;
        int mini = (int) (n/3) + 1;
        for (int i = 0; i < n; i++) {
            mpp.merge(v[i], 1,Integer::sum);
            if(mpp.get(v[i]) == mini){
                ls.add(v[i]);
            }
            if(ls.size() == 2) break;
        }
        ls.sort(null);
        return ls;
    }

    static ArrayList<Integer> optimalSolution(int[] nums){
        int cnt1= 0, cnt2 =0;
        int el1 = Integer.MIN_VALUE, el2 = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length; i++){

            if(cnt1 == 0 && el2 != nums[i]){
                cnt1 = 1;
                el1 = nums[i];
            }
            else if(cnt2 == 0 && nums[i] != el1){
                cnt2 = 1;
                el2 = nums[i];
            }
            else if(el1 == nums[i]) cnt1++;
            else if(el2 == nums[i]) cnt2++;
            else {
                cnt1--;
                cnt2--;
            }
        }
        cnt1 = 0;
        cnt2 = 0;
        for(int i = 0; i < nums.length; i++){
            if(el1 == nums[i]){
                cnt1++;
            }
            if(el2 == nums[i]){
                cnt2++;
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        int mini = (int) ((nums.length)/3) + 1;
        if(cnt1 >= mini) ans.add(cnt1);
        if(cnt2 >= mini) ans.add(cnt2);
        ans.sort(null);
        return ans;
    }
}
