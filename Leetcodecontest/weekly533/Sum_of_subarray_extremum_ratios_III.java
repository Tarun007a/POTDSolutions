package Leetcodecontest.weekly533;

class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        long result = 0;

        int i = 0;

        while(i < n) {
            int j = i;
            for(; j < n; j++) {
                if(nums[j] != nums[i]) break;
            }
            long elements = j - i;

            result += (elements * (elements + 1)) / 2;
            i = j;
        }
        return result;
    }
}