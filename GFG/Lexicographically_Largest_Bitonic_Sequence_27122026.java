package GFG;

// tc - O(n), sc - O(1)
class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        int m = (n+2) / 2;
        if(r - l + 1 < m) return new int[]{-1};

        int[] result = new int[n];
        int val = r;

        int idx = n - (r - l + 1);

        if(idx < 1) idx = 1;

        for(int i = idx; i < n; i++) result[i] = val--;

        val = r - 1;
        for(int j = idx-1; j >= 0; j--) result[j] = val--;

        return result;
    }
}