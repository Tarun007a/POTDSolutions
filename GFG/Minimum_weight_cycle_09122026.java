package GFG;

// tc - O(m * nlogm), sc - O(n + m)
class Solution {
    private class Pair {
        int node;
        int cost;

        public Pair(int node, int cost) {
            this.node = node;
            this.cost = cost;
        }
    }

    private int getMinCost(int u, int v, int blockU, int blockV,
                           ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int n = adj.size();
        int[] dist = new int[n];
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.cost - b.cost);

        Arrays.fill(dist, -1);
        dist[u] = 0;
        pq.add(new Pair(u, 0));

        while(!pq.isEmpty()) {
            Pair curr = pq.remove();
            int node = curr.node;
            int cost = curr.cost;

            if(node == v) return curr.cost;

            if(dist[node] < curr.cost) continue;

            for(ArrayList<Integer> edge : adj.get(curr.node)) {

                if(!(node == blockU && edge.get(0) == blockV) &&
                        !(node == blockV && edge.get(0) == blockU)) {

                    int newNode = edge.get(0);
                    int newCost = cost + edge.get(1);

                    if(dist[newNode] == -1 || newCost < dist[newNode]) {
                        dist[newNode] = newCost;
                        pq.add(new Pair(newNode, newCost));
                    }
                }
            }
        }
        return -1;
    }

    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();

        int result = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++) {
            for(ArrayList<Integer> edge : adj.get(i)) {

                int cost = getMinCost(i, edge.get(0), i, edge.get(0), adj);

                if(cost != -1) {
                    result = Math.min(result, cost + edge.get(1));
                }
            }
        }
        return result;
    }
}