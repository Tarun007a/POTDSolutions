package Leetcode;

// leetcode - 3983
// tc - O(n+m), sc - O(n)
class Solution {
    private int[] helper(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] result = new int[n];

        int j = m-1;

        for(int i = n-1; i >= 0; i--) {
            while(j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            result[i] = j;
            j--;
        }
        return result;
    }

    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] nextPossible = helper(s, t);

        if(n > m) return false;

        if(nextPossible[0] > 0) return true;

        int j = 0;
        for(int i = 0; i < n; i++) {

            if(j >= m) return false;

            if(i == n-1) {
                return true;
            }

            if(nextPossible[i+1] >= j+1) {
                return true;
            }

            while(j < m && t.charAt(j) != s.charAt(i)) j++;
            j++;
        }
        return false;
    }
}