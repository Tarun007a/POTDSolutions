package Leetcode;

// leetcode - 3561
// tc & sc - O(n)
class Solution {
    public String resultingString(String s) {
        int n = s.length();
        ArrayDeque<Character> st = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        for(char ch : s.toCharArray()) {
            if(st.isEmpty()) st.push(ch);
            else {
                char prev = st.peek();
                int diff = Math.abs(ch - prev);

                if(diff == 1 || diff == 25) st.pop();
                else st.push(ch);
            }
        }

        while(!st.isEmpty()) sb.append(st.pop());
        return sb.reverse().toString();
    }
}