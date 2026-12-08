package GFG;

class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int result = 0;
        boolean[] isVisited = new boolean[n];

        PriorityQueue<ArrayList<Integer>> pq =
                new PriorityQueue<>((a, b) -> a.get(1) - b.get(1));

        for(ArrayList<Integer> edge : adj.get(0)) pq.add(edge);
        isVisited[0] = true;

        while(!pq.isEmpty()) {
            ArrayList<Integer> curr = pq.remove();

            if(!isVisited[curr.get(0)]) {
                isVisited[curr.get(0)] = true;
                result += curr.get(1);

                for(ArrayList<Integer> edge : adj.get(curr.get(0))) {
                    if(!isVisited[edge.get(0)]) pq.add(edge);
                }

            }
        }
        return result;
    }
}
