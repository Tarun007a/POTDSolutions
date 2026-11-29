package Leetcode;

// leetcode - 2076
// tc - O(n + q * restrictions)
class Solution {
    class DSU {
        int n;
        int[] parent;
        int[] size;
        HashMap<Integer, HashSet<Integer>> members;
        HashMap<Integer, HashSet<Integer>> cannotConnect;

        public DSU(int n) {
            this.n = n;
            parent = new int[n];
            size = new int[n];
            members = new HashMap<>();
            cannotConnect = new HashMap<>();

            for(int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;

                members.put(i, new HashSet<>());
                cannotConnect.put(i, new HashSet<>());

                members.get(i).add(i);
            }
        }

        private int getUliPar(int n) {
            if(parent[n] == n) return n;

            return parent[n] = getUliPar(parent[n]);
        }

        public boolean union(int u, int v) {
            int parU = getUliPar(u);
            int parV = getUliPar(v);

            HashSet<Integer> cannotU = cannotConnect.get(parU);
            HashSet<Integer> cannotV = cannotConnect.get(parV);

            for(int ele : members.get(parU)) {
                if(cannotV.contains(ele)) return false;
            }

            for(int ele : members.get(parV)) {
                if(cannotU.contains(ele)) return false;
            }

            if(size[parU] >= size[parV]) {
                cannotU.addAll(cannotV);
                members.get(parU).addAll(members.get(parV));
                parent[parV] = parU;
                size[parU] += size[parV];
            }
            else {
                cannotV.addAll(cannotU);
                members.get(parV).addAll(members.get(parU));
                parent[parU] = parV;
                size[parV] += size[parU];
            }

            return true;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int m = requests.length;
        DSU dsu = new DSU(n);
        boolean[] result = new boolean[m];

        for(int[] restrict : restrictions) {
            int u = restrict[0];
            int v = restrict[1];
            dsu.cannotConnect.get(u).add(v);
            dsu.cannotConnect.get(v).add(u);
        }

        for(int i = 0; i < m; i++) {
            result[i] = dsu.union(requests[i][0], requests[i][1]);
        }

        return result;
    }
}
