// Best Time to Buy and Sell Stock (LeetCode 121)
// Approach: single pass — ab tak ka sabse kam price (minPrice) yaad rakho.
// Har din check karo: aaj bechne par profit = price - minPrice.
// Sabse bada profit hi answer hai.
// Time: O(n), Space: O(1)

public class BestTimeToBuyAndSellStock {

    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price; // sasta din mila, yahi best buy hai ab tak
            } else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice; // aaj bechne ka profit best hai
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        BestTimeToBuyAndSellStock solution = new BestTimeToBuyAndSellStock();

        System.out.println(solution.maxProfit(new int[]{7, 1, 5, 3, 6, 4})); // Output: 5 (buy at 1, sell at 6)
        System.out.println(solution.maxProfit(new int[]{7, 6, 4, 3, 1}));    // Output: 0 (price girta hi gaya)
    }
}
