package Leetcodecontest.weekly530;

class Solution {
    int n;
    int[] positions;
    int[] revenue;
    int gap;
    int boost;
    long[][][] dp;

    private int binarySearch(int i, int gap) {
        int req = positions[i] + gap;

        int lo = 0;
        int hi = n-1;
        int result = -1;

        while(lo <= hi) {
            int mid = hi - (hi - lo) / 2;

            if(positions[mid] >= req) {
                result = mid;
                hi = mid-1;
            }
            else lo = mid+1;
        }
        return result;
    }

    private long helper(int i, int canBoost, int boostUsed) {
        if(i == n) return 0;

        if(dp[i][canBoost][boostUsed] != -1) return dp[i][canBoost][boostUsed];

        int nextIdx = binarySearch(i, gap);
        long take = revenue[i];

        if(nextIdx != -1) {
            take += helper(nextIdx, 0, boostUsed);
        }

        long notTake = helper(i+1, canBoost, boostUsed);

        long boostThis = 0;
        if(canBoost == 1) {
            boostThis = (long)revenue[i] * (long)boost;
            int nextIdx2 = binarySearch(i, gap*2);

            if(nextIdx2 != -1) {
                boostThis += helper(nextIdx2, 0, 1);
            }
        }

        long boostNext = revenue[i];
        if(boostUsed == 0) {
            int nextIdx2 = binarySearch(i, gap*2);

            if(nextIdx2 != -1) boostNext += helper(nextIdx2, 1, 0);
        }

        return dp[i][canBoost][boostUsed] = Math.max(Math.max(take, notTake), Math.max(boostThis, boostNext));
    }

    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        this.n = positions.length;
        this.positions = positions;
        this.revenue = revenue;
        this.gap = gap;
        this.boost = boost;

        dp = new long[n][2][2];

        for(long[][] a : dp) {
            for(long[] b : a) {
                Arrays.fill(b, -1);
            }
        }

        return helper(0, 1, 0);
    }
}


























