import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        // Step 1: For each node, store which nodes must come BEFORE it.
        // need[v] is a number whose bits mark the parents of v.
        int[] need = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            need[v] = need[v] | (1 << u); // turn on bit u
        }

        // Step 2: dp[mask] = best profit after placing the nodes in mask.
        int total = 1 << n;          // number of possible sets (2^n)
        int[] dp = new int[total];
        Arrays.fill(dp, -1);         // -1 means "this set is not possible"
        dp[0] = 0;                   // nothing placed, profit is 0

        // Step 3: Go through every set of placed nodes.
        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;            // we can never reach this set
            }

            // The next node gets position = (nodes already placed) + 1
            int position = Integer.bitCount(mask) + 1;

            // Step 4: Try every node as the next one.
            for (int v = 0; v < n; v++) {

                // Skip if node v is already placed
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Skip if some parent of v is not placed yet
                if ((mask & need[v]) != need[v]) {
                    continue;
                }

                // Place node v
                int newMask = mask | (1 << v);
                int newProfit = dp[mask] + score[v] * position;

                // Keep the bigger profit
                dp[newMask] = Math.max(dp[newMask], newProfit);
            }
        }

        // All bits on means all nodes are placed
        return dp[total - 1];
    }
}