// Problem: Best Time to Buy and Sell Stock
// Topic: Arrays, Carry Forward
// Approach: Go right to left. Keep the highest future price (carry).
//           Profit for each day = carry - today's price. Track the max profit.
// Time: O(N)   Space: O(1)
// Edge cases: single element -> 0, prices only go down -> 0
// Mistake: used i > 0 and skipped index 0. Must be i >= 0.

public class BestTimeToBuyAndSellStocks {

    public int maxProfit(int[] prices) {
        int n = prices.length;
        int maxProfit = 0;
        int carry = prices[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            int profit = carry - prices[i];

            if (profit < 0) {
                carry = prices[i];      // today's price is the new best selling price
            } else if (profit > maxProfit) {
                maxProfit = profit;
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        BestTimeToBuyAndSellStocks sol = new BestTimeToBuyAndSellStocks();
        System.out.println(sol.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));  // 5
        System.out.println(sol.maxProfit(new int[]{7, 6, 4, 3, 1}));     // 0
        System.out.println(sol.maxProfit(new int[]{1, 5}));              // 4
        System.out.println(sol.maxProfit(new int[]{3}));                 // 0
    }
}