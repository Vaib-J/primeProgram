package arrays1;

import java.util.HashMap;

public class LongestSubarrayWithSumK {
    public static void main(String[] args) {
        //PreFix Sum Solution
        HashMap<Integer,Integer> hm = new HashMap<>();
        int arr[] = {1,2,3,1,1,2,1,0,0,0,3};
        int sum = 0;
        int len = 0;
        int k = 3;
        for(int i = 0; i < arr.length; i++){
            sum += arr[i];
            if(sum ==k) {
                len = Math.max(len, i+1);
            }

            int rem = sum - k;

            if(hm.containsKey(rem)){
                int l = i - hm.get(rem);
                len = Math.max(len, l);
            }
            if(!hm.containsKey(sum)){
                hm.put(sum,i);
            }

        }
        System.out.println(len);


        //Two Pointer Approach
        sum = arr[0];
        len = 0;
        k = 6;
        int j = 0;
        for(int i = 1; i < arr.length; i++){
            while(j <= i && sum > k){
                sum -= arr[j++];
            }
            if(sum == k){
                len = Math.max(len, i - j + 1);
            }
            i++;
            if(i < arr.length) sum += arr[i];
        }
        System.out.println(len);
    }


}
