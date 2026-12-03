class Solution {
    public int maxProfit(int[] prices, int fee) {
        
        int purchase = Integer.MIN_VALUE;

        int  profit = 0;

        for(int stock:prices){

            purchase = Math.max(purchase,profit - stock);

            profit = Math.max(profit , stock+purchase-fee);
        }

        return profit;
    }
}