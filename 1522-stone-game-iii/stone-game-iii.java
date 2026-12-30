class Solution {
    public String stoneGameIII(int[] stoneValue) {

        int n = stoneValue.length;

        int[] dp = new int[n + 1];

        // Base case
        dp[n] = 0;

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            int sum = 0;
            dp[i] = Integer.MIN_VALUE;

            // Alice or Bob can take 1, 2 or 3 stones
            for (int j = 0; j < 3 && i + j < n; j++) {

                sum += stoneValue[i + j];

                dp[i] = Math.max(dp[i], sum - dp[i + j + 1]);
            }
        }

        if (dp[0] > 0) {
            return "Alice";
        } 
        else if (dp[0] < 0) {
            return "Bob";
        } 
        else {
            return "Tie";
        }
    }
}
