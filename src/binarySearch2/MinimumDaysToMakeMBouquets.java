package binarySearch2;

public class MinimumDaysToMakeMBouquets {
    public static void main(String[] args) {
        int[] arr = {7,7,7,7,13,11,12,7};
        System.out.println(minDays(arr, 2, 3));
    }
    static int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        if(n < m * k) return -1;
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            low = Math.min(low, bloomDay[i]);
            high = Math.max(high, bloomDay[i]);
        }
        int ans = 0;
        while(low <= high){
            int mid = low + (high - low )/ 2;
            if(possible(bloomDay, mid, m, k)){
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans; // return = low same as ans.
    }
    static boolean possible(int[] arr, int day, int m, int k){
        int cnt = 0;
        int noOfB = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] <= day){
                cnt++;
            } else {
                noOfB += (cnt/k);
                cnt = 0;
            }
        }
        noOfB += (cnt/k);
        if(noOfB >= m) return true;
        return false;
    }
}
