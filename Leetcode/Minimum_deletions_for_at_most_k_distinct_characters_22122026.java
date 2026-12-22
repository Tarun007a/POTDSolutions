package Leetcode;

// leetcode - 3545
// tc - O(n), sc - O(26) ~ O(1)
class Solution {
    public int minDeletion(String s, int k) {
        int result = 0;
        int[] count = new int[26];

        for(char ch : s.toCharArray()) count[ch-'a']++;

        Arrays.sort(count);

        for(int i = 0; i < 26 - k; i++) {
            result += count[i];
        }
        return result;
    }
}