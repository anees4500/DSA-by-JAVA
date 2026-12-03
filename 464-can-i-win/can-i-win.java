
class Solution {

    Boolean[] dp;

    public boolean dfs(int maxChoos, int total, int mask) {

        if (total <= 0) return false;

        if (dp[mask] != null) {
            return dp[mask];
        }

        for (int i = 1; i <= maxChoos; i++) {

            int bit = 1 << (i - 1);

            // Check whether number i is already selected
            if ((mask & bit) == 0) {

                // If selecting i makes the opponent lose
                if (i >= total || !dfs(maxChoos, total - i, mask | bit)) {
                    return dp[mask] = true;
                }
            }
        }

        return dp[mask] = false;
    }

    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {

        if (desiredTotal == 0) return true;

        int sum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;

        if (sum < desiredTotal) return false;

        if (sum == desiredTotal) {
            return maxChoosableInteger % 2 == 1;
        }

        dp = new Boolean[1 << maxChoosableInteger];

        return dfs(maxChoosableInteger, desiredTotal, 0);
    }
}
