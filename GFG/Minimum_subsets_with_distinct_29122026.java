package GFG;

// tc - O(n), sc - O(n)
class Solution {
    public int minSubsets(int[] arr) {
        int result = 0;
        HashMap<Integer, Integer> mp = new HashMap<>();

        for(int ele : arr) {
            mp.put(ele, mp.getOrDefault(ele, 0) + 1);
            result = Math.max(result, mp.get(ele));
        }
        return result;
    }
}