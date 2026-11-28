import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] cnt = new int[n + 1];

        for (int[] it : items) {
            cnt[it[0]]++;
        }

        // Count items whose factor is a multiple of f
        int[] mult = new int[n + 1];

        for (int f = 1; f <= n; f++) {
            for (int m = f; m <= n; m += f) {
                mult[f] += cnt[m];
            }
        }

        int minP = Integer.MAX_VALUE;

        for (int[] it : items) {
            minP = Math.min(minP, it[1]);
        }

        // One candidate per item (not per factor)
        List<int[]> cand = new ArrayList<>();

        for (int[] it : items) {

            int f = it[0];
            int p = it[1];

            int g = mult[f] - 1;

            if (g > 0 && p <= 2L * minP) {
                cand.add(new int[]{p, g});
            }
        }

        // Sort by price
        cand.sort((a, b) -> Integer.compare(a[0], b[0]));

        long spent = 0;
        long total = 0;
        long B = budget;

        for (int[] c : cand) {

            int p = c[0];
            int g = c[1];

            long can = Math.min((long) g, (B - spent) / p);

            total += can * 2;
            spent += can * p;
        }

        // Spend remaining budget on cheapest item
        total += (B - spent) / minP;

        return (int) total;
    }
}