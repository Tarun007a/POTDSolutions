package Leetcode;

// leetcode - 2301
// tc - O(n * m), sc - O(m)
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();

        HashMap<Character, HashSet<Character>> mp = new HashMap<>();

        for(char[] mapping : mappings) {
            if(!mp.containsKey(mapping[0])) {
                mp.put(mapping[0], new HashSet<>());
            }
            mp.get(mapping[0]).add(mapping[1]);
        }

        for(int i = 0; i < n - m + 1; i++) {
            boolean isPossible = true;

            for(int j = 0; j < m; j++) {
                char ch1 = s.charAt(i + j);
                char ch2 = sub.charAt(j);

                if(ch1 != ch2) {
                    if(!mp.containsKey(ch2) || !mp.get(ch2).contains(ch1)) {
                        isPossible = false;
                        break;
                    }
                }
            }

            if(isPossible) return true;

        }
        return false;
    }
}