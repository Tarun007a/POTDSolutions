package Leetcodecontest.weekly531;

class Solution {
    private int[] helper(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        for(int i = 0; i < n; i++) result[i] = nums[i];

        for(int i = 0; i < n; i++) {
            if(i > 0 && nums[i] > nums[i-1]) result[i]++;
            if(i < n-1 && nums[i] <= nums[i+1]) result[i]--;
        }
        return result;
    }
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;

        for(int i = 0; i < k; i++) {
            nums = helper(nums);
        }

        return nums;
    }
}