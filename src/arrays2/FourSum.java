package arrays2;

import com.sun.security.jgss.GSSUtil;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class FourSum {
    public static void main(String[] args) {
        int[] arr = {1,0,-1,0,-2,2};
        int[] a = {1000000000,1000000000,1000000000,1000000000};
        System.out.println(bruteForceSolution(arr));
        System.out.println(betterSolution(a, -294967296));
        System.out.println(betterSolution(arr, 0));
        System.out.println(optimalSolution(a, -294967296));
    }

    static ArrayList<ArrayList<Integer>> bruteForceSolution(int[] arr){
        int n = arr.length;
        HashSet<ArrayList<Integer>> hs = new HashSet<>();

        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                for(int k = j+1; k < n; k++){
                    for(int l = k+1; l < n; l++){
                        long sum = arr[i] + arr[j];
                        sum  += arr[k] + arr[l];
                        if(sum == 0) {
                            ArrayList<Integer> temp = new ArrayList<>(Arrays.asList( arr[i] , arr[j] , arr[k] , arr[l]));
                            temp.sort(null);
                            hs.add(temp);
                        }
                    }
                }
            }
        }
        return new ArrayList<>(hs);
    }
    static ArrayList<ArrayList<Integer>> betterSolution(int[] nums, int target){
        int n = nums.length;
        HashSet<ArrayList<Integer>> hs = new HashSet<>();

        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                HashSet<Long> a = new HashSet<>();
                for(int k = j+1; k < n; k++){
                    long sum = nums[i];
                    sum += nums[j];
                    sum += nums[k];
                    long complement = (long) target - sum;
                    if(a.contains(complement)){
                        ArrayList<Integer> temp = new ArrayList<>(Arrays.asList( nums[i] , nums[j] , nums[k] , (int)complement));
                        temp.sort(null);
                        hs.add(temp);
                    }
                    a.add((long) nums[k]);
                }
            }
        }
        return new ArrayList<>(hs);
    }


    static ArrayList<ArrayList<Integer>> optimalSolution(int[] nums, int target){
        int n = nums.length;
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0 ; i < n; i++){
            if(i > 0 && nums[i] == nums[i-1]) continue;

            for(int j = i + 1; j < n; j++){
                if(j != i + 1 && nums[j] == nums[j-1]) continue;

                int k = j + 1;
                int l = n - 1;

                while(k < l) {
                    long sum = nums[i];
                    sum += nums[j];
                    sum += nums[k];
                    sum += nums[l];

                    if(sum < target){
                        k++;
                    } else if(sum > target){
                        l--;
                    } else {
                        ans.add(new ArrayList<>(Arrays.asList(nums[i], nums[j], nums[k], nums[l])));
                        k++;
                        l--;
                        while(k < l && nums[k] == nums[k-1]) k++;
                        while(k < l && nums[l] == nums[l+1]) l--;
                    }
                }
            }
        }
        return ans;
    }

}
