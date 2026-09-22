package arrays2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class ThreeSum {
    public static void main(String[] args) {
        int[] arr = {-1, 0, 1,2,-1,-4};

        System.out.println(bruteforceSol(arr));
        System.out.println(betterSolution(arr));
        System.out.println(optimalSolution(arr));
    }

    static ArrayList<ArrayList<Integer>> bruteforceSol(int[] arr){
        HashSet<ArrayList<Integer>> hs = new HashSet<>();

        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                for(int k = j + 1; k < arr.length; k++){
                    if(arr[i] + arr[j] + arr[k] == 0){
                        ArrayList<Integer> temp = new ArrayList<>(Arrays.asList(arr[i], arr[j], arr[k]));
                        temp.sort(null);
                        hs.add(temp);
                    }
                }
            }
        }
        return new ArrayList<>(hs);
    }

    static ArrayList<ArrayList<Integer>> betterSolution(int[] arr){
        HashSet<ArrayList<Integer>> hs = new HashSet<>();
        for(int i = 0; i < arr.length; i++){
            HashSet<Integer> temp = new HashSet<>();
            for(int j = i + 1; j < arr.length; j++){
                int value = - (arr[i] + arr[j]);
                if(temp.contains(value)){
                    ArrayList<Integer> temp1 = new ArrayList<>(Arrays.asList(arr[i], arr[j], value));
                    temp1.sort(null);
                    hs.add(temp1);
                }

                temp.add(arr[j]);
            }
        }
        return new ArrayList<>(hs);

    }

    static ArrayList<ArrayList<Integer>> optimalSolution(int [] arr){
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        int n = arr.length;
        if(n < 3) return ans;
        for(int i = 0; i < n; i++){
            if(i > 0 && arr[i] == arr[i-1]) continue;
            int j = i + 1;
            int k = n - 1;

            while(j < k) {
                int sum = arr[i] + arr[j] + arr[k];
                if(sum == 0){
                    ArrayList<Integer> temp = new ArrayList<>(Arrays.asList(arr[i], arr[j], arr[k]));
                    ans.add(temp);
                    j++;
                    k--;
                    while(j < k && arr[j] == arr[j-1]) j++;
                    while(j < k && arr[k] == arr[k+1]) k--;
                }
                else if(sum < 0){
                    j++;
                } else {
                    k--;
                }
            }
        }
        return ans;
    }
}
