/**
 * Problem Description:
 * Best Time to Buy and Sell Stock (LeetCode 121).
 * Given an array `price` where `price[i]` is the price of a given stock on the i-th day.
 * You want to maximize your profit by choosing a single day to buy one stock and choosing
 * a different day in the future to sell that stock. Return the maximum profit achievable.
 * If no profit can be made, return 0.
 *
 * Algorithm / Approach:
 * 1. Maintain two variables:
 *    - `buyprice`: tracks the minimum buying price seen so far (initialized to Integer.MAX_VALUE).
 *    - `maxprofit`: tracks the maximum profit achieved so far (initialized to 0).
 * 2. Traverse through each price in the array:
 *    - If current price `price[i]` is greater than `buyprice`:
 *      Calculate profit = price[i] - buyprice and update `maxprofit = Math.max(maxprofit, profit)`.
 *    - Else (current price is lower or equal):
 *      Update `buyprice = price[i]` to establish a new lower buying point.
 * 3. Return `maxprofit`.
 *
 * Time Complexity: O(n) - Single linear scan of the prices array.
 * Space Complexity: O(1) - Constant space used for tracking variables.
 */
public class BuyAndSellStock {

    public static int buyandselling(int price[]) {
        int buyprice = Integer.MAX_VALUE;
        int maxprofit = 0;

        for (int i = 0; i < price.length; i++) {
            if (buyprice < price[i]) { // profit
                int profit = price[i] - buyprice; // today's profit
                maxprofit = Math.max(maxprofit, profit);
            } else {
                buyprice = price[i];
            }
        }

        return maxprofit;
    }

    public static void main(String args[]) {
        int price[] = {7, 1, 5, 3, 6, 4};

        System.out.println("The max profit is that : " + buyandselling(price));
    }
}
