package GFG;

// tc - O(n), sc - O(n)
class Solution {
    private void fillStack(int node, Stack<Integer> st, boolean[] isVisited,
                           ArrayList<ArrayList<Integer>> adj) {

        isVisited[node] = true;

        for(int child : adj.get(node)) {
            if(!isVisited[child]) fillStack(child, st, isVisited, adj);
        }
        st.push(node);
    }

    private void dfs(int node, boolean[] isVisited, ArrayList<ArrayList<Integer>> adj) {
        isVisited[node] = true;

        for(int child : adj.get(node)) {
            if(!isVisited[child]) dfs(child, isVisited, adj);
        }
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int result = 0;

        Stack<Integer> st = new Stack<>();
        boolean[] isVisited = new boolean[n];

        ArrayList<ArrayList<Integer>> reversedGraph = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            if(!isVisited[i]) fillStack(i, st, isVisited, adj);
        }

        for(int i = 0; i < n; i++) {
            isVisited[i] = false;
            reversedGraph.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++) {
            for(int child : adj.get(i)) {
                reversedGraph.get(child).add(i);
            }
        }

        while(!st.isEmpty()) {
            int i = st.pop();

            if(!isVisited[i]) {
                result++;
                dfs(i, isVisited, reversedGraph);
            }
        }
        return result;
    }
}