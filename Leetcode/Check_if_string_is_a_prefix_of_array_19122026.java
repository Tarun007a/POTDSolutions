package Leetcode;

// leetcode - 1961
// tc - O(n), sc - O(1)
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int idx = 0;

        for(String word : words) {
            for(char ch : word.toCharArray()) {
                if(idx == n) return false;
                if(ch == s.charAt(idx)) idx++;
                else return false;
            }
            if(idx == n) return true;
        }
        return false;
    }
}