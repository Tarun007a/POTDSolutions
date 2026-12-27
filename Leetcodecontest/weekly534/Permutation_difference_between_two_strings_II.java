package Leetcodecontest.weekly534;

class Solution {
    public long findPermutationDifference(String s, String t) {
        int n  = s.length();
        long result = 0;

        HashMap<Character, List<Integer>> mp = new HashMap<>();
        HashMap<Character, Integer> idx = new HashMap<>();

        for(int i = 0; i < 26; i++) {
            idx.put((char)('a' + i), 0);
        }

        for(int i = 0; i < n; i++) {
            char ch = t.charAt(i);

            if(!mp.containsKey(ch)) mp.put(ch, new ArrayList<>());

            mp.get(ch).add(i);
        }

        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            int j = idx.get(ch);

            idx.put(ch, j + 1);

            result += Math.abs(i - mp.get(ch).get(j));
        }
        return result;
    }
}










