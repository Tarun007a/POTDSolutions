package GFG;

// tc - O(n), sc - O(n)
class Solution {
    private boolean checkCycle(int node, int prev,
                               boolean[] isVisited,
                               boolean[] isPathVisited,
                               ArrayList<ArrayList<Integer>> adj) {

        for(int child : adj.get(node)) {
            if(child != prev && isPathVisited[child]) return true;
            if(!isVisited[child]) {
                isVisited[child] = true;
                isPathVisited[child] = true;

                if(checkCycle(child, node, isVisited, isPathVisited, adj)) return true;

                isPathVisited[child] = false;
            }
        }
        return false;
    }
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] isVisited = new boolean[n];
        boolean[] isPathVisited = new boolean[n];

        for(int i = 0; i < n; i++) {
            if(!isVisited[i]) {
                isVisited[i] = isPathVisited[i] = true;
                if(checkCycle(i, -1, isVisited, isPathVisited, adj)) return true;
            }
        }
        return false;
    }
}