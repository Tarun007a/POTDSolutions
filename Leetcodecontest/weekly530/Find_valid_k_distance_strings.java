package Leetcodecontest.weekly530;

class Solution {
    public int countValidStrings(int n, int k) {
        long result = 1;
        long mod = 1000000007;

        boolean[] flag = new boolean[n];

        for(int i = 0; i < n; i++) {
            if(flag[i]) result = (result * 25) % mod;
            else result = (result * 26) % mod;

            if(i + k < n) flag[i+k] = true;
        }
        return (int)result;
    }
}