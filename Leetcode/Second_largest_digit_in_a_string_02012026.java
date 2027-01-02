package Leetcode;

// leetcode - 1796
// tc - O(n), sc - O(1)
class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secLargest = -1;

        for(char ch : s.toCharArray()) {
            if(ch >= '0' && ch <= '9') {
                if(ch - '0' == largest) continue;

                if(largest == -1 || ch - '0' > largest) {
                    secLargest = largest;
                    largest = ch - '0';
                }
                else {
                    secLargest = Math.max(secLargest, ch - '0');
                }
            }
        }
        return secLargest;
    }
}