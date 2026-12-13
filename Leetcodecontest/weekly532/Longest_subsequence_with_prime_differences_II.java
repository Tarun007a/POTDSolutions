package Leetcodecontest.weekly532;


class Solution {
    int[] dp;

    private static boolean[] isPrime = new boolean[10000001];

    static {
        int n = 10000000;
        Arrays.fill(isPrime, true);

        isPrime[0] = isPrime[1] = false;

        for(int i = 2; i * i <= n; i++) {
            if(isPrime[i]) {
                for(int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }

    private int helper(int i, int[] nums) {
        if(i == nums.length) return 0;

        if(dp[i] != -1) return dp[i];

        int n = nums.length;

        int curr = 0;

        for(int j = i+1; j < n; j++) {
            int diff = Math.abs(nums[j] - nums[i]);
            if(isPrime[diff]) {
                curr = Math.max(curr, helper(j, nums));
            }
        }
        return dp[i] = curr + 1;
    }


    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;

        dp = new int[n];
        Arrays.fill(dp, -1);

        int result = 0;

        for(int i = 0; i < n; i++) {
            if(dp[i] == -1) {
                result = Math.max(result, helper(i, nums));
            }
        }
        return result;
    }
}

















