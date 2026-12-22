package GFG;

// tc - O(n + m), sc - O(n)
class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] result = new int[n];

        for(int[] interval : intervals) {
            result[interval[0]] += interval[2];

            if(interval[1] != n-1) result[interval[1] + 1] -= interval[2];
        }

        for(int i = 1; i < n; i++) {
            result[i] += result[i-1];
        }

        return result;
    }
}