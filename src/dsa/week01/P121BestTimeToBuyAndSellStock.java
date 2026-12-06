package dsa.week01;

/**
 * 121. Best Time to Buy and Sell Stock
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 * Time: O(N)  Space: O(1)
 */

public class P121BestTimeToBuyAndSellStock {

    public int maxProfit(int[] prices) {
        int profit = 0, cheapestCost = Integer.MAX_VALUE;
        for(int price: prices) {
            cheapestCost = Math.min(cheapestCost, price);
            profit = Math.max(profit, price - cheapestCost);
        }
        return profit;
    }
}
