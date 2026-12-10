
class Solution {

    static final int MOD = 1_000_000_007;

    public int subsequencePairCount(int[] nums) {

        int max = 0;

        for (int num : nums) {
            max = Math.max(max, num);
        }

        int[][] dp = new int[max + 1][max + 1];

        dp[0][0] = 1;

        for (int num : nums) {

            int[][] next = new int[max + 1][max + 1];

            for (int a = 0; a <= max; a++) {
                for (int b = 0; b <= max; b++) {

                    if (dp[a][b] == 0) {
                        continue;
                    }

                    int ways = dp[a][b];

                    // Do not select current element
                    next[a][b] = (int) ((next[a][b] + (long) ways) % MOD);

                    // Add current element to first subsequence
                    int gcd1 = gcd(a, num);

                    next[gcd1][b] = (int) ((next[gcd1][b] + (long) ways) % MOD);

                    // Add current element to second subsequence
                    int gcd2 = gcd(b, num);

                    next[a][gcd2] = (int) ((next[a][gcd2] + (long) ways) % MOD);
                }
            }

            dp = next;
        }

        int answer = 0;

        for (int i = 1; i <= max; i++) {
            answer = (int) ((answer + (long) dp[i][i]) % MOD);
        }

        return answer;
    }

    private int gcd(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
