package Leetcode;

// leetcode - 2295
// tc - O(n), sc - O(n)
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> mp = new HashMap<>();

        for(int i = 0; i < n; i++) mp.put(nums[i], i);

        for(int[] operation : operations) {
            nums[mp.get(operation[0])] = operation[1];
            mp.put(operation[1], mp.get(operation[0]));
        }
        return nums;
    }
}