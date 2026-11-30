package GFG;

// tc - O(n), sc - O(n)
class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int[] ways = new int[n];
        int[] indegree = new int[n];
        int mod = (int)1e9 + 7;

        ways[u] = 1;

        for(int i = 0; i < n; i++) {
            for(int child : adj.get(i)) {
                indegree[child]++;
            }
        }

        Queue<Integer> q = new ArrayDeque<>();

        for(int i = 0; i < n; i++) {
            if(indegree[i] == 0) q.add(i);
        }

        while(!q.isEmpty()) {
            int curr = q.remove();

            for(int child : adj.get(curr)) {
                indegree[child]--;
                ways[child] = (ways[child] + ways[curr]) % mod;

                if(indegree[child] == 0) q.add(child);
            }
        }
        return ways[v];
    }
}

































