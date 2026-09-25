package hashing;

import java.util.*;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[]  arr = {100, 4, 100, 1, 101,3,2,1,1};
        System.out.println(lcs(arr));
    }

    static int lcs(int[] arr){

        int n = arr.length;
        if(n==0) return 0;
        int longest = 1;
        Set<Integer> hs = new HashSet<>();
        for(int v: arr) hs.add(v);


        for(Integer it : hs) {
            if (!hs.contains(it - 1)) {
                int cnt = 1;
                int x = it;
                while(hs.contains(x + 1)) {
                    x = x + 1;
                    cnt += 1;
                }
                longest = Math.max(longest, cnt);
            }
        }
        return longest;
    }
}
//        for (int i = 0; i < arr.length; i++) {
//            int count = 0;
//            if(!hs.contains(arr[i] - 1)){
//                count += 1;
//                int add = 1;
//                while(hs.contains(arr[i] + add)){
//                    count++;
//                    add++;
//                }
//            }
//            longest = Math.max(longest, count);
//        }