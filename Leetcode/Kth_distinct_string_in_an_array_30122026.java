package Leetcode;

// leetcode - 2053
// tc - O(n), sc - O(n)
class Solution {
    public String kthDistinct(String[] arr, int k) {
        int diff = 0;

        HashMap<String, Integer> mp =  new HashMap<>();

        for(String s : arr) mp.put(s, mp.getOrDefault(s,0)+1);

        for(String s : arr){
            if(mp.get(s) == 1){
                diff++;
                if(diff == k)return s;
            }
        }
        return "";
    }
}


















