package Leetcode;

// leetcode - 2256
// tc - O(n), sc - O(1)
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        long currSum = 0;
        int count1 = 0;
        int count2 = n;
        int result = 0;
        long diff = 100000;

        for(int num : nums) sum += num;

        for(int num : nums) {
            sum -= num;
            currSum += num;
            count1++;
            count2--;

            long avg1 = currSum / count1;
            long avg2 = 0;

            if(count2 > 0) avg2 = sum / count2;

            if(Math.abs(avg1 - avg2) < diff) {
                diff = Math.abs(avg1 - avg2);
                result = count1-1;
            }
        }
        return result;
    }
}