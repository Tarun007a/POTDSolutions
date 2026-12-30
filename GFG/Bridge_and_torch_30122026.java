package GFG;

// tc - O(nlogn), sc - O(1)
class Solution {
    private int getMinTime(int i, int j, int[] times) {
        int size = j - i + 1;

        if(size == 1) return times[i];

        if(size == 2) return times[j];

        if(size == 3) return times[i] + times[i+1] + times[i+2];

        int op1 = 2 * times[i+1] + times[i] + times[j];

        int op2 = 2 * times[i] + times[j] + times[j-1];

        return Math.min(op1, op2) + getMinTime(i, j-2, times);
    }

    public int minTime(int[] times) {
        int n = times.length;
        Arrays.sort(times);

        return getMinTime(0, n-1, times);
    }
}