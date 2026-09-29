package arrays3;

import java.util.HashMap;

public class NumberOfSubarraysWithXORK {
    public static void main(String[] args) {
        int[] arr = {4,2,2,6,4};
        System.out.println(solution(arr, 6));
    }

    static int solution(int[] arr, int k) {
        int xr = 0;
        HashMap<Integer, Integer> hs = new HashMap<>();
        hs.put(0, 1);
        int cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            xr = xr ^ arr[i];
            int rem = xr ^ k;
            if(hs.containsKey(rem)){
                cnt += hs.get(rem);
            }
            hs.merge(rem, 1, Integer::sum);
        }
        return cnt;
    }
}
