package arrays1;

public class StockBuyAndSell {
    public static void main(String[] args) {
        int[] p = {7,1,5,3,6,4};
        System.out.println(maxProfit(p));
    }

    static int maxProfit(int[] prices){
        int max = 0;
        int n = prices.length;
        int min = prices[0];

        for(int i = 1; i < n; i++){
            int profit = prices[i] - min;
            max = Math.max(max, profit);
            min = Math.min(min, prices[i]);
        }
        return max;
    }
}
