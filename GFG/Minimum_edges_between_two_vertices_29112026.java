package GFG;

// tc - O(n), sc - O(n)
class Solution {
    private class Pair {
        int node;
        int cost;

        public Pair(int node, int cost) {
            this.node = node;
            this.cost = cost;
        }
    }

    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();

        Queue<Pair> q = new ArrayDeque<>();
        boolean[] isVisited = new boolean[n];

        q.add(new Pair(u, 0));
        isVisited[u] = true;

        while(!q.isEmpty()) {
            Pair pair = q.remove();
            int node = pair.node;
            int cost = pair.cost;

            if(node == v) return cost;

            for(int child : adj.get(pair.node)) {
                if(!isVisited[child]) {

                    isVisited[child] = true;
                    q.add(new Pair(child, cost+1));
                }
            }
        }

        return -1;
    }
}


















































