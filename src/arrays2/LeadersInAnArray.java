package arrays2;

import java.util.ArrayList;
import java.util.Collections;

public class LeadersInAnArray {
    public static void main(String[] args) {
        int arr[] = {10,22,12,3,0,6};
        ArrayList<Integer> ans = solution(arr);
        System.out.println(ans);
    }
    static ArrayList<Integer> solution(int[] arr){
        int n = arr.length - 1;
        ArrayList<Integer> ans = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for(int i = n; i >= 0 ; i--){
            if(arr[i] > max) {
                ans.add(arr[i]);
            }
            max = Math.max(max, arr[i]);
        }
        ans.sort(null);
        return ans;
    }
}
