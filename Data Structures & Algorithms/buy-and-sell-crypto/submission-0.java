class Solution {
    public int maxProfit(int[] prices) {
        int low = (int)1e9;
        int maxProfit = 0;
        for(int i = 0;i<prices.length;i++){
            int profit = Math.max(0, prices[i] - low);
            maxProfit = Math.max(maxProfit, profit);

            low = Math.min(prices[i], low);
        }
        return maxProfit;
    }
}
