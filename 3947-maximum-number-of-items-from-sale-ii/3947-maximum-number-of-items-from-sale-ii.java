import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxFactor = 0;
        long cheapestPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            if (item[0] > maxFactor) {
                maxFactor = item[0];
            }
            if (item[1] < cheapestPrice) {
                cheapestPrice = item[1];
            }
        }

        // Count occurrences of each factor value
        long[] freq = new long[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        // gainByFactor[f] = count of other items j != i where f divides factor[j]
        long[] gainByFactor = new long[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] == 0) {
                continue;
            }
            long g = freq[f] - 1;
            for (int mult = 2 * f; mult <= maxFactor; mult += f) {
                g += freq[mult];
            }
            gainByFactor[f] = g;
        }

        // {price, gain} per item, sorted by price ascending
        long[][] pricedItems = new long[n][2];
        for (int i = 0; i < n; i++) {
            pricedItems[i][0] = items[i][1];
            pricedItems[i][1] = gainByFactor[items[i][0]];
        }
        Arrays.sort(pricedItems, Comparator.comparingLong(a -> a[0]));

        long remBudget = budget;
        long totalItems = 0;

        // Buy up to `gain` boosted copies (2 items each) for items costing at most 2 * cheapestPrice
        for (int i = 0; i < n; i++) {
            long price = pricedItems[i][0];
            long gain = pricedItems[i][1];
            if (gain > 0 && price <= 2L * cheapestPrice && remBudget >= price) {
                long boostedCopies = Math.min(gain, remBudget / price);
                totalItems += boostedCopies * 2L;
                remBudget -= boostedCopies * price;
            }
        }

        // Spend remaining budget on plain copies of the cheapest item (1 item each)
        if (remBudget >= cheapestPrice) {
            totalItems += remBudget / cheapestPrice;
        }

        return (int) totalItems;
    }
}