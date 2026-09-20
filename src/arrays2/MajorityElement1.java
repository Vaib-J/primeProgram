package arrays2;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement1 {
    public static void main(String[] args) {
        int arr[] = {2,2,3,3,1,2,2};
        System.out.println(majorityelement(arr));
        System.out.println(majorityElementOptimal(arr));
    }
    //Better
    static int majorityelement(int arr[]) {
        int ans = -1;
        HashMap<Integer, Integer> mpp = new HashMap<>();
        for(int i = 0; i < arr.length; i++){
            mpp.merge(arr[i], 1, Integer::sum);
        }
        for(Map.Entry<Integer, Integer> set : mpp.entrySet()){
            if(set.getValue() > (arr.length / 2)){
                return set.getKey();
            }
        }

        return ans;
    }

    //Optimal Moore's Voting Algorithm
    static int majorityElementOptimal(int arr[]){
        int el = 0;
        int cnt = 0;
        for(int i = 0; i < arr.length; i++) {
            if(cnt == 0){
                cnt = 1;
                el = arr[i];
            }
            else if(arr[i] == el){
                cnt++;
            } else {
                cnt--;
            }

        }
        int total = 0;
        for (int j : arr) {
            if (j == el) total++;
        }
        if(total > (arr.length / 2)) return el;
        return -1;
    }
}
