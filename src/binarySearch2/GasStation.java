package binarySearch2;

import java.util.PriorityQueue;

//Minimize Maximum Distance between Gas Stations
public class GasStation {
    public static void main(String[] args) {
        int[] n = {1, 2, 3, 4, 5, 6 ,7, 8, 9, 10};
        System.out.println(minimiseMaxDistance3(n, 10));
    }
    //Brute Force
    static double minimiseMaxDistance(int[] arr, int k) {

        int n = arr.length;
        int[] howMany = new int[n-1];

        for(int gasStation = 1; gasStation <= k; gasStation++){
            double maxSection = -1;
            int maxInd = -1;

            for(int i = 0; i < n -1; i++){
                double diff = arr[i + 1] - arr[i];
                double sectionLength = diff / (double) (howMany[i] + 1);
                if(maxSection > sectionLength) {
                    maxSection = sectionLength;
                    maxInd = i;
                }
            }
            howMany[maxInd]++;
        }
        double maxAns = -1;
         for(int i = 0; i < n-1; i++){
             double diff = arr[i+1] - arr[i];
             double sectionLength = diff / (double) (howMany[i] + 1);
             maxAns = Math.max(maxAns, sectionLength);
         }
         return maxAns;
    }

    static class Pair {
        private double distance;
        private int index;
        Pair(double distance, int index){
            this.distance = distance;
            this.index = index;
        }

    }
    //Priority Queue
    static Pair minimiseMaxDistance2(int[] arr, int k) {
        int n = arr.length;
        int[] howMany = new int[n-1];
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Double.compare(b.distance, a.distance));
        for(int i = 0; i < n; i++){
            pq.add(new Pair(arr[i+1] - arr[i], i));
        }
        for(int gasStation = 1; gasStation <= k; gasStation++){
            var tp = pq.peek(); pq.poll();
            int secInd = tp.index;
            howMany[secInd]++;
            double iniDiff = arr[secInd + 1] - arr[secInd];
            double newSecLen = iniDiff / (double) (howMany[secInd] + 1);
            pq.add(new Pair(newSecLen, secInd));
        }

        return pq.peek();
    }


    //Binary Search optimal
    static double minimiseMaxDistance3(int[] arr, int k){
        int n = arr.length;
        double low = 0;
        double high = 0;
        for(int i = 0; i < n- 1; i++){
            high = Math.max(high, (double)  (arr[i+1] - arr[i]));
        }
        double diff = 1e-6;
        while(high - low > diff){
            double mid = (low + high) / 2;
            int cnt = numberOfGasStationsRequired(mid, arr);
            if(cnt > k ) low = mid;
            else high = mid;
        }
        return high;
    }

    private static int numberOfGasStationsRequired(double dist, int[] arr) {
        int cnt = 0;
        for(int i = 1; i < arr.length; i++){
            int numberInBetween = (int) ((arr[i] - arr[i-1]) / dist);
            if((arr[i] - arr[i-1]) / dist == numberInBetween * dist){
                numberInBetween--;
            }
            cnt += numberInBetween;
        }

        return cnt;
    }
}
