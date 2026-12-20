package Leetcodecontest.weekly533;

class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n = word.length();
        int m = chars.length();
        int result = 0;

        HashMap<Character, Integer> mp = new HashMap<>();

        for(int i = 0; i < 26; i++) mp.put((char)(i + 'a'), 0);

        for(int i = 0; i < m; i++) mp.put(chars.charAt(i), limits[i]);

        for(char ch : word.toCharArray()) {
            if(mp.get(ch) == 0) continue;

            result++;
            mp.put(ch, mp.get(ch) - 1);
        }
        return result;
    }
}