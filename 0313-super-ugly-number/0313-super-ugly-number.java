class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int k = primes.length;
        int[] dp = new int[n];
        int[] pointers = new int[k];

        dp[0] = 1;

        for(int i = 1; i < n; i++) {

            long min = Long.MAX_VALUE;

            for(int j = 0; j < k; j++) {
                long value = (long) dp[pointers[j]] * primes[j];
                min = Math.min(min, value);
            }

            dp[i] = (int) min;

            for(int j = 0; j < k; j++) {
                long value = (long) dp[pointers[j]] * primes[j];

                if(value == min) {
                    pointers[j]++;
                }
            }
        }
        return dp[n - 1];
    }
}
