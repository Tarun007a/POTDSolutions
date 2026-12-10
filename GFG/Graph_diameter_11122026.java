package GFG;

// tc - O(n), sc - O(n)
class Solution {
    class Pair {
        int len;
        int result;

        public Pair(int len, int result) {
            this.len = len;
            this.result = result;
        }
    }

    private Pair getLen(int node, boolean[] isVisited, ArrayList<ArrayList<Integer>> adj) {

        int maxLen = 0;
        int secMax = 0;
        int result = 0;

        for(int child : adj.get(node)) {
            if(!isVisited[child]) {
                isVisited[child] = true;
                Pair curr = getLen(child, isVisited, adj);

                result = Math.max(result, curr.result);

                if(curr.len > maxLen) {
                    secMax = maxLen;
                    maxLen = curr.len;
                }
                else {
                    secMax = Math.max(secMax, curr.len);
                }
            }
        }

        return new Pair(maxLen + 1, Math.max(result, maxLen + secMax + 1));
    }

    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int result = 0;

        boolean[] isVisited = new boolean[n];

        for(int i = 0; i < n; i++) {
            if(!isVisited[i]) {
                isVisited[i] = true;
                result = Math.max(result, getLen(i, isVisited, adj).result - 1);
            }
        }
        return result;
    }
}






















