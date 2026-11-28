        import java.util.*;
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        // Step 1: Find the maximum factor and the globally cheapest item price
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 2: Count frequency of each factor and total multiples for each factor
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        int[] multiplesCount = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] > 0) {
                for (int mult = f; mult <= maxFactor; mult += f) {
                    multiplesCount[f] += freq[mult];
                }
            }
        }

        // Step 3: Collect profitable 2-for-1 opportunities sorted by price
        TreeMap<Long, Long> doubleDealCounts = new TreeMap<>();
        for (int[] item : items) {
            int factor = item[0];
            long price = item[1];
            
            // Exclude the item itself (i != j)
            long freeOpportunities = multiplesCount[factor] - 1;
            
            // Only buy 2-for-1 deals if they are at least as efficient as buying two cheapest items
            if (freeOpportunities > 0 && price <= 2 * minPrice) {
                doubleDealCounts.put(price, doubleDealCounts.getOrDefault(price, 0L) + freeOpportunities);
            }
        }

        // Step 4: Greedily purchase the cheapest 2-for-1 deals first
        long totalItems = 0;
        long remBudget = budget;

        for (Map.Entry<Long, Long> entry : doubleDealCounts.entrySet()) {
            long price = entry.getKey();
            long availableCount = entry.getValue();

            long canBuy = Math.min(availableCount, remBudget / price);
            totalItems += canBuy * 2;
            remBudget -= canBuy * price;

            if (remBudget < price) {
                break;
            }
        }

        // Step 5: Spend any leftover budget on the single cheapest item
        totalItems += remBudget / minPrice;

        return (int) totalItems;
    }
}
