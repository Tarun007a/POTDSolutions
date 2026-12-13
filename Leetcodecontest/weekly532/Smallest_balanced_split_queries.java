package Leetcodecontest.weekly532;

class Solution {
    private int helper(int st, int end, String s) {
        int n = s.length();
        HashMap<Character, Integer> mp1 = new HashMap<>();
        HashMap<Character, Integer> mp2 = new HashMap<>();

        for(char ch : s.toCharArray()) {
            int idx = ch - 'a';

            if(idx < st || idx > end) continue;

            mp2.put(ch, mp2.getOrDefault(ch, 0) + 1);
        }

        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int curr = s.charAt(i) - 'a';

            if(curr >= st && curr <= end) {
                mp2.put(ch, mp2.get(ch) - 1);

                if(mp2.get(ch) == 0) mp2.remove(ch);

                mp1.put(ch, mp1.getOrDefault(ch, 0) + 1);
            }

            if(mp1.keySet().size() == mp2.keySet().size()) return i;
        }
        return -1;
    }

    public int[] balancedSplits(String s, String[] queries) {
        int n = s.length();
        int m = queries.length;

        boolean[][] queryPresent = new boolean[26][26];

        for(String query : queries) {
            queryPresent[query.charAt(0)-'a'][query.charAt(1)-'a'] = true;
        }

        int[] result = new int[m];

        int[][] count = new int[26][26];

        for(int i = 0; i < 26; i++) {
            for(int j = i; j < 26; j++) {
                if(queryPresent[i][j]) {
                    count[i][j] = helper(i, j, s);
                }
            }
        }

        // for(int[] a : count) System.out.println(Arrays.toString(a));

        for(int i = 0; i < m; i++) {
            result[i] =
                    count[queries[i].charAt(0) - 'a'][queries[i].charAt(1) -'a'];
        }
        return result;
    }
}