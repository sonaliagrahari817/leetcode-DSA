class Solution {
    public int maxProfit(int[] prices) {
        int minPrices=prices[0];
        int maxProfit=0;
        for(int i=0;i<prices.length;i++){
            int profit=prices[i]-minPrices;
            if(profit>maxProfit){
                maxProfit=profit;
            }
            if(prices[i]<minPrices){
                minPrices=prices[i];
            }
        }
        return maxProfit;
    }
}