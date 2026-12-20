package Leetcode;

// leetcode - 2104
// tc - O(n * n), sc - O(1)
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long result = 0;

        for(int i = 0; i < n; i++) {
            int max = nums[i];
            int min = nums[i];

            for(int j = i; j < n; j++) {
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);

                result += max - min;
            }
        }
        return result;
    }
}