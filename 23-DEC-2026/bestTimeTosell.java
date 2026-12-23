public class bestTimeTosell {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        int n = prices.length;
        int maxProfit = 0;
        int min = Integer.MAX_VALUE;
        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 0; i < n; i++) {
            if (prices[i] - min > maxProfit) {
                maxProfit = prices[i] - min;
                buyPrice = min;
                sellPrice = prices[i];
            }
            if (prices[i] < min) {
                min = prices[i];
            }
        }

        if (maxProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + maxProfit + " (Buy @ Rs " + buyPrice + ", Sell @ Rs " + sellPrice + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0");
        }
    }
}