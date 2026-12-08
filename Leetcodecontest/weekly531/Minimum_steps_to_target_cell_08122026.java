package Leetcodecontest.weekly531;

class Solution {
    int n, m;
    int up, right, down, left;
    int[] delRow = {-1, 0, 1, 0};
    int[] delCol = {0, 1, 0, -1};
    int[] val = {1, 2, 4, 8};
    boolean[][] isVisited;

    class Pair {
        int row;
        int col;
        int cost;

        public Pair(int row, int col, int cost) {
            this.row = row;
            this.col = col;
            this.cost = cost;
        }

        public String toString() {
            return row + "-" + col + "-" + cost;
        }
    }

    public int minStepsToTarget(int[][] grid, int[] target) {
        n = grid.length;
        m = grid[0].length;

        up = 1;
        right = 2;
        down = 4;
        left = 8;

        isVisited = new boolean[n][m];
        Queue<Pair> q = new ArrayDeque<>();

        for(int i = 0; i < n; i++) {
            if((grid[i][0] & left) > 0) {
                isVisited[i][0] = true;
                q.add(new Pair(i, 0, 1));
            }
            if((grid[i][m-1] & right) > 0) {
                isVisited[i][m-1] = true;
                q.add(new Pair(i, m-1, 1));
            }
        }

        for(int j = 0; j < m; j++) {
            if((grid[0][j] & up) > 0) {
                isVisited[0][j] = true;
                q.add(new Pair(0, j, 1));
            }
            if((grid[n-1][j] & down) > 0) {
                isVisited[n-1][j] = true;
                q.add(new Pair(n-1, j, 1));

            }
        }

        while(!q.isEmpty()) {
            // System.out.println(q);
            Pair p = q.remove();

            if(p.row == target[0] && p.col == target[1]) {
                return p.cost;
            }

            for(int i = 0; i < 4; i++) {
                int newRow = p.row + delRow[i];
                int newCol = p.col + delCol[i];

                if(newRow >= 0 && newRow < n && newCol >= 0 && newCol < m &&
                        !isVisited[newRow][newCol]) {
                    if((grid[p.row][p.col] & val[i]) > 0) {
                        isVisited[newRow][newCol] = true;
                        q.add(new Pair(newRow, newCol, p.cost+1));
                    }
                }
            }
        }

        return -1;
    }
}
















