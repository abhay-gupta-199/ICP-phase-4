
import java.util.*;

class Optimal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }
        System.out.println(maxProfit(prices));
    }

    public static int maxProfit(int[] prices) {
        int n = prices.length;
        int buy = prices[0], profit = 0;

        for(int i = 1; i < n; i++) {
            buy = Math.min(prices[i], buy);
            profit = Math.max(prices[i] - buy, profit);
        }
        return profit;
    }
}
