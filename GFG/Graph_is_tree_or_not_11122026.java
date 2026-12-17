package GFG;

// tc - O(n + m), sc - O(n)
class Solution {
    private boolean helper(int node, int parent, boolean[] isVisited, ArrayList<ArrayList<Integer>> adj) {

        for(int child : adj.get(node)) {
            if(child != parent) {
                if(!isVisited[child]) {
                    isVisited[child] = true;
                    if(!helper(child, node, isVisited, adj)) return false;
                }
                else return false;
            }
        }
        return true;
    }

    public boolean isTree(int n, int[][] edges) {
        boolean[] isVisited = new boolean[n];
        isVisited[0] = true;

        if(edges.length == 0) {
            if(n == 1) return true;
            return false;
        }

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean result = helper(0, -1, isVisited, adj);

        for(boolean visited : isVisited) {
            if(!visited) return false;
        }

        return result;
    }
}







































