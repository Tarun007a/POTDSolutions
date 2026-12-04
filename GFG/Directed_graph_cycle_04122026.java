package GFG;

// tc - O(V + E), sc - O(V)
class Solution {
    private boolean check(int node, boolean[] isVisited, boolean[] isPathVisited, ArrayList<ArrayList<Integer>> adj) {

        for(int child : adj.get(node)) {
            if(isPathVisited[child]) return true;

            if(isVisited[child]) continue;

            isVisited[child] = isPathVisited[child] = true;
            if(check(child, isVisited, isPathVisited, adj)) return true;
            isPathVisited[child] = false;
        }
        return false;
    }

    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] isVisited = new boolean[n];
        boolean[] isPathVisited = new boolean[n];

        for(int i = 0; i < n; i++) {
            if(!isVisited[i]) {
                isVisited[i] = isPathVisited[i] = true;
                if(check(i, isVisited, isPathVisited, adj)) return true;
                isPathVisited[i] = false;
            }
        }
        return false;
    }
}