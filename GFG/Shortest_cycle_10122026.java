package GFG;

// tc - edges * (vertices + edges), sc - O(edge + vertices)
class Solution {
    class Pair {
        int node;
        int cost;

        public Pair(int node, int cost) {
            this.node = node;
            this.cost = cost;
        }
    }

    private int helper(int i, int j, int discardU, int discardV, ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] isVisited = new boolean[n];
        Queue<Pair> q = new ArrayDeque<>();

        isVisited[i] = true;
        q.add(new Pair(i, 0));

        while(!q.isEmpty()) {
            Pair curr = q.remove();
            int cost = curr.cost;
            int node = curr.node;

            if(node == j) return cost;

            for(int child : adj.get(node)) {
                if(isVisited[child]) continue;

                if(!(node == discardU && child == discardV) &&
                        !(node == discardV && child == discardU)) {
                    isVisited[child] = true;
                    q.add(new Pair(child, cost+1));
                }
            }
        }
        return -1;
    }

    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int result = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++) {
            for(int j : adj.get(i)) {
                int cost = helper(i, j, i, j, adj);

                if(cost != -1) {
                    result = Math.min(result, cost + 1);
                }
            }
        }

        if(result == Integer.MAX_VALUE) return -1;
        return result;
    }
}





























class Solution {
    private class Pair{
        int node;
        int prev;
        public Pair(int node, int prev){
            this.node = node;
            this.prev = prev;
        }
    }

    private int helper(int st, int v, ArrayList<ArrayList<Integer>> adj){
        boolean[] isVisited = new boolean[v];
        int[] cost = new int[v];
        Queue<Pair> q = new ArrayDeque<>();

        q.add(new Pair(st, -1));
        cost[st] = 0;
        isVisited[st] = true;

        while(!q.isEmpty()){
            Pair curr = q.remove();
            int node = curr.node;
            int prev = curr.prev;
            int currCost = cost[node];
            // System.out.println(node + " " + prev + " " + currCost);

            for(int child : adj.get(node)){
                if(child == prev) continue;
                if(isVisited[child]) return currCost + cost[child] + 1;

                isVisited[child] = true;
                cost[child] = currCost + 1;
                q.add(new Pair(child, node));
            }
        }
        return 100000;
    }

    public int shortCycle(int n, int[][] edges) {
        int result = 100000;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // System.out.println(adj);

        for(int i = 0; i < n; i++){
            result = Math.min(result, helper(i, n, adj));
        }
        return (result == 100000 ? -1 : result);
    }
}