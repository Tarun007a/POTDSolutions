package Leetcode;

// leetcode - 3530
// tc & sc - O(n * 2 ^ n)
class Solution {
    int n;
    int[] dp;

    private int helper(List<Integer> elements, int position,
                       int isVisited, int[] score,
                       int[] indegree, List<List<Integer>> adj) {

        if(isVisited == (1 << n) - 1) return 0;

        if(dp[isVisited] != -1) return dp[isVisited];

        int max = 0;

        for(int i = 0; i < elements.size(); i++) {
            int curr = elements.get(i);

            if(((1 << i) & isVisited) == 0 && indegree[curr] == 0) {
                int newIsVisited = (1 << i) | isVisited;

                for(int child : adj.get(curr)) indegree[child]--;

                max = Math.max(max,
                        position * score[curr] +
                                helper(elements, position + 1, newIsVisited,
                                        score, indegree, adj));

                for(int child : adj.get(curr)) indegree[child]++;
            }
        }

        dp[isVisited] = max;

        return max;
    }

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;

        if(edges.length == 0) {
            Arrays.sort(score);
            int result = 0;

            for(int i = 0; i < n; i++) {
                result += score[i] * (i + 1);
            }
            return result;
        }

        List<List<Integer>> adj = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        int[] indegree = new int[n];

        dp = new int[1 << n];
        Arrays.fill(dp, -1);

        for(int i = 0; i < n; i++) {
            list.add(i);
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            indegree[v]++;

            adj.get(u).add(v);
        }

        return helper(list, 1, 0, score, indegree, adj);
    }
}
