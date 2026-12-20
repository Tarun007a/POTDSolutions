package GFG;

// tc - O(n * m), sc - O(n * m)
class Solution {
    int n, m;

    int[][] maxCommon;

    private int helper(int i, int j, String s1, String s2) {
        if(i == n || j == m) return 0;

        if(maxCommon[i][j] != -1) return maxCommon[i][j];

        if(s1.charAt(i) == s2.charAt(j)) {
            return maxCommon[i][j] = 1 + helper(i+1, j+1, s1, s2);
        }
        return maxCommon[i][j] = 0;
    }

    public int longCommSubstr(String s1, String s2) {
        n = s1.length();
        m = s2.length();

        maxCommon = new int[n][m];
        int max = 0;

        for(int[] a : maxCommon) Arrays.fill(a, -1);

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(maxCommon[i][j] == -1) {
                    max = Math.max(max, helper(i, j, s1, s2));
                }
            }
        }

        return max;
    }
}























