package arrays3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeOverlappingIntervals {
    public static void main(String[] args) {
        int[][] a = {
                {1,3}, {2,6}, {8,9}, {9,11}, {8,10}, {2,4}, {15,18}, {16,17}
        };
        System.out.println(optimal(a));
    }

    static List<List<Integer>> brute(int[][] arr){
        int n = arr.length;
        Arrays.sort(arr, Comparator.comparingInt((int[] a) -> a[0]).thenComparingInt(a -> a[1]));
        List<List<Integer>> ans = new ArrayList<>();
        for(int i = 0; i < n; i++){
            int start = arr[i][0];
            int end = arr[i][1];
            if(!ans.isEmpty() && end <= ans.getLast().getLast()){
                continue;
            }
            for(int j = i + 1; j < n; j++){
                if(arr[j][0] <= end){
                    end = Math.max(end, arr[j][1]);
                } else {
                    break;
                }
            }
            ans.add(Arrays.asList(start,end));
        }

        return ans;
    }

    static int[][] optimal(int[][] arr){
        int n = arr.length;
        Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));
        List<int[]> ans = new ArrayList<>();

        for(int i = 0; i < n;i ++){
            if(ans.isEmpty() || arr[i][0] > ans.getLast()[1]){
                ans.add(arr[i]);
            } else {
                ans.getLast()[1] = Math.max(ans.getLast()[1], arr[i][1]);
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}
