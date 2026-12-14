package Leetcode;

// leetcode - 2088
// tc - O(n*n*m), sc - O(n*m)
// class Solution {
//     private int helper(int[][] grid) {
//         int n = grid.length;
//         int m = grid[0].length;

//         int result = 0;

//         int[][] len = new int[n][m];

//         int[][] prefixSum = new int[n][m];

//         for(int i = 0; i < n; i++) {
//             prefixSum[i][0] = grid[i][0];

//             for(int j = 1; j < m; j++) {
//                 prefixSum[i][j] = prefixSum[i][j-1] + grid[i][j];
//             }
//         }

//         // for(int[] a : prefixSum) System.out.println(Arrays.toString(a));

//         for(int i = 0; i < n - 1; i++) {
//             for(int j = 1; j < m - 1; j++) {

//                 if(grid[i][j] == 0) continue;

//                 int k = 1;

//                 if(i > 0 && len[i-1][j] > 1) {
//                     k = len[i-1][j] - 1;
//                 }

//                 for(; i+k < n; k++) {
//                     int st = j - k;
//                     int end = j + k;

//                     if(st < 0 || end >= m) {
//                         len[i][j] = k;
//                         break;
//                     }

//                     // System.out.println(st + " " + end);

//                     int currSum = prefixSum[i+k][end];
//                     if(st > 0) currSum -= prefixSum[i+k][st-1];

//                     if(currSum != end - st + 1) {
//                         len[i][j] = k;
//                         break;
//                     }
//                 }

//                 result += k-1;
//             }
//         }
//         return result;
//     }

//     public int countPyramids(int[][] grid) {
//         int n = grid.length;
//         int m = grid[0].length;

//         int result = 0;

//         result += helper(grid);

//         for(int j = 0; j < m; j++) {
//             int st = 0;
//             int end = n-1;

//             while(st < end) {
//                 int temp = grid[st][j];
//                 grid[st][j] = grid[end][j];
//                 grid[end][j] = temp;

//                 st++;   end--;
//             }
//         }

//         result += helper(grid);

//         return result;
//     }
// }

























// tc - O(n * m), sc - O(n * m)
class Solution {
    private int helper(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int result = 0;

        int[][] dp = new int[n][m];

        for(int j = 0; j < m; j++) dp[n-1][j] = grid[n-1][j];

        for(int i = 0; i < n; i++) {
            dp[i][0] = grid[i][0];
            dp[i][m-1] = grid[i][m-1];
        }

        for(int i = n-2; i >= 0; i--) {
            for(int j = 1; j < m-1; j++) {
                if(grid[i][j] == 0) continue;

                int curr = Math.min(dp[i+1][j-1], Math.min(dp[i+1][j], dp[i+1][j+1]));
                dp[i][j] = curr + 1;
                result += curr;
            }
        }

        // for(int[] a : dp) System.out.println(Arrays.toString(a));

        return result;
    }

    public int countPyramids(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int result = 0;

        result += helper(grid);

        for(int j = 0; j < m; j++) {
            int st = 0;
            int end = n-1;

            while(st < end) {
                int temp = grid[st][j];
                grid[st][j] = grid[end][j];
                grid[end][j] = temp;

                st++;   end--;
            }
        }

        result += helper(grid);

        return result;
    }
}