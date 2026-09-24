package arrays3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindMissingRepeatingNumbers {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,1};
        System.out.println(betterSol(nums));
        System.out.println(optimalMath(nums));
        System.out.println(optimalXOR(nums));
    }

    static List<Integer> betterSol(int[] nums){
        int n = nums.length;
        int[] hash = new int[n+1];

        for(int i = 0; i < n; i++){
            hash[nums[i]] = hash[nums[i]] + 1;
        }
        for (int a: hash) System.out.println(a);
        int repeating = -1, missing = -1;
        for(int i = 1; i < n+1; i++){
            if(hash[i] == 2){
                repeating = i;
            }
            if(hash[i] == 0){
                missing = i;
            }
            if(repeating != -1 && missing != -1){
                break;
            }
        }
        return new ArrayList<>(Arrays.asList(repeating, missing));
    }

    //Approach using maths.

    static List<Integer> optimalMath(int[] nums){
        long n = nums.length;

        // S - SN;

        // S2 - S2N;

        long SN = (n * (n+1)) / 2;
        long S2N = (n * (n + 1) * (2*n+1)) / 6;
        long S = 0,  S2 = 0;

        for(int i = 0; i < n; i++){
            S += nums[i];
            S2 += (long) nums[i] * (long) nums[i] ;
        }

        long val1 = S - SN; // x - y
        long val2 = S2 - S2N; // x + y
        val2 = val2 / val1;
        long x = (val1+val2) / 2;
        long y = x - val1;

        return new ArrayList<>(Arrays.asList((int)x, (int)y));
    }

    //XOR approach
    static List<Integer> optimalXOR(int [] nums){
        long n = nums.length;
        int xr = 0;

        for(int i = 0; i < n; i++){
            xr = xr ^ nums[i];
            xr = xr ^ (i+1);
        }
        // int number = xr & ~(xr - 1);
        int bitNo = 0;
        while(true){
            if((xr & (1<<bitNo)) != 0){
                break;
            }
            bitNo++;
        }

        int zero = 0;
        int one = 0;

        for(int i = 0; i < n;i++){
            //part of 1 club
            if((nums[i] & (1 << bitNo)) != 0){
                one ^= nums[i];
            }
            // Zeroth club
            else {
                zero ^= nums[i];
            }
        }
        for(int i = 1; i <= n; i++){
            //part of 1 club
            if((i & (1 << bitNo)) != 0){
                one ^= i;
            }
            // Zeroth club
            else {
                zero ^= i;
            }
        }
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if(nums[i] == zero){
                cnt++;
            }
        }
        if(cnt == 2) return new ArrayList<>(Arrays.asList(zero, one));
        return new ArrayList<>(Arrays.asList(one, zero));
    }
}
