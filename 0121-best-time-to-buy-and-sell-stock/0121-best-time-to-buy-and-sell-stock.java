class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int maximum = 0;
        int price = prices[0];
        for(int i=0;i<prices.length;i++){
            price = Math.min(price,prices[i]);
            profit = prices[i] - price;
            maximum = Math.max(maximum,profit);
        }
    return maximum;
    }
}