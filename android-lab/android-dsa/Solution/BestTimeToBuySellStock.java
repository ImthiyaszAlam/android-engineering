
public class BestTimeToBuySellStock {
    public static int buySellStock(int stocks[]) {

        int maxProfit = 0;

        for (int i = 0; i < stocks.length; i++) {

            for (int j = i + 1; j < stocks.length; j++) {

                int profit = stocks[j]-stocks[i];

                maxProfit = Math.max(maxProfit, profit);

            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int stocks[] = { 10, 2, 3, 4, 6 };
        int profit = buySellStock(stocks);
        System.out.println(profit);

    }
}