package Leetcodecontest.weekly533;

class Solution {
    int n;
    long mod = 1000000007;
    long[][] dp;

    private long helper(int i, int prev, int[] nums) {
        if(i == n) return 1;

        if(dp[i][prev] != -1) return dp[i][prev];

        long curr = 0;

        // System.out.println(i + " " + prev);

        if(prev - 1 > 0 && nums[i] >= prev - 1) {
            curr += helper(i+1, prev-1, nums);
            curr %= mod;
        }

        if(nums[i] >= prev) {
            curr += helper(i+1, prev, nums);
            curr %= mod;
        }

        if(nums[i] >= prev+1) {
            curr += helper(i+1, prev+1, nums);
            curr %= mod;
        }

        return dp[i][prev] = curr;
    }
    public int countGoodArrays(int[] nums) {
        n = nums.length;
        long result = 0;

        dp = new long[n][101];

        for(long[] a : dp) Arrays.fill(a, -1);

        for(int i = 1; i <= nums[0]; i++) {
            result += helper(1, i, nums);
            result = result % mod;
        }
        return (int)result;
    }
}