package arrays2;

import java.util.HashMap;

public class CountSubarraySumEqualsK {
    public static void main(String[] args) {
        int arr[] = {1,2,3,-3,1,1,1,4,2,-3};
        System.out.println(findAllSubarraysWithGivenSum(arr, 3));
    }

    static int findAllSubarraysWithGivenSum(int[] arr, int k){
        int n = arr.length;
        HashMap<Integer,Integer> hs = new HashMap<>();
        hs.put(0, 1);
        int preSum = 0, cnt = 0;
        // O( n * log n )
        // O(N)
        for(int i = 0; i < n; i++){
            preSum += arr[i];
            int remove = preSum - k;
            if(hs.containsKey(remove)){
                cnt += hs.get(remove);
            }
            hs.merge(preSum, 1, Integer::sum);
        }
        return cnt;
    }
}
