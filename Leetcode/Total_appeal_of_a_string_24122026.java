package Leetcode;

// leetcode - 2262
// tc - O(n), sc - O(n)
class Solution {
    private int[] getNextOcc(String s) {
        int n = s.length();

        int[] result = new int[n];
        int[] occ = new int[26];
        HashSet<Character> set = new HashSet<>();

        Arrays.fill(occ, n);

        for(int i = n-1; i >= 0; i--) {
            int idx = s.charAt(i) - 'a';

            result[i] = occ[idx];
            occ[idx] = i;
        }

        for(int i = n-1; i >= 0; i--) {
            char ch = s.charAt(i);

            if(!set.contains(ch)) {
                set.add(ch);
                result[i] = n;
            }
        }
        return result;
    }

    private int[] getPrevOcc(String s) {
        int n = s.length();

        int[] result = new int[n];
        int[] occ = new int[26];
        HashSet<Character> set = new HashSet<>();

        Arrays.fill(occ, -1);

        for(int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';

            result[i] = occ[idx];
            occ[idx] = i;
        }

        for(int i = n-1; i >= 0; i--) {
            char ch = s.charAt(i);

            if(!set.contains(ch)) {
                set.add(ch);
                result[i] = -1;
            }
        }
        return result;
    }

    public long appealSum(String s) {
        int n = s.length();
        long result = 0;

        int[] nextOcc = getNextOcc(s);
        int[] prevOcc = getPrevOcc(s);

        for(int i = 0; i < n; i++) {
            int prev = i - prevOcc[i];
            int next = nextOcc[i] - i;

            result += ((long)prev * next);
        }
        return result;
    }
}












