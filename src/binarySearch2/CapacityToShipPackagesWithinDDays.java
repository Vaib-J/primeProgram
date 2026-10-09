package binarySearch2;

public class CapacityToShipPackagesWithinDDays {
    public static void main(String[] args) {
        int[] wt = {1,2,3,4,5,6,7,8,9,10};
        int[] w = {1,2,3,1,1};
        int d = 4;
        System.out.println(shipWithinDays(w, d));
    }
    static int shipWithinDays(int[] weights, int days) {
        int low = Integer.MAX_VALUE;
        int high = 0;
        for(int i = 0; i < weights.length; i++){
            low = Math.max(low , weights[i]);
            high += weights[i];
        }

        while(low <= high) {
            int mid = low + (high - low) / 2;
            if(days(weights, mid) <= days){
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
    static int days(int[] wt, int cap){
        int day = 1, load = 0;
        for(int i = 0; i < wt.length; i++){
            if(load + wt[i] > cap){
                day += 1;
                load = wt[i];
             } else load += wt[i];
        }
        return day;
    }
}
