package arrays1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MinimumDifference {
    public static void main(String[] args) {
        int a[] = {12,9,8,2,11};
        List<List<Integer>> ans = minimumDiff(a);
        System.out.println(ans);
    }

    static int maximumDiff(int a[]){
        int n = a.length;
        int minaipi = Integer.MAX_VALUE;
        int maxaipi = Integer.MIN_VALUE;

        int minaimi = Integer.MAX_VALUE;
        int maxaimi = Integer.MIN_VALUE;

        for(int i =0; i < n; i++){
            minaipi = Math.min(minaipi, a[i]+ i);
            maxaipi = Math.max(maxaipi, a[i] +i);
            minaimi = Math.min(minaimi, a[i] -i);
            maxaimi = Math.max(minaimi, a[i] - i);
        }
        int diffaipi= maxaipi - minaipi;
        int diffaimi = maxaimi -minaimi;
        return Math.max(diffaimi,diffaipi);
    }

    static List<List<Integer>> minimumDiff(int a[]){
        List<List<Integer>> ans = new ArrayList<>();

        Arrays.sort(a);
        int n = a.length;
        int minDiff = Integer.MAX_VALUE;
        for(int i = 1; i < n; i++){
            minDiff = Math.min(minDiff, a[i] - a[i-1]);
        }
        for(int i = 1; i < n; i++){

            if(a[i] - a[i-1] == minDiff){
                List<Integer> cur = new ArrayList<>();
                cur.add(a[i-1]);
                cur.add(a[i]);
                ans.add(cur);
            }

        }
        return ans;
    }
}
